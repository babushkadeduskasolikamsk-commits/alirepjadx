package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Ul */
/* loaded from: classes6.dex */
public final class C15994Ul implements InterfaceC15891Qd {

    /* renamed from: a */
    public final Context f46945a;

    /* renamed from: b */
    public final String f46946b;

    /* renamed from: c */
    public final SafePackageManager f46947c;

    public C15994Ul(@NonNull Context context) {
        this(context, context.getPackageName(), new SafePackageManager());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15891Qd
    @NonNull
    /* renamed from: a */
    public final List<PermissionState> mo54148a() {
        ArrayList arrayList = new ArrayList();
        PackageInfo packageInfo = this.f46947c.getPackageInfo(this.f46945a, this.f46946b, 4096);
        if (packageInfo != null) {
            for (String str : packageInfo.requestedPermissions) {
                arrayList.add(new PermissionState(str, true));
            }
        }
        return arrayList;
    }

    public C15994Ul(@NonNull Context context, @NonNull String str, @NonNull SafePackageManager safePackageManager) {
        this.f46945a = context;
        this.f46946b = str;
        this.f46947c = safePackageManager;
    }
}
