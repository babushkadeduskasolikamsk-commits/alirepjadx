package androidx.camera.core;

import androidx.camera.core.SurfaceOutput;

/* renamed from: androidx.camera.core.i */
/* loaded from: classes3.dex */
public final class C0987i extends SurfaceOutput.Event {

    /* renamed from: a */
    public final int f3527a;

    /* renamed from: b */
    public final SurfaceOutput f3528b;

    public C0987i(int i11, SurfaceOutput surfaceOutput) {
        this.f3527a = i11;
        if (surfaceOutput == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f3528b = surfaceOutput;
    }

    @Override // androidx.camera.core.SurfaceOutput.Event
    /* renamed from: a */
    public int mo3685a() {
        return this.f3527a;
    }

    @Override // androidx.camera.core.SurfaceOutput.Event
    /* renamed from: b */
    public SurfaceOutput mo3686b() {
        return this.f3528b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceOutput.Event) {
            SurfaceOutput.Event event = (SurfaceOutput.Event) obj;
            if (this.f3527a == event.mo3685a() && this.f3528b.equals(event.mo3686b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3527a ^ 1000003) * 1000003) ^ this.f3528b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f3527a + ", surfaceOutput=" + this.f3528b + "}";
    }
}
