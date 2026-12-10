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

package io.github.omegabird113.cmd_delete.mixin;

import io.github.omegabird113.cmd_delete.actions.NavAction;
import io.github.omegabird113.cmd_delete.actions.NavActionOffset;
import io.github.omegabird113.cmd_delete.mappings.NavMappingsManager;
import io.github.omegabird113.cmd_delete.utils.CrashUtils;
import io.github.omegabird113.cmd_delete.utils.JvmArgumentManager;
import io.github.omegabird113.cmd_delete.utils.LoggingManager;
import io.github.omegabird113.cmd_delete.utils.WordBoundaryUtils;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;
import org.lwjgl.sdl.SDLScancode;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings("unused")
@Mixin(value = AbstractSignEditScreen.class, priority = 2000)
public abstract class SignEditScreenMixin extends Screen {
	protected SignEditScreenMixin(final Component title) {
		super(title);
	}

	@Unique
	private EditBox[] cmd_delete$signLines() {
		return this.children().stream()
				.filter(EditBox.class::isInstance)
				.map(EditBox.class::cast)
				.toArray(EditBox[]::new);
	}

	@Unique
	private int cmd_delete$currentLineIndex() {
		for (int index = 0; index < this.cmd_delete$signLines().length; index++)
			if (this.cmd_delete$signLines()[index].isFocused())
				return index;
		return 0;
	}
	@Unique
	private EditBox cmd_delete$currentLine() {
		return this.cmd_delete$signLines()[this.cmd_delete$currentLineIndex()];
	}

	@Unique
	private void cmd_delete$setCurrentLine(final int line) {
		final EditBox[] signLines = this.cmd_delete$signLines();
		if (signLines.length == 0)
			return;
		final int clamped = Math.clamp(line, 0, signLines.length - 1);
		for (int index = 0; index < signLines.length; index++)
			signLines[index].setFocused(index == clamped);
		this.setFocused(signLines[clamped]);
	}

	@Unique
	private static final Logger cmd_delete$LOGGER = LoggingManager.getLoggerFor(SignEditScreenMixin.class);

	static {
		LoggingManager.debugLog(cmd_delete$LOGGER, "SignEditScreenMixin loaded");
	}


	@Unique
	private int cmd_delete$selectionStartLine = -1;

	@Unique
	private int cmd_delete$selectionEndLine = -1;

	@Unique
	private int cmd_delete$selectionStartPos;

	@Unique
	private int cmd_delete$selectionEndPos;

