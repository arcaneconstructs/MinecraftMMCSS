# Windows Priority Boost

Raises Minecraft's main thread to `THREAD_PRIORITY_HIGHEST` on Windows. Depending on your system, this can reduce lag spikes and stutters. It stays in the normal priority band, so other apps' audio isn't starved the way an [MMCSS](https://learn.microsoft.com/en-us/windows/win32/procthread/multimedia-class-scheduler-service) Games registration starves it.  

Because this mod does not depend on any Minecraft classes and only relies on Fabric to call the Windows API while loading, it works on **all** versions, including legacy ones via Legacy Fabric and Babric. 
