package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.e */
/* loaded from: classes.dex */
public class C8340e implements InterfaceC8339d {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: a */
    public void mo31454a(int i11) {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: b */
    public void mo31455b(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: c */
    public Bitmap mo31456c(int i11, int i12, Bitmap.Config config) {
        return Bitmap.createBitmap(i11, i12, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    public void clearMemory() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    /* renamed from: d */
    public Bitmap mo31457d(int i11, int i12, Bitmap.Config config) {
        return mo31456c(i11, i12, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d
    public void setSizeMultiplier(float f11) {
    }
}
