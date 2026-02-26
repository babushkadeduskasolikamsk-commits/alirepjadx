package pa0;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pa0.k */
/* loaded from: classes6.dex */
public final class C20125k implements InterfaceC20119e {

    /* renamed from: a */
    public final Function1 f59059a;

    /* renamed from: b */
    public final int f59060b;

    public C20125k(Function1 number, int i11) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.f59059a = number;
        this.f59060b = i11;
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
        String strValueOf = String.valueOf(((Number) this.f59059a.invoke(obj)).intValue());
        int length = this.f59060b - strValueOf.length();
        for (int i11 = 0; i11 < length; i11++) {
            builder.append('0');
        }
        builder.append(strValueOf);
    }
}
