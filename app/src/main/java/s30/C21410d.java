package s30;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k40.InterfaceC17675a;
import k40.InterfaceC17676b;
import p30.InterfaceC20048a;
import t30.C21734g;
import u30.C21990c;
import u30.C21991d;
import u30.C21992e;
import u30.C21993f;
import u30.InterfaceC21988a;
import v30.C22364c;
import v30.InterfaceC22362a;
import v30.InterfaceC22363b;

/* renamed from: s30.d */
/* loaded from: classes.dex */
public class C21410d {

    /* renamed from: a */
    public final InterfaceC17675a f63395a;

    /* renamed from: b */
    public volatile InterfaceC21988a f63396b;

    /* renamed from: c */
    public volatile InterfaceC22363b f63397c;

    /* renamed from: d */
    public final List f63398d;

    public C21410d(InterfaceC17675a interfaceC17675a) {
        this(interfaceC17675a, new C22364c(), new C21993f());
    }

    /* renamed from: a */
    public static /* synthetic */ void m68725a(C21410d c21410d, InterfaceC17676b interfaceC17676b) {
        c21410d.getClass();
        C21734g.m69545f().m69547b("AnalyticsConnector now available.");
        InterfaceC20048a interfaceC20048a = (InterfaceC20048a) interfaceC17676b.get();
        C21992e c21992e = new C21992e(interfaceC20048a);
        C21411e c21411e = new C21411e();
        if (m68728g(interfaceC20048a, c21411e) == null) {
            C21734g.m69545f().m69555k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        C21734g.m69545f().m69547b("Registered Firebase Analytics listener.");
        C21991d c21991d = new C21991d();
        C21990c c21990c = new C21990c(c21992e, 500, TimeUnit.MILLISECONDS);
        synchronized (c21410d) {
            try {
                Iterator it = c21410d.f63398d.iterator();
                while (it.hasNext()) {
                    c21991d.mo68723a((InterfaceC22362a) it.next());
                }
                c21411e.m68734d(c21991d);
                c21411e.m68735e(c21990c);
                c21410d.f63397c = c21991d;
                c21410d.f63396b = c21990c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m68727c(C21410d c21410d, InterfaceC22362a interfaceC22362a) {
        synchronized (c21410d) {
            try {
                if (c21410d.f63397c instanceof C22364c) {
                    c21410d.f63398d.add(interfaceC22362a);
                }
                c21410d.f63397c.mo68723a(interfaceC22362a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public static InterfaceC20048a.a m68728g(InterfaceC20048a interfaceC20048a, C21411e c21411e) {
        InterfaceC20048a.a aVarMo64339g = interfaceC20048a.mo64339g("clx", c21411e);
        if (aVarMo64339g != null) {
            return aVarMo64339g;
        }
        C21734g.m69545f().m69547b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        InterfaceC20048a.a aVarMo64339g2 = interfaceC20048a.mo64339g("crash", c21411e);
        if (aVarMo64339g2 != null) {
            C21734g.m69545f().m69555k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return aVarMo64339g2;
    }

    /* renamed from: d */
    public InterfaceC21988a m68729d() {
        return new InterfaceC21988a() { // from class: s30.b
            @Override // u30.InterfaceC21988a
            /* renamed from: a */
            public final void mo68724a(String str, Bundle bundle) {
                this.f63393a.f63396b.mo68724a(str, bundle);
            }
        };
    }

    /* renamed from: e */
    public InterfaceC22363b m68730e() {
        return new InterfaceC22363b() { // from class: s30.a
            @Override // v30.InterfaceC22363b
            /* renamed from: a */
            public final void mo68723a(InterfaceC22362a interfaceC22362a) {
                C21410d.m68727c(this.f63392a, interfaceC22362a);
            }
        };
    }

    /* renamed from: f */
    public final void m68731f() {
        this.f63395a.mo43071a(new InterfaceC17675a.a() { // from class: s30.c
            @Override // k40.InterfaceC17675a.a
            /* renamed from: a */
            public final void mo43065a(InterfaceC17676b interfaceC17676b) {
                C21410d.m68725a(this.f63394a, interfaceC17676b);
            }
        });
    }

    public C21410d(InterfaceC17675a interfaceC17675a, InterfaceC22363b interfaceC22363b, InterfaceC21988a interfaceC21988a) {
        this.f63395a = interfaceC17675a;
        this.f63397c = interfaceC22363b;
        this.f63398d = new ArrayList();
        this.f63396b = interfaceC21988a;
        m68731f();
    }
}
