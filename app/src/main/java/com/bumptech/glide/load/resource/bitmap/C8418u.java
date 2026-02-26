package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.security.MessageDigest;
import p197ev.InterfaceC14298b;

/* renamed from: com.bumptech.glide.load.resource.bitmap.u */
/* loaded from: classes4.dex */
public class C8418u extends AbstractC8404g {

    /* renamed from: b */
    public static final byte[] f25969b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(InterfaceC14298b.f42224a);

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8404g
    /* renamed from: b */
    public Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        return AbstractC8400d0.m31679f(interfaceC8339d, bitmap, i11, i12);
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        return obj instanceof C8418u;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return 1572326941;
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f25969b);
    }
}
