package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.e1 */
/* loaded from: classes6.dex */
public final class C22098e1 extends AbstractC22124j2 {

    /* renamed from: a */
    public long[] f65686a;

    /* renamed from: b */
    public int f65687b;

    public C22098e1(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65686a = bufferWithData;
        this.f65687b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        long[] jArr = this.f65686a;
        if (jArr.length < i11) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, RangesKt.coerceAtLeast(i11, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f65686a = jArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65687b;
    }

    /* renamed from: e */
    public final void m70469e(long j11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        long[] jArr = this.f65686a;
        int iMo70466d = mo70466d();
        this.f65687b = iMo70466d + 1;
        jArr[iMo70466d] = j11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public long[] mo70464a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f65686a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }
}
