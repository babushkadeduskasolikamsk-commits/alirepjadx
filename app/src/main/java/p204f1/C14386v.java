package p204f1;

import android.graphics.Bitmap;
import androidx.camera.core.AbstractC1203z0;
import androidx.camera.core.C1176q1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.internal.utils.ImageUtil;
import java.nio.ByteBuffer;
import p420n1.AbstractC19334y;
import p420n1.InterfaceC19333x;

/* renamed from: f1.v */
/* loaded from: classes3.dex */
public class C14386v implements InterfaceC19333x {
    @Override // p420n1.InterfaceC19333x
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(AbstractC19334y abstractC19334y) throws Throwable {
        C1176q1 c1176q1;
        Bitmap bitmapM4576k;
        C1176q1 c1176q12 = null;
        try {
            try {
                if (abstractC19334y.mo61963e() == 35) {
                    InterfaceC1197x0 interfaceC1197x0 = (InterfaceC1197x0) abstractC19334y.mo61961c();
                    boolean z11 = abstractC19334y.mo61964f() % 180 != 0;
                    c1176q1 = new C1176q1(AbstractC1203z0.m4731a(z11 ? interfaceC1197x0.mo3784q() : interfaceC1197x0.mo3785r(), z11 ? interfaceC1197x0.mo3785r() : interfaceC1197x0.mo3784q(), 1, 2));
                    try {
                        InterfaceC1197x0 interfaceC1197x0M3663g = ImageProcessingUtil.m3663g(interfaceC1197x0, c1176q1, ByteBuffer.allocateDirect(interfaceC1197x0.mo3785r() * interfaceC1197x0.mo3784q() * 4), abstractC19334y.mo61964f(), false);
                        interfaceC1197x0.close();
                        if (interfaceC1197x0M3663g == null) {
                            throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapM4576k = ImageUtil.m4567b(interfaceC1197x0M3663g);
                        interfaceC1197x0M3663g.close();
                    } catch (UnsupportedOperationException e11) {
                        e = e11;
                        throw new ImageCaptureException(0, "Can't convert " + (abstractC19334y.mo61963e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        c1176q12 = c1176q1;
                        if (c1176q12 != null) {
                            c1176q12.close();
                        }
                        throw th;
                    }
                } else {
                    if (abstractC19334y.mo61963e() != 256) {
                        throw new IllegalArgumentException("Invalid postview image format : " + abstractC19334y.mo61963e());
                    }
                    InterfaceC1197x0 interfaceC1197x02 = (InterfaceC1197x0) abstractC19334y.mo61961c();
                    Bitmap bitmapM4567b = ImageUtil.m4567b(interfaceC1197x02);
                    interfaceC1197x02.close();
                    c1176q1 = null;
                    bitmapM4576k = ImageUtil.m4576k(bitmapM4567b, abstractC19334y.mo61964f());
                }
                if (c1176q1 != null) {
                    c1176q1.close();
                }
                return bitmapM4576k;
            } catch (UnsupportedOperationException e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
