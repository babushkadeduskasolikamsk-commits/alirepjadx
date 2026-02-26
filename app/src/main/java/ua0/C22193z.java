package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.z */
/* loaded from: classes6.dex */
public final class C22193z extends AbstractC22124j2 {

    /* renamed from: a */
    public double[] f65837a;

    /* renamed from: b */
    public int f65838b;

    public C22193z(double[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65837a = bufferWithData;
        this.f65838b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        double[] dArr = this.f65837a;
        if (dArr.length < i11) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, RangesKt.coerceAtLeast(i11, dArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
            this.f65837a = dArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65838b;
    }

    /* renamed from: e */
    public final void m70695e(double d11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        double[] dArr = this.f65837a;
        int iMo70466d = mo70466d();
        this.f65838b = iMo70466d + 1;
        dArr[iMo70466d] = d11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public double[] mo70464a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f65837a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }
}
