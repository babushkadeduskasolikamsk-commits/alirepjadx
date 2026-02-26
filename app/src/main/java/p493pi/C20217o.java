package p493pi;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.o */
/* loaded from: classes4.dex */
public final class C20217o implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f59375a;

    /* renamed from: b */
    public final LinearLayout f59376b;

    /* renamed from: c */
    public final TextView f59377c;

    public C20217o(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView) {
        this.f59375a = linearLayout;
        this.f59376b = linearLayout2;
        this.f59377c = textView;
    }

    /* renamed from: a */
    public static C20217o m64732a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i11 = AbstractC23180b.f68860C1;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            return new C20217o(linearLayout, linearLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f59375a;
    }
}
