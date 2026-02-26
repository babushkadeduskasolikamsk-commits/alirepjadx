package p005a1;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.C0896u2;

/* renamed from: a1.j */
/* loaded from: classes3.dex */
public final class C0050j {

    /* renamed from: a */
    public final a f74a;

    /* renamed from: a1.j$a */
    public interface a {
        /* renamed from: a */
        void mo118a(long j11);

        /* renamed from: b */
        void mo119b(Surface surface);

        /* renamed from: c */
        void mo120c(long j11);

        /* renamed from: d */
        void mo121d(String str);

        /* renamed from: e */
        String mo122e();

        /* renamed from: f */
        void mo123f();

        /* renamed from: g */
        void mo124g(int i11);

        Surface getSurface();

        /* renamed from: h */
        Object mo125h();
    }

    public C0050j(int i11, Surface surface) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33) {
            this.f74a = new C0055o(i11, surface);
            return;
        }
        if (i12 >= 28) {
            this.f74a = new C0054n(i11, surface);
            return;
        }
        if (i12 >= 26) {
            this.f74a = new C0053m(i11, surface);
        } else if (i12 >= 24) {
            this.f74a = new C0052l(i11, surface);
        } else {
            this.f74a = new C0056p(surface);
        }
    }

    /* renamed from: j */
    public static C0050j m108j(Object obj) {
        if (obj == null) {
            return null;
        }
        int i11 = Build.VERSION.SDK_INT;
        a aVarM131m = i11 >= 33 ? C0055o.m131m(C0896u2.m3283a(obj)) : i11 >= 28 ? C0054n.m130l(C0896u2.m3283a(obj)) : i11 >= 26 ? C0053m.m129k(C0896u2.m3283a(obj)) : i11 >= 24 ? C0052l.m127j(C0896u2.m3283a(obj)) : null;
        if (aVarM131m == null) {
            return null;
        }
        return new C0050j(aVarM131m);
    }

    /* renamed from: a */
    public void m109a(Surface surface) {
        this.f74a.mo119b(surface);
    }

    /* renamed from: b */
    public void m110b() {
        this.f74a.mo123f();
    }

    /* renamed from: c */
    public String m111c() {
        return this.f74a.mo122e();
    }

    /* renamed from: d */
    public Surface m112d() {
        return this.f74a.getSurface();
    }

    /* renamed from: e */
    public void m113e(long j11) {
        this.f74a.mo120c(j11);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0050j) {
            return this.f74a.equals(((C0050j) obj).f74a);
        }
        return false;
    }

    /* renamed from: f */
    public void m114f(int i11) {
        this.f74a.mo124g(i11);
    }

    /* renamed from: g */
    public void m115g(String str) {
        this.f74a.mo121d(str);
    }

    /* renamed from: h */
    public void m116h(long j11) {
        this.f74a.mo118a(j11);
    }

    public int hashCode() {
        return this.f74a.hashCode();
    }

    /* renamed from: i */
    public Object m117i() {
        return this.f74a.mo125h();
    }

    public C0050j(OutputConfiguration outputConfiguration) {
        this.f74a = C0055o.m131m(outputConfiguration);
    }

    public C0050j(a aVar) {
        this.f74a = aVar;
    }
}
