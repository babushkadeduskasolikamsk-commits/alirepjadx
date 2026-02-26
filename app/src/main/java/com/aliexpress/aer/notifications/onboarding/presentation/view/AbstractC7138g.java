package com.aliexpress.aer.notifications.onboarding.presentation.view;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.widget.CheckBox;
import androidx.core.content.ContextCompat;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import p563rq.AbstractC20857b;
import p802z2.AbstractC23300b;

/* renamed from: com.aliexpress.aer.notifications.onboarding.presentation.view.g */
/* loaded from: classes4.dex */
public abstract class AbstractC7138g {
    /* renamed from: b */
    public static final void m27239b(CheckBox checkBox, String str) {
        URLSpan[] uRLSpanArr;
        checkBox.setMovementMethod(LinkMovementMethod.getInstance());
        checkBox.setText(AbstractC23300b.m73718a(str, 63));
        CharSequence text = checkBox.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable == null || (uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) == null || uRLSpanArr.length == 0) {
            return;
        }
        int iM6900d = ContextCompat.m6900d(checkBox.getContext(), AbstractC20857b.f61726a);
        Iterator it = ArrayIteratorKt.iterator(uRLSpanArr);
        while (it.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it.next();
            int spanStart = spannable.getSpanStart(uRLSpan);
            int spanEnd = spannable.getSpanEnd(uRLSpan);
            int spanFlags = spannable.getSpanFlags(uRLSpan);
            String url = uRLSpan.getURL();
            spannable.removeSpan(uRLSpan);
            Intrinsics.checkNotNull(url);
            spannable.setSpan(new NavUrlSpan(url, Integer.valueOf(iM6900d)), spanStart, spanEnd, spanFlags);
        }
    }
}
