# Windows Priority Boost

Registers Minecraft's main thread as a game with [MMCSS](https://learn.microsoft.com/en-us/windows/win32/procthread/multimedia-class-scheduler-service) on Windows. Depending on your system, this can substantially reduce lag spikes and stutters, as well as improve smoothness, not just in Minecraft but of the entire machine while multitasking.

If Mumble is running when the game starts, the mod raises the thread priority instead, since MMCSS can starve Mumble and make voice crackle. Mumble started after the game is not detected.

Because this mod does not depend on any Minecraft classes and only relies on Fabric to call the Windows API while loading, it works on **all** versions, including legacy ones via Legacy Fabric and Babric. 
