package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.core.util.AbstractC1614i;
import androidx.recyclerview.widget.InterfaceC2594a0;
import androidx.recyclerview.widget.InterfaceC2618y;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.q */
/* loaded from: classes3.dex */
public class C2610q {

    /* renamed from: a */
    public final InterfaceC2594a0.c f9527a;

    /* renamed from: b */
    public final InterfaceC2618y.d f9528b;

    /* renamed from: c */
    public final RecyclerView.Adapter f9529c;

    /* renamed from: d */
    public final b f9530d;

    /* renamed from: e */
    public int f9531e;

    /* renamed from: f */
    public RecyclerView.AbstractC2567i f9532f = new a();

    /* renamed from: androidx.recyclerview.widget.q$a */
    public class a extends RecyclerView.AbstractC2567i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: a */
        public void mo11972a() {
            C2610q c2610q = C2610q.this;
            c2610q.f9531e = c2610q.f9529c.mo11122g();
            C2610q c2610q2 = C2610q.this;
            c2610q2.f9530d.mo12317e(c2610q2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: b */
        public void mo11973b(int i11, int i12) {
            C2610q c2610q = C2610q.this;
            c2610q.f9530d.mo12313a(c2610q, i11, i12, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: c */
        public void mo11974c(int i11, int i12, Object obj) {
            C2610q c2610q = C2610q.this;
            c2610q.f9530d.mo12313a(c2610q, i11, i12, obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: d */
        public void mo11124d(int i11, int i12) {
            C2610q c2610q = C2610q.this;
            c2610q.f9531e += i12;
            c2610q.f9530d.mo12314b(c2610q, i11, i12);
            C2610q c2610q2 = C2610q.this;
            if (c2610q2.f9531e <= 0 || c2610q2.f9529c.m11884j() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                return;
            }
            C2610q c2610q3 = C2610q.this;
            c2610q3.f9530d.mo12316d(c2610q3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: e */
        public void mo11975e(int i11, int i12, int i13) {
            AbstractC1614i.m7163b(i13 == 1, "moving more than 1 item is not supported in RecyclerView");
            C2610q c2610q = C2610q.this;
            c2610q.f9530d.mo12315c(c2610q, i11, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: f */
        public void mo11976f(int i11, int i12) {
            C2610q c2610q = C2610q.this;
            c2610q.f9531e -= i12;
            c2610q.f9530d.mo12318f(c2610q, i11, i12);
            C2610q c2610q2 = C2610q.this;
            if (c2610q2.f9531e >= 1 || c2610q2.f9529c.m11884j() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY) {
                return;
            }
            C2610q c2610q3 = C2610q.this;
            c2610q3.f9530d.mo12316d(c2610q3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: g */
        public void mo11977g() {
            C2610q c2610q = C2610q.this;
            c2610q.f9530d.mo12316d(c2610q);
        }
    }

    /* renamed from: androidx.recyclerview.widget.q$b */
    public interface b {
        /* renamed from: a */
        void mo12313a(C2610q c2610q, int i11, int i12, Object obj);

        /* renamed from: b */
        void mo12314b(C2610q c2610q, int i11, int i12);

        /* renamed from: c */
        void mo12315c(C2610q c2610q, int i11, int i12);

        /* renamed from: d */
        void mo12316d(C2610q c2610q);

        /* renamed from: e */
        void mo12317e(C2610q c2610q);

        /* renamed from: f */
        void mo12318f(C2610q c2610q, int i11, int i12);
    }

    public C2610q(RecyclerView.Adapter adapter, b bVar, InterfaceC2594a0 interfaceC2594a0, InterfaceC2618y.d dVar) {
        this.f9529c = adapter;
        this.f9530d = bVar;
        this.f9527a = interfaceC2594a0.mo12265b(this);
        this.f9528b = dVar;
        this.f9531e = adapter.mo11122g();
        adapter.mo11878F(this.f9532f);
    }

    /* renamed from: a */
    public int m12440a() {
        return this.f9531e;
    }

    /* renamed from: b */
    public long m12441b(int i11) {
        return this.f9528b.mo12512a(this.f9529c.mo11123h(i11));
    }

    /* renamed from: c */
    public int m12442c(int i11) {
        return this.f9527a.mo12268b(this.f9529c.mo11317i(i11));
    }

    /* renamed from: d */
    public void m12443d(RecyclerView.AbstractC2584z abstractC2584z, int i11) {
        this.f9529c.m11881c(abstractC2584z, i11);
    }

    /* renamed from: e */
    public RecyclerView.AbstractC2584z m12444e(ViewGroup viewGroup, int i11) {
        return this.f9529c.mo11319z(viewGroup, this.f9527a.mo12267a(i11));
    }
}
