package androidx.core.app;

import android.app.ActivityOptions;
import android.os.Build;
import android.os.Bundle;

/* renamed from: androidx.core.app.c */
/* loaded from: classes3.dex */
public class C1529c {

    /* renamed from: androidx.core.app.c$a */
    public static class a extends C1529c {

        /* renamed from: a */
        public final ActivityOptions f6069a;

        public a(ActivityOptions activityOptions) {
            this.f6069a = activityOptions;
        }

        @Override // androidx.core.app.C1529c
        /* renamed from: b */
        public Bundle mo6743b() {
            return this.f6069a.toBundle();
        }
    }

    /* renamed from: androidx.core.app.c$b */
    public static class b {
        /* renamed from: a */
        public static ActivityOptions m6744a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* renamed from: a */
    public static C1529c m6742a() {
        return Build.VERSION.SDK_INT >= 23 ? new a(b.m6744a()) : new C1529c();
    }

    /* renamed from: b */
    public Bundle mo6743b() {
        return null;
    }
}
