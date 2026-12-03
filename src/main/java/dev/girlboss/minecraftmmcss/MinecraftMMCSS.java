package dev.girlboss.minecraftmmcss;

import com.sun.jna.WString;
import com.sun.jna.ptr.IntByReference;
import dev.girlboss.minecraftmmcss.util.LoggerInterface;
import net.fabricmc.api.ClientModInitializer;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MinecraftMMCSS implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        if (!System.getProperty("os.name").contains("Windows")) {
            return;
        }

        LoggerInterface logger = LoggerInterface.getLogger();

        if (isMumbleRunning()) {
            Thread.currentThread().setPriority(Thread.MAX_PRIORITY);
            logger.info("Mumble is running, using thread priority instead of MMCSS");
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

    private static boolean isMumbleRunning() {
        try {
            Process process = new ProcessBuilder("tasklist", "/FI", "IMAGENAME eq mumble.exe", "/NH").redirectErrorStream(true).start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.toLowerCase().startsWith("mumble.exe")) {
                        return true;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }
}
