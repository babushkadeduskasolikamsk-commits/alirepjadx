package t30;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import k40.InterfaceC17675a;
import k40.InterfaceC17676b;

/* renamed from: t30.d */
/* loaded from: classes.dex */
public final class C21731d implements InterfaceC21728a {

    /* renamed from: c */
    public static final InterfaceC21735h f64143c = new b();

    /* renamed from: a */
    public final InterfaceC17675a f64144a;

    /* renamed from: b */
    public final AtomicReference f64145b = new AtomicReference(null);

    /* renamed from: t30.d$b */
    public static final class b implements InterfaceC21735h {
        public b() {
        }

        @Override // t30.InterfaceC21735h
        /* renamed from: a */
        public File mo69530a() {
            return null;
        }

        @Override // t30.InterfaceC21735h
        /* renamed from: b */
        public CrashlyticsReport.ApplicationExitInfo mo69531b() {
            return null;
        }

        @Override // t30.InterfaceC21735h
        /* renamed from: c */
        public File mo69532c() {
            return null;
        }

        @Override // t30.InterfaceC21735h
        /* renamed from: d */
        public File mo69533d() {
            return null;
        }

        @Override // t30.InterfaceC21735h
        /* renamed from: e */
        public File mo69534e() {
            return null;
        }

        @Override // t30.InterfaceC21735h
        /* renamed from: f */
        public File mo69535f() {
            return null;
        }

        @Override // t30.InterfaceC21735h
        /* renamed from: g */
        public File mo69536g() {
            return null;
        }
    }

    public C21731d(InterfaceC17675a interfaceC17675a) {
        this.f64144a = interfaceC17675a;
        interfaceC17675a.mo43071a(new InterfaceC17675a.a() { // from class: t30.b
            @Override // k40.InterfaceC17675a.a
            /* renamed from: a */
            public final void mo43065a(InterfaceC17676b interfaceC17676b) {
                C21731d.m69529f(this.f64138a, interfaceC17676b);
            }
        });
    }

    /* renamed from: f */
    public static /* synthetic */ void m69529f(C21731d c21731d, InterfaceC17676b interfaceC17676b) {
        c21731d.getClass();
        C21734g.m69545f().m69547b("Crashlytics native component now available.");
        c21731d.f64145b.set((InterfaceC21728a) interfaceC17676b.get());
    }

    @Override // t30.InterfaceC21728a
    /* renamed from: a */
    public InterfaceC21735h mo69524a(String str) {
        InterfaceC21728a interfaceC21728a = (InterfaceC21728a) this.f64145b.get();
        return interfaceC21728a == null ? f64143c : interfaceC21728a.mo69524a(str);
    }

    @Override // t30.InterfaceC21728a
    /* renamed from: b */
    public boolean mo69525b() {
        InterfaceC21728a interfaceC21728a = (InterfaceC21728a) this.f64145b.get();
        return interfaceC21728a != null && interfaceC21728a.mo69525b();
    }

    @Override // t30.InterfaceC21728a
    /* renamed from: c */
    public void mo69526c(final String str, final String str2, final long j11, final StaticSessionData staticSessionData) {
        C21734g.m69545f().m69553i("Deferring native open session: " + str);
        this.f64144a.mo43071a(new InterfaceC17675a.a() { // from class: t30.c
            @Override // k40.InterfaceC17675a.a
            /* renamed from: a */
            public final void mo43065a(InterfaceC17676b interfaceC17676b) {
                ((InterfaceC21728a) interfaceC17676b.get()).mo69526c(str, str2, j11, staticSessionData);
            }
        });
    }

    @Override // t30.InterfaceC21728a
    /* renamed from: d */
    public boolean mo69527d(String str) {
        InterfaceC21728a interfaceC21728a = (InterfaceC21728a) this.f64145b.get();
        return interfaceC21728a != null && interfaceC21728a.mo69527d(str);
    }
}
