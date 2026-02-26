package w30;

import java.io.File;
import y30.C23132g;

/* renamed from: w30.f */
/* loaded from: classes.dex */
public class C22636f {

    /* renamed from: c */
    public static final b f67285c = new b();

    /* renamed from: a */
    public final C23132g f67286a;

    /* renamed from: b */
    public InterfaceC22634d f67287b;

    public C22636f(C23132g c23132g) {
        this.f67286a = c23132g;
        this.f67287b = f67285c;
    }

    /* renamed from: a */
    public void m72075a() {
        this.f67287b.mo72068d();
    }

    /* renamed from: b */
    public byte[] m72076b() {
        return this.f67287b.mo72067c();
    }

    /* renamed from: c */
    public String m72077c() {
        return this.f67287b.mo72066b();
    }

    /* renamed from: d */
    public final File m72078d(String str) {
        return this.f67286a.m73253q(str, "userlog");
    }

    /* renamed from: e */
    public final void m72079e(String str) {
        this.f67287b.mo72065a();
        this.f67287b = f67285c;
        if (str == null) {
            return;
        }
        m72080f(m72078d(str), 65536);
    }

    /* renamed from: f */
    public void m72080f(File file, int i11) {
        this.f67287b = new C22639i(file, i11);
    }

    /* renamed from: g */
    public void m72081g(long j11, String str) {
        this.f67287b.mo72069e(j11, str);
    }

    public C22636f(C23132g c23132g, String str) {
        this(c23132g);
        m72079e(str);
    }

    /* renamed from: w30.f$b */
    public static final class b implements InterfaceC22634d {
        public b() {
        }

        @Override // w30.InterfaceC22634d
        /* renamed from: b */
        public String mo72066b() {
            return null;
        }

        @Override // w30.InterfaceC22634d
        /* renamed from: c */
        public byte[] mo72067c() {
            return null;
        }

        @Override // w30.InterfaceC22634d
        /* renamed from: a */
        public void mo72065a() {
        }

        @Override // w30.InterfaceC22634d
        /* renamed from: d */
        public void mo72068d() {
        }

        @Override // w30.InterfaceC22634d
        /* renamed from: e */
        public void mo72069e(long j11, String str) {
        }
    }
}
