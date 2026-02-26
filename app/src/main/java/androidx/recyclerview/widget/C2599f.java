package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes.dex */
public class C2599f {

    /* renamed from: a */
    public final b f9362a;

    /* renamed from: b */
    public final a f9363b = new a();

    /* renamed from: c */
    public final List f9364c = new ArrayList();

    /* renamed from: androidx.recyclerview.widget.f$a */
    public static class a {

        /* renamed from: a */
        public long f9365a = 0;

        /* renamed from: b */
        public a f9366b;

        /* renamed from: a */
        public void m12301a(int i11) {
            if (i11 < 64) {
                this.f9365a &= ~(1 << i11);
                return;
            }
            a aVar = this.f9366b;
            if (aVar != null) {
                aVar.m12301a(i11 - 64);
            }
        }

        /* renamed from: b */
        public int m12302b(int i11) {
            a aVar = this.f9366b;
            return aVar == null ? i11 >= 64 ? Long.bitCount(this.f9365a) : Long.bitCount(this.f9365a & ((1 << i11) - 1)) : i11 < 64 ? Long.bitCount(this.f9365a & ((1 << i11) - 1)) : aVar.m12302b(i11 - 64) + Long.bitCount(this.f9365a);
        }

        /* renamed from: c */
        public final void m12303c() {
            if (this.f9366b == null) {
                this.f9366b = new a();
            }
        }

        /* renamed from: d */
        public boolean m12304d(int i11) {
            if (i11 < 64) {
                return (this.f9365a & (1 << i11)) != 0;
            }
            m12303c();
            return this.f9366b.m12304d(i11 - 64);
        }

        /* renamed from: e */
        public void m12305e(int i11, boolean z11) {
            if (i11 >= 64) {
                m12303c();
                this.f9366b.m12305e(i11 - 64, z11);
                return;
            }
            long j11 = this.f9365a;
            boolean z12 = (Long.MIN_VALUE & j11) != 0;
            long j12 = (1 << i11) - 1;
            this.f9365a = ((j11 & (~j12)) << 1) | (j11 & j12);
            if (z11) {
                m12308h(i11);
            } else {
                m12301a(i11);
            }
            if (z12 || this.f9366b != null) {
                m12303c();
                this.f9366b.m12305e(0, z12);
            }
        }

        /* renamed from: f */
        public boolean m12306f(int i11) {
            if (i11 >= 64) {
                m12303c();
                return this.f9366b.m12306f(i11 - 64);
            }
            long j11 = 1 << i11;
            long j12 = this.f9365a;
            boolean z11 = (j12 & j11) != 0;
            long j13 = j12 & (~j11);
            this.f9365a = j13;
            long j14 = j11 - 1;
            this.f9365a = (j13 & j14) | Long.rotateRight((~j14) & j13, 1);
            a aVar = this.f9366b;
            if (aVar != null) {
                if (aVar.m12304d(0)) {
                    m12308h(63);
                }
                this.f9366b.m12306f(0);
            }
            return z11;
        }

        /* renamed from: g */
        public void m12307g() {
            this.f9365a = 0L;
            a aVar = this.f9366b;
            if (aVar != null) {
                aVar.m12307g();
            }
        }

        /* renamed from: h */
        public void m12308h(int i11) {
            if (i11 < 64) {
                this.f9365a |= 1 << i11;
            } else {
                m12303c();
                this.f9366b.m12308h(i11 - 64);
            }
        }

