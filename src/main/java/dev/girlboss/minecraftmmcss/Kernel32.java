package dev.girlboss.minecraftmmcss;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;

public interface Kernel32 extends Library {
    Kernel32 INSTANCE = (Kernel32) Native.loadLibrary("kernel32", Kernel32.class);

    int THREAD_PRIORITY_HIGHEST = 2;

    Pointer GetCurrentThread();

    boolean SetThreadPriority(Pointer thread, int priority);
}
