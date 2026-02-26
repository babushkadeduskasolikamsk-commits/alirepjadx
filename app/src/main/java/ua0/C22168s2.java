package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.s2 */
/* loaded from: classes6.dex */
public final class C22168s2 extends AbstractC22124j2 {

    /* renamed from: a */
    public short[] f65799a;

    /* renamed from: b */
    public int f65800b;

    public C22168s2(short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65799a = bufferWithData;
        this.f65800b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        short[] sArr = this.f65799a;
        if (sArr.length < i11) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, RangesKt.coerceAtLeast(i11, sArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.f65799a = sArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65800b;
    }

    /* renamed from: e */
    public final void m70647e(short s11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        short[] sArr = this.f65799a;
        int iMo70466d = mo70466d();
        this.f65800b = iMo70466d + 1;
        sArr[iMo70466d] = s11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public short[] mo70464a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f65799a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }
}
