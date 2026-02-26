package com.aliexpress.aer.delivery.address.util;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.delivery.address.util.f */
/* loaded from: classes4.dex */
public abstract class AbstractC5485f {
    /* renamed from: b */
    public static final void m22106b(Spannable spannable, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        spannable.setSpan(new ForegroundColorSpan(i11), i12, i13, 17);
    }

    /* renamed from: c */
    public static final Pair m22107c(String str, String str2) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        return new Pair(Integer.valueOf(iIndexOf$default), Integer.valueOf(str2.length() + iIndexOf$default));
    }

    /* renamed from: d */
    public static final void m22108d(final Function0 function0, int i11, int i12, SpannableStringBuilder spannableStringBuilder, int i13) {
        spannableStringBuilder.setSpan(new C5482c(spannableStringBuilder, i13, new Function0() { // from class: com.aliexpress.aer.delivery.address.util.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC5485f.m22109e(function0);
            }
        }), i11, i12, 34);
    }

    /* renamed from: e */
    public static final Unit m22109e(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    public static final void m22110f(String spannableString, Function0 event, String formatMainText, SpannableStringBuilder spannableStringBuilder, int i11) {
        Intrinsics.checkNotNullParameter(spannableString, "spannableString");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(formatMainText, "formatMainText");
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "spannableStringBuilder");
        Pair pairM22107c = m22107c(formatMainText, spannableString);
        m22108d(event, ((Number) pairM22107c.component1()).intValue(), ((Number) pairM22107c.component2()).intValue(), spannableStringBuilder, i11);
    }
}
