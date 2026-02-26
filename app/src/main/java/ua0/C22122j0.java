package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.j0 */
/* loaded from: classes6.dex */
public final class C22122j0 extends AbstractC22124j2 {

    /* renamed from: a */
    public float[] f65734a;

    /* renamed from: b */
    public int f65735b;

    public C22122j0(float[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65734a = bufferWithData;
        this.f65735b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        float[] fArr = this.f65734a;
        if (fArr.length < i11) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, RangesKt.coerceAtLeast(i11, fArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.f65734a = fArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65735b;
    }

    /* renamed from: e */
    public final void m70546e(float f11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        float[] fArr = this.f65734a;
        int iMo70466d = mo70466d();
        this.f65735b = iMo70466d + 1;
        fArr[iMo70466d] = f11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public float[] mo70464a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f65734a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }
}
