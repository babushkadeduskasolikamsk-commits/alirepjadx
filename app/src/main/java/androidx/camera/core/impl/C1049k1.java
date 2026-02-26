package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import p254h1.AbstractC15002n;

/* renamed from: androidx.camera.core.impl.k1 */
/* loaded from: classes3.dex */
public final class C1049k1 extends DeferrableSurface {

    /* renamed from: o */
    public final Surface f3743o;

    public C1049k1(Surface surface, Size size, int i11) {
        super(size, i11);
        this.f3743o = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    /* renamed from: o */
    public InterfaceFutureC11769o mo3721o() {
        return AbstractC15002n.m52420p(this.f3743o);
    }

    public C1049k1(Surface surface) {
        this.f3743o = surface;
    }
}
