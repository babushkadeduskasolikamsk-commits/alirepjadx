package cl;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: cl.h */
/* loaded from: classes4.dex */
public abstract class AbstractC3714h {
    /* renamed from: b */
    public static final SpannableString m16033b(String fullText, String targetText, TextAppearanceSpan textAppearanceSpan) {
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(textAppearanceSpan, "textAppearanceSpan");
        Pair pairM16034c = m16034c(fullText, targetText);
        int iIntValue = ((Number) pairM16034c.component1()).intValue();
        int iIntValue2 = ((Number) pairM16034c.component2()).intValue();
        SpannableString spannableString = new SpannableString(fullText);
        spannableString.setSpan(textAppearanceSpan, iIntValue, iIntValue2, 33);
        return spannableString;
    }

    /* renamed from: c */
    public static final Pair m16034c(String str, String str2) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        return new Pair(Integer.valueOf(iIndexOf$default), Integer.valueOf(str2.length() + iIndexOf$default));
    }

    /* renamed from: d */
    public static final void m16035d(final Function0 function0, int i11, int i12, SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.setSpan(new C3710d(spannableStringBuilder, new Function0() { // from class: cl.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC3714h.m16036e(function0);
            }
        }), i11, i12, 34);
    }

    /* renamed from: e */
    public static final Unit m16036e(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    public static final void m16037f(String spannableString, Function0 event, String formatMainText, SpannableStringBuilder spannableStringBuilder) {
        Intrinsics.checkNotNullParameter(spannableString, "spannableString");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(formatMainText, "formatMainText");
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "spannableStringBuilder");
        Pair pairM16034c = m16034c(formatMainText, spannableString);
        m16035d(event, ((Number) pairM16034c.component1()).intValue(), ((Number) pairM16034c.component2()).intValue(), spannableStringBuilder);
    }
}
