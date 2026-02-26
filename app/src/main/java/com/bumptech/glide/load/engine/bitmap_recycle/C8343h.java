package com.bumptech.glide.load.engine.bitmap_recycle;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.h */
/* loaded from: classes4.dex */
public final class C8343h implements InterfaceC8336a {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: a */
    public String mo31445a() {
        return "IntegerArrayPool";
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: b */
    public int mo31446b() {
        return 4;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int mo31447c(int[] iArr) {
        return iArr.length;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8336a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i11) {
        return new int[i11];
    }
}
