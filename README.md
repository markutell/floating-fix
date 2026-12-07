# Freeform Recents Fix

Legacy Xposed module intended for Vector. It hooks
`DesktopModeStatus.canEnterDesktopMode(Context)` only in the
`com.android.launcher3` process and forces the result to `false`.

This targets the extra Desktop Mode exclusion in Launcher3's Freeform
shortcut check. It does not change WindowManager settings or other app
processes.

## Build with GitHub Actions

1. Create a new empty GitHub repository.
2. Upload the contents of this project to the repository root (not the ZIP's
   containing folder).
3. Open **Actions**. If prompted, enable workflows.
4. Run **Build Freeform Recents Fix** or push to `main`.
5. Open the successful workflow run and download the
   **Freeform-Recents-Fix** artifact. It contains `app-debug.apk`.

## Install and test

1. Install `app-debug.apk`.
2. Open Vector Manager > Modules and enable **Freeform Recents Fix**.
3. If Vector offers app scope selection, select only `com.android.launcher3`.
4. Force-stop Launcher3 or reboot.
5. Open Recents and check the task menu.

## Rollback

Disable the module in Vector Manager, then force-stop Launcher3 or reboot.

## Diagnostics

If the menu still does not appear, inspect Vector/Xposed logs for either
`FreeformRecentsFix: hooked...` or `FreeformRecentsFix: hook failed...`.
The hook depends on the target method being present and visible to the
Launcher3 class loader on this ROM; successful APK compilation alone does
not prove the runtime hook succeeded.
