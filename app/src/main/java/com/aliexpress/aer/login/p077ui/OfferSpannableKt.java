package com.aliexpress.aer.login.p077ui;

import android.content.Context;
import android.text.SpannableStringBuilder;
import cl.AbstractC3714h;
import com.aliexpress.aer.login.p077ui.loginByPhone.InterfaceC6359i;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import p777yc.AbstractC23182d;
import tk.AbstractC21890g;

/* loaded from: classes4.dex */
public abstract class OfferSpannableKt {
    /* renamed from: a */
    public static final SpannableStringBuilder m23370a(Context context, InterfaceC6359i listener, String mainText) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        String string = context.getString(AbstractC21890g.f65177b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(AbstractC23182d.f69108u);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(AbstractC23182d.f69114x);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(mainText, Arrays.copyOf(new Object[]{string, string2, string3}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        AbstractC3714h.m16037f(string, new OfferSpannableKt$buildDetailsOfferSpannable$1(listener), str, spannableStringBuilder);
        AbstractC3714h.m16037f(string2, new OfferSpannableKt$buildDetailsOfferSpannable$2(listener), str, spannableStringBuilder);
        AbstractC3714h.m16037f(string3, new OfferSpannableKt$buildDetailsOfferSpannable$3(listener), str, spannableStringBuilder);
        return spannableStringBuilder;
    }
}
