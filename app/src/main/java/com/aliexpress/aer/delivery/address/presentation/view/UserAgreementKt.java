package com.aliexpress.aer.delivery.address.presentation.view;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.aliexpress.aer.delivery.address.util.AbstractC5485f;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import p624ti.AbstractC21879f;

/* loaded from: classes4.dex */
public abstract class UserAgreementKt {
    /* renamed from: a */
    public static final Spannable m21899a(Context context, InterfaceC5403a listener, String mainText, int i11, int i12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        String string = context.getString(AbstractC21879f.f65024f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(AbstractC21879f.f65037s);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(mainText, Arrays.copyOf(new Object[]{string, string2}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        AbstractC5485f.m22106b(spannableStringBuilder, i11, 0, spannableStringBuilder.length());
        AbstractC5485f.m22110f(string, new UserAgreementKt$spannableAgreement$1(listener), str, spannableStringBuilder, i12);
        AbstractC5485f.m22110f(string2, new UserAgreementKt$spannableAgreement$2(listener), str, spannableStringBuilder, i12);
        return spannableStringBuilder;
    }
}
