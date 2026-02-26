package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.browser.trusted.AbstractC0691a;
import androidx.core.app.NotificationManagerCompat;
import java.util.Locale;
import p141d.InterfaceC13867b;
import p728x0.AbstractC22855a;
import p728x0.AbstractC22857c;
import p728x0.C22859e;
import p728x0.InterfaceC22858d;

/* loaded from: classes3.dex */
public abstract class TrustedWebActivityService extends Service {

    /* renamed from: a */
    public NotificationManager f2555a;

    /* renamed from: b */
    public int f2556b = -1;

    /* renamed from: c */
    public final InterfaceC13867b.a f2557c = new BinderC0690a();

    /* renamed from: androidx.browser.trusted.TrustedWebActivityService$a */
    public class BinderC0690a extends InterfaceC13867b.a {
        public BinderC0690a() {
        }

        @Override // p141d.InterfaceC13867b
        /* renamed from: N1 */
        public int mo2558N1() {
            m2565u();
            return TrustedWebActivityService.this.m2556i();
        }

        @Override // p141d.InterfaceC13867b
        /* renamed from: Q1 */
        public Bundle mo2559Q1(Bundle bundle) {
            m2565u();
            return new AbstractC0691a.e(TrustedWebActivityService.this.m2551d(AbstractC0691a.c.m2569a(bundle).f2562a)).m2571a();
        }

        @Override // p141d.InterfaceC13867b
        /* renamed from: S */
        public Bundle mo2560S(String str, Bundle bundle, IBinder iBinder) {
            m2565u();
            return TrustedWebActivityService.this.m2553f(str, bundle, C22859e.m72499a(iBinder));
        }

        @Override // p141d.InterfaceC13867b
        /* renamed from: b1 */
        public Bundle mo2561b1() {
            m2565u();
            return new AbstractC0691a.a(TrustedWebActivityService.this.m2554g()).m2567a();
        }

        @Override // p141d.InterfaceC13867b
        /* renamed from: e2 */
        public void mo2562e2(Bundle bundle) {
            m2565u();
            AbstractC0691a.b bVarM2568a = AbstractC0691a.b.m2568a(bundle);
            TrustedWebActivityService.this.m2552e(bVarM2568a.f2560a, bVarM2568a.f2561b);
        }

        @Override // p141d.InterfaceC13867b
        /* renamed from: j0 */
        public Bundle mo2563j0() {
            m2565u();
            return TrustedWebActivityService.this.m2555h();
        }

        @Override // p141d.InterfaceC13867b
        /* renamed from: r0 */
        public Bundle mo2564r0(Bundle bundle) {
            m2565u();
            AbstractC0691a.d dVarM2570a = AbstractC0691a.d.m2570a(bundle);
            return new AbstractC0691a.e(TrustedWebActivityService.this.m2557j(dVarM2570a.f2563a, dVarM2570a.f2564b, dVarM2570a.f2565c, dVarM2570a.f2566d)).m2571a();
        }

        /* renamed from: u */
        public final void m2565u() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            int i11 = trustedWebActivityService.f2556b;
            if (i11 != -1) {
                if (i11 != Binder.getCallingUid()) {
                    throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
                }
            } else {
                trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                TrustedWebActivityService.this.m2550c();
                throw null;
            }
        }
    }

    /* renamed from: a */
    public static String m2548a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    /* renamed from: b */
    public final void m2549b() {
        if (this.f2555a == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    /* renamed from: c */
    public abstract InterfaceC22858d m2550c();

    /* renamed from: d */
    public boolean m2551d(String str) {
        m2549b();
        if (!NotificationManagerCompat.m6702b(this).m6703a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return AbstractC22857c.m72498b(this.f2555a, m2548a(str));
    }

    /* renamed from: e */
    public void m2552e(String str, int i11) {
        m2549b();
        this.f2555a.cancel(str, i11);
    }

    /* renamed from: f */
    public Bundle m2553f(String str, Bundle bundle, C22859e c22859e) {
        return null;
    }

    /* renamed from: g */
    public Parcelable[] m2554g() {
        m2549b();
        if (Build.VERSION.SDK_INT >= 23) {
            return AbstractC22855a.m72495a(this.f2555a);
        }
        throw new IllegalStateException("onGetActiveNotifications cannot be called pre-M.");
    }

    /* renamed from: h */
    public Bundle m2555h() {
        int iM2556i = m2556i();
        Bundle bundle = new Bundle();
        if (iM2556i == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), iM2556i));
        return bundle;
    }

    /* renamed from: i */
    public int m2556i() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: j */
    public boolean m2557j(String str, int i11, Notification notification, String str2) {
        m2549b();
        if (!NotificationManagerCompat.m6702b(this).m6703a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String strM2548a = m2548a(str2);
            notification = AbstractC22857c.m72497a(this, this.f2555a, notification, strM2548a, str2);
            if (!AbstractC22857c.m72498b(this.f2555a, strM2548a)) {
                return false;
            }
        }
        this.f2555a.notify(str, i11, notification);
        return true;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f2557c;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f2555a = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f2556b = -1;
        return super.onUnbind(intent);
    }
}
