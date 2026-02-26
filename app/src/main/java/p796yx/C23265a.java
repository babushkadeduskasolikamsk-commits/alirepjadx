package p796yx;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: yx.a */
/* loaded from: classes4.dex */
public final class C23265a {

    /* renamed from: a */
    public byte[] f69275a;

    /* renamed from: b */
    public int f69276b;

    public C23265a(int i11) {
        this.f69275a = new byte[i11];
    }

    /* renamed from: a */
    public final byte[] m73631a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f69275a, this.f69276b);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* renamed from: b */
    public final void m73632b(byte b11) {
        int i11 = this.f69276b;
        byte[] bArr = this.f69275a;
        if (i11 >= bArr.length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.f69275a = bArrCopyOf;
        }
        byte[] bArr2 = this.f69275a;
        int i12 = this.f69276b;
        this.f69276b = i12 + 1;
        bArr2[i12] = b11;
    }
}
