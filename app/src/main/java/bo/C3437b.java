package bo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p715wn.AbstractC22788b;
import p715wn.AbstractC22789c;

/* renamed from: bo.b */
/* loaded from: classes4.dex */
public final class C3437b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f12026a;

    /* renamed from: b */
    public final AppCompatImageView f12027b;

    /* renamed from: c */
    public final AppCompatImageView f12028c;

    /* renamed from: d */
    public final LinearLayout f12029d;

    /* renamed from: e */
    public final ConstraintLayout f12030e;

    /* renamed from: f */
    public final AppCompatImageView f12031f;

    /* renamed from: g */
    public final TextView f12032g;

    public C3437b(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView3, TextView textView) {
        this.f12026a = constraintLayout;
        this.f12027b = appCompatImageView;
        this.f12028c = appCompatImageView2;
        this.f12029d = linearLayout;
        this.f12030e = constraintLayout2;
        this.f12031f = appCompatImageView3;
        this.f12032g = textView;
    }

    /* renamed from: a */
    public static C3437b m15310a(View view) {
        int i11 = AbstractC22788b.f67662b;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
        if (appCompatImageView != null) {
            i11 = AbstractC22788b.f67663c;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
            if (appCompatImageView2 != null) {
                i11 = AbstractC22788b.f67664d;
                LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                if (linearLayout != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i11 = AbstractC22788b.f67665e;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                    if (appCompatImageView3 != null) {
                        i11 = AbstractC22788b.f67666f;
                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView != null) {
                            return new C3437b(constraintLayout, appCompatImageView, appCompatImageView2, linearLayout, constraintLayout, appCompatImageView3, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C3437b m15311c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC22789c.f67676c, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m15310a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f12026a;
    }
}
