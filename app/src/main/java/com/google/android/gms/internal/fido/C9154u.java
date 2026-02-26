package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.math.RoundingMode;
import kotlin.UByte;

/* renamed from: com.google.android.gms.internal.fido.u */
/* loaded from: classes5.dex */
public class C9154u extends AbstractC9155v {

    /* renamed from: f */
    public final C9151r f28850f;

    /* renamed from: g */
    public final Character f28851g;

    public C9154u(C9151r c9151r, Character ch2) {
        this.f28850f = c9151r;
        if (ch2 != null && c9151r.m34656b('=')) {
            throw new IllegalArgumentException(AbstractC9144k.m34651a("Padding character %s was already in alphabet", ch2));
        }
        this.f28851g = ch2;
    }

    @Override // com.google.android.gms.internal.fido.AbstractC9155v
    /* renamed from: a */
    public void mo34657a(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        AbstractC9143j.m34649e(0, i12, bArr.length);
        while (i13 < i12) {
            m34659e(appendable, bArr, i13, Math.min(this.f28850f.f28846f, i12 - i13));
            i13 += this.f28850f.f28846f;
        }
    }

    @Override // com.google.android.gms.internal.fido.AbstractC9155v
    /* renamed from: b */
    public final int mo34658b(int i11) {
        C9151r c9151r = this.f28850f;
        return c9151r.f28845e * AbstractC9157x.m34662a(i11, c9151r.f28846f, RoundingMode.CEILING);
    }

    /* renamed from: e */
    public final void m34659e(Appendable appendable, byte[] bArr, int i11, int i12) throws IOException {
        AbstractC9143j.m34649e(i11, i11 + i12, bArr.length);
        int i13 = 0;
        AbstractC9143j.m34647c(i12 <= this.f28850f.f28846f);
        long j11 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            j11 = (j11 | (bArr[i11 + i14] & UByte.MAX_VALUE)) << 8;
        }
        int i15 = ((i12 + 1) * 8) - this.f28850f.f28844d;
        while (i13 < i12 * 8) {
            C9151r c9151r = this.f28850f;
            appendable.append(c9151r.m34655a(c9151r.f28843c & ((int) (j11 >>> (i15 - i13)))));
            i13 += this.f28850f.f28844d;
        }
        if (this.f28851g != null) {
            while (i13 < this.f28850f.f28846f * 8) {
                this.f28851g.getClass();
                appendable.append('=');
                i13 += this.f28850f.f28844d;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9154u) {
            C9154u c9154u = (C9154u) obj;
            if (this.f28850f.equals(c9154u.f28850f)) {
                Character ch2 = this.f28851g;
                Character ch3 = c9154u.f28851g;
                if (ch2 == ch3) {
                    return true;
                }
                if (ch2 != null && ch2.equals(ch3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f28850f.hashCode();
        Character ch2 = this.f28851g;
        return iHashCode ^ (ch2 == null ? 0 : ch2.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        sb2.append(this.f28850f);
        if (8 % this.f28850f.f28844d != 0) {
            if (this.f28851g == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(this.f28851g);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public C9154u(String str, String str2, Character ch2) {
        this(new C9151r(str, str2.toCharArray()), ch2);
    }
}
