package nl;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import ml.AbstractC19190b;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nl.e */
/* loaded from: classes4.dex */
public final class C19480e implements InterfaceC17429a {

    /* renamed from: a */
    public final AppBarLayout f57112a;

    /* renamed from: b */
    public final ConstraintLayout f57113b;

    /* renamed from: c */
    public final AppBarLayout f57114c;

    /* renamed from: d */
    public final AppCompatTextView f57115d;

    /* renamed from: e */
    public final AppCompatTextView f57116e;

    /* renamed from: f */
    public final AppCompatImageView f57117f;

    /* renamed from: g */
    public final AppCompatImageView f57118g;

    public C19480e(AppBarLayout appBarLayout, ConstraintLayout constraintLayout, AppBarLayout appBarLayout2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2) {
        this.f57112a = appBarLayout;
        this.f57113b = constraintLayout;
        this.f57114c = appBarLayout2;
        this.f57115d = appCompatTextView;
        this.f57116e = appCompatTextView2;
        this.f57117f = appCompatImageView;
        this.f57118g = appCompatImageView2;
    }

    /* renamed from: a */
    public static C19480e m62427a(View view) {
        int i11 = AbstractC19190b.f55941a;
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
        if (constraintLayout != null) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            i11 = AbstractC19190b.f55942b;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
            if (appCompatTextView != null) {
                i11 = AbstractC19190b.f55943c;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                if (appCompatTextView2 != null) {
                    i11 = AbstractC19190b.f55949i;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                    if (appCompatImageView != null) {
                        i11 = AbstractC19190b.f55966z;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                        if (appCompatImageView2 != null) {
                            return new C19480e(appBarLayout, constraintLayout, appBarLayout, appCompatTextView, appCompatTextView2, appCompatImageView, appCompatImageView2);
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
        return this.f57112a;
    }
}
