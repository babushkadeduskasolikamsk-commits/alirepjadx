package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import com.taobao.accs.utl.UtilityImpl;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import tv.AbstractC21935a;

/* renamed from: com.bumptech.glide.load.a */
/* loaded from: classes.dex */
public abstract class AbstractC8311a {

    /* renamed from: com.bumptech.glide.load.a$a */
    /* loaded from: classes4.dex */
    public class a implements h {

        /* renamed from: a */
        public final /* synthetic */ InputStream f25597a;

        public a(InputStream inputStream) {
            this.f25597a = inputStream;
        }

        @Override // com.bumptech.glide.load.AbstractC8311a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo31353a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo31343c(this.f25597a);
            } finally {
                this.f25597a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$b */
    public class b implements h {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f25598a;

        public b(ByteBuffer byteBuffer) {
            this.f25598a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.AbstractC8311a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo31353a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo31341a(this.f25598a);
            } finally {
                AbstractC21935a.m70031d(this.f25598a);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$c */
    /* loaded from: classes4.dex */
    public class c implements h {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f25599a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC8337b f25600b;

        public c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC8337b interfaceC8337b) {
            this.f25599a = parcelFileDescriptorRewinder;
            this.f25600b = interfaceC8337b;
        }

        @Override // com.bumptech.glide.load.AbstractC8311a.h
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo31353a(ImageHeaderParser imageHeaderParser) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            RecyclableBufferedInputStream recyclableBufferedInputStream2 = null;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f25599a.mo31356a().getFileDescriptor()), this.f25600b);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                ImageHeaderParser.ImageType imageTypeMo31343c = imageHeaderParser.mo31343c(recyclableBufferedInputStream);
                recyclableBufferedInputStream.m31636c();
                this.f25599a.mo31356a();
                return imageTypeMo31343c;
            } catch (Throwable th3) {
                th = th3;
                recyclableBufferedInputStream2 = recyclableBufferedInputStream;
                if (recyclableBufferedInputStream2 != null) {
                    recyclableBufferedInputStream2.m31636c();
                }
                this.f25599a.mo31356a();
                throw th;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$d */
    public class d implements g {

        /* renamed from: a */
        public final /* synthetic */ ByteBuffer f25601a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC8337b f25602b;

        public d(ByteBuffer byteBuffer, InterfaceC8337b interfaceC8337b) {
            this.f25601a = byteBuffer;
            this.f25602b = interfaceC8337b;
        }

        @Override // com.bumptech.glide.load.AbstractC8311a.g
        /* renamed from: a */
        public int mo31354a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo31342b(this.f25601a, this.f25602b);
            } finally {
                AbstractC21935a.m70031d(this.f25601a);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$e */
    /* loaded from: classes4.dex */
    public class e implements g {

        /* renamed from: a */
        public final /* synthetic */ InputStream f25603a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC8337b f25604b;

        public e(InputStream inputStream, InterfaceC8337b interfaceC8337b) {
            this.f25603a = inputStream;
            this.f25604b = interfaceC8337b;
        }

        @Override // com.bumptech.glide.load.AbstractC8311a.g
        /* renamed from: a */
        public int mo31354a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo31344d(this.f25603a, this.f25604b);
            } finally {
                this.f25603a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$f */
    /* loaded from: classes4.dex */
    public class f implements g {

        /* renamed from: a */
        public final /* synthetic */ ParcelFileDescriptorRewinder f25605a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC8337b f25606b;

        public f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC8337b interfaceC8337b) {
            this.f25605a = parcelFileDescriptorRewinder;
            this.f25606b = interfaceC8337b;
        }

        @Override // com.bumptech.glide.load.AbstractC8311a.g
        /* renamed from: a */
        public int mo31354a(ImageHeaderParser imageHeaderParser) throws Throwable {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            RecyclableBufferedInputStream recyclableBufferedInputStream2 = null;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f25605a.mo31356a().getFileDescriptor()), this.f25606b);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                int iMo31344d = imageHeaderParser.mo31344d(recyclableBufferedInputStream, this.f25606b);
                recyclableBufferedInputStream.m31636c();
                this.f25605a.mo31356a();
                return iMo31344d;
            } catch (Throwable th3) {
                th = th3;
                recyclableBufferedInputStream2 = recyclableBufferedInputStream;
                if (recyclableBufferedInputStream2 != null) {
                    recyclableBufferedInputStream2.m31636c();
                }
                this.f25605a.mo31356a();
                throw th;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$g */
    public interface g {
        /* renamed from: a */
        int mo31354a(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: com.bumptech.glide.load.a$h */
    public interface h {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo31353a(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: a */
    public static int m31345a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC8337b interfaceC8337b) {
        return m31348d(list, new f(parcelFileDescriptorRewinder, interfaceC8337b));
    }

    /* renamed from: b */
    public static int m31346b(List list, InputStream inputStream, InterfaceC8337b interfaceC8337b) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC8337b);
        }
        inputStream.mark(UtilityImpl.TNET_FILE_SIZE);
        return m31348d(list, new e(inputStream, interfaceC8337b));
    }

    /* renamed from: c */
    public static int m31347c(List list, ByteBuffer byteBuffer, InterfaceC8337b interfaceC8337b) {
        if (byteBuffer == null) {
            return -1;
        }
        return m31348d(list, new d(byteBuffer, interfaceC8337b));
    }

    /* renamed from: d */
    public static int m31348d(List list, g gVar) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iMo31354a = gVar.mo31354a((ImageHeaderParser) list.get(i11));
            if (iMo31354a != -1) {
                return iMo31354a;
            }
        }
        return -1;
    }

    /* renamed from: e */
    public static ImageHeaderParser.ImageType m31349e(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC8337b interfaceC8337b) {
        return m31352h(list, new c(parcelFileDescriptorRewinder, interfaceC8337b));
    }

    /* renamed from: f */
    public static ImageHeaderParser.ImageType m31350f(List list, InputStream inputStream, InterfaceC8337b interfaceC8337b) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC8337b);
        }
        inputStream.mark(UtilityImpl.TNET_FILE_SIZE);
        return m31352h(list, new a(inputStream));
    }

    /* renamed from: g */
    public static ImageHeaderParser.ImageType m31351g(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m31352h(list, new b(byteBuffer));
    }

    /* renamed from: h */
    public static ImageHeaderParser.ImageType m31352h(List list, h hVar) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ImageHeaderParser.ImageType imageTypeMo31353a = hVar.mo31353a((ImageHeaderParser) list.get(i11));
            if (imageTypeMo31353a != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeMo31353a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
