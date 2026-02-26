package p204f1;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: f1.h */
/* loaded from: classes3.dex */
public final class C14358h extends AbstractC14353e1 {

    /* renamed from: b */
    public final Executor f42481b;

    /* renamed from: c */
    public final ImageCapture.InterfaceC0940f f42482c;

    /* renamed from: d */
    public final ImageCapture.C0941g f42483d;

    /* renamed from: e */
    public final Rect f42484e;

    /* renamed from: f */
    public final Matrix f42485f;

    /* renamed from: g */
    public final int f42486g;

    /* renamed from: h */
    public final int f42487h;

    /* renamed from: i */
    public final int f42488i;

    /* renamed from: j */
    public final List f42489j;

    public C14358h(Executor executor, ImageCapture.AbstractC0939e abstractC0939e, ImageCapture.InterfaceC0940f interfaceC0940f, ImageCapture.C0941g c0941g, Rect rect, Matrix matrix, int i11, int i12, int i13, List list) {
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.f42481b = executor;
        this.f42482c = interfaceC0940f;
        this.f42483d = c0941g;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f42484e = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f42485f = matrix;
        this.f42486g = i11;
        this.f42487h = i12;
        this.f42488i = i13;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.f42489j = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC14353e1) {
            AbstractC14353e1 abstractC14353e1 = (AbstractC14353e1) obj;
            if (this.f42481b.equals(abstractC14353e1.mo50618g())) {
                abstractC14353e1.mo50621j();
                ImageCapture.InterfaceC0940f interfaceC0940f = this.f42482c;
                if (interfaceC0940f != null ? interfaceC0940f.equals(abstractC14353e1.mo50623l()) : abstractC14353e1.mo50623l() == null) {
                    ImageCapture.C0941g c0941g = this.f42483d;
                    if (c0941g != null ? c0941g.equals(abstractC14353e1.mo50624m()) : abstractC14353e1.mo50624m() == null) {
                        if (this.f42484e.equals(abstractC14353e1.mo50620i()) && this.f42485f.equals(abstractC14353e1.mo50626o()) && this.f42486g == abstractC14353e1.mo50625n() && this.f42487h == abstractC14353e1.mo50622k() && this.f42488i == abstractC14353e1.mo50619h() && this.f42489j.equals(abstractC14353e1.mo50627p())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: g */
    public Executor mo50618g() {
        return this.f42481b;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: h */
    public int mo50619h() {
        return this.f42488i;
    }

    public int hashCode() {
        int iHashCode = (this.f42481b.hashCode() ^ 1000003) * (-721379959);
        ImageCapture.InterfaceC0940f interfaceC0940f = this.f42482c;
        int iHashCode2 = (iHashCode ^ (interfaceC0940f == null ? 0 : interfaceC0940f.hashCode())) * 1000003;
        ImageCapture.C0941g c0941g = this.f42483d;
        return ((((((((((((iHashCode2 ^ (c0941g != null ? c0941g.hashCode() : 0)) * 1000003) ^ this.f42484e.hashCode()) * 1000003) ^ this.f42485f.hashCode()) * 1000003) ^ this.f42486g) * 1000003) ^ this.f42487h) * 1000003) ^ this.f42488i) * 1000003) ^ this.f42489j.hashCode();
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: i */
    public Rect mo50620i() {
        return this.f42484e;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: j */
    public ImageCapture.AbstractC0939e mo50621j() {
        return null;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: k */
    public int mo50622k() {
        return this.f42487h;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: l */
    public ImageCapture.InterfaceC0940f mo50623l() {
        return this.f42482c;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: m */
    public ImageCapture.C0941g mo50624m() {
        return this.f42483d;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: n */
    public int mo50625n() {
        return this.f42486g;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: o */
    public Matrix mo50626o() {
        return this.f42485f;
    }

    @Override // p204f1.AbstractC14353e1
    /* renamed from: p */
    public List mo50627p() {
        return this.f42489j;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f42481b + ", inMemoryCallback=" + ((Object) null) + ", onDiskCallback=" + this.f42482c + ", outputFileOptions=" + this.f42483d + ", cropRect=" + this.f42484e + ", sensorToBufferTransform=" + this.f42485f + ", rotationDegrees=" + this.f42486g + ", jpegQuality=" + this.f42487h + ", captureMode=" + this.f42488i + ", sessionConfigCameraCaptureCallbacks=" + this.f42489j + "}";
    }
}
