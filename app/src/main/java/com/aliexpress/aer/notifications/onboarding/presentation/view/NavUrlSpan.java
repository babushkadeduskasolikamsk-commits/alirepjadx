package com.aliexpress.aer.notifications.onboarding.presentation.view;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/onboarding/presentation/view/NavUrlSpan;", "Landroid/text/style/URLSpan;", "", "url", "", "color", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/text/TextPaint;", "ds", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "Landroid/view/View;", "widget", "onClick", "(Landroid/view/View;)V", "a", "Ljava/lang/Integer;", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
final class NavUrlSpan extends URLSpan {

    /* renamed from: a, reason: from kotlin metadata */
    public final Integer color;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavUrlSpan(String url, Integer num) {
        super(url);
        Intrinsics.checkNotNullParameter(url, "url");
        this.color = num;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        widget.cancelPendingInputEvents();
        String url = getURL();
        if (url == null || StringsKt.isBlank(url)) {
            return;
        }
        Nav.m30740h(widget.getContext()).m30750D(getURL());
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds2) {
        Intrinsics.checkNotNullParameter(ds2, "ds");
        Integer num = this.color;
        if (num == null) {
            super.updateDrawState(ds2);
        } else {
            ds2.setColor(num.intValue());
            ds2.setUnderlineText(true);
        }
    }
}
