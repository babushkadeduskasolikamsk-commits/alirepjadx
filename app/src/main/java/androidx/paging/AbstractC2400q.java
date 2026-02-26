package androidx.paging;

import android.view.ViewGroup;
import androidx.paging.AbstractC2397p;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.q */
/* loaded from: classes3.dex */
public abstract class AbstractC2400q extends RecyclerView.Adapter {

    /* renamed from: d */
    public AbstractC2397p f8589d = new AbstractC2397p.c(false);

    /* renamed from: J */
    public boolean m11312J(AbstractC2397p loadState) {
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        return (loadState instanceof AbstractC2397p.b) || (loadState instanceof AbstractC2397p.a);
    }

    /* renamed from: K */
    public int m11313K(AbstractC2397p loadState) {
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        return 0;
    }

    /* renamed from: L */
    public abstract void mo11314L(RecyclerView.AbstractC2584z abstractC2584z, AbstractC2397p abstractC2397p);

    /* renamed from: M */
    public abstract RecyclerView.AbstractC2584z mo11315M(ViewGroup viewGroup, AbstractC2397p abstractC2397p);

    /* renamed from: N */
    public final void m11316N(AbstractC2397p loadState) {
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        if (Intrinsics.areEqual(this.f8589d, loadState)) {
            return;
        }
        boolean zM11312J = m11312J(this.f8589d);
        boolean zM11312J2 = m11312J(loadState);
        if (zM11312J && !zM11312J2) {
            m11896v(0);
        } else if (zM11312J2 && !zM11312J) {
            m11890p(0);
        } else if (zM11312J && zM11312J2) {
            m11888n(0);
        }
        this.f8589d = loadState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public final int mo11122g() {
        return m11312J(this.f8589d) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: i */
    public final int mo11317i(int i11) {
        return m11313K(this.f8589d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x */
    public final void mo11318x(RecyclerView.AbstractC2584z holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        mo11314L(holder, this.f8589d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z */
    public final RecyclerView.AbstractC2584z mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return mo11315M(parent, this.f8589d);
    }
}
