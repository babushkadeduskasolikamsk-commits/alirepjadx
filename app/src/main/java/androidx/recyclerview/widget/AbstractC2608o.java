package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.C2596c;
import androidx.recyclerview.widget.C2597d;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.o */
/* loaded from: classes3.dex */
public abstract class AbstractC2608o extends RecyclerView.Adapter {

    /* renamed from: d */
    public final C2597d f9524d;

    /* renamed from: e */
    public final C2597d.b f9525e;

    /* renamed from: androidx.recyclerview.widget.o$a */
    public class a implements C2597d.b {
        public a() {
        }

        @Override // androidx.recyclerview.widget.C2597d.b
        /* renamed from: a */
        public void mo12279a(List list, List list2) {
            AbstractC2608o.this.m12437L(list, list2);
        }
    }

    public AbstractC2608o(AbstractC2602i.f fVar) {
        a aVar = new a();
        this.f9525e = aVar;
        C2597d c2597d = new C2597d(new C2595b(this), new C2596c.a(fVar).m12272a());
        this.f9524d = c2597d;
        c2597d.m12273a(aVar);
    }

    /* renamed from: J */
    public List m12435J() {
        return this.f9524d.m12274b();
    }

    /* renamed from: K */
    public Object m12436K(int i11) {
        return this.f9524d.m12274b().get(i11);
    }

    /* renamed from: L */
    public void m12437L(List list, List list2) {
    }

    /* renamed from: M */
    public void m12438M(List list) {
        this.f9524d.m12277e(list);
    }

    /* renamed from: N */
    public void m12439N(List list, Runnable runnable) {
        this.f9524d.m12278f(list, runnable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f9524d.m12274b().size();
    }
}
