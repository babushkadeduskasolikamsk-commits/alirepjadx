package pa0;

import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import oa0.AbstractC19620f;
import oa0.C19615a;

/* renamed from: pa0.d */
/* loaded from: classes6.dex */
public final class C20118d implements InterfaceC20119e {

    /* renamed from: a */
    public final Function1 f59043a;

    /* renamed from: b */
    public final int f59044b;

    /* renamed from: c */
    public final int f59045c;

    /* renamed from: d */
    public final List f59046d;

    public C20118d(Function1 number, int i11, int i12, List zerosToAdd) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(zerosToAdd, "zerosToAdd");
        this.f59043a = number;
        this.f59044b = i11;
        this.f59045c = i12;
        this.f59046d = zerosToAdd;
        if (1 > i11 || i11 >= 10) {
            throw new IllegalArgumentException(("The minimum number of digits (" + i11 + ") is not in range 1..9").toString());
        }
        if (i11 > i12 || i12 >= 10) {
            throw new IllegalArgumentException(("The maximum number of digits (" + i12 + ") is not in range " + i11 + "..9").toString());
        }
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iM62635b = ((C19615a) this.f59043a.invoke(obj)).m62635b(this.f59045c);
        int i11 = 0;
        while (this.f59045c > this.f59044b + i11) {
            int i12 = i11 + 1;
            if (iM62635b % AbstractC19620f.m62643b()[i12] != 0) {
                break;
            } else {
                i11 = i12;
            }
        }
        int iIntValue = ((Number) this.f59046d.get((this.f59045c - i11) - 1)).intValue();
        if (i11 >= iIntValue) {
            i11 -= iIntValue;
        }
        String strSubstring = String.valueOf((iM62635b / AbstractC19620f.m62643b()[i11]) + AbstractC19620f.m62643b()[this.f59045c - i11]).substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        builder.append(strSubstring);
    }
}
