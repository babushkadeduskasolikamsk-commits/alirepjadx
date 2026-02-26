package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* renamed from: androidx.camera.core.r1 */
/* loaded from: classes3.dex */
public final class C1179r1 extends AbstractC1199y {

    /* renamed from: d */
    public final Object f4075d;

    /* renamed from: e */
    public final InterfaceC1182s0 f4076e;

    /* renamed from: f */
    public Rect f4077f;

    /* renamed from: g */
    public final int f4078g;

    /* renamed from: h */
    public final int f4079h;

    public C1179r1(InterfaceC1197x0 interfaceC1197x0, InterfaceC1182s0 interfaceC1182s0) {
        this(interfaceC1197x0, null, interfaceC1182s0);
    }

    @Override // androidx.camera.core.AbstractC1199y, androidx.camera.core.InterfaceC1197x0
    /* renamed from: A1 */
    public InterfaceC1182s0 mo3780A1() {
        return this.f4076e;
    }

    @Override // androidx.camera.core.AbstractC1199y, androidx.camera.core.InterfaceC1197x0
    /* renamed from: p0 */
    public void mo3783p0(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, mo3785r(), mo3784q())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f4075d) {
            this.f4077f = rect;
        }
    }

    @Override // androidx.camera.core.AbstractC1199y, androidx.camera.core.InterfaceC1197x0
    /* renamed from: q */
    public int mo3784q() {
        return this.f4079h;
    }

    @Override // androidx.camera.core.AbstractC1199y, androidx.camera.core.InterfaceC1197x0
    /* renamed from: r */
    public int mo3785r() {
        return this.f4078g;
    }

    public C1179r1(InterfaceC1197x0 interfaceC1197x0, Size size, InterfaceC1182s0 interfaceC1182s0) {
        super(interfaceC1197x0);
        this.f4075d = new Object();
        if (size == null) {
            this.f4078g = super.mo3785r();
            this.f4079h = super.mo3784q();
        } else {
            this.f4078g = size.getWidth();
            this.f4079h = size.getHeight();
        }
        this.f4076e = interfaceC1182s0;
    }
}
