package com.taobao.android.launcher.idle;

import android.util.Log;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import com.taobao.android.launcher.Constants;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class IdleChecker {
    private static final AtomicBoolean sSetup = new AtomicBoolean(false);

    public static void setup(@NonNull final Runnable runnable) {
        if (sSetup.compareAndSet(false, true)) {
            LaunchRuntimeProvider.getInstance().getLaunchRuntime().postUITask(new Runnable() { // from class: com.taobao.android.launcher.idle.IdleChecker.1
                @Override // java.lang.Runnable
                public void run() {
                    IdleFrameCallback idleFrameCallback = new IdleFrameCallback(System.nanoTime(), runnable);
                    boolean zIsSwitchOpen = IdleSwitch.isSwitchOpen();
                    Log.e(Constants.TAG_LIFE_CYCLE, "idle check switch is " + zIsSwitchOpen);
                    if (zIsSwitchOpen) {
                        Choreographer.getInstance().postFrameCallback(idleFrameCallback);
                    }
                }
            });
        }
    }
}
