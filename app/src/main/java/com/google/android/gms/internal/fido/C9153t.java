package com.google.android.gms.internal.fido;

import java.io.IOException;
import kotlin.UByte;

/* renamed from: com.google.android.gms.internal.fido.t */
/* loaded from: classes5.dex */
public final class C9153t extends C9154u {
    public C9153t(String str, String str2, Character ch2) {
        C9151r c9151r = new C9151r(str, str2.toCharArray());
        super(c9151r, ch2);
        AbstractC9143j.m34647c(c9151r.f28842b.length == 64);
    }

    @Override // com.google.android.gms.internal.fido.C9154u, com.google.android.gms.internal.fido.AbstractC9155v
    /* renamed from: a */
    public final void mo34657a(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        AbstractC9143j.m34649e(0, i12, bArr.length);
        for (int i14 = i12; i14 >= 3; i14 -= 3) {
            int i15 = bArr[i13] & UByte.MAX_VALUE;
            int i16 = ((bArr[i13 + 1] & UByte.MAX_VALUE) << 8) | (i15 << 16) | (bArr[i13 + 2] & UByte.MAX_VALUE);
            appendable.append(this.f28850f.m34655a(i16 >>> 18));
            appendable.append(this.f28850f.m34655a((i16 >>> 12) & 63));
            appendable.append(this.f28850f.m34655a((i16 >>> 6) & 63));
            appendable.append(this.f28850f.m34655a(i16 & 63));
            i13 += 3;
        }
        if (i13 < i12) {
            m34659e(appendable, bArr, i13, i12 - i13);
        }
    }
}
