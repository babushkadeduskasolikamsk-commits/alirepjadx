package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.taobao.windvane.jsbridge.api.BlowSensor;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.OptIn;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.AbstractC1041i1;
import androidx.camera.core.impl.AbstractC1060n0;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1029f1;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.InterfaceC1062n2;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1096c;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.resolutionselector.AspectRatioStrategy;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.core.resolutionselector.ResolutionStrategy;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.io.File;
import java.io.OutputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p204f1.AbstractC14353e1;
import p204f1.C14392y;
import p204f1.C14393y0;
import p204f1.InterfaceC14390x;
import p254h1.AbstractC15002n;
import p285i1.C15244h;
import p285i1.InterfaceC15242f;
import p285i1.InterfaceC15248l;
import p315j$.util.Objects;
import p379l1.C18829b;
import p632u0.InterfaceC21967a;

/* loaded from: classes3.dex */
public final class ImageCapture extends UseCase {

    /* renamed from: B */
    public static final C0937c f3335B = new C0937c();

    /* renamed from: C */
    public static final C18829b f3336C = new C18829b();

    /* renamed from: A */
    public final InterfaceC14390x f3337A;

    /* renamed from: p */
    public final InterfaceC1045j1.a f3338p;

    /* renamed from: q */
    public final int f3339q;

    /* renamed from: r */
    public final AtomicReference f3340r;

    /* renamed from: s */
    public final int f3341s;

    /* renamed from: t */
    public int f3342t;

    /* renamed from: u */
    public Rational f3343u;

    /* renamed from: v */
    public C15244h f3344v;

    /* renamed from: w */
    public SessionConfig.C0998b f3345w;

    /* renamed from: x */
    public C14392y f3346x;

    /* renamed from: y */
    public C14393y0 f3347y;

    /* renamed from: z */
    public SessionConfig.C0999c f3348z;

    @OptIn
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface CaptureMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FlashMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FlashType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ImageCaptureError {
    }

    @Target({ElementType.TYPE_USE})
    @OptIn
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface OutputFormat {
    }

    /* renamed from: androidx.camera.core.ImageCapture$a */
    public class C0935a implements InterfaceC14390x {
        public C0935a() {
        }

        @Override // p204f1.InterfaceC14390x
        /* renamed from: a */
        public InterfaceFutureC11769o mo3620a(List list) {
            return ImageCapture.this.m3594C0(list);
        }

        @Override // p204f1.InterfaceC14390x
        /* renamed from: b */
        public void mo3621b() {
            ImageCapture.this.m3613u0();
        }

        @Override // p204f1.InterfaceC14390x
        /* renamed from: c */
        public void mo3622c() {
            ImageCapture.this.m3598G0();
        }
    }

    /* renamed from: androidx.camera.core.ImageCapture$b */
    public static final class C0936b implements InterfaceC1010a3.a, ImageOutputConfig.InterfaceC0996a {

        /* renamed from: a */
        public final C1085t1 f3350a;

        public C0936b() {
            this(C1085t1.m4272V());
        }

        /* renamed from: g */
        public static C0936b m3623g(Config config) {
            return new C0936b(C1085t1.m4273W(config));
        }

        @Override // androidx.camera.core.InterfaceC1193w
        /* renamed from: a */
        public InterfaceC1081s1 mo3562a() {
            return this.f3350a;
        }

        /* renamed from: f */
        public ImageCapture m3624f() {
            Integer num = (Integer) mo3562a().mo2769d(C1029f1.f3683M, null);
            if (num != null) {
                mo3562a().mo4265o(InterfaceC1037h1.f3708h, num);
            } else if (ImageCapture.m3591s0(mo3562a())) {
                mo3562a().mo4265o(InterfaceC1037h1.f3708h, Integer.valueOf(BlowSensor.BLOW_HANDLER_BLOWING));
                mo3562a().mo4265o(InterfaceC1037h1.f3709i, DynamicRange.f3304c);
            } else {
                mo3562a().mo4265o(InterfaceC1037h1.f3708h, 256);
            }
            C1029f1 c1029f1Mo3566e = mo3566e();
            AbstractC1041i1.m4138m(c1029f1Mo3566e);
            ImageCapture imageCapture = new ImageCapture(c1029f1Mo3566e);
            Size size = (Size) mo3562a().mo2769d(ImageOutputConfig.f3578n, null);
            if (size != null) {
                imageCapture.m3615w0(new Rational(size.getWidth(), size.getHeight()));
            }
            AbstractC1614i.m7169h((Executor) mo3562a().mo2769d(InterfaceC15242f.f45149E, AbstractC1101a.m4332c()), "The IO executor can't be null");
            InterfaceC1081s1 interfaceC1081s1Mo3562a = mo3562a();
            Config.AbstractC0993a abstractC0993a = C1029f1.f3681K;
            if (interfaceC1081s1Mo3562a.mo2767b(abstractC0993a)) {
                Integer num2 = (Integer) mo3562a().mo2766a(abstractC0993a);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3 && mo3562a().mo2769d(C1029f1.f3690T, null) == null) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                }
            }
            return imageCapture;
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1029f1 mo3566e() {
            return new C1029f1(C1132y1.m4449U(this.f3350a));
        }

