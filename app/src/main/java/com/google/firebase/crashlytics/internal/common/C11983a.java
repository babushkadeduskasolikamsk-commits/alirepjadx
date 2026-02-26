package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.List;
import t30.C21733f;

/* renamed from: com.google.firebase.crashlytics.internal.common.a */
/* loaded from: classes.dex */
public class C11983a {

    /* renamed from: a */
    public final String f36196a;

    /* renamed from: b */
    public final String f36197b;

    /* renamed from: c */
    public final List f36198c;

    /* renamed from: d */
    public final String f36199d;

    /* renamed from: e */
    public final String f36200e;

    /* renamed from: f */
    public final String f36201f;

    /* renamed from: g */
    public final String f36202g;

    /* renamed from: h */
    public final C21733f f36203h;

    public C11983a(String str, String str2, List list, String str3, String str4, String str5, String str6, C21733f c21733f) {
        this.f36196a = str;
        this.f36197b = str2;
        this.f36198c = list;
        this.f36199d = str3;
        this.f36200e = str4;
        this.f36201f = str5;
        this.f36202g = str6;
        this.f36203h = c21733f;
    }

    /* renamed from: a */
    public static C11983a m43142a(Context context, C12000i0 c12000i0, String str, String str2, List list, C21733f c21733f) {
        String packageName = context.getPackageName();
        String strM43228g = c12000i0.m43228g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strM43143b = m43143b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new C11983a(str, str2, list, strM43228g, packageName, strM43143b, str3, c21733f);
    }

    /* renamed from: b */
    public static String m43143b(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}
