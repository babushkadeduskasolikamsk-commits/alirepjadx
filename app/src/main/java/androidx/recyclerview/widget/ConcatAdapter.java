package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class ConcatAdapter extends RecyclerView.Adapter {

    /* renamed from: d */
    public final C2600g f9014d;

    public static final class Config {

        /* renamed from: c */
        public static final Config f9015c = new Config(true, StableIdMode.NO_STABLE_IDS);

        /* renamed from: a */
        public final boolean f9016a;

        /* renamed from: b */
        public final StableIdMode f9017b;

        public enum StableIdMode {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        public Config(boolean z11, StableIdMode stableIdMode) {
            this.f9016a = z11;
            this.f9017b = stableIdMode;
        }
    }

    public ConcatAdapter(RecyclerView.Adapter... adapterArr) {
        this(Config.f9015c, adapterArr);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: A */
    public void mo11667A(RecyclerView recyclerView) {
        this.f9014d.m12337y(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: B */
    public boolean mo11668B(RecyclerView.AbstractC2584z abstractC2584z) {
        return this.f9014d.m12338z(abstractC2584z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: C */
    public void mo11669C(RecyclerView.AbstractC2584z abstractC2584z) {
        this.f9014d.m12309A(abstractC2584z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: D */
    public void mo11670D(RecyclerView.AbstractC2584z abstractC2584z) {
        this.f9014d.m12310B(abstractC2584z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E */
    public void mo11671E(RecyclerView.AbstractC2584z abstractC2584z) {
        this.f9014d.m12311C(abstractC2584z);
    }

    /* renamed from: J */
    public boolean m11672J(RecyclerView.Adapter adapter) {
        return this.f9014d.m12320h(adapter);
    }

    /* renamed from: K */
    public void m11673K(RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        super.mo11115H(stateRestorationPolicy);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: f */
    public int mo11674f(RecyclerView.Adapter adapter, RecyclerView.AbstractC2584z abstractC2584z, int i11) {
        return this.f9014d.m12328p(adapter, abstractC2584z, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f9014d.m12329q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: h */
    public long mo11123h(int i11) {
        return this.f9014d.m12326n(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: i */
    public int mo11317i(int i11) {
        return this.f9014d.m12327o(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w */
    public void mo11675w(RecyclerView recyclerView) {
        this.f9014d.m12334v(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x */
    public void mo11318x(RecyclerView.AbstractC2584z abstractC2584z, int i11) {
        this.f9014d.m12335w(abstractC2584z, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z */
    public RecyclerView.AbstractC2584z mo11319z(ViewGroup viewGroup, int i11) {
        return this.f9014d.m12336x(viewGroup, i11);
    }

    public ConcatAdapter(Config config, RecyclerView.Adapter... adapterArr) {
        this(config, Arrays.asList(adapterArr));
    }

    public ConcatAdapter(Config config, List list) {
        this.f9014d = new C2600g(this, config);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m11672J((RecyclerView.Adapter) it.next());
        }
        super.m11879G(this.f9014d.m12331s());
    }
}
