package com.aliexpress.aer.delivery.address.util;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.util.c */
/* loaded from: classes4.dex */
public final class C5482c extends ClickableSpan {

    /* renamed from: a */
    public final SpannableStringBuilder f18803a;

    /* renamed from: b */
    public final int f18804b;

    /* renamed from: c */
    public final Function0 f18805c;

    public C5482c(SpannableStringBuilder allText, int i11, Function0 onClick) {
        Intrinsics.checkNotNullParameter(allText, "allText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.f18803a = allText;
        this.f18804b = i11;
        this.f18805c = onClick;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.f18805c.invoke();
        if (widget instanceof TextView) {
            ((TextView) widget).setText(this.f18803a);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds2) {
        Intrinsics.checkNotNullParameter(ds2, "ds");
        ds2.setColor(this.f18804b);
        ds2.setUnderlineText(false);
    }
}
