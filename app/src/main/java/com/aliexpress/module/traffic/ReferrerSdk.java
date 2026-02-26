package com.aliexpress.module.traffic;

import android.content.Context;
import com.aliexpress.module.traffic.ReferrerBroadcast;
import com.android.installreferrer.api.ReferrerDetails;

/* loaded from: classes.dex */
public class ReferrerSdk {

    /* renamed from: c */
    public static volatile ReferrerSdk f24936c;

    /* renamed from: a */
    public C8115k f24937a;

    /* renamed from: b */
    public ReferrerBroadcast f24938b = ReferrerBroadcast.m30424b();

    public enum InstallReferrerSource {
        INSTALL_REFERRER_FROM_AIDL,
        INSTALL_REFERRER_FROM_BROADCAST
    }

    /* renamed from: com.aliexpress.module.traffic.ReferrerSdk$a */
    /* loaded from: classes4.dex */
    public class C8104a implements InterfaceC8113i {

        /* renamed from: a */
        public boolean f24939a = false;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC8113i f24940b;

        public C8104a(InterfaceC8113i interfaceC8113i) {
            this.f24940b = interfaceC8113i;
        }

        @Override // com.aliexpress.module.traffic.InterfaceC8113i
        /* renamed from: a */
        public void mo30421a() {
            if (this.f24939a) {
                return;
            }
            synchronized (this) {
                try {
                    if (!this.f24939a) {
                        this.f24939a = true;
                        InterfaceC8113i interfaceC8113i = this.f24940b;
                        if (interfaceC8113i != null) {
                            interfaceC8113i.mo30421a();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.aliexpress.module.traffic.InterfaceC8113i
        /* renamed from: b */
        public void mo30422b(ReferrerDetails referrerDetails) {
            if (this.f24939a) {
                return;
            }
            synchronized (this) {
                try {
                    if (!this.f24939a) {
                        this.f24939a = true;
                        InterfaceC8113i interfaceC8113i = this.f24940b;
                        if (interfaceC8113i != null) {
                            interfaceC8113i.mo30422b(referrerDetails);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public ReferrerSdk(Context context) {
        this.f24937a = new C8115k(context);
    }

    /* renamed from: e */
    public static ReferrerSdk m30430e() {
        Context contextM30547g = C8117m.m30545h().m30547g();
        if (contextM30547g != null) {
            return m30431f(contextM30547g);
        }
        throw new RuntimeException("You must invoke getInstance(Context context) first");
    }

    /* renamed from: f */
    public static ReferrerSdk m30431f(Context context) {
        if (f24936c == null) {
            synchronized (ReferrerSdk.class) {
                try {
                    if (f24936c == null) {
                        if (context == null) {
                            throw new NullPointerException("context can not be null");
                        }
                        f24936c = new ReferrerSdk(context);
                    }
                } finally {
                }
            }
        }
        return f24936c;
    }

    /* renamed from: a */
    public long m30432a() {
        return this.f24937a.m30527e();
    }

    /* renamed from: b */
    public String m30433b() {
        return (m30441l() && m30439j()) ? m30436g() : m30434c();
    }

    /* renamed from: c */
    public String m30434c() {
        return this.f24938b.m30425a();
    }

    /* renamed from: d */
    public InstallReferrerSource m30435d() {
        return (m30441l() && m30439j()) ? InstallReferrerSource.INSTALL_REFERRER_FROM_AIDL : InstallReferrerSource.INSTALL_REFERRER_FROM_BROADCAST;
    }

    /* renamed from: g */
    public String m30436g() {
        return this.f24937a.m30528f();
    }

    /* renamed from: h */
    public void m30437h(InterfaceC8113i interfaceC8113i) {
        this.f24937a.m30529g(new C8104a(interfaceC8113i));
    }

    /* renamed from: i */
    public long m30438i() {
        return this.f24937a.m30530h();
    }

    /* renamed from: j */
    public boolean m30439j() {
        return this.f24937a.m30531i();
    }

    /* renamed from: k */
    public boolean m30440k() {
        return this.f24938b.m30427d();
    }

    /* renamed from: l */
    public boolean m30441l() {
        return this.f24937a.m30532j();
    }

    /* renamed from: m */
    public void m30442m(Context context, String str) {
        this.f24938b.m30428e(context, str);
    }

    /* renamed from: n */
    public void m30443n(ReferrerBroadcast.InterfaceC8103a interfaceC8103a) {
        this.f24938b.m30429f(interfaceC8103a);
    }
}
