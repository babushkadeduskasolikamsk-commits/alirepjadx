package p493pi;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.b */
/* loaded from: classes4.dex */
public final class C20200b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59185a;

    /* renamed from: b */
    public final Guideline f59186b;

    /* renamed from: c */
    public final ConstraintLayout f59187c;

    /* renamed from: d */
    public final Guideline f59188d;

    /* renamed from: e */
    public final ConstraintLayout f59189e;

    /* renamed from: f */
    public final TextView f59190f;

    public C20200b(ConstraintLayout constraintLayout, Guideline guideline, ConstraintLayout constraintLayout2, Guideline guideline2, ConstraintLayout constraintLayout3, TextView textView) {
        this.f59185a = constraintLayout;
        this.f59186b = guideline;
        this.f59187c = constraintLayout2;
        this.f59188d = guideline2;
        this.f59189e = constraintLayout3;
        this.f59190f = textView;
    }

    /* renamed from: a */
    public static C20200b m64698a(View view) {
        int i11 = AbstractC23180b.f68895T;
        Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
        if (guideline != null) {
            i11 = AbstractC23180b.f68862D0;
            ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
            if (constraintLayout != null) {
                i11 = AbstractC23180b.f68914b1;
                Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                if (guideline2 != null) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                    i11 = AbstractC23180b.f68932h1;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        return new C20200b(constraintLayout2, guideline, constraintLayout, guideline2, constraintLayout2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f59185a;
    }
}
