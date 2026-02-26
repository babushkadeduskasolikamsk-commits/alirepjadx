package pa0;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pa0.g */
/* loaded from: classes6.dex */
public final class C20121g implements InterfaceC20119e {

    /* renamed from: a */
    public final InterfaceC20119e f59050a;

    /* renamed from: b */
    public final Function1 f59051b;

    /* renamed from: c */
    public final boolean f59052c;

    public C20121g(InterfaceC20119e formatter, Function1 allSubFormatsNegative, boolean z11) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        Intrinsics.checkNotNullParameter(allSubFormatsNegative, "allSubFormatsNegative");
        this.f59050a = formatter;
        this.f59051b = allSubFormatsNegative;
        this.f59052c = z11;
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Character ch2 = (z11 || !((Boolean) this.f59051b.invoke(obj)).booleanValue()) ? this.f59052c ? '+' : null : '-';
        if (ch2 != null) {
            builder.append(ch2.charValue());
        }
        this.f59050a.mo64516a(obj, builder, z11 || (ch2 != null && ch2.charValue() == '-'));
    }
}
