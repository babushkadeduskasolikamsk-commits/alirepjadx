package androidx.camera.core.processing;

import androidx.camera.core.processing.SurfaceProcessorNode;
import java.util.List;
import p420n1.C19311k0;

/* renamed from: androidx.camera.core.processing.a */
/* loaded from: classes3.dex */
public final class C1164a extends SurfaceProcessorNode.AbstractC1163b {

    /* renamed from: a */
    public final C19311k0 f4035a;

    /* renamed from: b */
    public final List f4036b;

    public C1164a(C19311k0 c19311k0, List list) {
        if (c19311k0 == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f4035a = c19311k0;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f4036b = list;
    }

    @Override // androidx.camera.core.processing.SurfaceProcessorNode.AbstractC1163b
    /* renamed from: a */
    public List mo4630a() {
        return this.f4036b;
    }

    @Override // androidx.camera.core.processing.SurfaceProcessorNode.AbstractC1163b
    /* renamed from: b */
    public C19311k0 mo4631b() {
        return this.f4035a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceProcessorNode.AbstractC1163b) {
            SurfaceProcessorNode.AbstractC1163b abstractC1163b = (SurfaceProcessorNode.AbstractC1163b) obj;
            if (this.f4035a.equals(abstractC1163b.mo4631b()) && this.f4036b.equals(abstractC1163b.mo4630a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4035a.hashCode() ^ 1000003) * 1000003) ^ this.f4036b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f4035a + ", outConfigs=" + this.f4036b + "}";
    }
}
