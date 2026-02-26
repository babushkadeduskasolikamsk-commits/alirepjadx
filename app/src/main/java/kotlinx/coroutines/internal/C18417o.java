package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: kotlinx.coroutines.internal.o */
/* loaded from: classes3.dex */
public class C18417o {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53631a = AtomicReferenceFieldUpdater.newUpdater(C18417o.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public C18417o(boolean z11) {
        this._cur$volatile = new C18419p(8, z11);
    }

    /* renamed from: a */
    public final boolean m59072a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53631a;
        while (true) {
            C18419p c18419p = (C18419p) atomicReferenceFieldUpdater.get(this);
            int iM59078a = c18419p.m59078a(obj);
            if (iM59078a == 0) {
                return true;
            }
            if (iM59078a == 1) {
                AbstractC1425a.m5639a(f53631a, this, c18419p, c18419p.m59087l());
            } else if (iM59078a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final void m59073b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53631a;
        while (true) {
            C18419p c18419p = (C18419p) atomicReferenceFieldUpdater.get(this);
            if (c18419p.m59081d()) {
                return;
            } else {
                AbstractC1425a.m5639a(f53631a, this, c18419p, c18419p.m59087l());
            }
        }
    }

    /* renamed from: c */
    public final int m59074c() {
        return ((C18419p) f53631a.get(this)).m59084g();
    }

    /* renamed from: e */
    public final Object m59075e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53631a;
        while (true) {
            C18419p c18419p = (C18419p) atomicReferenceFieldUpdater.get(this);
            Object objM59088m = c18419p.m59088m();
            if (objM59088m != C18419p.f53635h) {
                return objM59088m;
            }
            AbstractC1425a.m5639a(f53631a, this, c18419p, c18419p.m59087l());
        }
    }
}
