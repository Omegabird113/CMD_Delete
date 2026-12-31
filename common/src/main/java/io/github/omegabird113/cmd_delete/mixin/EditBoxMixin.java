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
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EditBox.class, priority = 2000)
public abstract class EditBoxMixin extends AbstractWidget {
	@Unique
	private static final Logger cmd_delete$LOGGER = LoggingManager.getLoggerFor(EditBoxMixin.class);

	static {
		LoggingManager.debugLog(cmd_delete$LOGGER, "EditBoxMixin loaded");
	}

	@Shadow
	private int cursorPos;

	@Shadow
	private boolean shiftPressed;

	public EditBoxMixin(int x, int y, int width, int height, Component message) {
		super(x, y, width, height, message);
	}

	@Shadow
	public abstract void moveCursorTo(int pos);

	@Shadow
	public abstract String getValue();

	@Shadow
	public abstract void deleteChars(int dir);

	@Shadow
	protected abstract boolean isEditable();

	@Shadow
	public abstract String getHighlighted();

	@Shadow
	public abstract void insertText(String input);

	@Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
	private void cmd_delete$overrideDelete(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
		if (!this.isFocused() || !this.isActive()) // If field isn't focused/active, don't even try to find an action for it
			return;

		final NavAction action = CrashUtils.crashMinecraftOnException(() -> NavMappingsManager.getCurrentMappings()
				.getAction(keyCode, Minecraft.getInstance().getWindow()));
		if (action == null)
			return;
		switch (action) {
			case DEL_LINE_LEFT -> this.cmd_delete$deleteToPosition(0);
			case DEL_LINE_RIGHT -> this.cmd_delete$deleteToPosition(this.getValue().length());
			case DEL_WORD_LEFT -> this.cmd_delete$deleteToPosition(WordBoundaryUtils.getBoundary(this.getValue(), this.cursorPos, NavActionOffset.LEFT.value()));
			case DEL_WORD_RIGHT -> this.cmd_delete$deleteToPosition(WordBoundaryUtils.getBoundary(this.getValue(), this.cursorPos, NavActionOffset.RIGHT.value()));
			case NAV_LINE_LEFT, NAV_TEXT_START -> this.cmd_delete$moveCursorTo(0, false);
			case NAV_LINE_RIGHT, NAV_TEXT_END -> this.cmd_delete$moveCursorTo(this.getValue().length(), false);
			case SEL_LINE_LEFT, SEL_TEXT_START -> this.cmd_delete$moveCursorTo(0, true);
			case SEL_LINE_RIGHT, SEL_TEXT_END -> this.cmd_delete$moveCursorTo(this.getValue().length(), true);
			case NAV_WORD_LEFT -> this.cmd_delete$moveCursorTo(WordBoundaryUtils.getBoundary(this.getValue(), this.cursorPos, NavActionOffset.LEFT.value()), false);
			case NAV_WORD_RIGHT -> this.cmd_delete$moveCursorTo(WordBoundaryUtils.getBoundary(this.getValue(), this.cursorPos, NavActionOffset.RIGHT.value()), false);
			case SEL_WORD_LEFT -> this.cmd_delete$moveCursorTo(WordBoundaryUtils.getBoundary(this.getValue(), this.cursorPos, NavActionOffset.LEFT.value()), true);
			case SEL_WORD_RIGHT -> this.cmd_delete$moveCursorTo(WordBoundaryUtils.getBoundary(this.getValue(), this.cursorPos, NavActionOffset.RIGHT.value()), true);
			case OVR_NAV_CHAR_LEFT -> this.cmd_delete$moveCursorTo(this.cursorPos + NavActionOffset.LEFT.value(), false);
			case OVR_NAV_CHAR_RIGHT -> this.cmd_delete$moveCursorTo(this.cursorPos + NavActionOffset.RIGHT.value(), false);
			case OVR_SEL_CHAR_LEFT -> this.cmd_delete$moveCursorTo(this.cursorPos + NavActionOffset.LEFT.value(), true);
			case OVR_SEL_CHAR_RIGHT -> this.cmd_delete$moveCursorTo(this.cursorPos + NavActionOffset.RIGHT.value(), true);
			case OVR_DEL_CHAR_LEFT -> {
				if (this.isEditable())
					this.deleteChars(NavActionOffset.LEFT.value());
			}
			case OVR_DEL_CHAR_RIGHT -> {
				if (this.isEditable())
					this.deleteChars(NavActionOffset.RIGHT.value());
			}
			case OVR_COPY -> Minecraft.getInstance().keyboardHandler.setClipboard(this.getHighlighted());
			case OVR_CUT -> {
				Minecraft.getInstance().keyboardHandler.setClipboard(this.getHighlighted());
				if (this.isEditable())
					this.insertText("");
			}
			case OVR_PASTE -> {
				if (this.isEditable())
					this.insertText(Minecraft.getInstance().keyboardHandler.getClipboard());
			}
			case OVR_SELECT_ALL -> {
				this.cmd_delete$moveCursorTo(0, false);
				this.cmd_delete$moveCursorTo(this.getValue().length(), true);
			}
			case SEL_TEXT_UP, SEL_TEXT_DOWN, OVR_NAV_TEXT_UP, OVR_NAV_TEXT_DOWN -> {
				return;
			}
			case NONE -> {
				if (Boolean.FALSE.equals(NavMappingsManager.getCurrentFeatureFlags().overrideVanillaNavigation()) || JvmArgumentManager.FORCE_PREVENT_OVERRIDE_MODE || keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER)
					return;
			}
		}

		cir.setReturnValue(true);
	}

	@Unique
	private void cmd_delete$moveCursorTo(int position, boolean extendSelection) {
		final boolean previousShiftPressed = this.shiftPressed;
		this.shiftPressed = extendSelection;
		this.moveCursorTo(position);
		this.shiftPressed = previousShiftPressed;
	}

	@Unique
	private void cmd_delete$deleteToPosition(int position) {
		this.cmd_delete$moveCursorTo(position, true);
		if (this.isEditable())
			this.insertText("");
	}
}
