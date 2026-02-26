package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.InterfaceC18637g;

/* renamed from: kotlinx.datetime.internal.format.parser.b */
/* loaded from: classes6.dex */
public final class C18632b extends AbstractC18635e {

    /* renamed from: c */
    public final String f54106c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18632b(String expected) {
        super(Integer.valueOf(expected.length()), "the predefined string " + expected, null);
        Intrinsics.checkNotNullParameter(expected, "expected");
        this.f54106c = expected;
    }

    @Override // kotlinx.datetime.internal.format.parser.AbstractC18635e
    /* renamed from: a */
    public InterfaceC18637g mo59894a(Object obj, CharSequence input, int i11, int i12) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.areEqual(input.subSequence(i11, i12).toString(), this.f54106c)) {
            return null;
        }
        return new InterfaceC18637g.e(this.f54106c);
    }
}
