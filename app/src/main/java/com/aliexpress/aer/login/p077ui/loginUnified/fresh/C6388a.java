package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.a */
/* loaded from: classes4.dex */
public final class C6388a extends LinkMovementMethod {

    /* renamed from: a */
    public final Function0 f21010a;

    public C6388a(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f21010a = listener;
    }

    /* renamed from: a */
    public final Pair m25196a(TextView textView, MotionEvent motionEvent) {
        return new Pair(Integer.valueOf((((int) motionEvent.getX()) - textView.getTotalPaddingLeft()) + textView.getScrollX()), Integer.valueOf((((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + textView.getScrollY()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.text.style.ClickableSpan[], java.lang.Object] */
    /* renamed from: b */
    public final boolean m25197b(Spannable spannable, int i11, int i12, TextView textView) {
        URLSpan uRLSpan;
        ?? r52 = (ClickableSpan[]) spannable.getSpans(i11, i11, ClickableSpan.class);
        Intrinsics.checkNotNull(r52);
        int i13 = 0;
        if (r52.length == 0) {
            return false;
        }
        if (i12 == 1) {
            int length = r52.length;
            while (true) {
                if (i13 >= length) {
                    uRLSpan = 0;
                    break;
                }
                uRLSpan = r52[i13];
                if (uRLSpan instanceof URLSpan) {
                    break;
                }
                i13++;
            }
            m25198c(uRLSpan instanceof URLSpan ? uRLSpan : null, textView);
        }
        return true;
    }

    /* renamed from: c */
    public final void m25198c(URLSpan uRLSpan, TextView textView) {
        if (uRLSpan != null) {
            if (Intrinsics.areEqual(uRLSpan.getURL(), "https://sell.aliexpress.com/ru/__pc/Zj6CxW2d6V.htm")) {
                this.f21010a.invoke();
            } else {
                uRLSpan.onClick(textView);
            }
        }
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 1 || event.getAction() == 0) {
            Pair pairM25196a = m25196a(widget, event);
            int iIntValue = ((Number) pairM25196a.component1()).intValue();
            int iIntValue2 = ((Number) pairM25196a.component2()).intValue();
            Layout layout = widget.getLayout();
            if (m25197b(buffer, layout.getOffsetForHorizontal(layout.getLineForVertical(iIntValue2), iIntValue), event.getAction(), widget)) {
                return true;
            }
        }
        return super.onTouchEvent(widget, buffer, event);
    }
}
