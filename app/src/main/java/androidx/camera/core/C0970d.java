package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.utils.AbstractC1112k;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.core.d */
/* loaded from: classes3.dex */
public class C0970d implements InterfaceC1045j1 {

    /* renamed from: a */
    public final ImageReader f3466a;

    /* renamed from: b */
    public final Object f3467b = new Object();

    /* renamed from: c */
    public boolean f3468c = true;

    public C0970d(ImageReader imageReader) {
        this.f3466a = imageReader;
    }

    /* renamed from: a */
    public static /* synthetic */ void m3824a(final C0970d c0970d, Executor executor, final InterfaceC1045j1.a aVar, ImageReader imageReader) {
        synchronized (c0970d.f3467b) {
            try {
                if (!c0970d.f3468c) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0970d.m3825h(this.f3459a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m3825h(C0970d c0970d, InterfaceC1045j1.a aVar) {
        c0970d.getClass();
        aVar.mo3213a(c0970d);
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: b */
    public InterfaceC1197x0 mo3826b() {
        Image imageAcquireLatestImage;
        synchronized (this.f3467b) {
            try {
                imageAcquireLatestImage = this.f3466a.acquireLatestImage();
            } catch (RuntimeException e11) {
                if (!m3832i(e11)) {
                    throw e11;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new C0957a(imageAcquireLatestImage);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: c */
    public int mo3827c() {
        int imageFormat;
        synchronized (this.f3467b) {
            imageFormat = this.f3466a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public void close() {
        synchronized (this.f3467b) {
            this.f3466a.close();
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: d */
    public void mo3828d() {
        synchronized (this.f3467b) {
            this.f3468c = true;
            this.f3466a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: e */
    public int mo3829e() {
        int maxImages;
        synchronized (this.f3467b) {
            maxImages = this.f3466a.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: f */
    public void mo3830f(final InterfaceC1045j1.a aVar, final Executor executor) {
        synchronized (this.f3467b) {
            this.f3468c = false;
            this.f3466a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C0970d.m3824a(this.f3442a, executor, aVar, imageReader);
                }
            }, AbstractC1112k.m4393a());
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: g */
    public InterfaceC1197x0 mo3831g() {
        Image imageAcquireNextImage;
        synchronized (this.f3467b) {
            try {
                imageAcquireNextImage = this.f3466a.acquireNextImage();
            } catch (RuntimeException e11) {
                if (!m3832i(e11)) {
                    throw e11;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new C0957a(imageAcquireNextImage);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f3467b) {
            surface = this.f3466a.getSurface();
        }
        return surface;
    }

    /* renamed from: i */
    public final boolean m3832i(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: q */
    public int mo3833q() {
        int height;
        synchronized (this.f3467b) {
            height = this.f3466a.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: r */
    public int mo3834r() {
        int width;
        synchronized (this.f3467b) {
            width = this.f3466a.getWidth();
        }
        return width;
    }
}
