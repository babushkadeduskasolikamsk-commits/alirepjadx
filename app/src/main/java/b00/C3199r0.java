package b00;

import java.lang.ref.WeakReference;

/* renamed from: b00.r0 */
/* loaded from: classes5.dex */
public final class C3199r0 extends AbstractC3172k1 {

    /* renamed from: a */
    public final WeakReference f11531a;

    public C3199r0(C3203s0 c3203s0) {
        this.f11531a = new WeakReference(c3203s0);
    }

    @Override // b00.AbstractC3172k1
    /* renamed from: a */
    public final void mo14742a() {
        C3203s0 c3203s0 = (C3203s0) this.f11531a.get();
        if (c3203s0 == null) {
            return;
        }
        c3203s0.m14829t();
    }
}
