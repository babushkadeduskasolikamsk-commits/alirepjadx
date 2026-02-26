package p420n1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.utils.C1107f;

/* renamed from: n1.b */
/* loaded from: classes3.dex */
public final class C19292b extends AbstractC19334y {

    /* renamed from: a */
    public final Object f56510a;

    /* renamed from: b */
    public final C1107f f56511b;

    /* renamed from: c */
    public final int f56512c;

    /* renamed from: d */
    public final Size f56513d;

    /* renamed from: e */
    public final Rect f56514e;

    /* renamed from: f */
    public final int f56515f;

    /* renamed from: g */
    public final Matrix f56516g;

    /* renamed from: h */
    public final InterfaceC1071q f56517h;

    public C19292b(Object obj, C1107f c1107f, int i11, Size size, Rect rect, int i12, Matrix matrix, InterfaceC1071q interfaceC1071q) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.f56510a = obj;
        this.f56511b = c1107f;
        this.f56512c = i11;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f56513d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f56514e = rect;
        this.f56515f = i12;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f56516g = matrix;
        if (interfaceC1071q == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f56517h = interfaceC1071q;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: a */
    public InterfaceC1071q mo61959a() {
        return this.f56517h;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: b */
    public Rect mo61960b() {
        return this.f56514e;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: c */
    public Object mo61961c() {
        return this.f56510a;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: d */
    public C1107f mo61962d() {
        return this.f56511b;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: e */
    public int mo61963e() {
        return this.f56512c;
    }

    public boolean equals(Object obj) {
        C1107f c1107f;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC19334y) {
            AbstractC19334y abstractC19334y = (AbstractC19334y) obj;
            if (this.f56510a.equals(abstractC19334y.mo61961c()) && ((c1107f = this.f56511b) != null ? c1107f.equals(abstractC19334y.mo61962d()) : abstractC19334y.mo61962d() == null) && this.f56512c == abstractC19334y.mo61963e() && this.f56513d.equals(abstractC19334y.mo61966h()) && this.f56514e.equals(abstractC19334y.mo61960b()) && this.f56515f == abstractC19334y.mo61964f() && this.f56516g.equals(abstractC19334y.mo61965g()) && this.f56517h.equals(abstractC19334y.mo61959a())) {
                return true;
            }
        }
        return false;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: f */
    public int mo61964f() {
        return this.f56515f;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: g */
    public Matrix mo61965g() {
        return this.f56516g;
    }

    @Override // p420n1.AbstractC19334y
    /* renamed from: h */
    public Size mo61966h() {
        return this.f56513d;
    }

    public int hashCode() {
        int iHashCode = (this.f56510a.hashCode() ^ 1000003) * 1000003;
        C1107f c1107f = this.f56511b;
        return ((((((((((((iHashCode ^ (c1107f == null ? 0 : c1107f.hashCode())) * 1000003) ^ this.f56512c) * 1000003) ^ this.f56513d.hashCode()) * 1000003) ^ this.f56514e.hashCode()) * 1000003) ^ this.f56515f) * 1000003) ^ this.f56516g.hashCode()) * 1000003) ^ this.f56517h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f56510a + ", exif=" + this.f56511b + ", format=" + this.f56512c + ", size=" + this.f56513d + ", cropRect=" + this.f56514e + ", rotationDegrees=" + this.f56515f + ", sensorToBufferTransform=" + this.f56516g + ", cameraCaptureResult=" + this.f56517h + "}";
    }
}
