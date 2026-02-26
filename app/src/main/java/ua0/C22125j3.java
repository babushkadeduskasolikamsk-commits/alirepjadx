package ua0;

import java.util.Arrays;
import kotlin.ULongArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.j3 */
/* loaded from: classes6.dex */
public final class C22125j3 extends AbstractC22124j2 {

    /* renamed from: a */
    public long[] f65740a;

    /* renamed from: b */
    public int f65741b;

    public /* synthetic */ C22125j3(long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo70464a() {
        return ULongArray.m74544boximpl(m70550f());
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        if (ULongArray.m74552getSizeimpl(this.f65740a) < i11) {
            long[] jArr = this.f65740a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, RangesKt.coerceAtLeast(i11, ULongArray.m74552getSizeimpl(jArr) * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f65740a = ULongArray.m74546constructorimpl(jArrCopyOf);
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65741b;
    }

    /* renamed from: e */
    public final void m70549e(long j11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        long[] jArr = this.f65740a;
        int iMo70466d = mo70466d();
        this.f65741b = iMo70466d + 1;
        ULongArray.m74556setk8EXiF4(jArr, iMo70466d, j11);
    }

    /* renamed from: f */
    public long[] m70550f() {
        long[] jArrCopyOf = Arrays.copyOf(this.f65740a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return ULongArray.m74546constructorimpl(jArrCopyOf);
    }

    public C22125j3(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65740a = bufferWithData;
        this.f65741b = ULongArray.m74552getSizeimpl(bufferWithData);
        mo70465b(10);
    }
}
