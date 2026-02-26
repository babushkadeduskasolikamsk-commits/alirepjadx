package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* renamed from: androidx.appcompat.widget.t0 */
/* loaded from: classes.dex */
public abstract class AbstractC0673t0 {

    /* renamed from: androidx.appcompat.widget.t0$a */
    public static class a {
        /* renamed from: a */
        public static void m2477a(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* renamed from: a */
    public static void m2476a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a.m2477a(view, charSequence);
        } else {
            ViewOnLongClickListenerC0679w0.m2482g(view, charSequence);
        }
    }
}
