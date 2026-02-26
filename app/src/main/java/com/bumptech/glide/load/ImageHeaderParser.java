package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);

        private final boolean hasAlpha;

        ImageType(boolean z11) {
            this.hasAlpha = z11;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean isWebp() {
            int i11 = C8310a.f25596a[ordinal()];
            return i11 == 1 || i11 == 2 || i11 == 3;
        }
    }

    /* renamed from: com.bumptech.glide.load.ImageHeaderParser$a */
    public static /* synthetic */ class C8310a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25596a;

        static {
            int[] iArr = new int[ImageType.values().length];
            f25596a = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25596a[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25596a[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    ImageType mo31341a(ByteBuffer byteBuffer);

    /* renamed from: b */
    int mo31342b(ByteBuffer byteBuffer, InterfaceC8337b interfaceC8337b);

    /* renamed from: c */
    ImageType mo31343c(InputStream inputStream);

    /* renamed from: d */
    int mo31344d(InputStream inputStream, InterfaceC8337b interfaceC8337b);
}
