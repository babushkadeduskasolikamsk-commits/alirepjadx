package p434nm;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import mm.AbstractC19195b;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nm.b */
/* loaded from: classes4.dex */
public final class C19484b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f57132a;

    /* renamed from: b */
    public final AppBarLayout f57133b;

    /* renamed from: c */
    public final CollapsingToolbarLayout f57134c;

    /* renamed from: d */
    public final CoordinatorLayout f57135d;

    /* renamed from: e */
    public final RecyclerView f57136e;

    /* renamed from: f */
    public final ProgressBar f57137f;

    /* renamed from: g */
    public final ErrorScreenView f57138g;

    /* renamed from: h */
    public final AppCompatTextView f57139h;

    /* renamed from: i */
    public final Toolbar f57140i;

    public C19484b(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, RecyclerView recyclerView, ProgressBar progressBar, ErrorScreenView errorScreenView, AppCompatTextView appCompatTextView, Toolbar toolbar) {
        this.f57132a = constraintLayout;
        this.f57133b = appBarLayout;
        this.f57134c = collapsingToolbarLayout;
        this.f57135d = coordinatorLayout;
        this.f57136e = recyclerView;
        this.f57137f = progressBar;
        this.f57138g = errorScreenView;
        this.f57139h = appCompatTextView;
        this.f57140i = toolbar;
    }

    /* renamed from: a */
    public static C19484b m62438a(View view) {
        int i11 = AbstractC19195b.f55982b;
        AppBarLayout appBarLayout = (AppBarLayout) AbstractC17430b.m56959a(view, i11);
        if (appBarLayout != null) {
            i11 = AbstractC19195b.f55983c;
            CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) AbstractC17430b.m56959a(view, i11);
            if (collapsingToolbarLayout != null) {
                i11 = AbstractC19195b.f55984d;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) AbstractC17430b.m56959a(view, i11);
                if (coordinatorLayout != null) {
                    i11 = AbstractC19195b.f55989i;
                    RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
                    if (recyclerView != null) {
                        i11 = AbstractC19195b.f55990j;
                        ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                        if (progressBar != null) {
                            i11 = AbstractC19195b.f55991k;
                            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                            if (errorScreenView != null) {
                                i11 = AbstractC19195b.f55995o;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                                if (appCompatTextView != null) {
                                    i11 = AbstractC19195b.f55996p;
                                    Toolbar toolbar = (Toolbar) AbstractC17430b.m56959a(view, i11);
                                    if (toolbar != null) {
                                        return new C19484b((ConstraintLayout) view, appBarLayout, collapsingToolbarLayout, coordinatorLayout, recyclerView, progressBar, errorScreenView, appCompatTextView, toolbar);
                                    }
                                }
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
    public ConstraintLayout getRoot() {
        return this.f57132a;
    }
}
