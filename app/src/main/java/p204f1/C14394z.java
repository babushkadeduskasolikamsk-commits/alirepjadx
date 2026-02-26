package p204f1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.C1107f;
import java.io.IOException;
import p315j$.util.Objects;
import p420n1.AbstractC19334y;
import p420n1.InterfaceC19333x;

/* renamed from: f1.z */
/* loaded from: classes3.dex */
public final class C14394z implements InterfaceC19333x {
    @Override // p420n1.InterfaceC19333x
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC19334y apply(AbstractC19334y abstractC19334y) throws ImageCaptureException, IOException {
        Rect rectMo61960b = abstractC19334y.mo61960b();
        Bitmap bitmapM50769b = m50769b((byte[]) abstractC19334y.mo61961c(), rectMo61960b);
        C1107f c1107fMo61962d = abstractC19334y.mo61962d();
        Objects.requireNonNull(c1107fMo61962d);
        return AbstractC19334y.m62052j(bitmapM50769b, c1107fMo61962d, new Rect(0, 0, bitmapM50769b.getWidth(), bitmapM50769b.getHeight()), abstractC19334y.mo61964f(), AbstractC1117p.m4425u(abstractC19334y.mo61965g(), rectMo61960b), abstractC19334y.mo61959a());
    }

    /* renamed from: b */
    public final Bitmap m50769b(byte[] bArr, Rect rect) throws ImageCaptureException, IOException {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e11) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e11);
        }
    }
}
