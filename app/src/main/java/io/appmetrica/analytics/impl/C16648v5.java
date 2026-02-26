package io.appmetrica.analytics.impl;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* renamed from: io.appmetrica.analytics.impl.v5 */
/* loaded from: classes6.dex */
public final class C16648v5 {
    /* renamed from: a */
    public final EnumC16131ae m55499a(@NonNull Context context) {
        SafePackageManager safePackageManager = AbstractC16157be.f47389a;
        return (EnumC16131ae) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", EnumC16131ae.UNDEFINED, new C16106Zd());
    }
}
