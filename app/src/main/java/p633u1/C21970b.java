package p633u1;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.AbstractC1203z0;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import p612t1.AbstractC21669b;

/* renamed from: u1.b */
/* loaded from: classes3.dex */
public class C21970b {

    /* renamed from: b */
    public final ImageWriter f65379b;

    /* renamed from: c */
    public final InterfaceC1045j1 f65380c;

    /* renamed from: e */
    public final Surface f65382e;

    /* renamed from: f */
    public final boolean f65383f;

    /* renamed from: g */
    public final boolean f65384g;

    /* renamed from: a */
    public final Object f65378a = new Object();

    /* renamed from: d */
    public boolean f65381d = false;

    /* renamed from: h */
    public long f65385h = -1;

    /* renamed from: u1.b$a */
    public static final class a {
        /* renamed from: a */
        public static void m70146a(Image image, long j11) {
            image.setTimestamp(j11);
        }
    }

    /* renamed from: u1.b$b */
    public static final class b {
        /* renamed from: a */
        public static void m70147a(ImageWriter imageWriter) {
            imageWriter.close();
        }

        /* renamed from: b */
        public static ImageWriter m70148b(Surface surface, int i11, int i12) {
            return ImageWriter.newInstance(surface, i11, i12);
        }

        /* renamed from: c */
        public static void m70149c(ImageWriter imageWriter, Image image) {
            imageWriter.queueInputImage(image);
        }
    }

    public C21970b(Surface surface, Size size, boolean z11) {
        this.f65384g = z11;
        boolean z12 = AbstractC21669b.m69414b(CaptureOutputSurfaceOccupiedQuirk.class) != null || z11;
        this.f65383f = z12;
        if (Build.VERSION.SDK_INT < 29 || !z12) {
            this.f65382e = surface;
            this.f65380c = null;
            this.f65379b = null;
        } else {
            AbstractC0967c1.m3806a("CaptureOutputSurface", "Enabling intermediate surface");
            InterfaceC1045j1 interfaceC1045j1M4731a = AbstractC1203z0.m4731a(size.getWidth(), size.getHeight(), 35, 2);
            this.f65380c = interfaceC1045j1M4731a;
            this.f65382e = interfaceC1045j1M4731a.getSurface();
            this.f65379b = b.m70148b(surface, 2, 35);
            interfaceC1045j1M4731a.mo3830f(new InterfaceC1045j1.a() { // from class: u1.a
                @Override // androidx.camera.core.impl.InterfaceC1045j1.a
                /* renamed from: a */
                public final void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
                    C21970b.m70142a(this.f65377a, interfaceC1045j1);
                }
            }, AbstractC1101a.m4330a());
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m70142a(C21970b c21970b, InterfaceC1045j1 interfaceC1045j1) {
        Image imageMo3781J1;
        synchronized (c21970b.f65378a) {
            try {
                if (c21970b.f65381d) {
                    return;
                }
                InterfaceC1197x0 interfaceC1197x0Mo3831g = interfaceC1045j1.mo3831g();
                if (interfaceC1197x0Mo3831g != null && (imageMo3781J1 = interfaceC1197x0Mo3831g.mo3781J1()) != null) {
                    if (c21970b.f65384g) {
                        long j11 = c21970b.f65385h;
                        if (j11 != -1) {
                            a.m70146a(imageMo3781J1, j11);
                        }
                    }
                    b.m70149c(c21970b.f65379b, imageMo3781J1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m70143b() {
        synchronized (this.f65378a) {
            try {
                this.f65381d = true;
                if (Build.VERSION.SDK_INT >= 29 && this.f65383f) {
                    this.f65380c.mo3828d();
                    this.f65380c.close();
                    b.m70147a(this.f65379b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public Surface m70144c() {
        return this.f65382e;
    }

    /* renamed from: d */
    public void m70145d(long j11) {
        if (this.f65384g) {
            this.f65385h = j11;
        }
    }
}
