package coil.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import coil.ImageLoader;
import coil.decode.AbstractC3751o;
import coil.decode.InterfaceC3745i;
import coil.fetch.C3776k;
import coil.request.C3799k;
import coil.size.AbstractC3808b;
import coil.size.C3813g;
import coil.util.AbstractC3817a;
import coil.util.AbstractC3826j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.p369io.CloseableKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.sync.InterfaceC18498g;
import kotlinx.coroutines.sync.SemaphoreKt;
import okio.AbstractC19807n;
import okio.AbstractC19818x;
import okio.C19781e;
import okio.InterfaceC19785g;
import okio.InterfaceC19802k0;

/* loaded from: classes3.dex */
public final class BitmapFactoryDecoder implements InterfaceC3745i {

    /* renamed from: e */
    public static final C3732a f12746e = new C3732a(null);

    /* renamed from: a */
    public final AbstractC3751o f12747a;

    /* renamed from: b */
    public final C3799k f12748b;

    /* renamed from: c */
    public final InterfaceC18498g f12749c;

    /* renamed from: d */
    public final ExifOrientationPolicy f12750d;

    /* renamed from: coil.decode.BitmapFactoryDecoder$a */
    public static final class C3732a {
        public /* synthetic */ C3732a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C3732a() {
        }
    }

    /* renamed from: coil.decode.BitmapFactoryDecoder$b */
    public static final class C3733b extends AbstractC19807n {

        /* renamed from: b */
        public Exception f12751b;

        public C3733b(InterfaceC19802k0 interfaceC19802k0) {
            super(interfaceC19802k0);
        }

        @Override // okio.AbstractC19807n, okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e c19781e, long j11) throws Exception {
            try {
                return super.mo16137Q1(c19781e, j11);
            } catch (Exception e11) {
                this.f12751b = e11;
                throw e11;
            }
        }

