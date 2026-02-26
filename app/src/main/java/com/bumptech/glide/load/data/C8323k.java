package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.InterfaceC8317e;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import com.taobao.accs.utl.UtilityImpl;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: classes.dex */
public final class C8323k implements InterfaceC8317e {

    /* renamed from: a */
    public final RecyclableBufferedInputStream f25631a;

    /* renamed from: com.bumptech.glide.load.data.k$a */
    public static final class a implements InterfaceC8317e.a {

        /* renamed from: a */
        public final InterfaceC8337b f25632a;

        public a(InterfaceC8337b interfaceC8337b) {
            this.f25632a = interfaceC8337b;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC8317e mo31358a(InputStream inputStream) {
            return new C8323k(inputStream, this.f25632a);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        public Class getDataClass() {
            return InputStream.class;
        }
    }

    public C8323k(InputStream inputStream, InterfaceC8337b interfaceC8337b) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, interfaceC8337b);
        this.f25631a = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(UtilityImpl.TNET_FILE_SIZE);
    }

    /* renamed from: b */
    public void m31382b() {
        this.f25631a.m31635b();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8317e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InputStream mo31356a() {
        this.f25631a.reset();
        return this.f25631a;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8317e
    public void cleanup() {
        this.f25631a.m31636c();
    }
}
