package com.taobao.android.launcher.biz.task;

import android.os.Build;
import androidx.work.C2924c;

/* loaded from: classes5.dex */
class ConstraintsAdapter {

    /* renamed from: com.taobao.android.launcher.biz.task.ConstraintsAdapter$1 */
    public static /* synthetic */ class C128551 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$android$launcher$biz$task$NetworkType;

        static {
            int[] iArr = new int[NetworkType.values().length];
            $SwitchMap$com$taobao$android$launcher$biz$task$NetworkType = iArr;
            try {
                iArr[NetworkType.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$android$launcher$biz$task$NetworkType[NetworkType.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$android$launcher$biz$task$NetworkType[NetworkType.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$android$launcher$biz$task$NetworkType[NetworkType.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$android$launcher$biz$task$NetworkType[NetworkType.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static C2924c toWorkx(Constraints constraints) {
        C2924c.a aVar = new C2924c.a();
        if (Build.VERSION.SDK_INT >= 23) {
            aVar.m13768e(constraints.requiresDeviceIdle());
        }
        int i11 = C128551.$SwitchMap$com$taobao$android$launcher$biz$task$NetworkType[constraints.getRequiredNetworkType().ordinal()];
        if (i11 == 1) {
            aVar.m13765b(androidx.work.NetworkType.NOT_REQUIRED);
        } else if (i11 == 2) {
            aVar.m13765b(androidx.work.NetworkType.CONNECTED);
        } else if (i11 == 3) {
            aVar.m13765b(androidx.work.NetworkType.UNMETERED);
        } else if (i11 == 4) {
            aVar.m13765b(androidx.work.NetworkType.NOT_ROAMING);
        } else if (i11 == 5) {
            aVar.m13765b(androidx.work.NetworkType.METERED);
        }
        aVar.m13766c(constraints.requiresBatteryNotLow());
        aVar.m13767d(constraints.requiresCharging());
        aVar.m13769f(constraints.requiresStorageNotLow());
        return aVar.m13764a();
    }
}
