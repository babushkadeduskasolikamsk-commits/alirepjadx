package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.camera.core.s1 */
/* loaded from: classes3.dex */
public final class C1183s1 extends AbstractC1199y {

    /* renamed from: d */
    public final AtomicBoolean f4101d;

    public C1183s1(InterfaceC1197x0 interfaceC1197x0) {
        super(interfaceC1197x0);
        this.f4101d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.AbstractC1199y, androidx.camera.core.InterfaceC1197x0, java.lang.AutoCloseable
    public void close() {
        if (this.f4101d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
