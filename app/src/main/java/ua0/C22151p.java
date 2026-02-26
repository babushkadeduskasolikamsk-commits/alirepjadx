package ua0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: ua0.p */
/* loaded from: classes6.dex */
public final class C22151p extends AbstractC22124j2 {

    /* renamed from: a */
    public char[] f65771a;

    /* renamed from: b */
    public int f65772b;

    public C22151p(char[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f65771a = bufferWithData;
        this.f65772b = bufferWithData.length;
        mo70465b(10);
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: b */
    public void mo70465b(int i11) {
        char[] cArr = this.f65771a;
        if (cArr.length < i11) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.coerceAtLeast(i11, cArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.f65771a = cArrCopyOf;
        }
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: d */
    public int mo70466d() {
        return this.f65772b;
    }

    /* renamed from: e */
    public final void m70621e(char c11) {
        AbstractC22124j2.m70548c(this, 0, 1, null);
        char[] cArr = this.f65771a;
        int iMo70466d = mo70466d();
        this.f65772b = iMo70466d + 1;
        cArr[iMo70466d] = c11;
    }

    @Override // ua0.AbstractC22124j2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public char[] mo70464a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f65771a, mo70466d());
        Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }
}
