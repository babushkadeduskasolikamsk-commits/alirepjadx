package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* renamed from: io.appmetrica.analytics.impl.P5 */
/* loaded from: classes6.dex */
public abstract class AbstractC15859P5 extends BaseRequestConfig.ComponentLoader {

    /* renamed from: a */
    public final SafePackageManager f46650a;

    public AbstractC15859P5(@NonNull Context context, @NonNull String str) {
        this(context, str, new SafePackageManager());
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C15883Q5 load(@NonNull C15835O5 c15835o5) {
        C15883Q5 c15883q5 = (C15883Q5) super.load((AbstractC15859P5) c15835o5);
        String packageName = getContext().getPackageName();
        ApplicationInfo applicationInfo = this.f46650a.getApplicationInfo(getContext(), getPackageName(), 0);
        if (applicationInfo != null) {
            int i11 = applicationInfo.flags;
            c15883q5.f46730a = (i11 & 2) != 0 ? "1" : "0";
            c15883q5.f46731b = (i11 & 1) == 0 ? "0" : "1";
        } else if (TextUtils.equals(packageName, getPackageName())) {
            c15883q5.f46730a = (getContext().getApplicationInfo().flags & 2) != 0 ? "1" : "0";
            c15883q5.f46731b = (getContext().getApplicationInfo().flags & 1) == 0 ? "0" : "1";
        } else {
            c15883q5.f46730a = "0";
            c15883q5.f46731b = "0";
        }
        C16539ql c16539ql = c15835o5.f46628a;
        c15883q5.f46732c = c16539ql;
        c15883q5.setRetryPolicyConfig(c16539ql.f48435t);
        return c15883q5;
    }

    public AbstractC15859P5(@NonNull Context context, @NonNull String str, @NonNull SafePackageManager safePackageManager) {
        super(context, str);
        this.f46650a = safePackageManager;
    }
}
