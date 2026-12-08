package io.github.omegabird113.cmd_delete.forge;

import com.mojang.brigadier.CommandDispatcher;
import io.github.omegabird113.cmd_delete.CmdDeleteClient;
import io.github.omegabird113.cmd_delete.IPlatform;
import io.github.omegabird113.cmd_delete.utils.LoggingManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLPaths;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.BiConsumer;
import org.jetbrains.annotations.NotNull;

public final class ForgePlatform implements IPlatform {
    public static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(ForgePlatform.class);
    private ICommandRegistration<?> commandRegistration;
    public ForgePlatform() { MinecraftForge.EVENT_BUS.addListener((RegisterClientCommandsEvent event) -> registerClientCommand(event)); }
    @SuppressWarnings("unchecked")
    private void registerClientCommand(RegisterClientCommandsEvent event) {
        if (commandRegistration == null) throw new IllegalStateException("Client command registration was requested before the platform was initialized");
        ((ICommandRegistration) commandRegistration).register((CommandDispatcher) event.getDispatcher());
    }
    @Override public <S extends SharedSuggestionProvider> void registerClientCommand(@NonNull ICommandRegistration<S> registration) { commandRegistration = registration; }
    @Override public @NonNull BiConsumer<SharedSuggestionProvider, Component> getFeedbackMethod() { return (source, component) -> ((CommandSourceStack) source).sendSuccess(() -> component, false); }
    @Override public @NotNull String getPlatformName() { return "Forge Platform"; }
    @Override public @NonNull String getModVersion() { return ModList.get().getModContainerById(CmdDeleteClient.MODID).orElseThrow().getModInfo().getVersion().toString(); }
    @Override public @NonNull Path getGamePath() { return FMLPaths.GAMEDIR.get(); }
    @Override public @NonNull URL openBundledResource(@NonNull String path) throws IOException {
        String devMappings = System.getProperty("cmd_delete.dev.mappings");
        if (devMappings != null) {
            Path resourcePath = Paths.get(devMappings).resolve(path);
            if (Files.isRegularFile(resourcePath)) return resourcePath.toUri().toURL();
            throw new IOException("Configured development resource does not exist: " + resourcePath);
        }
        URL resource = ForgePlatform.class.getClassLoader().getResource(path);
        if (resource == null) throw new IOException("Missing resource: " + path);
        return resource;
    }
    @Override public @NotNull Logger getPlatformLogger() { return LOGGER; }
}
