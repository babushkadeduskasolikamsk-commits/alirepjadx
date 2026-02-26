package p372ks;

import com.taobao.android.launcher.Constants;
import com.taobao.android.launcher.common.api.switches.ILauncherSwitch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ks.c */
/* loaded from: classes.dex */
public final class C18768c implements ILauncherSwitch {

    /* renamed from: a */
    public static final C18768c f54353a = new C18768c();

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public long getIdleDelay() {
        return 1000L;
    }

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public boolean isDAGReportEnable() {
        return false;
    }

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public boolean isStageSwitchOn(String str) {
        return !Intrinsics.areEqual(str, Constants.STAGE_MAIN_BOOT_FINISH);
    }

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public boolean isSwitchOn(String str) {
        return true;
    }
}
