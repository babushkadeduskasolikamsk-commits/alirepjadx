package p372ks;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8192k;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LoginState;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p607sp.AbstractC21584a;

/* renamed from: ks.b */
/* loaded from: classes.dex */
public final class C18767b implements ILaunchRuntime {

    /* renamed from: e */
    public static final a f54348e = new a(null);

    /* renamed from: a */
    public final Context f54349a;

    /* renamed from: b */
    public final Application f54350b;

    /* renamed from: c */
    public final String f54351c;

    /* renamed from: d */
    public final long f54352d;

    /* renamed from: ks.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C18767b(Context mContext, Application mApp, String mPacckageName, long j11) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        Intrinsics.checkNotNullParameter(mPacckageName, "mPacckageName");
        this.f54349a = mContext;
        this.f54350b = mApp;
        this.f54351c = mPacckageName;
        this.f54352d = j11;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public String getAppVersion() {
        String strM30839r = AbstractC8182a.m30839r(this.f54349a);
        Intrinsics.checkNotNullExpressionValue(strM30839r, "getVerName(...)");
        return strM30839r;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public Application getApplication() {
        return this.f54350b;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public Context getContext() {
        return this.f54349a;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public int getDeviceScore() {
        return 60;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public LoginState getLoginState() {
        LoginState loginState = new LoginState();
        try {
            loginState.isLogin = C7039f.f22165a.mo26839a();
            return loginState;
        } catch (Exception unused) {
            AbstractC8190i.m30865c("AELaunchRuntime", "", new Object[0]);
            return loginState;
        }
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public OnDemandReceiver getOnDemandReceiver() {
        return new C18769d();
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public String getPackageName() {
        String packageName = this.f54350b.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public String getPackageTag() {
        return "AEApp";
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public String getProcessName() {
        String strM30877d = AbstractC8192k.m30877d(this.f54349a);
        Intrinsics.checkNotNullExpressionValue(strM30877d, "myProcessName(...)");
        return strM30877d;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public long getStartTime() {
        return this.f54352d;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public String getTTID() {
        String strM69233b = AbstractC21584a.m69233b();
        Intrinsics.checkNotNullExpressionValue(strM69233b, "getTTID(...)");
        return strM69233b;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public boolean isDebuggable() {
        return false;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public boolean isFirstLaunch() {
        return true;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public boolean isFullNewInstall() {
        return true;
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public void postUITask(Runnable runnable) {
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public void sendBroadcast(Intent intent) {
    }

    @Override // com.taobao.android.launcher.common.api.runtime.ILaunchRuntime
    public void postUIDelayedTask(Runnable runnable, long j11) {
    }
}