        /* renamed from: b */
        public final Exception m16138b() {
            return this.f12751b;
        }
    }

    /* renamed from: coil.decode.BitmapFactoryDecoder$c */
    public static final class C3734c implements InterfaceC3745i.a {

        /* renamed from: a */
        public final ExifOrientationPolicy f12752a;

        /* renamed from: b */
        public final InterfaceC18498g f12753b;

        public C3734c(int i11, ExifOrientationPolicy exifOrientationPolicy) {
            this.f12752a = exifOrientationPolicy;
            this.f12753b = SemaphoreKt.m59348b(i11, 0, 2, null);
        }

        @Override // coil.decode.InterfaceC3745i.a
        /* renamed from: a */
        public InterfaceC3745i mo16139a(C3776k c3776k, C3799k c3799k, ImageLoader imageLoader) {
            return new BitmapFactoryDecoder(c3776k.m16284c(), c3799k, this.f12753b, this.f12752a);
        }

        public boolean equals(Object obj) {
            return obj instanceof C3734c;
        }

        public int hashCode() {
            return C3734c.class.hashCode();
        }
    }

    public BitmapFactoryDecoder(AbstractC3751o abstractC3751o, C3799k c3799k, InterfaceC18498g interfaceC18498g, ExifOrientationPolicy exifOrientationPolicy) {
        this.f12747a = abstractC3751o;
        this.f12748b = c3799k;
        this.f12749c = interfaceC18498g;
        this.f12750d = exifOrientationPolicy;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil.decode.InterfaceC3745i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo16133a(kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof coil.decode.BitmapFactoryDecoder$decode$1
            if (r0 == 0) goto L13
            r0 = r8
            coil.decode.BitmapFactoryDecoder$decode$1 r0 = (coil.decode.BitmapFactoryDecoder$decode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.decode.BitmapFactoryDecoder$decode$1 r0 = new coil.decode.BitmapFactoryDecoder$decode$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.g r0 = (kotlinx.coroutines.sync.InterfaceC18498g) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L30
            goto L70
        L30:
            r8 = move-exception
            goto L7a
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3a:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.sync.g r2 = (kotlinx.coroutines.sync.InterfaceC18498g) r2
            java.lang.Object r5 = r0.L$0
            coil.decode.BitmapFactoryDecoder r5 = (coil.decode.BitmapFactoryDecoder) r5
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r2
            goto L5a
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.g r8 = r7.f12749c
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r8.m59384d(r0)
            if (r2 != r1) goto L59
            goto L6c
        L59:
            r5 = r7
        L5a:
            coil.decode.BitmapFactoryDecoder$decode$2$1 r2 = new coil.decode.BitmapFactoryDecoder$decode$2$1     // Catch: java.lang.Throwable -> L76
            r2.<init>()     // Catch: java.lang.Throwable -> L76
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L76
            r5 = 0
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L76
            r0.label = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r0 = kotlinx.coroutines.InterruptibleKt.m58196c(r5, r2, r0, r4, r5)     // Catch: java.lang.Throwable -> L76
            if (r0 != r1) goto L6d
        L6c:
            return r1
        L6d:
            r6 = r0
            r0 = r8
            r8 = r6
        L70:
            coil.decode.g r8 = (coil.decode.C3743g) r8     // Catch: java.lang.Throwable -> L30
            r0.m59382a()
            return r8
        L76:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L7a:
            r0.m59382a()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.decode.BitmapFactoryDecoder.mo16133a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final void m16134c(BitmapFactory.Options options, C3746j c3746j) {
        Bitmap.Config configM16448f = this.f12748b.m16448f();
        if (c3746j.m16157b() || AbstractC3749m.m16161a(c3746j)) {
            configM16448f = AbstractC3817a.m16510e(configM16448f);
        }
        if (this.f12748b.m16446d() && configM16448f == Bitmap.Config.ARGB_8888 && Intrinsics.areEqual(options.outMimeType, "image/jpeg")) {
            configM16448f = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config = options.outConfig;
            Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
            if (config == config2 && configM16448f != Bitmap.Config.HARDWARE) {
                configM16448f = config2;
            }
        }
        options.inPreferredConfig = configM16448f;
    }

    /* renamed from: d */
    public final void m16135d(BitmapFactory.Options options, C3746j c3746j) {
        AbstractC3751o.a aVarMo16164a = this.f12747a.mo16164a();
        if ((aVarMo16164a instanceof C3753q) && AbstractC3808b.m16486a(this.f12748b.m16457o())) {
            options.inSampleSize = 1;
            options.inScaled = true;
            options.inDensity = ((C3753q) aVarMo16164a).m16173a();
            options.inTargetDensity = this.f12748b.m16449g().getResources().getDisplayMetrics().densityDpi;
            return;
        }
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i11 = AbstractC3749m.m16162b(c3746j) ? options.outHeight : options.outWidth;
        int i12 = AbstractC3749m.m16162b(c3746j) ? options.outWidth : options.outHeight;
        C3813g c3813gM16457o = this.f12748b.m16457o();
        int iM16554y = AbstractC3808b.m16486a(c3813gM16457o) ? i11 : AbstractC3826j.m16554y(c3813gM16457o.m16491d(), this.f12748b.m16456n());
        C3813g c3813gM16457o2 = this.f12748b.m16457o();
        int iM16554y2 = AbstractC3808b.m16486a(c3813gM16457o2) ? i12 : AbstractC3826j.m16554y(c3813gM16457o2.m16490c(), this.f12748b.m16456n());
        int iM16152a = C3744h.m16152a(i11, i12, iM16554y, iM16554y2, this.f12748b.m16456n());
        options.inSampleSize = iM16152a;
        double dM16153b = C3744h.m16153b(i11 / iM16152a, i12 / iM16152a, iM16554y, iM16554y2, this.f12748b.m16456n());
        if (this.f12748b.m16445c()) {
            dM16153b = RangesKt.coerceAtMost(dM16153b, 1.0d);
        }
        boolean z11 = dM16153b == 1.0d;
        options.inScaled = !z11;
        if (z11) {
            return;
        }
        if (dM16153b > 1.0d) {
            options.inDensity = MathKt.roundToInt(Integer.MAX_VALUE / dM16153b);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = MathKt.roundToInt(Integer.MAX_VALUE * dM16153b);
        }
    }

    /* renamed from: e */
    public final C3743g m16136e(BitmapFactory.Options options) throws Exception {
        C3733b c3733b = new C3733b(this.f12747a.mo16165b());
        InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(c3733b);
        boolean z11 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(interfaceC19785gM64009d.peek().mo63812c2(), null, options);
        Exception excM16138b = c3733b.m16138b();
        if (excM16138b != null) {
            throw excM16138b;
        }
        options.inJustDecodeBounds = false;
        C3748l c3748l = C3748l.f12771a;
        C3746j c3746jM16159a = c3748l.m16159a(options.outMimeType, interfaceC19785gM64009d, this.f12750d);
        Exception excM16138b2 = c3733b.m16138b();
        if (excM16138b2 != null) {
            throw excM16138b2;
        }
        options.inMutable = false;
        if (Build.VERSION.SDK_INT >= 26 && this.f12748b.m16447e() != null) {
            options.inPreferredColorSpace = this.f12748b.m16447e();
        }
        options.inPremultiplied = this.f12748b.m16455m();
        m16134c(options, c3746jM16159a);
        m16135d(options, c3746jM16159a);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(interfaceC19785gM64009d.mo63812c2(), null, options);
            CloseableKt.closeFinally(interfaceC19785gM64009d, null);
            Exception excM16138b3 = c3733b.m16138b();
            if (excM16138b3 != null) {
                throw excM16138b3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.f12748b.m16449g().getResources().getDisplayMetrics().densityDpi);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f12748b.m16449g().getResources(), c3748l.m16160b(bitmapDecodeStream, c3746jM16159a));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z11 = false;
            }
            return new C3743g(bitmapDrawable, z11);
        } finally {
        }
    }
}
