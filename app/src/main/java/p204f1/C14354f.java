package p204f1;

import androidx.camera.core.InterfaceC1197x0;
import p204f1.C14373o0;

/* renamed from: f1.f */
/* loaded from: classes3.dex */
public final class C14354f extends C14373o0.b {

    /* renamed from: a */
    public final C14375p0 f42476a;

    /* renamed from: b */
    public final InterfaceC1197x0 f42477b;

    public C14354f(C14375p0 c14375p0, InterfaceC1197x0 interfaceC1197x0) {
        if (c14375p0 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f42476a = c14375p0;
        if (interfaceC1197x0 == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f42477b = interfaceC1197x0;
    }

    @Override // p204f1.C14373o0.b
    /* renamed from: a */
    public InterfaceC1197x0 mo50634a() {
        return this.f42477b;
    }

    @Override // p204f1.C14373o0.b
    /* renamed from: b */
    public C14375p0 mo50635b() {
        return this.f42476a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C14373o0.b) {
            C14373o0.b bVar = (C14373o0.b) obj;
            if (this.f42476a.equals(bVar.mo50635b()) && this.f42477b.equals(bVar.mo50634a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f42476a.hashCode() ^ 1000003) * 1000003) ^ this.f42477b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f42476a + ", imageProxy=" + this.f42477b + "}";
    }
}
