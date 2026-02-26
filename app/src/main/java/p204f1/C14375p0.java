package p204f1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.InterfaceC1048k0;
import androidx.camera.core.impl.InterfaceC1056m0;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: f1.p0 */
/* loaded from: classes3.dex */
public class C14375p0 {

    /* renamed from: a */
    public final int f42524a;

    /* renamed from: b */
    public final ImageCapture.C0941g f42525b;

    /* renamed from: c */
    public final Rect f42526c;

    /* renamed from: d */
    public final int f42527d;

    /* renamed from: e */
    public final int f42528e;

    /* renamed from: f */
    public final Matrix f42529f;

    /* renamed from: g */
    public final InterfaceC14385u0 f42530g;

    /* renamed from: h */
    public final String f42531h;

    /* renamed from: j */
    public final InterfaceFutureC11769o f42533j;

    /* renamed from: k */
    public int f42534k = -1;

    /* renamed from: i */
    public final List f42532i = new ArrayList();

    public C14375p0(InterfaceC1048k0 interfaceC1048k0, ImageCapture.C0941g c0941g, Rect rect, int i11, int i12, Matrix matrix, InterfaceC14385u0 interfaceC14385u0, InterfaceFutureC11769o interfaceFutureC11769o, int i13) {
        this.f42524a = i13;
        this.f42525b = c0941g;
        this.f42528e = i12;
        this.f42527d = i11;
        this.f42526c = rect;
        this.f42529f = matrix;
        this.f42530g = interfaceC14385u0;
        this.f42531h = String.valueOf(interfaceC1048k0.hashCode());
        List listMo4158a = interfaceC1048k0.mo4158a();
        Objects.requireNonNull(listMo4158a);
        Iterator it = listMo4158a.iterator();
        while (it.hasNext()) {
            this.f42532i.add(Integer.valueOf(((InterfaceC1056m0) it.next()).getId()));
        }
        this.f42533j = interfaceFutureC11769o;
    }

    /* renamed from: a */
    public InterfaceFutureC11769o m50670a() {
        return this.f42533j;
    }

    /* renamed from: b */
    public Rect m50671b() {
        return this.f42526c;
    }

    /* renamed from: c */
    public int m50672c() {
        return this.f42528e;
    }

    /* renamed from: d */
    public ImageCapture.C0941g m50673d() {
        return this.f42525b;
    }

    /* renamed from: e */
    public int m50674e() {
        return this.f42524a;
    }

    /* renamed from: f */
    public int m50675f() {
        return this.f42527d;
    }

    /* renamed from: g */
    public Matrix m50676g() {
        return this.f42529f;
    }

    /* renamed from: h */
    public List m50677h() {
        return this.f42532i;
    }

    /* renamed from: i */
    public String m50678i() {
        return this.f42531h;
    }

    /* renamed from: j */
    public boolean m50679j() {
        return this.f42530g.isAborted();
    }

    /* renamed from: k */
    public boolean m50680k() {
        return m50673d() == null;
    }

    /* renamed from: l */
    public void m50681l(ImageCaptureException imageCaptureException) {
        this.f42530g.mo50696f(imageCaptureException);
    }

    /* renamed from: m */
    public void m50682m(int i11) {
        if (this.f42534k != i11) {
            this.f42534k = i11;
            this.f42530g.onCaptureProcessProgressed(i11);
        }
    }

    /* renamed from: n */
    public void m50683n() {
        this.f42530g.mo50692b();
    }

    /* renamed from: o */
    public void m50684o(ImageCapture.C0942h c0942h) {
        this.f42530g.mo50693c(c0942h);
    }

    /* renamed from: p */
    public void m50685p(InterfaceC1197x0 interfaceC1197x0) {
        this.f42530g.mo50695e(interfaceC1197x0);
    }

    /* renamed from: q */
    public void m50686q() {
        if (this.f42534k != -1) {
            m50682m(100);
        }
        this.f42530g.mo50697g();
    }

    /* renamed from: r */
    public void m50687r(Bitmap bitmap) {
        this.f42530g.mo50691a(bitmap);
    }

    /* renamed from: s */
    public void m50688s(ImageCaptureException imageCaptureException) {
        this.f42530g.mo50694d(imageCaptureException);
    }
}
