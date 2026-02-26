package ls;

import com.taobao.android.launcher.LaunchScheduler;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import com.taobao.android.launcher.config.Configuration;
import com.taobao.android.launcher.schedulers.MainScheduler;
import kotlin.jvm.internal.Intrinsics;
import p437ns.C19509a;

/* renamed from: ls.a */
/* loaded from: classes.dex */
public final class C18980a {

    /* renamed from: a */
    public static final C18980a f55327a = new C18980a();

    /* renamed from: a */
    public final LaunchScheduler m60888a(String str, Configuration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        C19509a c19509a = C19509a.f57342a;
        c19509a.m62528a("Scheduler Factory", "Create Scheduler for process: " + str);
        if (Intrinsics.areEqual(str, "com.alibaba.aliexpresshd")) {
            return new MainScheduler(config, launchRuntime);
        }
        if (Intrinsics.areEqual(str, "com.alibaba.aliexpresshd:channel")) {
            return new MainScheduler(config, launchRuntime);
        }
        c19509a.m62528a("Scheduler Factory", "Invalid Process Name: " + str);
        return new MainScheduler(config, launchRuntime);
    }
}
