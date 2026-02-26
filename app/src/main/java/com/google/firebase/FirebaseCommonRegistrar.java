package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.C12099a;
import e50.AbstractC14159e;
import e50.AbstractC14162h;
import e50.C14157c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* renamed from: a */
    public static /* synthetic */ String m42918a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? m42922e(installerPackageName) : "";
    }

    /* renamed from: b */
    public static /* synthetic */ String m42919b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? "" : String.valueOf(applicationInfo.minSdkVersion);
    }

    /* renamed from: c */
    public static /* synthetic */ String m42920c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    /* renamed from: d */
    public static /* synthetic */ String m42921d(Context context) {
        int i11 = Build.VERSION.SDK_INT;
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : (i11 < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) ? (i11 < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded" : "auto";
    }

    /* renamed from: e */
    public static String m42922e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C14157c.m50089b());
        arrayList.add(C12099a.m43517g());
        arrayList.add(AbstractC14162h.m50096b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AbstractC14162h.m50096b("fire-core", "21.0.0"));
        arrayList.add(AbstractC14162h.m50096b("device-name", m42922e(Build.PRODUCT)));
        arrayList.add(AbstractC14162h.m50096b("device-model", m42922e(Build.DEVICE)));
        arrayList.add(AbstractC14162h.m50096b("device-brand", m42922e(Build.BRAND)));
        arrayList.add(AbstractC14162h.m50097c("android-target-sdk", new AbstractC14162h.a() { // from class: com.google.firebase.h
            @Override // e50.AbstractC14162h.a
            /* renamed from: a */
            public final String mo43511a(Object obj) {
                return FirebaseCommonRegistrar.m42920c((Context) obj);
            }
        }));
        arrayList.add(AbstractC14162h.m50097c("android-min-sdk", new AbstractC14162h.a() { // from class: com.google.firebase.i
            @Override // e50.AbstractC14162h.a
            /* renamed from: a */
            public final String mo43511a(Object obj) {
                return FirebaseCommonRegistrar.m42919b((Context) obj);
            }
        }));
        arrayList.add(AbstractC14162h.m50097c("android-platform", new AbstractC14162h.a() { // from class: com.google.firebase.j
            @Override // e50.AbstractC14162h.a
            /* renamed from: a */
            public final String mo43511a(Object obj) {
                return FirebaseCommonRegistrar.m42921d((Context) obj);
            }
        }));
        arrayList.add(AbstractC14162h.m50097c("android-installer", new AbstractC14162h.a() { // from class: com.google.firebase.k
            @Override // e50.AbstractC14162h.a
            /* renamed from: a */
            public final String mo43511a(Object obj) {
                return FirebaseCommonRegistrar.m42918a((Context) obj);
            }
        }));
        String strM50093a = AbstractC14159e.m50093a();
        if (strM50093a != null) {
            arrayList.add(AbstractC14162h.m50096b("kotlin", strM50093a));
        }
        return arrayList;
    }
}
