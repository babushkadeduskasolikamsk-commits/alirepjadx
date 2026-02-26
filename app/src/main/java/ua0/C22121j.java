package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.j */
/* loaded from: classes6.dex */
public final class C22121j extends AbstractC22124j2 {

    /* renamed from: a */
    public byte[] f65732a;

    /* renamed from: b */
    public int f65733b;

    public C22121j(byte[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65732a = bufferWithData;
        this.f65733b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        byte[] bArr = this.f65732a;
        if (bArr.length < i11) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, RangesKt.coerceAtLeast(i11, bArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.f65732a = bArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65733b;
    }

    /* renamed from: e */
    public final void m70544e(byte b11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        byte[] bArr = this.f65732a;
        int iMo70466d = mo70466d();
        this.f65733b = iMo70466d + 1;
        bArr[iMo70466d] = b11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public byte[] mo70464a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f65732a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}
