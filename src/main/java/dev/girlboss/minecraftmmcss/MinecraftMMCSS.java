package dev.girlboss.minecraftmmcss;

import dev.girlboss.minecraftmmcss.util.LoggerInterface;
import net.fabricmc.api.ClientModInitializer;

public class MinecraftMMCSS implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        if (!System.getProperty("os.name").contains("Windows")) {
            return;
        }

        LoggerInterface logger = LoggerInterface.getLogger();

        try {
            if (!Kernel32.INSTANCE.SetThreadPriority(Kernel32.INSTANCE.GetCurrentThread(), Kernel32.THREAD_PRIORITY_HIGHEST)) {
                logger.error("Failed to set thread priority");
                return;
            }

            logger.info("Thread priority set successfully");
        } catch (Throwable throwable) {
            logger.error("Failed to set thread priority: ", throwable);
        }
    }
}
