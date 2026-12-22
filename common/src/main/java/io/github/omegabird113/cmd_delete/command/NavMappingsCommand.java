/*
 * Copyright (c) 2026 Omegabird113.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.omegabird113.cmd_delete.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.github.omegabird113.cmd_delete.CmdDeleteClient;
import io.github.omegabird113.cmd_delete.VersionConstants;
import io.github.omegabird113.cmd_delete.actions.NavAction;
import io.github.omegabird113.cmd_delete.config.data.KeyNameRegistry;
import io.github.omegabird113.cmd_delete.config.data.MappingsIdResolutionUtils;
import io.github.omegabird113.cmd_delete.config.data.MappingsRegistry;
import io.github.omegabird113.cmd_delete.config.data.sharecode.IShareCode;
import io.github.omegabird113.cmd_delete.config.fileio.ActiveMappingsManager;
import io.github.omegabird113.cmd_delete.config.fileio.MappingsJSONManager;
import io.github.omegabird113.cmd_delete.config.fileio.PathConstants;
import io.github.omegabird113.cmd_delete.mappings.MappingsState;
import io.github.omegabird113.cmd_delete.mappings.MappingsType;
import io.github.omegabird113.cmd_delete.mappings.NavMappings;
import io.github.omegabird113.cmd_delete.mappings.NavMappingsManager;
import io.github.omegabird113.cmd_delete.utils.LoggingManager;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import org.apache.commons.io.FilenameUtils;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Optional;
import static io.github.omegabird113.cmd_delete.command.CommandCreationUtils.*;

public final class NavMappingsCommand {
	public static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(NavMappingsCommand.class);

	private NavMappingsCommand() {
	}

	public static void register(final @NonNull CommandDispatcher<@NonNull SharedSuggestionProvider> dispatcher) {
		dispatcher.register(literal("navmappings")
				.then(literal("set")
						.then(literal("builtin")
								.then(argument("id", StringArgumentType.word())
										.suggests(BUILTIN_SUGGESTIONS)
										.executes(NavMappingsCommand::setBuiltIn))
						)
						.then(literal("custom")
								.then(argument("id", StringArgumentType.word())
										.suggests(CUSTOM_SUGGESTIONS)
										.executes(NavMappingsCommand::setCustom))
						)
						.then(literal("default")
								.executes(NavMappingsCommand::setDefault)
						)
				)
				.then(literal("info").executes(NavMappingsCommand::printMappingsInfo))
				.then(literal("list").executes(NavMappingsCommand::printMappingsList))
				.then(literal("reload").executes(NavMappingsCommand::reloadMappings))
				.then(literal("debug")
						.then(literal("aboutCmdDelete").executes(NavMappingsCommand::printCmdDeleteAbout))
						.then(literal("dumpActions").executes(NavMappingsCommand::dumpActions))
						.then(literal("dumpDefaultMappingsId").executes(NavMappingsCommand::dumpDefaultMappingsId))
						.then(literal("dumpDetailedActions").executes(NavMappingsCommand::dumpDetailedActions))
						.then(literal("dumpFeatureFlags").executes(NavMappingsCommand::dumpFeatureFlags))
						.then(literal("dumpRegistry").executes(NavMappingsCommand::dumpRegistry))
						.then(literal("dumpKeymap").executes(NavMappingsCommand::dumpKeyMap))
						.then(literal("dumpMappingsState").executes(NavMappingsCommand::dumpMappingsState))
						.then(literal("sendCrowdinLink").executes(NavMappingsCommand::sendCrowdinLink))
						.then(literal("sendDocsLink").executes(NavMappingsCommand::sendDocsLink))
						.then(literal("sendIssuesLink").executes(NavMappingsCommand::sendIssuesLink))
						.then(literal("generateShareCodeOfText").then(
								argument("version", IntegerArgumentType.integer(VersionConstants.MINIMUM_SHARECODE_FORMAT_VERSION, VersionConstants.CURRENT_SHARECODE_FORMAT_VERSION)).then(
										argument("text", StringArgumentType.greedyString()).executes(NavMappingsCommand::generateShareCodeOfText)
								)
						))
						.then(literal("generateShareCodeOfMappings").then(
								argument("version", IntegerArgumentType.integer(VersionConstants.MINIMUM_SHARECODE_FORMAT_VERSION, VersionConstants.CURRENT_SHARECODE_FORMAT_VERSION)).then(
										argument("namespacedId", StringArgumentType.greedyString()).executes(NavMappingsCommand::generateShareCodeOfMappings)
								)
						))
						.then(literal("dumpPathToMappings").then(argument("namespacedId", StringArgumentType.greedyString()).executes(NavMappingsCommand::dumpPathToMappings)))
						.then(literal("dumpPlatform").executes(NavMappingsCommand::dumpPlatform))
				)
				.then(literal("export")
						.then(literal("builtin")
								.then(literal("file")
										.then(argument("id", StringArgumentType.word())
												.suggests(BUILTIN_SUGGESTIONS)
												.then(argument("location", StringArgumentType.greedyString()).executes(NavMappingsCommand::exportBuiltin)))
								)
								.then(literal("sharecode")
										.then(argument("id", StringArgumentType.word())
												.suggests(BUILTIN_SUGGESTIONS)
												.executes(NavMappingsCommand::exportBuiltinShareCode))
								)
						)
						.then(literal("custom")
								.then(literal("file")
										.then(argument("id", StringArgumentType.word())
												.suggests(CUSTOM_SUGGESTIONS)
												.then(argument("location", StringArgumentType.greedyString()).executes(NavMappingsCommand::exportCustom))
										)
								)
								.then(literal("sharecode")
										.then(argument("id", StringArgumentType.word())
												.suggests(CUSTOM_SUGGESTIONS)
												.executes(NavMappingsCommand::exportCustomShareCode)
										)
								)
						)
				)
				.then(literal("import")
						.then(literal("file")
								.then(argument("location", StringArgumentType.greedyString())
										.executes(NavMappingsCommand::importCustom)
								)
						)
						.then(literal("sharecode")
								.then(literal("clipboard")
										.executes(NavMappingsCommand::importCustomShareCode)
								)
								.then(literal("chat")
										.then(argument("sharecode", StringArgumentType.greedyString()).executes(NavMappingsCommand::importCustomShareCodeFromChat))
								)
						)
				)
				.then(literal("validate")
						.then(literal("builtin")
								.then(argument("id", StringArgumentType.word())
										.suggests(BUILTIN_SUGGESTIONS)
										.executes(NavMappingsCommand::validateBuiltin))
						)
						.then(literal("custom")
								.then(argument("id", StringArgumentType.word())
										.suggests(CUSTOM_SUGGESTIONS)
										.executes(NavMappingsCommand::validateCustom))
						)
						.then(literal("default")
								.executes(NavMappingsCommand::validateDefault)
						)
				)
		);
	}

	private static int dumpRegistry(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final MappingsRegistry mr = NavMappingsManager.getCurrentMappingsRegistry();
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.registry_dump", mr.toString().replace("\t", "    ")));
		return 1;
	}

	private static int dumpMappingsState(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final MappingsState ms = NavMappingsManager.getOptionalMappingsState().orElse(null);
		if (ms == null)
			CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.state_dump.null"));
		else
			CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.state_dump", ms.toString().replace("\t", "    ")));
		return 1;
	}

	private static int dumpActions(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final String actionsDump = String.join(", ", Arrays.stream(NavAction.values()).map(NavAction::name).toArray(String[]::new));
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.actions_dump", actionsDump));
		return 1;
	}

	private static int dumpDetailedActions(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final String actionsDump = NavAction.getDetailedActionDump();
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.detailed_actions_dump", actionsDump));
		return 1;
	}

	private static int dumpFeatureFlags(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable(
				"commands.cmd_delete.feature_flags_dump",
				"overrideVanillaNavigation - default false\ncrossLineSignMovement - default true\nnativeStyleWordBoundaries - default false"
		));
		return 1;
	}

	private static int dumpKeyMap(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.keymap_dump", KeyNameRegistry.getDumpString()));
		return 1;
	}

	private static int exportCustomShareCode(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		NavMappingsCommandExecutionUtils.exportShareCode(context, true);
		return 1;
	}

	private static int exportBuiltinShareCode(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		NavMappingsCommandExecutionUtils.exportShareCode(context, false);
		return 1;
	}

	private static int exportBuiltin(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		NavMappingsCommandExecutionUtils.exportMappings(context, false);
		return 1;
	}

	private static int exportCustom(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		NavMappingsCommandExecutionUtils.exportMappings(context, true);
		return 1;
	}

	private static int importCustomShareCode(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String shareCode = Minecraft.getInstance().keyboardHandler.getClipboard();
		NavMappingsCommandExecutionUtils.importShareCode(context, shareCode);
		return 1;
	}

	private static int importCustomShareCodeFromChat(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String shareCode = StringArgumentType.getString(context, "sharecode");
		NavMappingsCommandExecutionUtils.importShareCode(context, shareCode);
		return 1;
	}

	private static int importCustom(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String locationStr = StringArgumentType.getString(context, "location");

		final Path oldPath = Path.of(locationStr);
		final Path newPath = PathConstants.getMappingsJSONPath().resolve(FilenameUtils.getBaseName(locationStr) + ".json");

		if (!oldPath.isAbsolute()) {
			LOGGER.error("From path \"{}\" for custom import is not absolute", locationStr);
			throw FAILED_CUSTOM_MAPPINGS_IMPORT.create(locationStr);
		}

		if (!oldPath.toFile().exists() || !oldPath.toFile().isFile()) {
			LOGGER.error("Error while reading custom mappings to import them. File does not exist: {}", oldPath.toAbsolutePath());
			throw FAILED_CUSTOM_MAPPINGS_IMPORT.create(locationStr);
		}

		try {
			Files.createDirectories(newPath.getParent());
			Files.copy(oldPath, newPath, StandardCopyOption.REPLACE_EXISTING);
		} catch (final IOException e) {
			LOGGER.error("Error while copying custom mappings", e);
			throw FAILED_CUSTOM_MAPPINGS_IMPORT.create(locationStr);
		}

		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.import_custom_success", locationStr, FilenameUtils.getBaseName(locationStr)));
		return 1;
	}

	private static int reloadMappings(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		NavMappingsManager.loadMappings();
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.reload_success", MappingsIdResolutionUtils.resolveNamespacedId(NavMappingsManager.getMappingsState())));
		return 1;
	}

	private static int setBuiltIn(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String id = StringArgumentType.getString(context, "id");
		if (!NavMappingsManager.updateMappingsTo(MappingsType.BUILTIN, id))
			throw UNKNOWN_BUILTIN_MAPPINGS.create(id);
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.set_builtin", id));
		if (id.equals("emacs_windows_linux") || id.equals("emacs_mac") || id.equals("readline"))
			CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.warning_for_imperfect_mappings"));
		return 1;
	}

	private static int setCustom(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String id = StringArgumentType.getString(context, "id");
		if (!NavMappingsManager.updateMappingsTo(MappingsType.CUSTOM, id))
			throw UNKNOWN_CUSTOM_MAPPINGS.create(id);
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.set_custom", id));
		return 1;
	}

	private static int setDefault(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		if (!NavMappingsManager.updateMappingsTo(MappingsType.DEFAULT, ""))
			throw UNKNOWN_BUILTIN_MAPPINGS.create(ActiveMappingsManager.resolveDefaultMappingsId());
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.set_default"));
		return 1;
	}

	private static int printMappingsInfo(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final MappingsState currentMappingState = NavMappingsManager.getMappingsState();
		final Component info = MappingsInfoCollectionUtils.getInfoComponentFrom(currentMappingState, true);
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.current_mappings", info));
		return 1;
	}

	private static int printMappingsList(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final String[] options = MappingsInfoCollectionUtils.getMappingsList();
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.available_mappings", String.join("\n", options)));
		return 1;
	}

	private static int printCmdDeleteAbout(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable(
				"commands.cmd_delete.about",
				CmdDeleteClient.MODID,
				CmdDeleteClient.getPlatform().getModVersion(),
				VersionConstants.CURRENT_MAPPINGS_FORMAT_VERSION,
				VersionConstants.MINIMUM_MAPPINGS_FORMAT_VERSION,
				VersionConstants.CURRENT_SHARECODE_FORMAT_VERSION,
				VersionConstants.MINIMUM_SHARECODE_FORMAT_VERSION,
				CmdDeleteClient.ISSUE_TRACKER_URL_STRING
		));
		return 1;
	}

	private static int sendDocsLink(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.docs_link", "https://omegabird113.github.io/CMD_Delete/"));
		return 1;
	}

	private static int sendIssuesLink(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.issues_link", CmdDeleteClient.ISSUE_TRACKER_URL_STRING));
		return 1;
	}

	private static int sendCrowdinLink(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.crowdin_link", CmdDeleteClient.CROWDIN_PROJECT_URL_STRING));
		return 1;
	}

	private static int generateShareCodeOfText(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String text = StringArgumentType.getString(context, "text");
		final int version = IntegerArgumentType.getInteger(context, "version");
		try {
			final String shareCode = IShareCode.getVersionInstance(version).of(text);
			CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.share_code_of_text", shareCode));
			Minecraft.getInstance().keyboardHandler.setClipboard(shareCode);
		} catch (final IOException e) {
			throw INVALID_SHARE_CODE.create(e);
		}
		return 1;
	}

	private static int generateShareCodeOfMappings(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String namespacedId = StringArgumentType.getString(context, "namespacedId");
		final int version = IntegerArgumentType.getInteger(context, "version");
		try {
			final String shareCode = IShareCode.getVersionInstance(version).encodeMappings(namespacedId);
			CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.share_code_of_mappings", namespacedId, shareCode));
			Minecraft.getInstance().keyboardHandler.setClipboard(shareCode);
		} catch (final IOException e) {
			throw INVALID_SHARE_CODE.create(e);
		}
		return 1;
	}

	private static int dumpPathToMappings(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final String namespacedId = StringArgumentType.getString(context, "namespacedId");
		final String path;
		try {
			path = PathConstants.getResource(namespacedId).toString();
		} catch (final IOException e) {
			LOGGER.error("Could not resolve mappings resource for {}", namespacedId, e);
			throw new IllegalStateException("Could not resolve mappings resource", e);
		}
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.path_to_mappings", namespacedId, path));
		return 1;
	}

	private static int dumpPlatform(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.dump_platform", CmdDeleteClient.getPlatform().getDumpString()));
		return 1;
	}

	private static int validateBuiltin(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String id = StringArgumentType.getString(context, "id");
		final Optional<NavMappings> reg = MappingsJSONManager.tryLoadMappings(id, false);
		if (reg.isEmpty()) {
			throw BUILTIN_MAPPINGS_VALIDATION_FAILED.create(id);
		}
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.builtin_validation_success", id));
		return 1;
	}

	private static int validateDefault(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String id = ActiveMappingsManager.resolveDefaultMappingsId();
		final Optional<NavMappings> reg = MappingsJSONManager.tryLoadMappings(id, false);
		if (reg.isEmpty()) {
			throw BUILTIN_MAPPINGS_VALIDATION_FAILED.create(id);
		}
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.builtin_validation_success", id));
		return 1;
	}

	private static int validateCustom(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) throws CommandSyntaxException {
		final String id = StringArgumentType.getString(context, "id");
		final Optional<NavMappings> reg = MappingsJSONManager.tryLoadMappings(id, true);
		if (reg.isEmpty()) {
			throw CUSTOM_MAPPINGS_VALIDATION_FAILED.create(id);
		}
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.custom_validation_success", id));
		return 1;
	}

	private static int dumpDefaultMappingsId(final @NonNull CommandContext<@NonNull SharedSuggestionProvider> context) {
		final String id = ActiveMappingsManager.resolveDefaultMappingsId();
		CmdDeleteClient.getPlatform().sendCommandFeedback(context.getSource(), Component.translatable("commands.cmd_delete.default_mappings_id", id));
		return 1;
	}
}
