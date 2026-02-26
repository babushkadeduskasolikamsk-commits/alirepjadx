package ua0;

import java.util.Arrays;
import kotlin.UShortArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.m3 */
/* loaded from: classes6.dex */
public final class C22140m3 extends AbstractC22124j2 {

    /* renamed from: a */
    public short[] f65759a;

    /* renamed from: b */
    public int f65760b;

    public /* synthetic */ C22140m3(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo70464a() {
        return UShortArray.m74649boximpl(m70590f());
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        if (UShortArray.m74657getSizeimpl(this.f65759a) < i11) {
            short[] sArr = this.f65759a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, RangesKt.coerceAtLeast(i11, UShortArray.m74657getSizeimpl(sArr) * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.f65759a = UShortArray.m74651constructorimpl(sArrCopyOf);
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65760b;
    }

    /* renamed from: e */
    public final void m70589e(short s11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        short[] sArr = this.f65759a;
        int iMo70466d = mo70466d();
        this.f65760b = iMo70466d + 1;
        UShortArray.m74661set01HTLdE(sArr, iMo70466d, s11);
    }

    /* renamed from: f */
    public short[] m70590f() {
        short[] sArrCopyOf = Arrays.copyOf(this.f65759a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return UShortArray.m74651constructorimpl(sArrCopyOf);
    }

    public C22140m3(short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65759a = bufferWithData;
        this.f65760b = UShortArray.m74657getSizeimpl(bufferWithData);
        mo70465b(10);
    }
}