        public String toString() {
            if (this.f9366b == null) {
                return Long.toBinaryString(this.f9365a);
            }
            return this.f9366b.toString() + "xx" + Long.toBinaryString(this.f9365a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.f$b */
    public interface b {
        /* renamed from: a */
        View mo11944a(int i11);

        /* renamed from: b */
        void mo11945b(View view);

        /* renamed from: c */
        int mo11946c();

        /* renamed from: d */
        RecyclerView.AbstractC2584z mo11947d(View view);

        /* renamed from: e */
        void mo11948e(int i11);

        /* renamed from: f */
        void mo11949f(View view, int i11);

        /* renamed from: g */
        void mo11950g();

        /* renamed from: h */
        int mo11951h(View view);

        /* renamed from: i */
        void mo11952i(View view);

        /* renamed from: j */
        void mo11953j(int i11);

        /* renamed from: k */
        void mo11954k(View view, int i11, ViewGroup.LayoutParams layoutParams);
    }

    public C2599f(b bVar) {
        this.f9362a = bVar;
    }

    /* renamed from: a */
    public void m12281a(View view, int i11, boolean z11) {
        int iMo11946c = i11 < 0 ? this.f9362a.mo11946c() : m12288h(i11);
        this.f9363b.m12305e(iMo11946c, z11);
        if (z11) {
            m12292l(view);
        }
        this.f9362a.mo11949f(view, iMo11946c);
    }

    /* renamed from: b */
    public void m12282b(View view, boolean z11) {
        m12281a(view, -1, z11);
    }

    /* renamed from: c */
    public void m12283c(View view, int i11, ViewGroup.LayoutParams layoutParams, boolean z11) {
        int iMo11946c = i11 < 0 ? this.f9362a.mo11946c() : m12288h(i11);
        this.f9363b.m12305e(iMo11946c, z11);
        if (z11) {
            m12292l(view);
        }
        this.f9362a.mo11954k(view, iMo11946c, layoutParams);
    }

    /* renamed from: d */
    public void m12284d(int i11) {
        int iM12288h = m12288h(i11);
        this.f9363b.m12306f(iM12288h);
        this.f9362a.mo11948e(iM12288h);
    }

    /* renamed from: e */
    public View m12285e(int i11) {
        int size = this.f9364c.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) this.f9364c.get(i12);
            RecyclerView.AbstractC2584z abstractC2584zMo11947d = this.f9362a.mo11947d(view);
            if (abstractC2584zMo11947d.m12114n() == i11 && !abstractC2584zMo11947d.m12122v() && !abstractC2584zMo11947d.m12124x()) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: f */
    public View m12286f(int i11) {
        return this.f9362a.mo11944a(m12288h(i11));
    }

    /* renamed from: g */
    public int m12287g() {
        return this.f9362a.mo11946c() - this.f9364c.size();
    }

    /* renamed from: h */
    public final int m12288h(int i11) {
        if (i11 < 0) {
            return -1;
        }
        int iMo11946c = this.f9362a.mo11946c();
        int i12 = i11;
        while (i12 < iMo11946c) {
            int iM12302b = i11 - (i12 - this.f9363b.m12302b(i12));
            if (iM12302b == 0) {
                while (this.f9363b.m12304d(i12)) {
                    i12++;
                }
                return i12;
            }
            i12 += iM12302b;
        }
        return -1;
    }

    /* renamed from: i */
    public View m12289i(int i11) {
        return this.f9362a.mo11944a(i11);
    }

    /* renamed from: j */
    public int m12290j() {
        return this.f9362a.mo11946c();
    }

    /* renamed from: k */
    public void m12291k(View view) {
        int iMo11951h = this.f9362a.mo11951h(view);
        if (iMo11951h >= 0) {
            this.f9363b.m12308h(iMo11951h);
            m12292l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* renamed from: l */
    public final void m12292l(View view) {
        this.f9364c.add(view);
        this.f9362a.mo11945b(view);
    }

    /* renamed from: m */
    public int m12293m(View view) {
        int iMo11951h = this.f9362a.mo11951h(view);
        if (iMo11951h == -1 || this.f9363b.m12304d(iMo11951h)) {
            return -1;
        }
        return iMo11951h - this.f9363b.m12302b(iMo11951h);
    }

    /* renamed from: n */
    public boolean m12294n(View view) {
        return this.f9364c.contains(view);
    }

    /* renamed from: o */
    public void m12295o() {
        this.f9363b.m12307g();
        for (int size = this.f9364c.size() - 1; size >= 0; size--) {
            this.f9362a.mo11952i((View) this.f9364c.get(size));
            this.f9364c.remove(size);
        }
        this.f9362a.mo11950g();
    }

    /* renamed from: p */
    public void m12296p(View view) {
        int iMo11951h = this.f9362a.mo11951h(view);
        if (iMo11951h < 0) {
            return;
        }
        if (this.f9363b.m12306f(iMo11951h)) {
            m12300t(view);
        }
        this.f9362a.mo11953j(iMo11951h);
    }

    /* renamed from: q */
    public void m12297q(int i11) {
        int iM12288h = m12288h(i11);
        View viewMo11944a = this.f9362a.mo11944a(iM12288h);
        if (viewMo11944a == null) {
            return;
        }
        if (this.f9363b.m12306f(iM12288h)) {
            m12300t(viewMo11944a);
        }
        this.f9362a.mo11953j(iM12288h);
    }

    /* renamed from: r */
    public boolean m12298r(View view) {
        int iMo11951h = this.f9362a.mo11951h(view);
        if (iMo11951h == -1) {
            m12300t(view);
            return true;
        }
        if (!this.f9363b.m12304d(iMo11951h)) {
            return false;
        }
        this.f9363b.m12306f(iMo11951h);
        m12300t(view);
        this.f9362a.mo11953j(iMo11951h);
        return true;
    }

    /* renamed from: s */
    public void m12299s(View view) {
        int iMo11951h = this.f9362a.mo11951h(view);
        if (iMo11951h < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f9363b.m12304d(iMo11951h)) {
            this.f9363b.m12301a(iMo11951h);
            m12300t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    /* renamed from: t */
    public final boolean m12300t(View view) {
        if (!this.f9364c.remove(view)) {
            return false;
        }
        this.f9362a.mo11952i(view);
        return true;
    }

    public String toString() {
        return this.f9363b.toString() + ", hidden list:" + this.f9364c.size();
    }
}
