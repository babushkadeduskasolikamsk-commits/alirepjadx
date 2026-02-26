package p417mj;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import kotlin.jvm.internal.Intrinsics;
import p365kj.AbstractC17785i;

/* renamed from: mj.a */
/* loaded from: classes4.dex */
public final class C19184a {

    /* renamed from: a */
    public static final C19184a f55915a = new C19184a();

    /* renamed from: a */
    public final TextView m61491a(Context context, CharSequence text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textViewM61492b = m61492b(context, text);
        TextViewCompat.m7799q(textViewM61492b, AbstractC17785i.f53008i);
        return textViewM61492b;
    }

    /* renamed from: b */
    public final TextView m61492b(Context context, CharSequence charSequence) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return textView;
    }
}
