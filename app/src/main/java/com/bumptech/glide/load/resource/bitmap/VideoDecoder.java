package com.bumptech.glide.load.resource.bitmap;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p197ev.C14300d;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import p238g3.AbstractC14711b;

/* loaded from: classes.dex */
public class VideoDecoder implements InterfaceC14302f {

    /* renamed from: d */
    public static final C14300d f25911d = C14300d.m50440a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C8386a());

    /* renamed from: e */
    public static final C14300d f25912e = C14300d.m50440a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C8387b());

    /* renamed from: f */
    public static final C8391f f25913f = new C8391f();

    /* renamed from: g */
    public static final List f25914g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: a */
    public final InterfaceC8390e f25915a;

    /* renamed from: b */
    public final InterfaceC8339d f25916b;

    /* renamed from: c */
    public final C8391f f25917c;

    /* loaded from: classes4.dex */
    public static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$a */
    public class C8386a implements C14300d.b {

        /* renamed from: a */
        public final ByteBuffer f25918a = ByteBuffer.allocate(8);

        @Override // p197ev.C14300d.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31650a(byte[] bArr, Long l11, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f25918a) {
                this.f25918a.position(0);
                messageDigest.update(this.f25918a.putLong(l11.longValue()).array());
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$b */
    public class C8387b implements C14300d.b {

        /* renamed from: a */
        public final ByteBuffer f25919a = ByteBuffer.allocate(4);

        @Override // p197ev.C14300d.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31650a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f25919a) {
                this.f25919a.position(0);
                messageDigest.update(this.f25919a.putInt(num.intValue()).array());
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$c */
    public static final class C8388c implements InterfaceC8390e {
        public C8388c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC8390e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo31653a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC8390e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo31654b(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        public /* synthetic */ C8388c(C8386a c8386a) {
            this();
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$d */
    public static final class C8389d implements InterfaceC8390e {

        /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$d$a */
        /* loaded from: classes4.dex */
        public class a extends MediaDataSource {

            /* renamed from: a */
            public final /* synthetic */ ByteBuffer f25920a;

            public a(ByteBuffer byteBuffer) {
                this.f25920a = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f25920a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j11, byte[] bArr, int i11, int i12) {
                if (j11 >= this.f25920a.limit()) {
                    return -1;
                }
                this.f25920a.position((int) j11);
                int iMin = Math.min(i12, this.f25920a.remaining());
                this.f25920a.get(bArr, i11, iMin);
                return iMin;
            }
        }

        /* renamed from: c */
        public final MediaDataSource m31657c(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC8390e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo31653a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(m31657c(byteBuffer));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC8390e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo31654b(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(m31657c(byteBuffer));
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$e */
    public interface InterfaceC8390e {
        /* renamed from: a */
        void mo31653a(MediaExtractor mediaExtractor, Object obj);

        /* renamed from: b */
        void mo31654b(MediaMetadataRetriever mediaMetadataRetriever, Object obj);
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$f */
    public static class C8391f {
        /* renamed from: a */
        public MediaMetadataRetriever m31660a() {
            return new MediaMetadataRetriever();
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$g */
    public static final class C8392g implements InterfaceC8390e {
        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC8390e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo31653a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC8390e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo31654b(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    public VideoDecoder(InterfaceC8339d interfaceC8339d, InterfaceC8390e interfaceC8390e) {
        this(interfaceC8339d, interfaceC8390e, f25913f);
    }

    /* renamed from: c */
    public static InterfaceC14302f m31637c(InterfaceC8339d interfaceC8339d) {
        return new VideoDecoder(interfaceC8339d, new C8388c(null));
    }

    /* renamed from: d */
    public static InterfaceC14302f m31638d(InterfaceC8339d interfaceC8339d) {
        return new VideoDecoder(interfaceC8339d, new C8389d());
    }

    /* renamed from: e */
    public static Bitmap m31639e(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (m31643j()) {
            try {
                if (m31642i(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    Log.isLoggable("VideoDecoder", 3);
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                Log.isLoggable("VideoDecoder", 3);
                return bitmap;
            }
        }
        return bitmap;
    }

    /* renamed from: g */
    public static Bitmap m31640g(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11) {
        return mediaMetadataRetriever.getFrameAtTime(j11, i11);
    }

    /* renamed from: h */
    public static Bitmap m31641h(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11, int i12, int i13, DownsampleStrategy downsampleStrategy) {
        try {
            int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i16 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i16 == 90 || i16 == 270) {
                i15 = i14;
                i14 = i15;
            }
            float fMo31632b = downsampleStrategy.mo31632b(i14, i15, i12, i13);
            return mediaMetadataRetriever.getScaledFrameAtTime(j11, i11, Math.round(i14 * fMo31632b), Math.round(fMo31632b * i15));
        } catch (Throwable unused) {
            Log.isLoggable("VideoDecoder", 3);
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m31642i(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i11 = Integer.parseInt(strExtractMetadata);
        return (i11 == 7 || i11 == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    /* renamed from: j */
    public static boolean m31643j() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return m31644k();
        }
        int i11 = Build.VERSION.SDK_INT;
        return i11 >= 30 && i11 < 33;
    }

    /* renamed from: k */
    public static boolean m31644k() {
        Iterator it = f25914g.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static InterfaceC14302f m31645m(InterfaceC8339d interfaceC8339d) {
        return new VideoDecoder(interfaceC8339d, new C8392g());
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: a */
    public boolean mo31646a(Object obj, C14301e c14301e) {
        return true;
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: b */
    public InterfaceC8365s mo31647b(Object obj, int i11, int i12, C14301e c14301e) throws Exception {
        long jLongValue = ((Long) c14301e.m50448b(f25911d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) c14301e.m50448b(f25912e);
        if (num == null) {
            num = 2;
        }
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c14301e.m50448b(DownsampleStrategy.f25903h);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.f25902g;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        MediaMetadataRetriever mediaMetadataRetrieverM31660a = this.f25917c.m31660a();
        try {
            this.f25915a.mo31654b(mediaMetadataRetrieverM31660a, obj);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Bitmap bitmapM31648f = m31648f(obj, mediaMetadataRetrieverM31660a, jLongValue, num.intValue(), i11, i12, downsampleStrategy2);
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC14711b.m51823a(mediaMetadataRetrieverM31660a);
            } else {
                mediaMetadataRetrieverM31660a.release();
            }
            return C8403f.m31698d(bitmapM31648f, this.f25916b);
        } catch (Throwable th3) {
            th = th3;
            Throwable th4 = th;
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC14711b.m51823a(mediaMetadataRetrieverM31660a);
                throw th4;
            }
            mediaMetadataRetrieverM31660a.release();
            throw th4;
        }
    }

    /* renamed from: f */
    public final Bitmap m31648f(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11, int i12, int i13, DownsampleStrategy downsampleStrategy) {
        if (m31649l(obj, mediaMetadataRetriever)) {
            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
        }
        Bitmap bitmapM31641h = (Build.VERSION.SDK_INT < 27 || i12 == Integer.MIN_VALUE || i13 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f25901f) ? null : m31641h(mediaMetadataRetriever, j11, i11, i12, i13, downsampleStrategy);
        if (bitmapM31641h == null) {
            bitmapM31641h = m31640g(mediaMetadataRetriever, j11, i11);
        }
        Bitmap bitmapM31639e = m31639e(mediaMetadataRetriever, bitmapM31641h);
        if (bitmapM31639e != null) {
            return bitmapM31639e;
        }
        throw new VideoDecoderException();
    }

    /* renamed from: l */
    public final boolean m31649l(Object obj, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        if (!"video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
            return false;
        }
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        try {
            this.f25915a.mo31653a(mediaExtractor2, obj);
            int trackCount = mediaExtractor2.getTrackCount();
            for (int i11 = 0; i11 < trackCount; i11++) {
                if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i11).getString("mime"))) {
                    mediaExtractor2.release();
                    return true;
                }
            }
            mediaExtractor2.release();
        } catch (Throwable unused) {
            mediaExtractor = mediaExtractor2;
            try {
                Log.isLoggable("VideoDecoder", 3);
                return false;
            } finally {
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
            }
        }
        return false;
    }

    public VideoDecoder(InterfaceC8339d interfaceC8339d, InterfaceC8390e interfaceC8390e, C8391f c8391f) {
        this.f25916b = interfaceC8339d;
        this.f25915a = interfaceC8390e;
        this.f25917c = c8391f;
    }
}
