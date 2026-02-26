package com.fusion;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.m */
/* loaded from: classes.dex */
public abstract class AbstractC8798m {
    /* renamed from: a */
    public static final boolean m33052a(C8790l c8790l, String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return c8790l == null || c8790l.compareTo(new C8790l(version)) < 0;
    }

    /* renamed from: b */
    public static final boolean m33053b(C8790l c8790l, String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return c8790l != null && c8790l.compareTo(new C8790l(version)) >= 0;
    }

    /* renamed from: c */
    public static final C8790l m33054c(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new C8790l(str);
    }
}
