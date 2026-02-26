package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.mi */
/* loaded from: classes6.dex */
public final class C16436mi implements InterfaceC15891Qd {

    /* renamed from: a */
    public final Context f48161a;

    /* renamed from: b */
    public final SafePackageManager f48162b;

    public C16436mi(Context context, SafePackageManager safePackageManager) {
        this.f48161a = context;
        this.f48162b = safePackageManager;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15891Qd
    /* renamed from: a */
    public final List mo54148a() {
        ArrayList arrayList = new ArrayList();
        SafePackageManager safePackageManager = this.f48162b;
        Context context = this.f48161a;
        PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), 4096);
        if (packageInfo != null) {
            String[] strArr = packageInfo.requestedPermissions;
            int[] iArr = packageInfo.requestedPermissionsFlags;
            if (strArr != null) {
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    String str = strArr[i11];
                    if (iArr == null || iArr.length <= i11 || (iArr[i11] & 2) == 0) {
                        arrayList.add(new PermissionState(str, false));
                    } else {
                        arrayList.add(new PermissionState(str, true));
                    }
                }
            }
        }
        return arrayList;
    }
}
