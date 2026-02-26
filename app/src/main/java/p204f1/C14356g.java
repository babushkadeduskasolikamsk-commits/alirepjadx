package p204f1;

import androidx.camera.core.ImageCaptureException;
import p204f1.C14393y0;

/* renamed from: f1.g */
/* loaded from: classes3.dex */
public final class C14356g extends C14393y0.b {

    /* renamed from: a */
    public final int f42478a;

    /* renamed from: b */
    public final ImageCaptureException f42479b;

    public C14356g(int i11, ImageCaptureException imageCaptureException) {
        this.f42478a = i11;
        if (imageCaptureException == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f42479b = imageCaptureException;
    }

    @Override // p204f1.C14393y0.b
    /* renamed from: a */
    public ImageCaptureException mo50643a() {
        return this.f42479b;
    }

    @Override // p204f1.C14393y0.b
    /* renamed from: b */
    public int mo50644b() {
        return this.f42478a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C14393y0.b) {
            C14393y0.b bVar = (C14393y0.b) obj;
            if (this.f42478a == bVar.mo50644b() && this.f42479b.equals(bVar.mo50643a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f42478a ^ 1000003) * 1000003) ^ this.f42479b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f42478a + ", imageCaptureException=" + this.f42479b + "}";
    }
}
