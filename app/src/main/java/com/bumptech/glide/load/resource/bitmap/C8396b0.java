package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p197ev.InterfaceC14298b;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.b0 */
/* loaded from: classes4.dex */
public final class C8396b0 extends AbstractC8404g {

    /* renamed from: c */
    public static final byte[] f25928c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(InterfaceC14298b.f42224a);

    /* renamed from: b */
    public final int f25929b;

    public C8396b0(int i11) {
        AbstractC21945k.m70050a(i11 > 0, "roundingRadius must be greater than 0.");
        this.f25929b = i11;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8404g
    /* renamed from: b */
    public Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        return AbstractC8400d0.m31689p(interfaceC8339d, bitmap, this.f25929b);
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        return (obj instanceof C8396b0) && this.f25929b == ((C8396b0) obj).f25929b;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return AbstractC21946l.m70070p(-569625254, AbstractC21946l.m70069o(this.f25929b));
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f25928c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f25929b).array());
    }
}
