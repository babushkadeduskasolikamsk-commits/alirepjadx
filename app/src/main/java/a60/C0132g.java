package a60;

import a60.C0126a;
import android.app.Activity;
import com.twitter.sdk.android.core.InterfaceC13050o;
import com.twitter.sdk.android.core.Session;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import p315j$.util.DesugarTimeZone;

/* renamed from: a60.g */
/* loaded from: classes5.dex */
public class C0132g {

    /* renamed from: a */
    public final b f293a;

    /* renamed from: b */
    public final C0134i f294b;

    /* renamed from: c */
    public final InterfaceC13050o f295c;

    /* renamed from: d */
    public final ExecutorService f296d;

    /* renamed from: e */
    public final InterfaceC0133h f297e;

    /* renamed from: a60.g$a */
    public class a extends C0126a.b {
        public a() {
        }

        @Override // a60.C0126a.b
        /* renamed from: f */
        public void mo452f(Activity activity) {
            C0132g.this.m465b();
        }
    }

    /* renamed from: a60.g$b */
    public static class b {

        /* renamed from: a */
        public boolean f299a;

        /* renamed from: b */
        public long f300b;

        /* renamed from: c */
        public final Calendar f301c = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));

        /* renamed from: a */
        public synchronized boolean m467a(long j11) {
            long j12 = this.f300b;
            boolean z11 = j11 - j12 > 21600000;
            boolean zM469c = m469c(j11, j12);
            if (this.f299a || (!z11 && zM469c)) {
                return false;
            }
            this.f299a = true;
            return true;
        }

        /* renamed from: b */
        public synchronized void m468b(long j11) {
            this.f299a = false;
            this.f300b = j11;
        }

        /* renamed from: c */
        public final boolean m469c(long j11, long j12) {
            this.f301c.setTimeInMillis(j11);
            int i11 = this.f301c.get(6);
            int i12 = this.f301c.get(1);
            this.f301c.setTimeInMillis(j12);
            return i11 == this.f301c.get(6) && i12 == this.f301c.get(1);
        }
    }

    public C0132g(InterfaceC13050o interfaceC13050o, ExecutorService executorService, InterfaceC0133h interfaceC0133h) {
        this(interfaceC13050o, new C0134i(), executorService, new b(), interfaceC0133h);
    }

    /* renamed from: a */
    public void m464a(C0126a c0126a) {
        c0126a.m444a(new a());
    }

    /* renamed from: b */
    public void m465b() {
        Session sessionMo46682d = this.f295c.mo46682d();
        long jM471a = this.f294b.m471a();
        if (sessionMo46682d == null || !this.f293a.m467a(jM471a)) {
            return;
        }
        this.f296d.submit(new Runnable() { // from class: a60.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f292a.m466c();
            }
        });
    }

    /* renamed from: c */
    public void m466c() {
        Iterator it = this.f295c.mo46681c().values().iterator();
        while (it.hasNext()) {
            this.f297e.mo470a((Session) it.next());
        }
        this.f293a.m468b(this.f294b.m471a());
    }

    public C0132g(InterfaceC13050o interfaceC13050o, C0134i c0134i, ExecutorService executorService, b bVar, InterfaceC0133h interfaceC0133h) {
        this.f294b = c0134i;
        this.f295c = interfaceC13050o;
        this.f296d = executorService;
        this.f293a = bVar;
        this.f297e = interfaceC0133h;
    }
}
