package com.bumptech.glide.load.engine.bitmap_recycle;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.f */
/* loaded from: classes.dex */
public final class C8341f implements InterfaceC8336a {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: a */
    public String mo31445a() {
        return "ByteArrayPool";
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: b */
    public int mo31446b() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int mo31447c(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i11) {
        return new byte[i11];
    }
}
