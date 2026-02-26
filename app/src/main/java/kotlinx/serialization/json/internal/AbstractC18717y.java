package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import sa0.InterfaceC21492f;

/* renamed from: kotlinx.serialization.json.internal.y */
/* loaded from: classes3.dex */
public abstract class AbstractC18717y {
    /* renamed from: a */
    public static final JsonDecodingException m60249a(Number value, String key, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(output, "output");
        return m60253e(-1, m60261m(value, key, output));
    }

    /* renamed from: b */
    public static final JsonEncodingException m60250b(Number value, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(output, "output");
        return new JsonEncodingException("Unexpected special floating-point value " + value + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m60259k(output, 0, 1, null)));
    }

    /* renamed from: c */
    public static final JsonEncodingException m60251c(Number value, String key, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(output, "output");
        return new JsonEncodingException(m60261m(value, key, output));
    }

    /* renamed from: d */
    public static final JsonEncodingException m60252d(InterfaceC21492f keyDescriptor) {
        Intrinsics.checkNotNullParameter(keyDescriptor, "keyDescriptor");
        return new JsonEncodingException("Value of type '" + keyDescriptor.mo68986h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* renamed from: e */
    public static final JsonDecodingException m60253e(int i11, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (i11 >= 0) {
            message = "Unexpected JSON token at offset " + i11 + ": " + message;
        }
        return new JsonDecodingException(message);
    }

    /* renamed from: f */
    public static final JsonDecodingException m60254f(int i11, String message, CharSequence input) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(input, "input");
        return m60253e(i11, message + "\nJSON input: " + ((Object) m60258j(input, i11)));
    }

    /* renamed from: g */
    public static final JsonDecodingException m60255g(String key, String input) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(input, "input");
        return m60253e(-1, "Encountered an unknown key '" + key + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + ((Object) m60259k(input, 0, 1, null)));
    }

    /* renamed from: h */
    public static final Void m60256h(AbstractC18669a abstractC18669a, String entity) {
        Intrinsics.checkNotNullParameter(abstractC18669a, "<this>");
        Intrinsics.checkNotNullParameter(entity, "entity");
        abstractC18669a.m60029w("Trailing comma before the end of JSON " + entity, abstractC18669a.f54184a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw new KotlinNothingValueException();
    }

    /* renamed from: i */
    public static /* synthetic */ Void m60257i(AbstractC18669a abstractC18669a, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "object";
        }
        return m60256h(abstractC18669a, str);
    }

    /* renamed from: j */
    public static final CharSequence m60258j(CharSequence charSequence, int i11) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i11 != -1) {
                int i12 = i11 - 30;
                int i13 = i11 + 30;
                return (i12 <= 0 ? "" : ".....") + charSequence.subSequence(RangesKt.coerceAtLeast(i12, 0), RangesKt.coerceAtMost(i13, charSequence.length())).toString() + (i13 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* renamed from: k */
    public static /* synthetic */ CharSequence m60259k(CharSequence charSequence, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = -1;
        }
        return m60258j(charSequence, i11);
    }

    /* renamed from: l */
    public static final Void m60260l(AbstractC18669a abstractC18669a, Number result) {
        Intrinsics.checkNotNullParameter(abstractC18669a, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC18669a.m59990x(abstractC18669a, "Unexpected special floating-point value " + result + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: m */
    public static final String m60261m(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m60259k(str2, 0, 1, null));
    }
}
