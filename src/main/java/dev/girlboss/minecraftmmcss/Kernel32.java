package dev.girlboss.minecraftmmcss;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;

public interface Kernel32 extends Library {
    Kernel32 INSTANCE = Native.load("kernel32", Kernel32.class);

    int TH32CS_SNAPPROCESS = 0x2;

    Pointer CreateToolhelp32Snapshot(int flags, int processId);

    boolean Process32FirstW(Pointer snapshot, ProcessEntry32W entry);

    boolean Process32NextW(Pointer snapshot, ProcessEntry32W entry);

    boolean CloseHandle(Pointer handle);

    @Structure.FieldOrder({"dwSize", "cntUsage", "th32ProcessID", "th32DefaultHeapID", "th32ModuleID", "cntThreads", "th32ParentProcessID", "pcPriClassBase", "dwFlags", "szExeFile"})
    class ProcessEntry32W extends Structure {
        public int dwSize;
        public int cntUsage;
        public int th32ProcessID;
        public Pointer th32DefaultHeapID;
        public int th32ModuleID;
        public int cntThreads;
        public int th32ParentProcessID;
        public int pcPriClassBase;
        public int dwFlags;
        public char[] szExeFile = new char[260];

        public ProcessEntry32W() {
            dwSize = size();
        }
    }
}
