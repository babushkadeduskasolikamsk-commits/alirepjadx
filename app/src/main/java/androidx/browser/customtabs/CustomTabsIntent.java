package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.C0689a;
import androidx.core.app.AbstractC1533g;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class CustomTabsIntent {

    /* renamed from: a */
    public final Intent f2531a;

    /* renamed from: b */
    public final Bundle f2532b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ColorScheme {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShareState {
    }

    /* renamed from: androidx.browser.customtabs.CustomTabsIntent$a */
    public static final class C0686a {

        /* renamed from: c */
        public ArrayList f2535c;

        /* renamed from: d */
        public Bundle f2536d;

        /* renamed from: e */
        public ArrayList f2537e;

        /* renamed from: f */
        public SparseArray f2538f;

        /* renamed from: g */
        public Bundle f2539g;

        /* renamed from: a */
        public final Intent f2533a = new Intent("android.intent.action.VIEW");

        /* renamed from: b */
        public final C0689a.a f2534b = new C0689a.a();

        /* renamed from: h */
        public int f2540h = 0;

        /* renamed from: i */
        public boolean f2541i = true;

        /* renamed from: a */
        public CustomTabsIntent m2510a() {
            if (!this.f2533a.hasExtra("android.support.customtabs.extra.SESSION")) {
                m2512c(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f2535c;
            if (arrayList != null) {
                this.f2533a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f2537e;
            if (arrayList2 != null) {
                this.f2533a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f2533a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f2541i);
            this.f2533a.putExtras(this.f2534b.m2543a().m2542a());
            Bundle bundle = this.f2539g;
            if (bundle != null) {
                this.f2533a.putExtras(bundle);
            }
            if (this.f2538f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f2538f);
                this.f2533a.putExtras(bundle2);
            }
            this.f2533a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f2540h);
            return new CustomTabsIntent(this.f2533a, this.f2536d);
        }

        /* renamed from: b */
        public C0686a m2511b(C0689a c0689a) {
            this.f2539g = c0689a.m2542a();
            return this;
        }

        /* renamed from: c */
        public final void m2512c(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            AbstractC1533g.m6766b(bundle, "android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f2533a.putExtras(bundle);
        }

        /* renamed from: d */
        public C0686a m2513d(int i11) {
            if (i11 < 0 || i11 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f2540h = i11;
            if (i11 == 1) {
                this.f2533a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                return this;
            }
            if (i11 == 2) {
                this.f2533a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                return this;
            }
            this.f2533a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            return this;
        }

        /* renamed from: e */
        public C0686a m2514e(int i11) {
            this.f2534b.m2547e(i11);
            return this;
        }

        /* renamed from: f */
        public C0686a m2515f(boolean z11) {
            this.f2533a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z11);
            return this;
        }
    }

    public CustomTabsIntent(Intent intent, Bundle bundle) {
        this.f2531a = intent;
        this.f2532b = bundle;
    }

    /* renamed from: a */
    public void m2509a(Context context, Uri uri) {
        this.f2531a.setData(uri);
        ContextCompat.m6914r(context, this.f2531a, this.f2532b);
    }
}
