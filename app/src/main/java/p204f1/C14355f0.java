package p204f1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.C1107f;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.AbstractC1614i;
import java.io.IOException;
import p204f1.C14373o0;
import p285i1.C15238b;
import p420n1.AbstractC19334y;
import p420n1.InterfaceC19333x;

/* renamed from: f1.f0 */
/* loaded from: classes3.dex */
public final class C14355f0 implements InterfaceC19333x {
    /* renamed from: b */
    public static AbstractC19334y m50636b(C14375p0 c14375p0, C1107f c1107f, InterfaceC1197x0 interfaceC1197x0) {
        return AbstractC19334y.m62053k(interfaceC1197x0, c1107f, c14375p0.m50671b(), c14375p0.m50675f(), c14375p0.m50676g(), m50638d(interfaceC1197x0));
    }

    /* renamed from: c */
    public static AbstractC19334y m50637c(C14375p0 c14375p0, C1107f c1107f, InterfaceC1197x0 interfaceC1197x0) {
        Size size = new Size(interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q());
        int iM50675f = c14375p0.m50675f() - c1107f.m4363s();
        Size sizeM50639e = m50639e(iM50675f, size);
        Matrix matrixM4408d = AbstractC1117p.m4408d(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, sizeM50639e.getWidth(), sizeM50639e.getHeight()), iM50675f);
        return AbstractC19334y.m62054l(interfaceC1197x0, c1107f, sizeM50639e, m50640f(c14375p0.m50671b(), matrixM4408d), c1107f.m4363s(), m50641g(c14375p0.m50676g(), matrixM4408d), m50638d(interfaceC1197x0));
    }

    /* renamed from: d */
    public static InterfaceC1071q m50638d(InterfaceC1197x0 interfaceC1197x0) {
        return interfaceC1197x0.mo3780A1() instanceof C15238b ? ((C15238b) interfaceC1197x0.mo3780A1()).m53108d() : InterfaceC1071q.a.m4235k();
    }

    /* renamed from: e */
    public static Size m50639e(int i11, Size size) {
        return AbstractC1117p.m4413i(AbstractC1117p.m4426v(i11)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    /* renamed from: f */
    public static Rect m50640f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* renamed from: g */
    public static Matrix m50641g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // p420n1.InterfaceC19333x
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC19334y apply(C14373o0.b bVar) throws ImageCaptureException {
        C1107f c1107fM4350j;
        InterfaceC1197x0 interfaceC1197x0Mo50634a = bVar.mo50634a();
        C14375p0 c14375p0Mo50635b = bVar.mo50635b();
        if (ImageUtil.m4574i(interfaceC1197x0Mo50634a.getFormat())) {
            try {
                c1107fM4350j = C1107f.m4350j(interfaceC1197x0Mo50634a);
                interfaceC1197x0Mo50634a.mo3782N0()[0].mo3786f().rewind();
            } catch (IOException e11) {
                throw new ImageCaptureException(1, "Failed to extract EXIF data.", e11);
            }
        } else {
            c1107fM4350j = null;
        }
        if (!C14392y.f42581g.m60527b(interfaceC1197x0Mo50634a)) {
            return m50636b(c14375p0Mo50635b, c1107fM4350j, interfaceC1197x0Mo50634a);
        }
        AbstractC1614i.m7169h(c1107fM4350j, "JPEG image must have exif.");
        return m50637c(c14375p0Mo50635b, c1107fM4350j, interfaceC1197x0Mo50634a);
    }
}
