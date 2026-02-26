package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* renamed from: com.google.firebase.crashlytics.internal.common.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC11986b0 {
    /* renamed from: a */
    public static AbstractC11986b0 m43174a(CrashlyticsReport crashlyticsReport, String str, File file) {
        return new C11985b(crashlyticsReport, str, file);
    }

    /* renamed from: b */
    public abstract CrashlyticsReport mo43171b();

    /* renamed from: c */
    public abstract File mo43172c();

    /* renamed from: d */
    public abstract String mo43173d();
}
