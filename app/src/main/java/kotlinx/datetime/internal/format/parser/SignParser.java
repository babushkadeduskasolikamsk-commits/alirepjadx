package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class SignParser implements InterfaceC18641k {

    /* renamed from: a */
    public final Function2 f54098a;

    /* renamed from: b */
    public final boolean f54099b;

    /* renamed from: c */
    public final String f54100c;

    public SignParser(Function2 isNegativeSetter, boolean z11, String whatThisExpects) {
        Intrinsics.checkNotNullParameter(isNegativeSetter, "isNegativeSetter");
        Intrinsics.checkNotNullParameter(whatThisExpects, "whatThisExpects");
        this.f54098a = isNegativeSetter;
        this.f54099b = z11;
        this.f54100c = whatThisExpects;
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18641k
    /* renamed from: a */
    public Object mo59872a(Object obj, CharSequence input, int i11) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (i11 >= input.length()) {
            return AbstractC18639i.f54119a.m59909b(i11);
        }
        final char cCharAt = input.charAt(i11);
        if (cCharAt == '-') {
            this.f54098a.invoke(obj, Boolean.TRUE);
            return AbstractC18639i.f54119a.m59909b(i11 + 1);
        }
        if (cCharAt != '+' || !this.f54099b) {
            return AbstractC18639i.f54119a.m59908a(i11, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.SignParser$consume$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Expected " + this.this$0.f54100c + " but got " + cCharAt;
                }
            });
        }
        this.f54098a.invoke(obj, Boolean.FALSE);
        return AbstractC18639i.f54119a.m59909b(i11 + 1);
    }

    public String toString() {
        return this.f54100c;
    }
}
