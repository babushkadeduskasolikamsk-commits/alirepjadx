package p680vm;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.appbar.AppBarLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;

/* renamed from: vm.g */
/* loaded from: classes4.dex */
public final class C22551g implements InterfaceC17429a {

    /* renamed from: a */
    public final AppBarLayout f67056a;

    /* renamed from: b */
    public final ConstraintLayout f67057b;

    /* renamed from: c */
    public final AppCompatTextView f67058c;

    /* renamed from: d */
    public final AppCompatTextView f67059d;

    /* renamed from: e */
    public final AppCompatImageView f67060e;

    /* renamed from: f */
    public final Guideline f67061f;

    /* renamed from: g */
    public final Guideline f67062g;

    public C22551g(AppBarLayout appBarLayout, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView, Guideline guideline, Guideline guideline2) {
        this.f67056a = appBarLayout;
        this.f67057b = constraintLayout;
        this.f67058c = appCompatTextView;
        this.f67059d = appCompatTextView2;
        this.f67060e = appCompatImageView;
        this.f67061f = guideline;
        this.f67062g = guideline2;
    }

    /* renamed from: a */
    public static C22551g m71902a(View view) {
        int i11 = AbstractC22266d.f66050b;
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
        if (constraintLayout != null) {
            i11 = AbstractC22266d.f66054d;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
            if (appCompatTextView != null) {
                i11 = AbstractC22266d.f66056e;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                if (appCompatTextView2 != null) {
                    i11 = AbstractC22266d.f66062h;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                    if (appCompatImageView != null) {
                        i11 = AbstractC22266d.f66080u;
                        Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
                        if (guideline != null) {
                            i11 = AbstractC22266d.f66063h0;
                            Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                            if (guideline2 != null) {
                                return new C22551g((AppBarLayout) view, constraintLayout, appCompatTextView, appCompatTextView2, appCompatImageView, guideline, guideline2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AppBarLayout getRoot() {
        return this.f67056a;
    }
}
