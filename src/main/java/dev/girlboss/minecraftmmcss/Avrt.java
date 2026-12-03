package dev.girlboss.minecraftmmcss;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.ptr.IntByReference;

public interface Avrt extends Library {
    Avrt INSTANCE = Native.load("Avrt", Avrt.class);

    Pointer AvSetMmThreadCharacteristicsW(WString taskName, IntByReference taskIndex);

    boolean AvRevertMmThreadCharacteristics(Pointer handle);
}
