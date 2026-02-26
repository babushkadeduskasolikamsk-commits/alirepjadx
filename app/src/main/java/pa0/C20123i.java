package pa0;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pa0.i */
/* loaded from: classes6.dex */
public final class C20123i implements InterfaceC20119e {

    /* renamed from: a */
    public final InterfaceC20119e f59056a;

    /* renamed from: b */
    public final int f59057b;

    public C20123i(InterfaceC20119e formatter, int i11) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        this.f59056a = formatter;
        this.f59057b = i11;
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        StringBuilder sb2 = new StringBuilder();
        this.f59056a.mo64516a(obj, sb2, z11);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "let(...)");
        int length = this.f59057b - string.length();
        for (int i11 = 0; i11 < length; i11++) {
            builder.append(' ');
        }
        builder.append(string);
    }
}
