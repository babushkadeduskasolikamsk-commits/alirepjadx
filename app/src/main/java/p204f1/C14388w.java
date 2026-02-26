package p204f1;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.C1107f;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import p315j$.util.Objects;
import p379l1.C18831d;
import p420n1.AbstractC19334y;
import p420n1.InterfaceC19333x;

/* renamed from: f1.w */
/* loaded from: classes3.dex */
public final class C14388w implements InterfaceC19333x {

    /* renamed from: a */
    public final C18831d f42576a;

    /* renamed from: f1.w$a */
    public static abstract class a {
        /* renamed from: c */
        public static a m50741c(AbstractC19334y abstractC19334y, int i11) {
            return new C14345c(abstractC19334y, i11);
        }

        /* renamed from: a */
        public abstract int mo50600a();

        /* renamed from: b */
        public abstract AbstractC19334y mo50601b();
    }

    public C14388w(C1034g2 c1034g2) {
        this.f42576a = new C18831d(c1034g2);
    }

    /* renamed from: b */
    public static C1107f m50737b(byte[] bArr) throws ImageCaptureException {
        try {
            return C1107f.m4351k(new ByteArrayInputStream(bArr));
        } catch (IOException e11) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e11);
        }
    }

    @Override // p420n1.InterfaceC19333x
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC19334y apply(a aVar) {
        AbstractC19334y abstractC19334yM50740d;
        try {
            int iMo61963e = aVar.mo50601b().mo61963e();
            if (iMo61963e != 35) {
                if (iMo61963e != 256 && iMo61963e != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iMo61963e);
                }
                abstractC19334yM50740d = m50739c(aVar, iMo61963e);
            } else {
                abstractC19334yM50740d = m50740d(aVar);
            }
            ((InterfaceC1197x0) aVar.mo50601b().mo61961c()).close();
            return abstractC19334yM50740d;
        } catch (Throwable th2) {
            ((InterfaceC1197x0) aVar.mo50601b().mo61961c()).close();
            throw th2;
        }
    }

    /* renamed from: c */
    public final AbstractC19334y m50739c(a aVar, int i11) {
        AbstractC19334y abstractC19334yMo50601b = aVar.mo50601b();
        byte[] bArrM60530a = this.f42576a.m60530a((InterfaceC1197x0) abstractC19334yMo50601b.mo61961c());
        C1107f c1107fMo61962d = abstractC19334yMo50601b.mo61962d();
        Objects.requireNonNull(c1107fMo61962d);
        return AbstractC19334y.m62055m(bArrM60530a, c1107fMo61962d, i11, abstractC19334yMo50601b.mo61966h(), abstractC19334yMo50601b.mo61960b(), abstractC19334yMo50601b.mo61964f(), abstractC19334yMo50601b.mo61965g(), abstractC19334yMo50601b.mo61959a());
    }

    /* renamed from: d */
    public final AbstractC19334y m50740d(a aVar) throws ImageCaptureException {
        AbstractC19334y abstractC19334yMo50601b = aVar.mo50601b();
        InterfaceC1197x0 interfaceC1197x0 = (InterfaceC1197x0) abstractC19334yMo50601b.mo61961c();
        Rect rectMo61960b = abstractC19334yMo50601b.mo61960b();
        try {
            byte[] bArrM4577l = ImageUtil.m4577l(interfaceC1197x0, rectMo61960b, aVar.mo50600a(), abstractC19334yMo50601b.mo61964f());
            return AbstractC19334y.m62055m(bArrM4577l, m50737b(bArrM4577l), 256, new Size(rectMo61960b.width(), rectMo61960b.height()), new Rect(0, 0, rectMo61960b.width(), rectMo61960b.height()), abstractC19334yMo50601b.mo61964f(), AbstractC1117p.m4425u(abstractC19334yMo50601b.mo61965g(), rectMo61960b), abstractC19334yMo50601b.mo61959a());
        } catch (ImageUtil.CodecFailedException e11) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e11);
        }
    }
}
