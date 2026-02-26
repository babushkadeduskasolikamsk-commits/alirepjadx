package p680vm;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;

/* renamed from: vm.f */
/* loaded from: classes4.dex */
public final class C22550f implements InterfaceC17429a {

    /* renamed from: a */
    public final AppBarLayout f67051a;

    /* renamed from: b */
    public final ConstraintLayout f67052b;

    /* renamed from: c */
    public final AppCompatTextView f67053c;

    /* renamed from: d */
    public final AppCompatTextView f67054d;

    /* renamed from: e */
    public final AppCompatImageView f67055e;

    public C22550f(AppBarLayout appBarLayout, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView) {
        this.f67051a = appBarLayout;
        this.f67052b = constraintLayout;
        this.f67053c = appCompatTextView;
        this.f67054d = appCompatTextView2;
        this.f67055e = appCompatImageView;
    }

    /* renamed from: a */
    public static C22550f m71900a(View view) {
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
                        return new C22550f((AppBarLayout) view, constraintLayout, appCompatTextView, appCompatTextView2, appCompatImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AppBarLayout getRoot() {
        return this.f67051a;
    }
}
