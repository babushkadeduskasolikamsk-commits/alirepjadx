package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: com.google.zxing.e */
/* loaded from: classes5.dex */
public final class C12601e {

    /* renamed from: a */
    public final String f37753a;

    /* renamed from: b */
    public final byte[] f37754b;

    /* renamed from: c */
    public final int f37755c;

    /* renamed from: d */
    public AbstractC12602f[] f37756d;

    /* renamed from: e */
    public final BarcodeFormat f37757e;

    /* renamed from: f */
    public Map f37758f;

    /* renamed from: g */
    public final long f37759g;

    public C12601e(String str, byte[] bArr, AbstractC12602f[] abstractC12602fArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, abstractC12602fArr, barcodeFormat, System.currentTimeMillis());
    }

    /* renamed from: a */
    public Map m45741a() {
        return this.f37758f;
    }

    /* renamed from: b */
    public String m45742b() {
        return this.f37753a;
    }

    /* renamed from: c */
    public void m45743c(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f37758f == null) {
            this.f37758f = new EnumMap(ResultMetadataType.class);
        }
        this.f37758f.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.f37753a;
    }

    public C12601e(String str, byte[] bArr, AbstractC12602f[] abstractC12602fArr, BarcodeFormat barcodeFormat, long j11) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, abstractC12602fArr, barcodeFormat, j11);
    }

    public C12601e(String str, byte[] bArr, int i11, AbstractC12602f[] abstractC12602fArr, BarcodeFormat barcodeFormat, long j11) {
        this.f37753a = str;
        this.f37754b = bArr;
        this.f37755c = i11;
        this.f37756d = abstractC12602fArr;
        this.f37757e = barcodeFormat;
        this.f37758f = null;
        this.f37759g = j11;
    }
}
