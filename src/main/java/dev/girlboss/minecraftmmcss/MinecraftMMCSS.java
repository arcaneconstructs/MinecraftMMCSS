package dev.girlboss.minecraftmmcss;

import com.sun.jna.WString;
import com.sun.jna.ptr.IntByReference;
import dev.girlboss.minecraftmmcss.util.LoggerInterface;
import net.fabricmc.api.ClientModInitializer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

public class MinecraftMMCSS implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        if (!System.getProperty("os.name").contains("Windows")) {
            return;
        }

        LoggerInterface logger = LoggerInterface.getLogger();

        if (isMumbleRunning(logger)) {
            try {
                if (Kernel32.INSTANCE.SetThreadPriority(Kernel32.INSTANCE.GetCurrentThread(), Kernel32.THREAD_PRIORITY_HIGHEST)) {
                    logger.info("Mumble is running, using thread priority instead of MMCSS");
                } else {
                    logger.error("Mumble is running, but failed to set thread priority");
                }
            } catch (Throwable throwable) {
                logger.error("Mumble is running, but failed to set thread priority: ", throwable);
            }
            return;
        }

        try {
            if (Avrt.INSTANCE.AvSetMmThreadCharacteristicsW(new WString("Games"), new IntByReference()) == null) {
                logger.error("Failed to set thread characteristics");
                return;
            }

            logger.info("Thread characteristics set successfully");
        } catch (Throwable throwable) {
            logger.error("Failed to set thread characteristics: ", throwable);
        }
    }

    private static boolean isMumbleRunning(LoggerInterface logger) {
        try {
            Process process = new ProcessBuilder("tasklist", "/FI", "IMAGENAME eq mumble.exe", "/NH").redirectErrorStream(true).start();
            if (!process.waitFor(5, TimeUnit.SECONDS)) {
                process.destroy();
                logger.error("Timed out checking for Mumble");
                return false;
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.toLowerCase().startsWith("mumble.exe")) {
                        return true;
                    }
                }
            }
        } catch (Throwable throwable) {
            logger.error("Failed to check for Mumble: ", throwable);
        }
        return false;
    }
}
