package io.appmetrica.analytics.impl;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.p303io.IExecutionPolicy;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.EnumSet;

/* renamed from: io.appmetrica.analytics.impl.u9 */
/* loaded from: classes6.dex */
public final class C16627u9 implements IExecutionPolicy {

    /* renamed from: c */
    public static final EnumSet f48692c = EnumSet.of(EnumC16131ae.OFFLINE);

    /* renamed from: a */
    public final C16648v5 f48693a = new C16648v5();

    /* renamed from: b */
    public final Context f48694b;

    public C16627u9(@NonNull Context context) {
        this.f48694b = context;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.p303io.IExecutionPolicy
    public final boolean canBeExecuted() {
        C16648v5 c16648v5 = this.f48693a;
        Context context = this.f48694b;
        c16648v5.getClass();
        SafePackageManager safePackageManager = AbstractC16157be.f47389a;
        return !f48692c.contains((EnumC16131ae) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", EnumC16131ae.UNDEFINED, new C16106Zd()));
    }
}
