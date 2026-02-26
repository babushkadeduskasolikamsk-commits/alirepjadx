package pa0;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oa0.AbstractC19620f;

/* renamed from: pa0.f */
/* loaded from: classes6.dex */
public final class C20120f implements InterfaceC20119e {

    /* renamed from: a */
    public final Function1 f59047a;

    /* renamed from: b */
    public final int f59048b;

    /* renamed from: c */
    public final int f59049c;

    public C20120f(Function1 number, int i11, int i12) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.f59047a = number;
        this.f59048b = i11;
        this.f59049c = i12;
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iIntValue = ((Number) this.f59047a.invoke(obj)).intValue();
        int i11 = AbstractC19620f.m62643b()[this.f59048b];
        int i12 = iIntValue - this.f59049c;
        if (i12 >= 0 && i12 < i11) {
            String strValueOf = String.valueOf(iIntValue % AbstractC19620f.m62643b()[this.f59048b]);
            StringsKt.append(builder, StringsKt.repeat("0", Math.max(0, this.f59048b - strValueOf.length())), strValueOf);
        } else {
            if (iIntValue >= 0) {
                builder.append("+");
            }
            builder.append(String.valueOf(iIntValue));
        }
    }
}
