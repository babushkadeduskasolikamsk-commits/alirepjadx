package p285i1;

import androidx.camera.core.InterfaceC0977e2;

/* renamed from: i1.e */
/* loaded from: classes3.dex */
public abstract class AbstractC15241e implements InterfaceC0977e2 {
    /* renamed from: e */
    public static InterfaceC0977e2 m53109e(float f11, float f12, float f13, float f14) {
        return new C15237a(f11, f12, f13, f14);
    }

    /* renamed from: f */
    public static InterfaceC0977e2 m53110f(InterfaceC0977e2 interfaceC0977e2) {
        return new C15237a(interfaceC0977e2.mo3184d(), interfaceC0977e2.mo3181a(), interfaceC0977e2.mo3183c(), interfaceC0977e2.mo3182b());
    }

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: a */
    public abstract float mo3181a();

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: b */
    public abstract float mo3182b();

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: c */
    public abstract float mo3183c();

    @Override // androidx.camera.core.InterfaceC0977e2
    /* renamed from: d */
    public abstract float mo3184d();
}
