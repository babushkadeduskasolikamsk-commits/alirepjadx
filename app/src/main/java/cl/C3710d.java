package cl;

import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: cl.d */
/* loaded from: classes4.dex */
public final class C3710d extends ClickableSpan {

    /* renamed from: a */
    public final SpannableStringBuilder f12639a;

    /* renamed from: b */
    public final Function0 f12640b;

    public C3710d(SpannableStringBuilder allText, Function0 onClick) {
        Intrinsics.checkNotNullParameter(allText, "allText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.f12639a = allText;
        this.f12640b = onClick;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.f12640b.invoke();
        if (widget instanceof TextView) {
            ((TextView) widget).setText(this.f12639a);
        }
    }
}