	@Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
	private void cmd_delete$overrideSignEditNavigation(final @NonNull KeyEvent event, final CallbackInfoReturnable<Boolean> cir) {
		final NavAction action = CrashUtils.crashMinecraftOnException(() -> NavMappingsManager.getCurrentMappings().getAction(event));
		final boolean shift = event.hasShiftDown();

		if (!shift && (event.isUp() || event.isDown() || event.isLeft() || event.isRight() || action != null && action.isMove()))
			this.cmd_delete$clearMultilineSelection();

		if (action == NavAction.NONE && !shift && (event.isLeft() || event.isRight())) {
			final int sideDirection = event.isLeft() ? NavActionOffset.LEFT.value() : NavActionOffset.RIGHT.value();
			if (this.cmd_delete$tryMoveToNextLineByCharacter(sideDirection)) {
				cir.setReturnValue(true);
				return;
			}
		}

		final int direction = action != null ? action.offset().value() : NavActionOffset.INVALID.value();

		switch (action) {
			case SEL_TEXT_UP, SEL_TEXT_DOWN -> {
				if (!Boolean.TRUE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
					return;
				this.cmd_delete$selectVertical(direction);
			}
			case DEL_LINE_LEFT, DEL_LINE_RIGHT -> {
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$deleteToLineEdge(direction);
			}
			case DEL_WORD_LEFT, DEL_WORD_RIGHT -> {
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$deleteByWords(direction);
			}
			case NAV_LINE_LEFT, NAV_LINE_RIGHT -> {
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$moveToLineEdge(direction, false);
			}
			case SEL_LINE_LEFT, SEL_LINE_RIGHT -> this.cmd_delete$selectToLineEdge(direction);
			case NAV_WORD_LEFT, NAV_WORD_RIGHT -> {
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$moveByWords(direction, false);
			}
			case SEL_WORD_LEFT, SEL_WORD_RIGHT -> this.cmd_delete$selectByWords(direction);
			case NAV_TEXT_START, NAV_TEXT_END -> {
				if (!Boolean.TRUE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
					return;
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$moveToTextEdge(direction, false);
			}
			case SEL_TEXT_START, SEL_TEXT_END -> {
				if (!Boolean.TRUE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
					return;
				this.cmd_delete$selectToTextEdge(direction);
			}
			case OVR_NAV_CHAR_LEFT, OVR_NAV_CHAR_RIGHT -> {
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$moveCursor(direction, false);
			}
			case OVR_SEL_CHAR_LEFT, OVR_SEL_CHAR_RIGHT -> this.cmd_delete$selectByChars(direction);
			case OVR_DEL_CHAR_LEFT, OVR_DEL_CHAR_RIGHT -> {
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$deleteByChars(direction);
			}
			case OVR_NAV_TEXT_UP, OVR_NAV_TEXT_DOWN -> {
				if (!Boolean.TRUE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
					return;
				this.cmd_delete$clearMultilineSelection();
				this.cmd_delete$setCurrentLine(this.cmd_delete$currentLineIndex() + direction);
				this.cmd_delete$currentLine().moveCursorToEnd(false);
			}
			case OVR_COPY, OVR_CUT, OVR_PASTE, OVR_SELECT_ALL -> this.cmd_delete$currentLine().keyPressed(event);
			case NONE -> {
				if (Boolean.FALSE.equals(NavMappingsManager.getCurrentFeatureFlags().overrideVanillaNavigation()) || JvmArgumentManager.FORCE_PREVENT_OVERRIDE_MODE || event.isEscape() || event.key() == SDLScancode.SDL_SCANCODE_RETURN || event.key() == SDLScancode.SDL_SCANCODE_KP_ENTER)
					return;
			}
			case null -> {
				return;
			}
		}

		cir.setReturnValue(true);
	}

	@Unique
	private void cmd_delete$deleteByChars(final int direction) {
		this.cmd_delete$moveToNextCharacterLineIfNeeded(direction);
		this.cmd_delete$currentLine().deleteChars(direction);
	}

	@Unique
	private void cmd_delete$moveCursor(final int direction, final boolean extendSelection) {
		this.cmd_delete$moveToNextCharacterLineIfNeeded(direction);
		this.cmd_delete$currentLine().moveCursor(direction, extendSelection);
	}

	@Unique
	private void cmd_delete$selectByChars(final int direction) {
		this.cmd_delete$updateSelectionStart();
		this.cmd_delete$moveCursor(direction, true);
		this.cmd_delete$updateSelectionEnd();
		this.cmd_delete$syncCurrentLineSelection();
	}

	@Unique
	private void cmd_delete$moveToNextCharacterLineIfNeeded(final int direction) {
		if (Boolean.FALSE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
			return;
		if (direction == NavActionOffset.LEFT.value()
				&& this.cmd_delete$currentLine().getCursorPosition() == 0
				&& this.cmd_delete$currentLineIndex() > 0) {
			this.cmd_delete$setCurrentLine(this.cmd_delete$currentLineIndex() - 1);
			this.cmd_delete$currentLine().moveCursorToEnd(false);
		} else if (direction == NavActionOffset.RIGHT.value()
				&& this.cmd_delete$currentLine().getCursorPosition() == this.cmd_delete$currentLineMessage().length()
				&& this.cmd_delete$currentLineIndex() < this.cmd_delete$signLines().length - 1) {
			this.cmd_delete$setCurrentLine(this.cmd_delete$currentLineIndex() + 1);
			this.cmd_delete$currentLine().moveCursorToStart(false);
		}
	}
	@Unique
	private boolean cmd_delete$tryMoveToNextLineByCharacter(final int direction) {
		if (Boolean.FALSE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
			return false;
		final int oldLine = this.cmd_delete$currentLineIndex();
		this.cmd_delete$moveToNextCharacterLineIfNeeded(direction);
		return oldLine != this.cmd_delete$currentLineIndex();
	}

	@Unique
	private void cmd_delete$deleteByWords(final int direction) {
		this.cmd_delete$moveToNextWordLineIfNeeded(direction);
		final int boundary = WordBoundaryUtils.getBoundary(this.cmd_delete$currentLineMessage(), this.cmd_delete$currentLine().getCursorPosition(), direction);
		this.cmd_delete$currentLine().moveCursorTo(boundary, true);
		this.cmd_delete$currentLine().insertText("");
	}

	@Unique
	private void cmd_delete$moveByWords(final int direction, final boolean extendSelection) {
		this.cmd_delete$moveToNextWordLineIfNeeded(direction);
		final int boundary = WordBoundaryUtils.getBoundary(this.cmd_delete$currentLineMessage(), this.cmd_delete$currentLine().getCursorPosition(), direction);
		this.cmd_delete$currentLine().moveCursorTo(boundary, extendSelection);
	}

	@Unique
	private void cmd_delete$moveToNextWordLineIfNeeded(final int direction) {
		if (Boolean.FALSE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
			return;
		final int boundary = WordBoundaryUtils.getBoundary(this.cmd_delete$currentLineMessage(), this.cmd_delete$currentLine().getCursorPosition(), direction);
		if (boundary != this.cmd_delete$currentLine().getCursorPosition())
			return;
		final int nextLine = this.cmd_delete$getNextWordLine(direction);
		if (direction == NavActionOffset.LEFT.value() && this.cmd_delete$currentLine().getCursorPosition() == 0 && nextLine != this.cmd_delete$currentLineIndex()) {
			this.cmd_delete$setCurrentLine(nextLine);
			this.cmd_delete$currentLine().moveCursorToEnd(false);
		} else if (direction == NavActionOffset.RIGHT.value() && this.cmd_delete$currentLine().getCursorPosition() == this.cmd_delete$currentLineMessage().length() && nextLine != this.cmd_delete$currentLineIndex()) {
			this.cmd_delete$setCurrentLine(nextLine);
			this.cmd_delete$currentLine().moveCursorToStart(false);
		}
	}

	@Unique
	private void cmd_delete$deleteToLineEdge(final int direction) {
		this.cmd_delete$moveToLineEdge(direction, true);
		this.cmd_delete$currentLine().insertText("");
	}

	@Unique
	private void cmd_delete$moveToLineEdge(final int direction, final boolean extendSelection) {
		if (direction == NavActionOffset.LEFT.value())
			this.cmd_delete$currentLine().moveCursorToStart(extendSelection);
		else
			this.cmd_delete$currentLine().moveCursorToEnd(extendSelection);
	}

	@Unique
	private void cmd_delete$selectToLineEdge(final int direction) {
		this.cmd_delete$updateSelectionStart();
		this.cmd_delete$moveToLineEdge(direction, true);
		this.cmd_delete$updateSelectionEnd();
		this.cmd_delete$syncCurrentLineSelection();
	}

	@Unique
	private void cmd_delete$selectByWords(final int direction) {
		this.cmd_delete$updateSelectionStart();
		this.cmd_delete$moveByWords(direction, true);
		this.cmd_delete$updateSelectionEnd();
		this.cmd_delete$syncCurrentLineSelection();
	}

	@Unique
	private void cmd_delete$moveToTextEdge(final int direction, final boolean extendSelection) {
		if (direction == NavActionOffset.UP.value()) {
			this.cmd_delete$setCurrentLine(0);
			this.cmd_delete$currentLine().moveCursorToStart(extendSelection);
		} else {
			this.cmd_delete$setCurrentLine(this.cmd_delete$signLines().length - 1);
			this.cmd_delete$currentLine().moveCursorToEnd(extendSelection);
		}
	}

	@Unique
	private void cmd_delete$selectToTextEdge(final int direction) {
		this.cmd_delete$updateSelectionStart();
		this.cmd_delete$moveToTextEdge(direction, true);
		this.cmd_delete$updateSelectionEnd();
		this.cmd_delete$syncCurrentLineSelection();
	}

	@Unique
	private void cmd_delete$selectVertical(final int direction) {
		this.cmd_delete$updateSelectionStart();
		this.cmd_delete$setCurrentLine(this.cmd_delete$currentLineIndex() + direction);
		this.cmd_delete$currentLine().moveCursorTo(Math.min(this.cmd_delete$selectionEndPos, this.cmd_delete$currentLineMessage().length()), false);
		this.cmd_delete$updateSelectionEnd();
		this.cmd_delete$syncCurrentLineSelection();
	}

	@Unique
	private int cmd_delete$getNextWordLine(final int direction) {
		if (Boolean.FALSE.equals(NavMappingsManager.getCurrentFeatureFlags().crossLineSignMovement()))
			return this.cmd_delete$currentLineIndex();
		for (int nextLine = this.cmd_delete$currentLineIndex() + direction; nextLine >= 0 && nextLine < this.cmd_delete$signLines().length; nextLine += direction)
			if (!this.cmd_delete$signLines()[nextLine].getValue().isEmpty())
				return nextLine;
		return this.cmd_delete$currentLineIndex();
	}

	@Unique
	private String cmd_delete$currentLineMessage() {
		return this.cmd_delete$currentLine().getValue();
	}

	@Unique
	private void cmd_delete$updateSelectionStart() {
		if (this.cmd_delete$selectionStartLine == -1) {
			this.cmd_delete$selectionStartLine = this.cmd_delete$currentLineIndex();
			this.cmd_delete$selectionStartPos = this.cmd_delete$currentLine().getCursorPosition();
		}

		this.cmd_delete$selectionEndLine = this.cmd_delete$currentLineIndex();
		this.cmd_delete$selectionEndPos = this.cmd_delete$currentLine().getCursorPosition();
	}

	@Unique
	private void cmd_delete$updateSelectionEnd() {
		this.cmd_delete$selectionEndLine = this.cmd_delete$currentLineIndex();
		this.cmd_delete$selectionEndPos = this.cmd_delete$currentLine().getCursorPosition();
	}

	@Unique
	private void cmd_delete$clearMultilineSelection() {
		this.cmd_delete$selectionStartLine = -1;
		this.cmd_delete$selectionEndLine = -1;
		for (final EditBox line : this.cmd_delete$signLines())
			line.setHighlightPos(line.getCursorPosition());
	}

	@Unique
	private boolean cmd_delete$hasNoMultilineSelection() {
		return this.cmd_delete$selectionStartLine == -1
				|| this.cmd_delete$selectionEndLine == -1
				|| (this.cmd_delete$selectionStartLine == this.cmd_delete$selectionEndLine
				&& this.cmd_delete$selectionStartPos == this.cmd_delete$selectionEndPos);
	}

	@Unique
	private void cmd_delete$syncCurrentLineSelection() {
		if (this.cmd_delete$hasNoMultilineSelection())
			return;
		for (int line = 0; line < this.cmd_delete$signLines().length; line++) {
			final EditBox editBox = this.cmd_delete$signLines()[line];
			final int start = this.cmd_delete$getSelectionStart(line);
			final int end = this.cmd_delete$getSelectionEnd(line);
			editBox.setCursorPosition(end);
			editBox.setHighlightPos(start);
		}
	}

	@Unique
	private int cmd_delete$getSelectionStart(final int workingLine) {
		if (this.cmd_delete$compareSelectionPoints() <= 0)
			return this.cmd_delete$getSelectionStart(workingLine, this.cmd_delete$selectionStartLine, this.cmd_delete$selectionStartPos, this.cmd_delete$selectionEndLine);
		return this.cmd_delete$getSelectionStart(workingLine, this.cmd_delete$selectionEndLine, this.cmd_delete$selectionEndPos, this.cmd_delete$selectionStartLine);
	}

	@Unique
	private int cmd_delete$getSelectionStart(final int workingLine, final int startLine, final int startPos, final int endLine) {
		if (workingLine < startLine || workingLine > endLine)
			return 0;
		return workingLine == startLine ? startPos : 0;
	}

	@Unique
	private int cmd_delete$getSelectionEnd(final int workingLine) {
		if (this.cmd_delete$compareSelectionPoints() <= 0)
			return this.cmd_delete$getSelectionEnd(workingLine, this.cmd_delete$selectionStartLine, this.cmd_delete$selectionEndLine, this.cmd_delete$selectionEndPos);
		return this.cmd_delete$getSelectionEnd(workingLine, this.cmd_delete$selectionEndLine, this.cmd_delete$selectionStartLine, this.cmd_delete$selectionStartPos);
	}

	@Unique
	private int cmd_delete$getSelectionEnd(final int workingLine, final int startLine, final int endLine, final int endPos) {
		if (workingLine < startLine || workingLine > endLine)
			return 0;
		return workingLine == endLine ? endPos : this.cmd_delete$signLines()[workingLine].getValue().length();
	}

	@Unique
	private int cmd_delete$compareSelectionPoints() {
		if (this.cmd_delete$selectionStartLine != this.cmd_delete$selectionEndLine)
			return Integer.compare(this.cmd_delete$selectionStartLine, this.cmd_delete$selectionEndLine);
		return Integer.compare(this.cmd_delete$selectionStartPos, this.cmd_delete$selectionEndPos);
	}
}
