package com.aliexpress.aer.core.mixer.experimental.view.functions.permissions;

import android.os.Build;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.permissions.a */
/* loaded from: classes4.dex */
public final class C5043a {

    /* renamed from: a */
    public static final C5043a f17792a = new C5043a();

    /* renamed from: b */
    public static final Map f17793b;

    static {
        Pair pairM57998to = TuplesKt.m57998to("CAMERA", "android.permission.CAMERA");
        Pair pairM57998to2 = TuplesKt.m57998to("COARSE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
        Pair pairM57998to3 = TuplesKt.m57998to("FINE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
        int i11 = Build.VERSION.SDK_INT;
        f17793b = MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, TuplesKt.m57998to("STORAGE_IMAGE", i11 >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.WRITE_EXTERNAL_STORAGE"), TuplesKt.m57998to("STORAGE_VIDEO", i11 >= 33 ? "android.permission.READ_MEDIA_VIDEO" : "android.permission.WRITE_EXTERNAL_STORAGE"));
    }

    /* renamed from: a */
    public final String m20878a(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        for (Map.Entry entry : f17793b.entrySet()) {
            String str = (String) entry.getKey();
            if (Intrinsics.areEqual((String) entry.getValue(), permission)) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final String m20879b(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return (String) f17793b.get(permission);
    }
}
