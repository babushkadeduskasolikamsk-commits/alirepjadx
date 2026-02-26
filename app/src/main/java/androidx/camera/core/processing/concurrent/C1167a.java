package androidx.camera.core.processing.concurrent;

import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode;
import java.util.List;
import p420n1.C19311k0;

/* renamed from: androidx.camera.core.processing.concurrent.a */
/* loaded from: classes3.dex */
public final class C1167a extends DualSurfaceProcessorNode.AbstractC1166b {

    /* renamed from: a */
    public final C19311k0 f4044a;

    /* renamed from: b */
    public final C19311k0 f4045b;

    /* renamed from: c */
    public final List f4046c;

    public C1167a(C19311k0 c19311k0, C19311k0 c19311k02, List list) {
        if (c19311k0 == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f4044a = c19311k0;
        if (c19311k02 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f4045b = c19311k02;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f4046c = list;
    }

    @Override // androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode.AbstractC1166b
    /* renamed from: a */
    public List mo4642a() {
        return this.f4046c;
    }

    @Override // androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode.AbstractC1166b
    /* renamed from: b */
    public C19311k0 mo4643b() {
        return this.f4044a;
    }

    @Override // androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode.AbstractC1166b
    /* renamed from: c */
    public C19311k0 mo4644c() {
        return this.f4045b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof DualSurfaceProcessorNode.AbstractC1166b) {
            DualSurfaceProcessorNode.AbstractC1166b abstractC1166b = (DualSurfaceProcessorNode.AbstractC1166b) obj;
            if (this.f4044a.equals(abstractC1166b.mo4643b()) && this.f4045b.equals(abstractC1166b.mo4644c()) && this.f4046c.equals(abstractC1166b.mo4642a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f4044a.hashCode() ^ 1000003) * 1000003) ^ this.f4045b.hashCode()) * 1000003) ^ this.f4046c.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f4044a + ", secondarySurfaceEdge=" + this.f4045b + ", outConfigs=" + this.f4046c + "}";
    }
}
