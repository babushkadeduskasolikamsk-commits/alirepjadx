package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.t0 */
/* loaded from: classes6.dex */
public final class C22170t0 extends AbstractC22124j2 {

    /* renamed from: a */
    public int[] f65803a;

    /* renamed from: b */
    public int f65804b;

    public C22170t0(int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65803a = bufferWithData;
        this.f65804b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        int[] iArr = this.f65803a;
        if (iArr.length < i11) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, RangesKt.coerceAtLeast(i11, iArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f65803a = iArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65804b;
    }

    /* renamed from: e */
    public final void m70650e(int i11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        int[] iArr = this.f65803a;
        int iMo70466d = mo70466d();
        this.f65804b = iMo70466d + 1;
        iArr[iMo70466d] = i11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int[] mo70464a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f65803a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }
}
