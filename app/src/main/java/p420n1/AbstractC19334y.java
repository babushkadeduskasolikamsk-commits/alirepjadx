package p420n1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.C1107f;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.AbstractC1614i;

/* renamed from: n1.y */
/* loaded from: classes3.dex */
public abstract class AbstractC19334y {
    /* renamed from: j */
    public static AbstractC19334y m62052j(Bitmap bitmap, C1107f c1107f, Rect rect, int i11, Matrix matrix, InterfaceC1071q interfaceC1071q) {
        return new C19292b(bitmap, c1107f, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i11, matrix, interfaceC1071q);
    }

    /* renamed from: k */
    public static AbstractC19334y m62053k(InterfaceC1197x0 interfaceC1197x0, C1107f c1107f, Rect rect, int i11, Matrix matrix, InterfaceC1071q interfaceC1071q) {
        return m62054l(interfaceC1197x0, c1107f, new Size(interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q()), rect, i11, matrix, interfaceC1071q);
    }

    /* renamed from: l */
    public static AbstractC19334y m62054l(InterfaceC1197x0 interfaceC1197x0, C1107f c1107f, Size size, Rect rect, int i11, Matrix matrix, InterfaceC1071q interfaceC1071q) {
        if (ImageUtil.m4574i(interfaceC1197x0.getFormat())) {
            AbstractC1614i.m7169h(c1107f, "JPEG image must have Exif.");
        }
        return new C19292b(interfaceC1197x0, c1107f, interfaceC1197x0.getFormat(), size, rect, i11, matrix, interfaceC1071q);
    }

    /* renamed from: m */
    public static AbstractC19334y m62055m(byte[] bArr, C1107f c1107f, int i11, Size size, Rect rect, int i12, Matrix matrix, InterfaceC1071q interfaceC1071q) {
        return new C19292b(bArr, c1107f, i11, size, rect, i12, matrix, interfaceC1071q);
    }

    /* renamed from: a */
    public abstract InterfaceC1071q mo61959a();

    /* renamed from: b */
    public abstract Rect mo61960b();

    /* renamed from: c */
    public abstract Object mo61961c();

    /* renamed from: d */
    public abstract C1107f mo61962d();

    /* renamed from: e */
    public abstract int mo61963e();

    /* renamed from: f */
    public abstract int mo61964f();

    /* renamed from: g */
    public abstract Matrix mo61965g();

    /* renamed from: h */
    public abstract Size mo61966h();

    /* renamed from: i */
    public boolean m62056i() {
        return AbstractC1117p.m4412h(mo61960b(), mo61966h());
    }
}
