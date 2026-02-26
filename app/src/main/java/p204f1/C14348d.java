package p204f1;

import androidx.camera.core.ImageCapture;
import p204f1.C14340a0;
import p420n1.AbstractC19334y;

/* renamed from: f1.d */
/* loaded from: classes3.dex */
public final class C14348d extends C14340a0.a {

    /* renamed from: a */
    public final AbstractC19334y f42463a;

    /* renamed from: b */
    public final ImageCapture.C0941g f42464b;

    public C14348d(AbstractC19334y abstractC19334y, ImageCapture.C0941g c0941g) {
        if (abstractC19334y == null) {
            throw new NullPointerException("Null packet");
        }
        this.f42463a = abstractC19334y;
        if (c0941g == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f42464b = c0941g;
    }

    @Override // p204f1.C14340a0.a
    /* renamed from: a */
    public ImageCapture.C0941g mo50588a() {
        return this.f42464b;
    }

    @Override // p204f1.C14340a0.a
    /* renamed from: b */
    public AbstractC19334y mo50589b() {
        return this.f42463a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C14340a0.a) {
            C14340a0.a aVar = (C14340a0.a) obj;
            if (this.f42463a.equals(aVar.mo50589b()) && this.f42464b.equals(aVar.mo50588a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f42463a.hashCode() ^ 1000003) * 1000003) ^ this.f42464b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f42463a + ", outputFileOptions=" + this.f42464b + "}";
    }
}
