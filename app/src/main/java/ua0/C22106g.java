package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.g */
/* loaded from: classes6.dex */
public final class C22106g extends AbstractC22124j2 {

    /* renamed from: a */
    public boolean[] f65697a;

    /* renamed from: b */
    public int f65698b;

    public C22106g(boolean[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65697a = bufferWithData;
        this.f65698b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        boolean[] zArr = this.f65697a;
        if (zArr.length < i11) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, RangesKt.coerceAtLeast(i11, zArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
            this.f65697a = zArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65698b;
    }

    /* renamed from: e */
    public final void m70492e(boolean z11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        boolean[] zArr = this.f65697a;
        int iMo70466d = mo70466d();
        this.f65698b = iMo70466d + 1;
        zArr[iMo70466d] = z11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean[] mo70464a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f65697a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }
}
