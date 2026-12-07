package id.marrrson.freeformrecentsfix;

import android.content.Context;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class FreeformRecentsHook implements IXposedHookLoadPackage {
    private static final String TARGET_PACKAGE = "com.android.launcher3";
    private static final String TARGET_CLASS =
            "com.android.wm.shell.shared.desktopmode.DesktopModeStatus";

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) {
        if (!TARGET_PACKAGE.equals(lpparam.packageName)) return;

        try {
            XposedHelpers.findAndHookMethod(
                    TARGET_CLASS,
                    lpparam.classLoader,
                    "canEnterDesktopMode",
                    Context.class,
                    new XC_MethodHook() {
                        @Override
                        protected void beforeHookedMethod(MethodHookParam param) {
                            param.setResult(false);
                        }
                    }
            );
            XposedBridge.log("FreeformRecentsFix: hooked DesktopModeStatus in Launcher3");
        } catch (Throwable t) {
            XposedBridge.log("FreeformRecentsFix: hook failed: " + t);
        }
    }
}
