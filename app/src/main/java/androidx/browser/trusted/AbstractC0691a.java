package androidx.browser.trusted;

import android.app.Notification;
import android.os.Bundle;
import android.os.Parcelable;

/* renamed from: androidx.browser.trusted.a */
/* loaded from: classes3.dex */
public abstract class AbstractC0691a {

    /* renamed from: androidx.browser.trusted.a$a */
    public static class a {

        /* renamed from: a */
        public final Parcelable[] f2559a;

        public a(Parcelable[] parcelableArr) {
            this.f2559a = parcelableArr;
        }

        /* renamed from: a */
        public Bundle m2567a() {
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", this.f2559a);
            return bundle;
        }
    }

    /* renamed from: androidx.browser.trusted.a$b */
    public static class b {

        /* renamed from: a */
        public final String f2560a;

        /* renamed from: b */
        public final int f2561b;

        public b(String str, int i11) {
            this.f2560a = str;
            this.f2561b = i11;
        }

        /* renamed from: a */
        public static b m2568a(Bundle bundle) {
            AbstractC0691a.m2566a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            AbstractC0691a.m2566a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            return new b(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"));
        }
    }

    /* renamed from: androidx.browser.trusted.a$c */
    public static class c {

        /* renamed from: a */
        public final String f2562a;

        public c(String str) {
            this.f2562a = str;
        }

        /* renamed from: a */
        public static c m2569a(Bundle bundle) {
            AbstractC0691a.m2566a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new c(bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    /* renamed from: androidx.browser.trusted.a$d */
    public static class d {

        /* renamed from: a */
        public final String f2563a;

        /* renamed from: b */
        public final int f2564b;

        /* renamed from: c */
        public final Notification f2565c;

        /* renamed from: d */
        public final String f2566d;

        public d(String str, int i11, Notification notification, String str2) {
            this.f2563a = str;
            this.f2564b = i11;
            this.f2565c = notification;
            this.f2566d = str2;
        }

        /* renamed from: a */
        public static d m2570a(Bundle bundle) {
            AbstractC0691a.m2566a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            AbstractC0691a.m2566a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            AbstractC0691a.m2566a(bundle, "android.support.customtabs.trusted.NOTIFICATION");
            AbstractC0691a.m2566a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new d(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    /* renamed from: androidx.browser.trusted.a$e */
    public static class e {

        /* renamed from: a */
        public final boolean f2567a;

        public e(boolean z11) {
            this.f2567a = z11;
        }

        /* renamed from: a */
        public Bundle m2571a() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", this.f2567a);
            return bundle;
        }
    }

    /* renamed from: a */
    public static void m2566a(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        throw new IllegalArgumentException("Bundle must contain " + str);
    }
}