        /* renamed from: i */
        public C0936b m3626i(int i11) {
            mo3562a().mo4265o(C1029f1.f3680J, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: j */
        public C0936b m3627j(UseCaseConfigFactory.CaptureType captureType) {
            mo3562a().mo4265o(InterfaceC1010a3.f3617B, captureType);
            return this;
        }

        /* renamed from: k */
        public C0936b m3628k(DynamicRange dynamicRange) {
            mo3562a().mo4265o(InterfaceC1037h1.f3709i, dynamicRange);
            return this;
        }

        /* renamed from: l */
        public C0936b m3629l(Executor executor) {
            mo3562a().mo4265o(InterfaceC15242f.f45149E, executor);
            return this;
        }

        /* renamed from: m */
        public C0936b m3630m(int i11) {
            mo3562a().mo4265o(C1029f1.f3684N, Integer.valueOf(i11));
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public C0936b mo3564c(ResolutionSelector resolutionSelector) {
            mo3562a().mo4265o(ImageOutputConfig.f3582r, resolutionSelector);
            return this;
        }

        /* renamed from: o */
        public C0936b m3632o(int i11) {
            mo3562a().mo4265o(InterfaceC1010a3.f3624x, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: p */
        public C0936b m3633p(int i11) {
            if (i11 == -1) {
                i11 = 0;
            }
            mo3562a().mo4265o(ImageOutputConfig.f3574j, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: q */
        public C0936b m3634q(Class cls) {
            mo3562a().mo4265o(InterfaceC15248l.f45166G, cls);
            if (mo3562a().mo2769d(InterfaceC15248l.f45165F, null) == null) {
                m3635r(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* renamed from: r */
        public C0936b m3635r(String str) {
            mo3562a().mo4265o(InterfaceC15248l.f45165F, str);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public C0936b mo3565d(Size size) {
            mo3562a().mo4265o(ImageOutputConfig.f3578n, size);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public C0936b mo3563b(int i11) {
            mo3562a().mo4265o(ImageOutputConfig.f3575k, Integer.valueOf(i11));
            return this;
        }

        public C0936b(C1085t1 c1085t1) {
            this.f3350a = c1085t1;
            Class cls = (Class) c1085t1.mo2769d(InterfaceC15248l.f45166G, null);
            if (cls == null || cls.equals(ImageCapture.class)) {
                m3627j(UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE);
                m3634q(ImageCapture.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* renamed from: androidx.camera.core.ImageCapture$c */
    public static final class C0937c {

        /* renamed from: a */
        public static final ResolutionSelector f3351a;

        /* renamed from: b */
        public static final C1029f1 f3352b;

        /* renamed from: c */
        public static final DynamicRange f3353c;

        static {
            ResolutionSelector resolutionSelectorM4697a = new ResolutionSelector.C1180a().m4699d(AspectRatioStrategy.f4080c).m4701f(ResolutionStrategy.f4092c).m4697a();
            f3351a = resolutionSelectorM4697a;
            DynamicRange dynamicRange = DynamicRange.f3305d;
            f3353c = dynamicRange;
            f3352b = new C0936b().m3632o(4).m3633p(0).mo3564c(resolutionSelectorM4697a).m3630m(0).m3628k(dynamicRange).mo3566e();
        }

        /* renamed from: a */
        public C1029f1 m3638a() {
            return f3352b;
        }
    }

    /* renamed from: androidx.camera.core.ImageCapture$d */
    public static final class C0938d {

        /* renamed from: a */
        public boolean f3354a;

        /* renamed from: b */
        public boolean f3355b = false;

        /* renamed from: c */
        public boolean f3356c;

        /* renamed from: d */
        public Location f3357d;

        /* renamed from: a */
        public Location m3639a() {
            return this.f3357d;
        }

        /* renamed from: b */
        public boolean m3640b() {
            return this.f3354a;
        }

        /* renamed from: c */
        public boolean m3641c() {
            return this.f3355b;
        }

        /* renamed from: d */
        public boolean m3642d() {
            return this.f3356c;
        }

        /* renamed from: e */
        public void m3643e(boolean z11) {
            this.f3354a = z11;
            this.f3355b = true;
        }

        public String toString() {
            return "Metadata{mIsReversedHorizontal=" + this.f3354a + ", mIsReversedVertical=" + this.f3356c + ", mLocation=" + this.f3357d + "}";
        }
    }

    /* renamed from: androidx.camera.core.ImageCapture$e */
    public static abstract class AbstractC0939e {
    }

    /* renamed from: androidx.camera.core.ImageCapture$f */
    public interface InterfaceC0940f {
        /* renamed from: a */
        void mo3644a(Bitmap bitmap);

        /* renamed from: b */
        void mo3645b();

        /* renamed from: c */
        void mo3646c(ImageCaptureException imageCaptureException);

        /* renamed from: d */
        void mo3647d(C0942h c0942h);

        void onCaptureProcessProgressed(int i11);
    }

    /* renamed from: androidx.camera.core.ImageCapture$g */
    public static final class C0941g {

        /* renamed from: a */
        public final File f3358a;

        /* renamed from: b */
        public final ContentResolver f3359b;

        /* renamed from: c */
        public final Uri f3360c;

        /* renamed from: d */
        public final ContentValues f3361d;

        /* renamed from: e */
        public final OutputStream f3362e;

        /* renamed from: f */
        public final C0938d f3363f;

        /* renamed from: androidx.camera.core.ImageCapture$g$a */
        public static final class a {

            /* renamed from: a */
            public File f3364a;

            /* renamed from: b */
            public ContentResolver f3365b;

            /* renamed from: c */
            public Uri f3366c;

            /* renamed from: d */
            public ContentValues f3367d;

            /* renamed from: e */
            public OutputStream f3368e;

            /* renamed from: f */
            public C0938d f3369f;

            public a(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
                this.f3365b = contentResolver;
                this.f3366c = uri;
                this.f3367d = contentValues;
            }

            /* renamed from: a */
            public C0941g m3654a() {
                return new C0941g(this.f3364a, this.f3365b, this.f3366c, this.f3367d, this.f3368e, this.f3369f);
            }
        }

        public C0941g(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, C0938d c0938d) {
            this.f3358a = file;
            this.f3359b = contentResolver;
            this.f3360c = uri;
            this.f3361d = contentValues;
            this.f3362e = outputStream;
            this.f3363f = c0938d == null ? new C0938d() : c0938d;
        }

        /* renamed from: a */
        public ContentResolver m3648a() {
            return this.f3359b;
        }

        /* renamed from: b */
        public ContentValues m3649b() {
            return this.f3361d;
        }

        /* renamed from: c */
        public File m3650c() {
            return this.f3358a;
        }

        /* renamed from: d */
        public C0938d m3651d() {
            return this.f3363f;
        }

        /* renamed from: e */
        public OutputStream m3652e() {
            return this.f3362e;
        }

        /* renamed from: f */
        public Uri m3653f() {
            return this.f3360c;
        }

        public String toString() {
            return "OutputFileOptions{mFile=" + this.f3358a + ", mContentResolver=" + this.f3359b + ", mSaveCollection=" + this.f3360c + ", mContentValues=" + this.f3361d + ", mOutputStream=" + this.f3362e + ", mMetadata=" + this.f3363f + "}";
        }
    }

    /* renamed from: androidx.camera.core.ImageCapture$h */
    public static class C0942h {

        /* renamed from: a */
        public final Uri f3370a;

        public C0942h(Uri uri) {
            this.f3370a = uri;
        }

        /* renamed from: a */
        public Uri m3655a() {
            return this.f3370a;
        }
    }

    /* renamed from: androidx.camera.core.ImageCapture$i */
    public interface InterfaceC0943i {
        /* renamed from: a */
        void mo3656a(long j11, InterfaceC0944j interfaceC0944j);

        void clear();
    }

    /* renamed from: androidx.camera.core.ImageCapture$j */
    public interface InterfaceC0944j {
        /* renamed from: a */
        void mo3210a();
    }

    public ImageCapture(C1029f1 c1029f1) {
        super(c1029f1);
        this.f3338p = new InterfaceC1045j1.a() { // from class: androidx.camera.core.o0
            @Override // androidx.camera.core.impl.InterfaceC1045j1.a
            /* renamed from: a */
            public final void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
                ImageCapture.m3585b0(interfaceC1045j1);
            }
        };
        this.f3340r = new AtomicReference(null);
        this.f3342t = -1;
        this.f3343u = null;
        this.f3337A = new C0935a();
        C1029f1 c1029f12 = (C1029f1) m3759j();
        if (c1029f12.mo2767b(C1029f1.f3680J)) {
            this.f3339q = c1029f12.m4086T();
        } else {
            this.f3339q = 1;
        }
        this.f3341s = c1029f12.m4088V(0);
        this.f3344v = C15244h.m53113g(c1029f12.m4092Z());
    }

    /* renamed from: a0 */
    public static /* synthetic */ Void m3584a0(List list) {
        return null;
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m3585b0(InterfaceC1045j1 interfaceC1045j1) {
        try {
            InterfaceC1197x0 interfaceC1197x0Mo3826b = interfaceC1045j1.mo3826b();
            try {
                Objects.toString(interfaceC1197x0Mo3826b);
                if (interfaceC1197x0Mo3826b != null) {
                    interfaceC1197x0Mo3826b.close();
                }
            } finally {
            }
        } catch (IllegalStateException e11) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e11);
        }
    }

    /* renamed from: c0 */
    public static /* synthetic */ void m3586c0(ImageCapture imageCapture, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (imageCapture.m3756g() == null) {
            return;
        }
        imageCapture.f3347y.m50761i();
        imageCapture.m3602h0(true);
        SessionConfig.C0998b c0998bM3603i0 = imageCapture.m3603i0(imageCapture.m3758i(), (C1029f1) imageCapture.m3759j(), (AbstractC1070p2) AbstractC1614i.m7168g(imageCapture.m3754e()));
        imageCapture.f3345w = c0998bM3603i0;
        imageCapture.m3747X(AbstractC0958a0.m3789a(new Object[]{c0998bM3603i0.m3995o()}));
        imageCapture.m3739G();
        imageCapture.f3347y.m50762j();
    }

    /* renamed from: g0 */
    private void m3589g0() {
        m3602h0(false);
    }

    /* renamed from: r0 */
    public static boolean m3590r0(List list, int i11) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i11))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s0 */
    public static boolean m3591s0(InterfaceC1081s1 interfaceC1081s1) {
        return Objects.equals(interfaceC1081s1.mo2769d(C1029f1.f3684N, null), 1);
    }

    /* renamed from: A0 */
    public final void m3592A0(InterfaceC0943i interfaceC0943i) {
        m3757h().mo3344n(interfaceC0943i);
    }

    /* renamed from: B0 */
    public void m3593B0(int i11) {
        int iM3611q0 = m3611q0();
        if (!m3745U(i11) || this.f3343u == null) {
            return;
        }
        this.f3343u = ImageUtil.m4571f(Math.abs(AbstractC1096c.m4321b(i11) - AbstractC1096c.m4321b(iM3611q0)), this.f3343u);
    }

    /* renamed from: C0 */
    public InterfaceFutureC11769o m3594C0(List list) {
        AbstractC1116o.m4401a();
        return AbstractC15002n.m52428x(m3757h().mo3326d(list, this.f3339q, this.f3341s), new InterfaceC21967a() { // from class: androidx.camera.core.q0
            @Override // p632u0.InterfaceC21967a
            public final Object apply(Object obj) {
                return ImageCapture.m3584a0((List) obj);
            }
        }, AbstractC1101a.m4330a());
    }

    /* renamed from: D0 */
    public void m3595D0(final C0941g c0941g, final Executor executor, final InterfaceC0940f interfaceC0940f) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            AbstractC1101a.m4333d().execute(new Runnable() { // from class: androidx.camera.core.n0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4020a.m3595D0(c0941g, executor, interfaceC0940f);
                }
            });
        } else {
            m3596E0(executor, null, interfaceC0940f, c0941g);
        }
    }

    /* renamed from: E0 */
    public final void m3596E0(Executor executor, AbstractC0939e abstractC0939e, InterfaceC0940f interfaceC0940f, C0941g c0941g) {
        AbstractC1116o.m4401a();
        if (m3607m0() == 3 && this.f3344v.m53117h() == null) {
            throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
        }
        CameraInternal cameraInternalM3756g = m3756g();
        if (cameraInternalM3756g == null) {
            m3614v0(executor, abstractC0939e, interfaceC0940f);
            return;
        }
        C14393y0 c14393y0 = this.f3347y;
        Objects.requireNonNull(c14393y0);
        c14393y0.m50760h(AbstractC14353e1.m50616q(executor, abstractC0939e, interfaceC0940f, c0941g, m3610p0(), m3770v(), m3765q(cameraInternalM3756g), m3608n0(), m3606l0(), this.f3345w.m3997r()));
    }

    /* renamed from: F0 */
    public final void m3597F0() {
        synchronized (this.f3340r) {
            try {
                if (this.f3340r.get() != null) {
                    return;
                }
                m3757h().mo3332g(m3607m0());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: G0 */
    public void m3598G0() {
        synchronized (this.f3340r) {
            try {
                Integer num = (Integer) this.f3340r.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != m3607m0()) {
                    m3597F0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: J */
    public void mo3536J() {
        AbstractC1614i.m7169h(m3756g(), "Attached camera cannot be null");
        if (m3607m0() == 3 && m3605k0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: K */
    public void mo3599K() {
        AbstractC0967c1.m3806a("ImageCapture", "onCameraControlReady");
        m3597F0();
        m3619z0();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: L */
    public InterfaceC1010a3 mo3537L(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3.a aVar) {
        if (interfaceC1012b0.mo3252g().m4099a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            InterfaceC1081s1 interfaceC1081s1Mo3562a = aVar.mo3562a();
            Config.AbstractC0993a abstractC0993a = C1029f1.f3687Q;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(interfaceC1081s1Mo3562a.mo2769d(abstractC0993a, bool2))) {
                AbstractC0967c1.m3817l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                AbstractC0967c1.m3810e("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.mo3562a().mo4265o(abstractC0993a, bool2);
            }
        }
        boolean zM3604j0 = m3604j0(aVar.mo3562a());
        Integer num = (Integer) aVar.mo3562a().mo2769d(C1029f1.f3683M, null);
        if (num != null) {
            AbstractC1614i.m7163b(!m3612t0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            aVar.mo3562a().mo4265o(InterfaceC1037h1.f3708h, Integer.valueOf(zM3604j0 ? 35 : num.intValue()));
        } else if (m3591s0(aVar.mo3562a())) {
            aVar.mo3562a().mo4265o(InterfaceC1037h1.f3708h, Integer.valueOf(BlowSensor.BLOW_HANDLER_BLOWING));
            aVar.mo3562a().mo4265o(InterfaceC1037h1.f3709i, DynamicRange.f3304c);
        } else if (zM3604j0) {
            aVar.mo3562a().mo4265o(InterfaceC1037h1.f3708h, 35);
        } else {
            List list = (List) aVar.mo3562a().mo2769d(ImageOutputConfig.f3581q, null);
            if (list == null || m3590r0(list, 256)) {
                aVar.mo3562a().mo4265o(InterfaceC1037h1.f3708h, 256);
            } else if (m3590r0(list, 35)) {
                aVar.mo3562a().mo4265o(InterfaceC1037h1.f3708h, 35);
            }
        }
        return aVar.mo3566e();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: N */
    public void mo3600N() {
        m3601e0();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: O */
    public AbstractC1070p2 mo3538O(Config config) {
        this.f3345w.m3987g(config);
        m3747X(AbstractC0958a0.m3789a(new Object[]{this.f3345w.m3995o()}));
        return m3754e().mo4151g().mo4155d(config).mo4152a();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: P */
    public AbstractC1070p2 mo3539P(AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        SessionConfig.C0998b c0998bM3603i0 = m3603i0(m3758i(), (C1029f1) m3759j(), abstractC1070p2);
        this.f3345w = c0998bM3603i0;
        m3747X(AbstractC0958a0.m3789a(new Object[]{c0998bM3603i0.m3995o()}));
        m3737E();
        return abstractC1070p2;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: Q */
    public void mo3540Q() {
        m3601e0();
        m3589g0();
        m3592A0(null);
    }

    /* renamed from: e0 */
    public final void m3601e0() {
        this.f3344v.m53116f();
        C14393y0 c14393y0 = this.f3347y;
        if (c14393y0 != null) {
            c14393y0.m50757e();
        }
    }

    /* renamed from: h0 */
    public final void m3602h0(boolean z11) {
        C14393y0 c14393y0;
        AbstractC1116o.m4401a();
        SessionConfig.C0999c c0999c = this.f3348z;
        if (c0999c != null) {
            c0999c.m4006b();
            this.f3348z = null;
        }
        C14392y c14392y = this.f3346x;
        if (c14392y != null) {
            c14392y.m50742a();
            this.f3346x = null;
        }
        if (z11 || (c14393y0 = this.f3347y) == null) {
            return;
        }
        c14393y0.m50757e();
        this.f3347y = null;
    }

    /* renamed from: i0 */
    public final SessionConfig.C0998b m3603i0(String str, C1029f1 c1029f1, AbstractC1070p2 abstractC1070p2) {
        AbstractC1116o.m4401a();
        String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, abstractC1070p2);
        Size sizeMo4149e = abstractC1070p2.mo4149e();
        CameraInternal cameraInternalM3756g = m3756g();
        Objects.requireNonNull(cameraInternalM3756g);
        boolean z11 = !cameraInternalM3756g.mo2642o();
        if (this.f3346x != null) {
            AbstractC1614i.m7170i(z11);
            this.f3346x.m50742a();
        }
        if (((Boolean) m3759j().mo2769d(C1029f1.f3692V, Boolean.FALSE)).booleanValue()) {
            m3609o0();
        }
        m3760l();
        this.f3346x = new C14392y(c1029f1, sizeMo4149e, null, z11, null, 35);
        if (this.f3347y == null) {
            this.f3347y = new C14393y0(this.f3337A);
        }
        this.f3347y.m50763k(this.f3346x);
        SessionConfig.C0998b c0998bM50747f = this.f3346x.m50747f(abstractC1070p2.mo4149e());
        if (Build.VERSION.SDK_INT >= 23 && m3606l0() == 2 && !abstractC1070p2.mo4150f()) {
            m3757h().mo3320a(c0998bM50747f);
        }
        if (abstractC1070p2.mo4148d() != null) {
            c0998bM50747f.m3987g(abstractC1070p2.mo4148d());
        }
        SessionConfig.C0999c c0999c = this.f3348z;
        if (c0999c != null) {
            c0999c.m4006b();
        }
        SessionConfig.C0999c c0999c2 = new SessionConfig.C0999c(new SessionConfig.InterfaceC1000d() { // from class: androidx.camera.core.p0
            @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
            /* renamed from: a */
            public final void mo2730a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                ImageCapture.m3586c0(this.f4027a, sessionConfig, sessionError);
            }
        });
        this.f3348z = c0999c2;
        c0998bM50747f.m3999t(c0999c2);
        return c0998bM50747f;
    }

    /* renamed from: j0 */
    public boolean m3604j0(InterfaceC1081s1 interfaceC1081s1) {
        boolean z11;
        Boolean bool = Boolean.TRUE;
        Config.AbstractC0993a abstractC0993a = C1029f1.f3687Q;
        Boolean bool2 = Boolean.FALSE;
        boolean z12 = false;
        if (bool.equals(interfaceC1081s1.mo2769d(abstractC0993a, bool2))) {
            if (m3612t0()) {
                AbstractC0967c1.m3817l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z11 = false;
            } else {
                z11 = true;
            }
            Integer num = (Integer) interfaceC1081s1.mo2769d(C1029f1.f3683M, null);
            if (num == null || num.intValue() == 256) {
                z12 = z11;
            } else {
                AbstractC0967c1.m3817l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z12) {
                AbstractC0967c1.m3817l("ImageCapture", "Unable to support software JPEG. Disabling.");
                interfaceC1081s1.mo4265o(abstractC0993a, bool2);
            }
        }
        return z12;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: k */
    public InterfaceC1010a3 mo3549k(boolean z11, UseCaseConfigFactory useCaseConfigFactory) {
        C0937c c0937c = f3335B;
        Config configMo3158a = useCaseConfigFactory.mo3158a(c0937c.m3638a().mo2762L(), m3606l0());
        if (z11) {
            configMo3158a = AbstractC1060n0.m4208b(configMo3158a, c0937c.m3638a());
        }
        if (configMo3158a == null) {
            return null;
        }
        return mo3556z(configMo3158a).mo3566e();
    }

    /* renamed from: k0 */
    public final int m3605k0() {
        CameraInternal cameraInternalM3756g = m3756g();
        if (cameraInternalM3756g != null) {
            return cameraInternalM3756g.mo2617a().mo3250e();
        }
        return -1;
    }

    /* renamed from: l0 */
    public int m3606l0() {
        return this.f3339q;
    }

    /* renamed from: m0 */
    public int m3607m0() {
        int iM4087U;
        synchronized (this.f3340r) {
            iM4087U = this.f3342t;
            if (iM4087U == -1) {
                iM4087U = ((C1029f1) m3759j()).m4087U(2);
            }
        }
        return iM4087U;
    }

    /* renamed from: n0 */
    public final int m3608n0() {
        C1029f1 c1029f1 = (C1029f1) m3759j();
        if (c1029f1.mo2767b(C1029f1.f3689S)) {
            return c1029f1.m4091Y();
        }
        int i11 = this.f3339q;
        if (i11 == 0) {
            return 100;
        }
        if (i11 == 1 || i11 == 2) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.f3339q + " is invalid");
    }

    /* renamed from: o0 */
    public final InterfaceC1062n2 m3609o0() {
        m3756g().mo2624f().mo3894R(null);
        return null;
    }

    /* renamed from: p0 */
    public final Rect m3610p0() {
        Rect rectM3733A = m3733A();
        Size sizeM3755f = m3755f();
        Objects.requireNonNull(sizeM3755f);
        if (rectM3733A != null) {
            return rectM3733A;
        }
        if (!ImageUtil.m4573h(this.f3343u)) {
            return new Rect(0, 0, sizeM3755f.getWidth(), sizeM3755f.getHeight());
        }
        CameraInternal cameraInternalM3756g = m3756g();
        Objects.requireNonNull(cameraInternalM3756g);
        int iM3765q = m3765q(cameraInternalM3756g);
        Rational rational = new Rational(this.f3343u.getDenominator(), this.f3343u.getNumerator());
        if (!AbstractC1117p.m4413i(iM3765q)) {
            rational = this.f3343u;
        }
        Rect rectM4566a = ImageUtil.m4566a(sizeM3755f, rational);
        Objects.requireNonNull(rectM4566a);
        return rectM4566a;
    }

    /* renamed from: q0 */
    public int m3611q0() {
        return m3772y();
    }

    /* renamed from: t0 */
    public final boolean m3612t0() {
        if (m3756g() == null) {
            return false;
        }
        m3756g().mo2624f().mo3894R(null);
        return false;
    }

    public String toString() {
        return "ImageCapture:" + m3763o();
    }

    /* renamed from: u0 */
    public void m3613u0() {
        synchronized (this.f3340r) {
            try {
                if (this.f3340r.get() != null) {
                    return;
                }
                this.f3340r.set(Integer.valueOf(m3607m0()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: v0 */
    public final void m3614v0(Executor executor, AbstractC0939e abstractC0939e, InterfaceC0940f interfaceC0940f) {
        ImageCaptureException imageCaptureException = new ImageCaptureException(4, "Not bound to a valid Camera [" + this + "]", null);
        if (interfaceC0940f == null) {
            throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
        }
        interfaceC0940f.mo3646c(imageCaptureException);
    }

    /* renamed from: w0 */
    public void m3615w0(Rational rational) {
        this.f3343u = rational;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: x */
    public Set mo3616x() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    /* renamed from: x0 */
    public void m3617x0(int i11) {
        AbstractC0967c1.m3806a("ImageCapture", "setFlashMode: flashMode = " + i11);
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                throw new IllegalArgumentException("Invalid flash mode: " + i11);
            }
            if (this.f3344v.m53117h() == null) {
                throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
            }
            if (m3756g() != null && m3605k0() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
        }
        synchronized (this.f3340r) {
            this.f3342t = i11;
            m3597F0();
        }
    }

    /* renamed from: y0 */
    public void m3618y0(InterfaceC0943i interfaceC0943i) {
        this.f3344v = C15244h.m53113g(interfaceC0943i);
        m3619z0();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: z */
    public InterfaceC1010a3.a mo3556z(Config config) {
        return C0936b.m3623g(config);
    }

    /* renamed from: z0 */
    public final void m3619z0() {
        m3592A0(this.f3344v);
    }
}
