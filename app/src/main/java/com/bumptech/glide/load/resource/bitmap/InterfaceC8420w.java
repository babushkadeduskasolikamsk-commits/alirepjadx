package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.AbstractC8311a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8323k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import tv.AbstractC21935a;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.w */
/* loaded from: classes.dex */
public interface InterfaceC8420w {

    /* renamed from: com.bumptech.glide.load.resource.bitmap.w$a */
    public static final class a implements InterfaceC8420w {

        /* renamed from: a */
        public final ByteBuffer f25978a;

        /* renamed from: b */
        public final List f25979b;

        /* renamed from: c */
        public final InterfaceC8337b f25980c;

        public a(ByteBuffer byteBuffer, List list, InterfaceC8337b interfaceC8337b) {
            this.f25978a = byteBuffer;
            this.f25979b = list;
            this.f25980c = interfaceC8337b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: a */
        public Bitmap mo31746a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(m31750e(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: b */
        public void mo31747b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: c */
        public int mo31748c() {
            return AbstractC8311a.m31347c(this.f25979b, AbstractC21935a.m70031d(this.f25978a), this.f25980c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo31749d() {
            return AbstractC8311a.m31351g(this.f25979b, AbstractC21935a.m70031d(this.f25978a));
        }

        /* renamed from: e */
        public final InputStream m31750e() {
            return AbstractC21935a.m70034g(AbstractC21935a.m70031d(this.f25978a));
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.w$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC8420w {

        /* renamed from: a */
        public final C8323k f25981a;

        /* renamed from: b */
        public final InterfaceC8337b f25982b;

        /* renamed from: c */
        public final List f25983c;

        public b(InputStream inputStream, List list, InterfaceC8337b interfaceC8337b) {
            this.f25982b = (InterfaceC8337b) AbstractC21945k.m70053d(interfaceC8337b);
            this.f25983c = (List) AbstractC21945k.m70053d(list);
            this.f25981a = new C8323k(inputStream, interfaceC8337b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: a */
        public Bitmap mo31746a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f25981a.mo31356a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: b */
        public void mo31747b() {
            this.f25981a.m31382b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: c */
        public int mo31748c() {
            return AbstractC8311a.m31346b(this.f25983c, this.f25981a.mo31356a(), this.f25982b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo31749d() {
            return AbstractC8311a.m31350f(this.f25983c, this.f25981a.mo31356a(), this.f25982b);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.w$c */
    /* loaded from: classes4.dex */
    public static final class c implements InterfaceC8420w {

        /* renamed from: a */
        public final InterfaceC8337b f25984a;

        /* renamed from: b */
        public final List f25985b;

        /* renamed from: c */
        public final ParcelFileDescriptorRewinder f25986c;

        public c(ParcelFileDescriptor parcelFileDescriptor, List list, InterfaceC8337b interfaceC8337b) {
            this.f25984a = (InterfaceC8337b) AbstractC21945k.m70053d(interfaceC8337b);
            this.f25985b = (List) AbstractC21945k.m70053d(list);
            this.f25986c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: a */
        public Bitmap mo31746a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f25986c.mo31356a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: b */
        public void mo31747b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: c */
        public int mo31748c() {
            return AbstractC8311a.m31345a(this.f25985b, this.f25986c, this.f25984a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC8420w
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo31749d() {
            return AbstractC8311a.m31349e(this.f25985b, this.f25986c, this.f25984a);
        }
    }

    /* renamed from: a */
    Bitmap mo31746a(BitmapFactory.Options options);

    /* renamed from: b */
    void mo31747b();

    /* renamed from: c */
    int mo31748c();

    /* renamed from: d */
    ImageHeaderParser.ImageType mo31749d();
}
