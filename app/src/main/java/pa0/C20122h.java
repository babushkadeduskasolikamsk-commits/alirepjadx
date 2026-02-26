package pa0;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import oa0.AbstractC19620f;

/* renamed from: pa0.h */
/* loaded from: classes6.dex */
public final class C20122h implements InterfaceC20119e {

    /* renamed from: a */
    public final Function1 f59053a;

    /* renamed from: b */
    public final int f59054b;

    /* renamed from: c */
    public final Integer f59055c;

    public C20122h(Function1 number, int i11, Integer num) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.f59053a = number;
        this.f59054b = i11;
        this.f59055c = num;
        if (i11 < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + i11 + ") is negative").toString());
        }
        if (i11 <= 9) {
            return;
        }
        throw new IllegalArgumentException(("The minimum number of digits (" + i11 + ") exceeds the length of an Int").toString());
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        StringBuilder sb2 = new StringBuilder();
        int iIntValue = ((Number) this.f59053a.invoke(obj)).intValue();
        if (z11 && iIntValue < 0) {
            iIntValue = -iIntValue;
        }
        if (this.f59055c != null && iIntValue >= AbstractC19620f.m62643b()[this.f59055c.intValue()]) {
            sb2.append('+');
        }
        if (Math.abs(iIntValue) >= AbstractC19620f.m62643b()[this.f59054b - 1]) {
            sb2.append(iIntValue);
        } else if (iIntValue >= 0) {
            sb2.append(iIntValue + AbstractC19620f.m62643b()[this.f59054b]);
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(0), "deleteCharAt(...)");
        } else {
            sb2.append(iIntValue - AbstractC19620f.m62643b()[this.f59054b]);
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(1), "deleteCharAt(...)");
        }
        builder.append(sb2);
    }
}
