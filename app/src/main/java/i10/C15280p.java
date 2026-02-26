package i10;

import java.util.concurrent.ExecutionException;

/* renamed from: i10.p */
/* loaded from: classes.dex */
public final class C15280p implements InterfaceC15279o {

    /* renamed from: a */
    public final Object f45201a = new Object();

    /* renamed from: b */
    public final int f45202b;

    /* renamed from: c */
    public final C15273k0 f45203c;

    /* renamed from: d */
    public int f45204d;

    /* renamed from: e */
    public int f45205e;

    /* renamed from: f */
    public int f45206f;

    /* renamed from: g */
    public Exception f45207g;

    /* renamed from: h */
    public boolean f45208h;

    public C15280p(int i11, C15273k0 c15273k0) {
        this.f45202b = i11;
        this.f45203c = c15273k0;
    }

    /* renamed from: b */
    private final void m53196b() {
        int i11 = this.f45204d + this.f45205e + this.f45206f;
        int i12 = this.f45202b;
        if (i11 == i12) {
            if (this.f45207g == null) {
                if (this.f45208h) {
                    this.f45203c.m53179x();
                    return;
                } else {
                    this.f45203c.m53175t(null);
                    return;
                }
            }
            C15273k0 c15273k0 = this.f45203c;
            int i13 = this.f45205e;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 8 + String.valueOf(i12).length() + 24);
            sb2.append(i13);
            sb2.append(" out of ");
            sb2.append(i12);
            sb2.append(" underlying tasks failed");
            c15273k0.m53177v(new ExecutionException(sb2.toString(), this.f45207g));
        }
    }

    @Override // i10.InterfaceC15258d
    /* renamed from: a */
    public final void mo17536a() {
        synchronized (this.f45201a) {
            this.f45206f++;
            this.f45208h = true;
            m53196b();
        }
    }

    @Override // i10.InterfaceC15262f
    public final void onFailure(Exception exc) {
        synchronized (this.f45201a) {
            this.f45205e++;
            this.f45207g = exc;
            m53196b();
        }
    }

    @Override // i10.InterfaceC15264g
    public final void onSuccess(Object obj) {
        synchronized (this.f45201a) {
            this.f45204d++;
            m53196b();
        }
    }
}
