package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import com.adjust.sdk.Constants;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.KotlinVersion;
import kotlin.UByte;
import tv.AbstractC21945k;

/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a */
    public static final byte[] f25891a = "Exif\u0000\u0000".getBytes(Charset.forName(Constants.ENCODING));

    /* renamed from: b */
    public static final int[] f25892b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo31623a();

        /* renamed from: b */
        int mo31624b(byte[] bArr, int i11);

        /* renamed from: c */
        short mo31625c();

        long skip(long j11);
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$a */
    public static final class C8377a implements Reader {

        /* renamed from: a */
        public final ByteBuffer f25893a;

        public C8377a(ByteBuffer byteBuffer) {
            this.f25893a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo31623a() {
            return (mo31625c() << 8) | mo31625c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo31624b(byte[] bArr, int i11) {
            int iMin = Math.min(i11, this.f25893a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f25893a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: c */
        public short mo31625c() throws Reader.EndOfFileException {
            if (this.f25893a.remaining() >= 1) {
                return (short) (this.f25893a.get() & UByte.MAX_VALUE);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j11) {
            int iMin = (int) Math.min(this.f25893a.remaining(), j11);
            ByteBuffer byteBuffer = this.f25893a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$b */
    /* loaded from: classes4.dex */
    public static final class C8378b {

        /* renamed from: a */
        public final ByteBuffer f25894a;

        public C8378b(byte[] bArr, int i11) {
            this.f25894a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i11);
        }

        /* renamed from: a */
        public short m31626a(int i11) {
            if (m31628c(i11, 2)) {
                return this.f25894a.getShort(i11);
            }
            return (short) -1;
        }

        /* renamed from: b */
        public int m31627b(int i11) {
            if (m31628c(i11, 4)) {
                return this.f25894a.getInt(i11);
            }
            return -1;
        }

        /* renamed from: c */
        public final boolean m31628c(int i11, int i12) {
            return this.f25894a.remaining() - i11 >= i12;
        }

        /* renamed from: d */
        public int m31629d() {
            return this.f25894a.remaining();
        }

        /* renamed from: e */
        public void m31630e(ByteOrder byteOrder) {
            this.f25894a.order(byteOrder);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$c */
    /* loaded from: classes4.dex */
    public static final class C8379c implements Reader {

        /* renamed from: a */
        public final InputStream f25895a;

        public C8379c(InputStream inputStream) {
            this.f25895a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo31623a() {
            return (mo31625c() << 8) | mo31625c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo31624b(byte[] bArr, int i11) throws Reader.EndOfFileException {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11 && (i13 = this.f25895a.read(bArr, i12, i11 - i12)) != -1) {
                i12 += i13;
            }
            if (i12 == 0 && i13 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i12;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: c */
        public short mo31625c() throws IOException {
            int i11 = this.f25895a.read();
            if (i11 != -1) {
                return (short) i11;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j11) throws IOException {
            if (j11 < 0) {
                return 0L;
            }
            long j12 = j11;
            while (j12 > 0) {
                long jSkip = this.f25895a.skip(j12);
                if (jSkip <= 0) {
                    if (this.f25895a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j12 -= jSkip;
            }
            return j11 - j12;
        }
    }

    /* renamed from: e */
    public static int m31614e(int i11, int i12) {
        return i11 + 2 + (i12 * 12);
    }

    /* renamed from: h */
    public static boolean m31615h(int i11) {
        return (i11 & 65496) == 65496 || i11 == 19789 || i11 == 18761;
    }

    /* renamed from: k */
    public static int m31616k(C8378b c8378b) {
        ByteOrder byteOrder;
        short sM31626a = c8378b.m31626a(6);
        if (sM31626a == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (sM31626a != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        c8378b.m31630e(byteOrder);
        int iM31627b = c8378b.m31627b(10) + 6;
        short sM31626a2 = c8378b.m31626a(iM31627b);
        for (int i11 = 0; i11 < sM31626a2; i11++) {
            int iM31614e = m31614e(iM31627b, i11);
            if (c8378b.m31626a(iM31614e) == 274) {
                short sM31626a3 = c8378b.m31626a(iM31614e + 2);
                if (sM31626a3 < 1 || sM31626a3 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int iM31627b2 = c8378b.m31627b(iM31614e + 4);
                    if (iM31627b2 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i12 = iM31627b2 + f25892b[sM31626a3];
                        if (i12 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i13 = iM31614e + 8;
                            if (i13 < 0 || i13 > c8378b.m31629d()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i12 >= 0 && i12 + i13 <= c8378b.m31629d()) {
                                    return c8378b.m31626a(i13);
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo31341a(ByteBuffer byteBuffer) {
        return m31618g(new C8377a((ByteBuffer) AbstractC21945k.m70053d(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public int mo31342b(ByteBuffer byteBuffer, InterfaceC8337b interfaceC8337b) {
        return m31617f(new C8377a((ByteBuffer) AbstractC21945k.m70053d(byteBuffer)), (InterfaceC8337b) AbstractC21945k.m70053d(interfaceC8337b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public ImageHeaderParser.ImageType mo31343c(InputStream inputStream) {
        return m31618g(new C8379c((InputStream) AbstractC21945k.m70053d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: d */
    public int mo31344d(InputStream inputStream, InterfaceC8337b interfaceC8337b) {
        return m31617f(new C8379c((InputStream) AbstractC21945k.m70053d(inputStream)), (InterfaceC8337b) AbstractC21945k.m70053d(interfaceC8337b));
    }

    /* renamed from: f */
    public final int m31617f(Reader reader, InterfaceC8337b interfaceC8337b) {
        try {
            if (!m31615h(reader.mo31623a())) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iM31620j = m31620j(reader);
            if (iM31620j == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC8337b.mo31449b(iM31620j, byte[].class);
            try {
                return m31621l(reader, bArr, iM31620j);
            } finally {
                interfaceC8337b.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    /* renamed from: g */
    public final ImageHeaderParser.ImageType m31618g(Reader reader) {
        try {
            int iMo31623a = reader.mo31623a();
            if (iMo31623a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iMo31625c = (iMo31623a << 8) | reader.mo31625c();
            if (iMo31625c == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iMo31625c2 = (iMo31625c << 8) | reader.mo31625c();
            if (iMo31625c2 == -1991225785) {
                reader.skip(21L);
                try {
                    return reader.mo31625c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iMo31625c2 != 1380533830) {
                return m31622m(reader, iMo31625c2);
            }
            reader.skip(4L);
            if (((reader.mo31623a() << 16) | reader.mo31623a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iMo31623a2 = (reader.mo31623a() << 16) | reader.mo31623a();
            if ((iMo31623a2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i11 = iMo31623a2 & KotlinVersion.MAX_COMPONENT_VALUE;
            if (i11 == 88) {
                reader.skip(4L);
                short sMo31625c = reader.mo31625c();
                return (sMo31625c & 2) != 0 ? ImageHeaderParser.ImageType.ANIMATED_WEBP : (sMo31625c & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i11 != 76) {
                return ImageHeaderParser.ImageType.WEBP;
            }
            reader.skip(4L);
            return (reader.mo31625c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: i */
    public final boolean m31619i(byte[] bArr, int i11) {
        boolean z11 = bArr != null && i11 > f25891a.length;
        if (z11) {
            int i12 = 0;
            while (true) {
                byte[] bArr2 = f25891a;
                if (i12 >= bArr2.length) {
                    break;
                }
                if (bArr[i12] != bArr2[i12]) {
                    return false;
                }
                i12++;
            }
        }
        return z11;
    }

    /* renamed from: j */
    public final int m31620j(Reader reader) {
        while (reader.mo31625c() == 255) {
            short sMo31625c = reader.mo31625c();
            if (sMo31625c == 218) {
                return -1;
            }
            if (sMo31625c == 217) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iMo31623a = reader.mo31623a() - 2;
            if (sMo31625c == 225) {
                return iMo31623a;
            }
            long j11 = iMo31623a;
            if (reader.skip(j11) != j11) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    /* renamed from: l */
    public final int m31621l(Reader reader, byte[] bArr, int i11) {
        if (reader.mo31624b(bArr, i11) != i11) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        if (m31619i(bArr, i11)) {
            return m31616k(new C8378b(bArr, i11));
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    /* renamed from: m */
    public final ImageHeaderParser.ImageType m31622m(Reader reader, int i11) {
        if (((reader.mo31623a() << 16) | reader.mo31623a()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iMo31623a = (reader.mo31623a() << 16) | reader.mo31623a();
        if (iMo31623a == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i12 = 0;
        boolean z11 = iMo31623a == 1635150182;
        reader.skip(4L);
        int i13 = i11 - 16;
        if (i13 % 4 == 0) {
            while (i12 < 5 && i13 > 0) {
                int iMo31623a2 = (reader.mo31623a() << 16) | reader.mo31623a();
                if (iMo31623a2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iMo31623a2 == 1635150182) {
                    z11 = true;
                }
                i12++;
                i13 -= 4;
            }
        }
        return z11 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }
}
