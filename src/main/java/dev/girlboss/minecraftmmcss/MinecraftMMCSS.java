package dev.girlboss.minecraftmmcss;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.ptr.IntByReference;
import dev.girlboss.minecraftmmcss.Kernel32.ProcessEntry32W;
import dev.girlboss.minecraftmmcss.util.LoggerInterface;
import net.fabricmc.api.ClientModInitializer;

public class MinecraftMMCSS implements ClientModInitializer {
    private static final long INVALID_HANDLE_VALUE = -1;

    @Override
    public void onInitializeClient() {
        if (!System.getProperty("os.name").contains("Windows")) {
            return;
        }

        LoggerInterface logger = LoggerInterface.getLogger();
        Thread renderThread = Thread.currentThread();

        if (isMumbleRunning()) {
            renderThread.setPriority(Thread.MAX_PRIORITY);
            logger.info("Mumble is running, using thread priority instead of MMCSS");
            return;
        }

        Pointer handle;
        try {
            handle = Avrt.INSTANCE.AvSetMmThreadCharacteristicsW(new WString("Games"), new IntByReference());
            if (handle == null) {
                logger.error("Failed to set thread characteristics");
                return;
            }

            logger.info("Thread characteristics set successfully");
        } catch (Throwable throwable) {
            logger.error("Failed to set thread characteristics: ", throwable);
            return;
        }

        Thread watcher = new Thread(() -> {
            try {
                while (!isMumbleRunning()) {
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                return;
            }

            if (Avrt.INSTANCE.AvRevertMmThreadCharacteristics(handle)) {
                renderThread.setPriority(Thread.MAX_PRIORITY);
                logger.info("Mumble started, using thread priority instead of MMCSS");
            } else {
                logger.error("Mumble started, but failed to revert thread characteristics");
            }
        }, "Mumble Watcher");
        watcher.setDaemon(true);
        watcher.start();
    }

    private static boolean isMumbleRunning() {
        try {
            Pointer snapshot = Kernel32.INSTANCE.CreateToolhelp32Snapshot(Kernel32.TH32CS_SNAPPROCESS, 0);
            if (snapshot == null || Pointer.nativeValue(snapshot) == INVALID_HANDLE_VALUE) {
                return false;
            }

            try {
                ProcessEntry32W entry = new ProcessEntry32W();
                for (boolean ok = Kernel32.INSTANCE.Process32FirstW(snapshot, entry); ok; ok = Kernel32.INSTANCE.Process32NextW(snapshot, entry)) {
                    if (Native.toString(entry.szExeFile).equalsIgnoreCase("mumble.exe")) {
                        return true;
                    }
                }
            } finally {
                Kernel32.INSTANCE.CloseHandle(snapshot);
            }
        } catch (Throwable ignored) {
        }
        return false;
    }
}
