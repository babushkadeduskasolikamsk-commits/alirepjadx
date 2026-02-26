package p047c1;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.core.impl.SessionConfig;
import p029b1.AbstractC3237d;
import p800z0.C23288a;

/* renamed from: c1.p */
/* loaded from: classes3.dex */
public abstract class AbstractC3516p {

    /* renamed from: a */
    public static final Rational f12188a = new Rational(16, 9);

    /* renamed from: a */
    public static boolean m15489a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    /* renamed from: b */
    public static void m15490b(Size size, SessionConfig.C0998b c0998b) {
        if (((PreviewPixelHDRnetQuirk) AbstractC3237d.m14898b(PreviewPixelHDRnetQuirk.class)) == null || m15489a(size, f12188a)) {
            return;
        }
        C23288a.a aVar = new C23288a.a();
        aVar.m73678f(CaptureRequest.TONEMAP_MODE, 2);
        c0998b.m3987g(aVar.m73675b());
    }
}
