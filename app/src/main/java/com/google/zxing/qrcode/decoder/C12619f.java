package com.google.zxing.qrcode.decoder;

import com.google.zxing.AbstractC12602f;

/* renamed from: com.google.zxing.qrcode.decoder.f */
/* loaded from: classes5.dex */
public final class C12619f {

    /* renamed from: a */
    public final boolean f37778a;

    public C12619f(boolean z11) {
        this.f37778a = z11;
    }

    /* renamed from: a */
    public void m45775a(AbstractC12602f[] abstractC12602fArr) {
        if (!this.f37778a || abstractC12602fArr == null || abstractC12602fArr.length < 3) {
            return;
        }
        AbstractC12602f abstractC12602f = abstractC12602fArr[0];
        abstractC12602fArr[0] = abstractC12602fArr[2];
        abstractC12602fArr[2] = abstractC12602f;
    }
}
