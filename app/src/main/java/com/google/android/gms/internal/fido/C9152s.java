package com.google.android.gms.internal.fido;

import java.io.IOException;
import kotlin.UByte;

/* renamed from: com.google.android.gms.internal.fido.s */
/* loaded from: classes5.dex */
public final class C9152s extends C9154u {

    /* renamed from: h */
    public final char[] f28849h;

    public C9152s(String str, String str2) {
        C9151r c9151r = new C9151r("base16()", "0123456789ABCDEF".toCharArray());
        super(c9151r, null);
        this.f28849h = new char[512];
        AbstractC9143j.m34647c(c9151r.f28842b.length == 16);
        for (int i11 = 0; i11 < 256; i11++) {
            this.f28849h[i11] = c9151r.m34655a(i11 >>> 4);
            this.f28849h[i11 | 256] = c9151r.m34655a(i11 & 15);
        }
    }

    @Override // com.google.android.gms.internal.fido.C9154u, com.google.android.gms.internal.fido.AbstractC9155v
    /* renamed from: a */
    public final void mo34657a(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
        AbstractC9143j.m34649e(0, i12, bArr.length);
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = bArr[i13] & UByte.MAX_VALUE;
            appendable.append(this.f28849h[i14]);
            appendable.append(this.f28849h[i14 | 256]);
        }
    }
}
