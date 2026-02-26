package p503q0;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.AbstractC1687k0;
import androidx.core.view.C1683i0;
import androidx.core.view.InterfaceC1685j0;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: q0.h */
/* loaded from: classes3.dex */
public class C20338h {

    /* renamed from: c */
    public Interpolator f59889c;

    /* renamed from: d */
    public InterfaceC1685j0 f59890d;

    /* renamed from: e */
    public boolean f59891e;

    /* renamed from: b */
    public long f59888b = -1;

    /* renamed from: f */
    public final AbstractC1687k0 f59892f = new a();

    /* renamed from: a */
    public final ArrayList f59887a = new ArrayList();

    /* renamed from: q0.h$a */
    public class a extends AbstractC1687k0 {

        /* renamed from: a */
        public boolean f59893a = false;

        /* renamed from: b */
        public int f59894b = 0;

        public a() {
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: b */
        public void mo1474b(View view) {
            int i11 = this.f59894b + 1;
            this.f59894b = i11;
            if (i11 == C20338h.this.f59887a.size()) {
                InterfaceC1685j0 interfaceC1685j0 = C20338h.this.f59890d;
                if (interfaceC1685j0 != null) {
                    interfaceC1685j0.mo1474b(null);
                }
                m65065d();
            }
        }

        @Override // androidx.core.view.AbstractC1687k0, androidx.core.view.InterfaceC1685j0
        /* renamed from: c */
        public void mo1475c(View view) {
            if (this.f59893a) {
                return;
            }
            this.f59893a = true;
            InterfaceC1685j0 interfaceC1685j0 = C20338h.this.f59890d;
            if (interfaceC1685j0 != null) {
                interfaceC1685j0.mo1475c(null);
            }
        }

        /* renamed from: d */
        public void m65065d() {
            this.f59894b = 0;
            this.f59893a = false;
            C20338h.this.m65058b();
        }
    }

    /* renamed from: a */
    public void m65057a() {
        if (this.f59891e) {
            Iterator it = this.f59887a.iterator();
            while (it.hasNext()) {
                ((C1683i0) it.next()).m7623c();
            }
            this.f59891e = false;
        }
    }

    /* renamed from: b */
    public void m65058b() {
        this.f59891e = false;
    }

    /* renamed from: c */
    public C20338h m65059c(C1683i0 c1683i0) {
        if (!this.f59891e) {
            this.f59887a.add(c1683i0);
        }
        return this;
    }

    /* renamed from: d */
    public C20338h m65060d(C1683i0 c1683i0, C1683i0 c1683i02) {
        this.f59887a.add(c1683i0);
        c1683i02.m7630j(c1683i0.m7624d());
        this.f59887a.add(c1683i02);
        return this;
    }

    /* renamed from: e */
    public C20338h m65061e(long j11) {
        if (!this.f59891e) {
            this.f59888b = j11;
        }
        return this;
    }

    /* renamed from: f */
    public C20338h m65062f(Interpolator interpolator) {
        if (!this.f59891e) {
            this.f59889c = interpolator;
        }
        return this;
    }

    /* renamed from: g */
    public C20338h m65063g(InterfaceC1685j0 interfaceC1685j0) {
        if (!this.f59891e) {
            this.f59890d = interfaceC1685j0;
        }
        return this;
    }

    /* renamed from: h */
    public void m65064h() {
        if (this.f59891e) {
            return;
        }
        Iterator it = this.f59887a.iterator();
        while (it.hasNext()) {
            C1683i0 c1683i0 = (C1683i0) it.next();
            long j11 = this.f59888b;
            if (j11 >= 0) {
                c1683i0.m7626f(j11);
            }
            Interpolator interpolator = this.f59889c;
            if (interpolator != null) {
                c1683i0.m7627g(interpolator);
            }
            if (this.f59890d != null) {
                c1683i0.m7628h(this.f59892f);
            }
            c1683i0.m7632l();
        }
        this.f59891e = true;
    }
}
