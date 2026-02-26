package ua0;

import java.util.Arrays;
import kotlin.UIntArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.g3 */
/* loaded from: classes6.dex */
public final class C22110g3 extends AbstractC22124j2 {

    /* renamed from: a */
    public int[] f65715a;

    /* renamed from: b */
    public int f65716b;

    public /* synthetic */ C22110g3(int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo70464a() {
        return UIntArray.m74465boximpl(m70513f());
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        if (UIntArray.m74473getSizeimpl(this.f65715a) < i11) {
            int[] iArr = this.f65715a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, RangesKt.coerceAtLeast(i11, UIntArray.m74473getSizeimpl(iArr) * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f65715a = UIntArray.m74467constructorimpl(iArrCopyOf);
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65716b;
    }

    /* renamed from: e */
    public final void m70512e(int i11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        int[] iArr = this.f65715a;
        int iMo70466d = mo70466d();
        this.f65716b = iMo70466d + 1;
        UIntArray.m74477setVXSXFK8(iArr, iMo70466d, i11);
    }

    /* renamed from: f */
    public int[] m70513f() {
        int[] iArrCopyOf = Arrays.copyOf(this.f65715a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return UIntArray.m74467constructorimpl(iArrCopyOf);
    }

    public C22110g3(int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65715a = bufferWithData;
        this.f65716b = UIntArray.m74473getSizeimpl(bufferWithData);
        mo70465b(10);
    }
}
