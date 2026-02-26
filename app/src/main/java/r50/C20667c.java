package r50;

import kotlin.KotlinVersion;
import kotlin.UByte;

/* renamed from: r50.c */
/* loaded from: classes5.dex */
public final class C20667c {

    /* renamed from: a */
    public final byte[] f60854a;

    /* renamed from: b */
    public int f60855b;

    /* renamed from: c */
    public int f60856c;

    public C20667c(byte[] bArr) {
        this.f60854a = bArr;
    }

    /* renamed from: a */
    public int m66136a() {
        return ((this.f60854a.length - this.f60855b) * 8) - this.f60856c;
    }

    /* renamed from: b */
    public int m66137b(int i11) {
        if (i11 <= 0 || i11 > 32 || i11 > m66136a()) {
            throw new IllegalArgumentException(String.valueOf(i11));
        }
        int i12 = this.f60856c;
        int i13 = 0;
        if (i12 > 0) {
            int i14 = 8 - i12;
            int i15 = i11 < i14 ? i11 : i14;
            int i16 = i14 - i15;
            int i17 = (KotlinVersion.MAX_COMPONENT_VALUE >> (8 - i15)) << i16;
            byte[] bArr = this.f60854a;
            int i18 = this.f60855b;
            int i19 = (i17 & bArr[i18]) >> i16;
            i11 -= i15;
            int i21 = i12 + i15;
            this.f60856c = i21;
            if (i21 == 8) {
                this.f60856c = 0;
                this.f60855b = i18 + 1;
            }
            i13 = i19;
        }
        if (i11 > 0) {
            while (i11 >= 8) {
                int i22 = i13 << 8;
                byte[] bArr2 = this.f60854a;
                int i23 = this.f60855b;
                i13 = (bArr2[i23] & UByte.MAX_VALUE) | i22;
                this.f60855b = i23 + 1;
                i11 -= 8;
            }
            if (i11 > 0) {
                int i24 = 8 - i11;
                int i25 = ((((KotlinVersion.MAX_COMPONENT_VALUE >> i24) << i24) & this.f60854a[this.f60855b]) >> i24) | (i13 << i11);
                this.f60856c += i11;
                return i25;
            }
        }
        return i13;
    }
}
