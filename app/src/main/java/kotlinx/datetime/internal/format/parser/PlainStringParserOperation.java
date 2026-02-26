package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import oa0.AbstractC19622h;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class PlainStringParserOperation implements InterfaceC18641k {

    /* renamed from: a */
    public final String f54096a;

    public PlainStringParserOperation(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f54096a = string;
        if (string.length() <= 0) {
            throw new IllegalArgumentException("Empty string is not allowed");
        }
        if (AbstractC19622h.m62647b(string.charAt(0))) {
            throw new IllegalArgumentException(("String '" + string + "' starts with a digit").toString());
        }
        if (AbstractC19622h.m62647b(string.charAt(string.length() - 1))) {
            throw new IllegalArgumentException(("String '" + string + "' ends with a digit").toString());
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18641k
    /* renamed from: a */
    public Object mo59872a(Object obj, final CharSequence input, final int i11) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.f54096a.length() + i11 > input.length()) {
            return AbstractC18639i.f54119a.m59908a(i11, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Unexpected end of input: yet to parse '" + this.this$0.m59887b() + '\'';
                }
            });
        }
        int length = this.f54096a.length();
        for (final int i12 = 0; i12 < length; i12++) {
            if (input.charAt(i11 + i12) != this.f54096a.charAt(i12)) {
                return AbstractC18639i.f54119a.m59908a(i11, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.PlainStringParserOperation$consume$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected ");
                        sb2.append(this.this$0.m59887b());
                        sb2.append(" but got ");
                        CharSequence charSequence = input;
                        int i13 = i11;
                        sb2.append(charSequence.subSequence(i13, i12 + i13 + 1).toString());
                        return sb2.toString();
                    }
                });
            }
        }
        return AbstractC18639i.f54119a.m59909b(i11 + this.f54096a.length());
    }

    /* renamed from: b */
    public final String m59887b() {
        return this.f54096a;
    }

    public String toString() {
        return '\'' + this.f54096a + '\'';
    }
}
