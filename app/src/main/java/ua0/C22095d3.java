package ua0;

import java.util.Arrays;
import kotlin.UByteArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.d3 */
/* loaded from: classes6.dex */
public final class C22095d3 extends AbstractC22124j2 {

    /* renamed from: a */
    public byte[] f65681a;

    /* renamed from: b */
    public int f65682b;

    public /* synthetic */ C22095d3(byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo70464a() {
        return UByteArray.m74386boximpl(m70468f());
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        if (UByteArray.m74394getSizeimpl(this.f65681a) < i11) {
            byte[] bArr = this.f65681a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, RangesKt.coerceAtLeast(i11, UByteArray.m74394getSizeimpl(bArr) * 2));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.f65681a = UByteArray.m74388constructorimpl(bArrCopyOf);
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65682b;
    }

    /* renamed from: e */
    public final void m70467e(byte b11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        byte[] bArr = this.f65681a;
        int iMo70466d = mo70466d();
        this.f65682b = iMo70466d + 1;
        UByteArray.m74398setVurrAj0(bArr, iMo70466d, b11);
    }

    /* renamed from: f */
    public byte[] m70468f() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f65681a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return UByteArray.m74388constructorimpl(bArrCopyOf);
    }

    public C22095d3(byte[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65681a = bufferWithData;
        this.f65682b = UByteArray.m74394getSizeimpl(bufferWithData);
        mo70465b(10);
    }
}
