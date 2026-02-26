package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.CustomTabsService;
import androidx.collection.C1390g0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;
import p045c.InterfaceC3493a;
import p045c.InterfaceC3494b;
import p693w0.C22609c;

/* loaded from: classes3.dex */
public abstract class CustomTabsService extends Service {

    /* renamed from: a */
    public final C1390g0 f2542a = new C1390g0();

    /* renamed from: b */
    public InterfaceC3494b.a f2543b = new BinderC0687a();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FilePurpose {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Relation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    /* renamed from: androidx.browser.customtabs.CustomTabsService$a */
    public class BinderC0687a extends InterfaceC3494b.a {
        public BinderC0687a() {
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: A0 */
        public boolean mo2527A0(InterfaceC3493a interfaceC3493a, Uri uri, Bundle bundle, List list) {
            return CustomTabsService.this.m2518c(new C22609c(interfaceC3493a, m2528B2(bundle)), uri, bundle, list);
        }

        /* renamed from: B2 */
        public final PendingIntent m2528B2(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        /* renamed from: C2 */
        public final boolean m2529C2(InterfaceC3493a interfaceC3493a, PendingIntent pendingIntent) {
            final C22609c c22609c = new C22609c(interfaceC3493a, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: w0.b
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.this.m2516a(c22609c);
                    }
                };
                synchronized (CustomTabsService.this.f2542a) {
                    interfaceC3493a.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.f2542a.put(interfaceC3493a.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.m2519d(c22609c);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: E0 */
        public int mo2530E0(InterfaceC3493a interfaceC3493a, String str, Bundle bundle) {
            return CustomTabsService.this.m2520e(new C22609c(interfaceC3493a, m2528B2(bundle)), str, bundle);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: N */
        public boolean mo2531N(InterfaceC3493a interfaceC3493a) {
            return m2529C2(interfaceC3493a, null);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: P */
        public Bundle mo2532P(String str, Bundle bundle) {
            return CustomTabsService.this.m2517b(str, bundle);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: c1 */
        public boolean mo2533c1(InterfaceC3493a interfaceC3493a, int i11, Uri uri, Bundle bundle) {
            return CustomTabsService.this.m2524i(new C22609c(interfaceC3493a, m2528B2(bundle)), i11, uri, bundle);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: l */
        public boolean mo2534l(InterfaceC3493a interfaceC3493a, Bundle bundle) {
            return m2529C2(interfaceC3493a, m2528B2(bundle));
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: r */
        public boolean mo2535r(InterfaceC3493a interfaceC3493a, Bundle bundle) {
            return CustomTabsService.this.m2523h(new C22609c(interfaceC3493a, m2528B2(bundle)), bundle);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: u2 */
        public boolean mo2536u2(InterfaceC3493a interfaceC3493a, Uri uri, Bundle bundle) {
            return CustomTabsService.this.m2522g(new C22609c(interfaceC3493a, m2528B2(bundle)), uri);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: y0 */
        public boolean mo2537y0(InterfaceC3493a interfaceC3493a, Uri uri, int i11, Bundle bundle) {
            return CustomTabsService.this.m2521f(new C22609c(interfaceC3493a, m2528B2(bundle)), uri, i11, bundle);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: y1 */
        public boolean mo2538y1(long j11) {
            return CustomTabsService.this.m2525j(j11);
        }

        @Override // p045c.InterfaceC3494b
        /* renamed from: z1 */
        public boolean mo2539z1(InterfaceC3493a interfaceC3493a, Uri uri) {
            return CustomTabsService.this.m2522g(new C22609c(interfaceC3493a, null), uri);
        }
    }

    /* renamed from: a */
    public boolean m2516a(C22609c c22609c) {
        try {
            synchronized (this.f2542a) {
                try {
                    IBinder iBinderM72003a = c22609c.m72003a();
                    if (iBinderM72003a == null) {
                        return false;
                    }
                    iBinderM72003a.unlinkToDeath((IBinder.DeathRecipient) this.f2542a.get(iBinderM72003a), 0);
                    this.f2542a.remove(iBinderM72003a);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public abstract Bundle m2517b(String str, Bundle bundle);

    /* renamed from: c */
    public abstract boolean m2518c(C22609c c22609c, Uri uri, Bundle bundle, List list);

    /* renamed from: d */
    public abstract boolean m2519d(C22609c c22609c);

    /* renamed from: e */
    public abstract int m2520e(C22609c c22609c, String str, Bundle bundle);

    /* renamed from: f */
    public abstract boolean m2521f(C22609c c22609c, Uri uri, int i11, Bundle bundle);

    /* renamed from: g */
    public abstract boolean m2522g(C22609c c22609c, Uri uri);

    /* renamed from: h */
    public abstract boolean m2523h(C22609c c22609c, Bundle bundle);

    /* renamed from: i */
    public abstract boolean m2524i(C22609c c22609c, int i11, Uri uri, Bundle bundle);

    /* renamed from: j */
    public abstract boolean m2525j(long j11);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f2543b;
    }
}
