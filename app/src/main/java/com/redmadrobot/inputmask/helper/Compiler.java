package com.redmadrobot.inputmask.helper;

import com.redmadrobot.inputmask.model.Notation;
import com.redmadrobot.inputmask.model.State;
import com.redmadrobot.inputmask.model.state.EOLState;
import com.redmadrobot.inputmask.model.state.FixedState;
import com.redmadrobot.inputmask.model.state.FreeState;
import com.redmadrobot.inputmask.model.state.OptionalValueState;
import com.redmadrobot.inputmask.model.state.ValueState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes5.dex */
public final class Compiler {

    /* renamed from: a */
    public final List f38481a;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lcom/redmadrobot/inputmask/helper/Compiler$FormatError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class FormatError extends Exception {
    }

    public Compiler(List customNotations) {
        Intrinsics.checkNotNullParameter(customNotations, "customNotations");
        this.f38481a = customNotations;
    }

    /* renamed from: a */
    public final State m46530a(String formatString) {
        Intrinsics.checkNotNullParameter(formatString, "formatString");
        return m46531b(new C12761b().m46556d(formatString), false, false, null);
    }

    /* renamed from: b */
    public final State m46531b(String str, boolean z11, boolean z12, Character ch2) {
        if (str.length() == 0) {
            return new EOLState();
        }
        char cFirst = StringsKt.first(str);
        if (cFirst == '[') {
            if (ch2 == null || '\\' != ch2.charValue()) {
                return m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(cFirst));
            }
        } else if (cFirst == '{') {
            if (ch2 == null || '\\' != ch2.charValue()) {
                return m46531b(StringsKt.drop(str, 1), false, true, Character.valueOf(cFirst));
            }
        } else if (cFirst == ']') {
            if (ch2 == null || '\\' != ch2.charValue()) {
                return m46531b(StringsKt.drop(str, 1), false, false, Character.valueOf(cFirst));
            }
        } else if (cFirst == '}') {
            if (ch2 == null || '\\' != ch2.charValue()) {
                return m46531b(StringsKt.drop(str, 1), false, false, Character.valueOf(cFirst));
            }
        } else if (cFirst == '\\' && (ch2 == null || '\\' != ch2.charValue())) {
            return m46531b(StringsKt.drop(str, 1), z11, z12, Character.valueOf(cFirst));
        }
        return z11 ? cFirst == '0' ? new ValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(cFirst)), new ValueState.StateType.Numeric()) : cFirst == 'A' ? new ValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(cFirst)), new ValueState.StateType.Literal()) : cFirst == '_' ? new ValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(cFirst)), new ValueState.StateType.AlphaNumeric()) : cFirst == 8230 ? new ValueState(m46533d(ch2)) : cFirst == '9' ? new OptionalValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(cFirst)), new OptionalValueState.StateType.Numeric()) : cFirst == 'a' ? new OptionalValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(cFirst)), new OptionalValueState.StateType.Literal()) : cFirst == '-' ? new OptionalValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(cFirst)), new OptionalValueState.StateType.AlphaNumeric()) : m46532c(cFirst, str) : z12 ? new FixedState(m46531b(StringsKt.drop(str, 1), false, true, Character.valueOf(cFirst)), cFirst) : new FreeState(m46531b(StringsKt.drop(str, 1), false, false, Character.valueOf(cFirst)), cFirst);
    }

    /* renamed from: c */
    public final State m46532c(char c11, String str) throws FormatError {
        for (Notation notation : this.f38481a) {
            if (notation.getCharacter() == c11) {
                return notation.isOptional() ? new OptionalValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(c11)), new OptionalValueState.StateType.Custom(c11, notation.getCharacterSet())) : new ValueState(m46531b(StringsKt.drop(str, 1), true, false, Character.valueOf(c11)), new ValueState.StateType.Custom(c11, notation.getCharacterSet()));
            }
        }
        throw new FormatError();
    }

    /* renamed from: d */
    public final ValueState.StateType m46533d(Character ch2) {
        return ((ch2 != null && ch2.charValue() == '0') || (ch2 != null && ch2.charValue() == '9')) ? new ValueState.StateType.Numeric() : ((ch2 != null && ch2.charValue() == 'A') || (ch2 != null && ch2.charValue() == 'a')) ? new ValueState.StateType.Literal() : ((ch2 != null && ch2.charValue() == '_') || (ch2 != null && ch2.charValue() == '-')) ? new ValueState.StateType.AlphaNumeric() : (ch2 != null && ch2.charValue() == 8230) ? new ValueState.StateType.AlphaNumeric() : (ch2 != null && ch2.charValue() == '[') ? new ValueState.StateType.AlphaNumeric() : m46534e(ch2);
    }

    /* renamed from: e */
    public final ValueState.StateType m46534e(Character ch2) throws FormatError {
        for (Notation notation : this.f38481a) {
            char character = notation.getCharacter();
            if (ch2 != null && character == ch2.charValue()) {
                return new ValueState.StateType.Custom(ch2.charValue(), notation.getCharacterSet());
            }
        }
        throw new FormatError();
    }
}
