package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.InterfaceC8420w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import p197ev.C14300d;
import p197ev.C14301e;
import p315j$.util.Objects;
import tv.AbstractC21941g;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.q */
/* loaded from: classes.dex */
public final class C8414q {

    /* renamed from: f */
    public static final C14300d f25952f = C14300d.m50443f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: g */
    public static final C14300d f25953g = C14300d.m50442e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* renamed from: h */
    public static final C14300d f25954h = DownsampleStrategy.f25903h;

    /* renamed from: i */
    public static final C14300d f25955i;

    /* renamed from: j */
    public static final C14300d f25956j;

    /* renamed from: k */
    public static final Set f25957k;

    /* renamed from: l */
    public static final b f25958l;

    /* renamed from: m */
    public static final Set f25959m;

    /* renamed from: n */
    public static final Queue f25960n;

    /* renamed from: a */
    public final InterfaceC8339d f25961a;

    /* renamed from: b */
    public final DisplayMetrics f25962b;

    /* renamed from: c */
    public final InterfaceC8337b f25963c;

    /* renamed from: d */
    public final List f25964d;

    /* renamed from: e */
    public final C8419v f25965e = C8419v.m31738b();

    /* renamed from: com.bumptech.glide.load.resource.bitmap.q$a */
    public class a implements b {
        @Override // com.bumptech.glide.load.resource.bitmap.C8414q.b
        /* renamed from: a */
        public void mo31671a(InterfaceC8339d interfaceC8339d, Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C8414q.b
        /* renamed from: b */
        public void mo31672b() {
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.q$b */
    public interface b {
        /* renamed from: a */
        void mo31671a(InterfaceC8339d interfaceC8339d, Bitmap bitmap);

        /* renamed from: b */
        void mo31672b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f25955i = C14300d.m50443f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f25956j = C14300d.m50443f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f25957k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f25958l = new a();
        f25959m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f25960n = AbstractC21946l.m70061g(0);
    }

    public C8414q(List list, DisplayMetrics displayMetrics, InterfaceC8339d interfaceC8339d, InterfaceC8337b interfaceC8337b) {
        this.f25964d = list;
        this.f25962b = (DisplayMetrics) AbstractC21945k.m70053d(displayMetrics);
        this.f25961a = (InterfaceC8339d) AbstractC21945k.m70053d(interfaceC8339d);
        this.f25963c = (InterfaceC8337b) AbstractC21945k.m70053d(interfaceC8337b);
    }

    /* renamed from: a */
    public static int m31708a(double d11) {
        return m31722x((d11 / (r1 / r0)) * m31722x(m31713l(d11) * d11));
    }

    /* renamed from: c */
    public static void m31709c(ImageHeaderParser.ImageType imageType, InterfaceC8420w interfaceC8420w, b bVar, InterfaceC8339d interfaceC8339d, DownsampleStrategy downsampleStrategy, int i11, int i12, int i13, int i14, int i15, BitmapFactory.Options options) {
        int i16;
        int i17;
        int i18;
        int iFloor;
        double dFloor;
        int iRound;
        if (i12 <= 0 || i13 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageType);
                return;
            }
            return;
        }
        if (m31716r(i11)) {
            i17 = i12;
            i16 = i13;
        } else {
            i16 = i12;
            i17 = i13;
        }
        float fMo31632b = downsampleStrategy.mo31632b(i16, i17, i14, i15);
        if (fMo31632b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo31632b + " from: " + downsampleStrategy + ", source: [" + i12 + "x" + i13 + "], target: [" + i14 + "x" + i15 + "]");
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRoundingMo31631a = downsampleStrategy.mo31631a(i16, i17, i14, i15);
        if (sampleSizeRoundingMo31631a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f11 = i16;
        float f12 = i17;
        int iM31722x = i16 / m31722x(fMo31632b * f11);
        int iM31722x2 = i17 / m31722x(fMo31632b * f12);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = sampleSizeRoundingMo31631a == sampleSizeRounding ? Math.max(iM31722x, iM31722x2) : Math.min(iM31722x, iM31722x2);
        int i19 = Build.VERSION.SDK_INT;
        if (i19 > 23 || !f25957k.contains(options.outMimeType)) {
            int iMax2 = Math.max(1, Integer.highestOneBit(iMax));
            i18 = (sampleSizeRoundingMo31631a != sampleSizeRounding || ((float) iMax2) >= 1.0f / fMo31632b) ? iMax2 : iMax2 << 1;
        } else {
            i18 = 1;
        }
        options.inSampleSize = i18;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(i18, 8);
            iFloor = (int) Math.ceil(f11 / fMin);
            iRound = (int) Math.ceil(f12 / fMin);
            int i21 = i18 / 8;
            if (i21 > 0) {
                iFloor /= i21;
                iRound /= i21;
            }
        } else {
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f13 = i18;
                iFloor = (int) Math.floor(f11 / f13);
                dFloor = Math.floor(f12 / f13);
            } else if (imageType.isWebp()) {
                if (i19 >= 24) {
                    float f14 = i18;
                    iFloor = Math.round(f11 / f14);
                    iRound = Math.round(f12 / f14);
                } else {
                    float f15 = i18;
                    iFloor = (int) Math.floor(f11 / f15);
                    dFloor = Math.floor(f12 / f15);
                }
            } else if (i16 % i18 == 0 && i17 % i18 == 0) {
                iFloor = i16 / i18;
                iRound = i17 / i18;
            } else {
                int[] iArrM31714m = m31714m(interfaceC8420w, options, bVar, interfaceC8339d);
                iFloor = iArrM31714m[0];
                iRound = iArrM31714m[1];
            }
            iRound = (int) dFloor;
        }
        double dMo31632b = downsampleStrategy.mo31632b(iFloor, iRound, i14, i15);
        options.inTargetDensity = m31708a(dMo31632b);
        options.inDensity = m31713l(dMo31632b);
        if (m31717s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        Log.isLoggable("Downsampler", 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r0;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m31710i(com.bumptech.glide.load.resource.bitmap.InterfaceC8420w r4, android.graphics.BitmapFactory.Options r5, com.bumptech.glide.load.resource.bitmap.C8414q.b r6, com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d r7) {
        /*
            boolean r0 = r5.inJustDecodeBounds
            if (r0 != 0) goto La
            r6.mo31672b()
            r4.mo31747b()
        La:
            int r0 = r5.outWidth
            int r1 = r5.outHeight
            java.lang.String r2 = r5.outMimeType
            java.util.concurrent.locks.Lock r3 = com.bumptech.glide.load.resource.bitmap.AbstractC8400d0.m31682i()
            r3.lock()
            android.graphics.Bitmap r4 = r4.mo31746a(r5)     // Catch: java.lang.IllegalArgumentException -> L23 java.lang.Throwable -> L3f
        L1b:
            java.util.concurrent.locks.Lock r5 = com.bumptech.glide.load.resource.bitmap.AbstractC8400d0.m31682i()
            r5.unlock()
            return r4
        L23:
            r3 = move-exception
            java.io.IOException r0 = m31719u(r3, r0, r1, r2, r5)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = "Downsampler"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L3f
            android.graphics.Bitmap r1 = r5.inBitmap     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L3e
            r7.mo31455b(r1)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            r1 = 0
            r5.inBitmap = r1     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            android.graphics.Bitmap r4 = m31710i(r4, r5, r6, r7)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            goto L1b
        L3d:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3e:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r4 = move-exception
            java.util.concurrent.locks.Lock r5 = com.bumptech.glide.load.resource.bitmap.AbstractC8400d0.m31682i()
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.C8414q.m31710i(com.bumptech.glide.load.resource.bitmap.w, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.q$b, com.bumptech.glide.load.engine.bitmap_recycle.d):android.graphics.Bitmap");
    }

    /* renamed from: j */
    public static String m31711j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* renamed from: k */
    public static synchronized BitmapFactory.Options m31712k() {
        BitmapFactory.Options options;
        Queue queue = f25960n;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            m31721w(options);
        }
        return options;
    }

    /* renamed from: l */
    public static int m31713l(double d11) {
        if (d11 > 1.0d) {
            d11 = 1.0d / d11;
        }
        return (int) Math.round(d11 * 2.147483647E9d);
    }

    /* renamed from: m */
    public static int[] m31714m(InterfaceC8420w interfaceC8420w, BitmapFactory.Options options, b bVar, InterfaceC8339d interfaceC8339d) {
        options.inJustDecodeBounds = true;
        m31710i(interfaceC8420w, options, bVar, interfaceC8339d);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: n */
    public static String m31715n(BitmapFactory.Options options) {
        return m31711j(options.inBitmap);
    }

    /* renamed from: r */
    public static boolean m31716r(int i11) {
        return i11 == 90 || i11 == 270;
    }

    /* renamed from: s */
    public static boolean m31717s(BitmapFactory.Options options) {
        int i11;
        int i12 = options.inTargetDensity;
        return i12 > 0 && (i11 = options.inDensity) > 0 && i12 != i11;
    }

    /* renamed from: t */
    public static void m31718t(int i11, int i12, String str, BitmapFactory.Options options, Bitmap bitmap, int i13, int i14, long j11) {
        m31711j(bitmap);
        m31715n(options);
        int i15 = options.inSampleSize;
        Thread.currentThread().getName();
        AbstractC21941g.m70044a(j11);
    }

    /* renamed from: u */
    public static IOException m31719u(IllegalArgumentException illegalArgumentException, int i11, int i12, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i11 + ", outHeight: " + i12 + ", outMimeType: " + str + ", inBitmap: " + m31715n(options), illegalArgumentException);
    }

    /* renamed from: v */
    public static void m31720v(BitmapFactory.Options options) {
        m31721w(options);
        Queue queue = f25960n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: w */
    public static void m31721w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: x */
    public static int m31722x(double d11) {
        return (int) (d11 + 0.5d);
    }

    /* renamed from: y */
    public static void m31723y(BitmapFactory.Options options, InterfaceC8339d interfaceC8339d, int i11, int i12) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = interfaceC8339d.mo31457d(i11, i12, config);
    }

    /* renamed from: b */
    public final void m31724b(InterfaceC8420w interfaceC8420w, DecodeFormat decodeFormat, boolean z11, boolean z12, BitmapFactory.Options options, int i11, int i12) {
        boolean zHasAlpha;
        if (this.f25965e.m31744g(i11, i12, options, z11, z12)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC8420w.mo31749d().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(decodeFormat);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    /* renamed from: d */
    public InterfaceC8365s m31725d(ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, C14301e c14301e) {
        return m31726e(new InterfaceC8420w.c(parcelFileDescriptor, this.f25964d, this.f25963c), i11, i12, c14301e, f25958l);
    }

    /* renamed from: e */
    public final InterfaceC8365s m31726e(InterfaceC8420w interfaceC8420w, int i11, int i12, C14301e c14301e, b bVar) {
        byte[] bArr = (byte[]) this.f25963c.mo31449b(65536, byte[].class);
        BitmapFactory.Options optionsM31712k = m31712k();
        optionsM31712k.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) c14301e.m50448b(f25952f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) c14301e.m50448b(f25953g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c14301e.m50448b(DownsampleStrategy.f25903h);
        boolean zBooleanValue = ((Boolean) c14301e.m50448b(f25955i)).booleanValue();
        C14300d c14300d = f25956j;
        try {
            return C8403f.m31698d(m31729h(interfaceC8420w, optionsM31712k, downsampleStrategy, decodeFormat, preferredColorSpace, c14301e.m50448b(c14300d) != null && ((Boolean) c14301e.m50448b(c14300d)).booleanValue(), i11, i12, zBooleanValue, bVar), this.f25961a);
        } finally {
            m31720v(optionsM31712k);
            this.f25963c.put(bArr);
        }
    }

    /* renamed from: f */
    public InterfaceC8365s m31727f(InputStream inputStream, int i11, int i12, C14301e c14301e, b bVar) {
        return m31726e(new InterfaceC8420w.b(inputStream, this.f25964d, this.f25963c), i11, i12, c14301e, bVar);
    }

    /* renamed from: g */
    public InterfaceC8365s m31728g(ByteBuffer byteBuffer, int i11, int i12, C14301e c14301e) {
        return m31726e(new InterfaceC8420w.a(byteBuffer, this.f25964d, this.f25963c), i11, i12, c14301e, f25958l);
    }

    /* renamed from: h */
    public final Bitmap m31729h(InterfaceC8420w interfaceC8420w, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z11, int i11, int i12, boolean z12, b bVar) {
        int i13;
        String str;
        ColorSpace colorSpace;
        int iRound;
        long jM70045b = AbstractC21941g.m70045b();
        int[] iArrM31714m = m31714m(interfaceC8420w, options, bVar, this.f25961a);
        int i14 = iArrM31714m[0];
        int i15 = iArrM31714m[1];
        String str2 = options.outMimeType;
        boolean z13 = (i14 == -1 || i15 == -1) ? false : z11;
        int iMo31748c = interfaceC8420w.mo31748c();
        int iM31683j = AbstractC8400d0.m31683j(iMo31748c);
        boolean zM31686m = AbstractC8400d0.m31686m(iMo31748c);
        int i16 = i11;
        if (i16 != Integer.MIN_VALUE) {
            i13 = i12;
        } else if (m31716r(iM31683j)) {
            i13 = i12;
            i16 = i15;
        } else {
            i13 = i12;
            i16 = i14;
        }
        if (i13 == Integer.MIN_VALUE) {
            i13 = m31716r(iM31683j) ? i14 : i15;
        }
        ImageHeaderParser.ImageType imageTypeMo31749d = interfaceC8420w.mo31749d();
        m31709c(imageTypeMo31749d, interfaceC8420w, bVar, this.f25961a, downsampleStrategy, iM31683j, i14, i15, i16, i13, options);
        int i17 = i16;
        int i18 = i13;
        m31724b(interfaceC8420w, decodeFormat, z13, zM31686m, options, i17, i18);
        int i19 = Build.VERSION.SDK_INT;
        if (m31733z(imageTypeMo31749d)) {
            if (i14 < 0 || i15 < 0 || !z12) {
                float f11 = m31717s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                float f12 = options.inSampleSize;
                int iCeil = (int) Math.ceil(i14 / f12);
                int iCeil2 = (int) Math.ceil(i15 / f12);
                iRound = Math.round(iCeil * f11);
                int iRound2 = Math.round(iCeil2 * f11);
                str = "Downsampler";
                Log.isLoggable(str, 2);
                i18 = iRound2;
            } else {
                iRound = i17;
                str = "Downsampler";
            }
            if (iRound > 0 && i18 > 0) {
                m31723y(options, this.f25961a, iRound, i18);
            }
        } else {
            str = "Downsampler";
        }
        if (preferredColorSpace != null) {
            if (i19 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i19 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM31710i = m31710i(interfaceC8420w, options, bVar, this.f25961a);
        bVar.mo31671a(this.f25961a, bitmapM31710i);
        if (Log.isLoggable(str, 2)) {
            m31718t(i14, i15, str2, options, bitmapM31710i, i11, i12, jM70045b);
        }
        if (bitmapM31710i == null) {
            return null;
        }
        bitmapM31710i.setDensity(this.f25962b.densityDpi);
        Bitmap bitmapM31688o = AbstractC8400d0.m31688o(this.f25961a, bitmapM31710i, iMo31748c);
        if (!bitmapM31710i.equals(bitmapM31688o)) {
            this.f25961a.mo31455b(bitmapM31710i);
        }
        return bitmapM31688o;
    }

    /* renamed from: o */
    public boolean m31730o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m31355b();
    }

    /* renamed from: p */
    public boolean m31731p(InputStream inputStream) {
        return true;
    }

    /* renamed from: q */
    public boolean m31732q(ByteBuffer byteBuffer) {
        return true;
    }

    /* renamed from: z */
    public final boolean m31733z(ImageHeaderParser.ImageType imageType) {
        return true;
    }
}
