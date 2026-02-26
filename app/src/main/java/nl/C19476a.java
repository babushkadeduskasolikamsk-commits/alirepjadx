package nl;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import ml.AbstractC19190b;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nl.a */
/* loaded from: classes4.dex */
public final class C19476a implements InterfaceC17429a {

    /* renamed from: a */
    public final View f57086a;

    /* renamed from: b */
    public final FrameLayout f57087b;

    /* renamed from: c */
    public final View f57088c;

    /* renamed from: d */
    public final FrameLayout f57089d;

    /* renamed from: e */
    public final AppCompatImageView f57090e;

    /* renamed from: f */
    public final AppCompatImageView f57091f;

    /* renamed from: g */
    public final AppCompatImageView f57092g;

    /* renamed from: h */
    public final Guideline f57093h;

    /* renamed from: i */
    public final AppCompatTextView f57094i;

    /* renamed from: j */
    public final AppCompatTextView f57095j;

    /* renamed from: k */
    public final Group f57096k;

    /* renamed from: l */
    public final Flow f57097l;

    /* renamed from: m */
    public final AppCompatTextView f57098m;

    /* renamed from: n */
    public final Guideline f57099n;

    public C19476a(View view, FrameLayout frameLayout, View view2, FrameLayout frameLayout2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, Guideline guideline, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, Group group, Flow flow, AppCompatTextView appCompatTextView3, Guideline guideline2) {
        this.f57086a = view;
        this.f57087b = frameLayout;
        this.f57088c = view2;
        this.f57089d = frameLayout2;
        this.f57090e = appCompatImageView;
        this.f57091f = appCompatImageView2;
        this.f57092g = appCompatImageView3;
        this.f57093h = guideline;
        this.f57094i = appCompatTextView;
        this.f57095j = appCompatTextView2;
        this.f57096k = group;
        this.f57097l = flow;
        this.f57098m = appCompatTextView3;
        this.f57099n = guideline2;
    }

    /* renamed from: a */
    public static C19476a m62417a(View view) {
        View viewM56959a;
        int i11 = AbstractC19190b.f55944d;
        FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
        if (frameLayout != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC19190b.f55948h))) != null) {
            i11 = AbstractC19190b.f55950j;
            FrameLayout frameLayout2 = (FrameLayout) AbstractC17430b.m56959a(view, i11);
            if (frameLayout2 != null) {
                i11 = AbstractC19190b.f55954n;
                AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                if (appCompatImageView != null) {
                    i11 = AbstractC19190b.f55955o;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                    if (appCompatImageView2 != null) {
                        i11 = AbstractC19190b.f55956p;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                        if (appCompatImageView3 != null) {
                            i11 = AbstractC19190b.f55957q;
                            Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
                            if (guideline != null) {
                                i11 = AbstractC19190b.f55958r;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                                if (appCompatTextView != null) {
                                    i11 = AbstractC19190b.f55960t;
                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                                    if (appCompatTextView2 != null) {
                                        i11 = AbstractC19190b.f55962v;
                                        Group group = (Group) AbstractC17430b.m56959a(view, i11);
                                        if (group != null) {
                                            i11 = AbstractC19190b.f55963w;
                                            Flow flow = (Flow) AbstractC17430b.m56959a(view, i11);
                                            if (flow != null) {
                                                i11 = AbstractC19190b.f55964x;
                                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                                                if (appCompatTextView3 != null) {
                                                    i11 = AbstractC19190b.f55965y;
                                                    Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                                    if (guideline2 != null) {
                                                        return new C19476a(view, frameLayout, viewM56959a, frameLayout2, appCompatImageView, appCompatImageView2, appCompatImageView3, guideline, appCompatTextView, appCompatTextView2, group, flow, appCompatTextView3, guideline2);
                                                    }
                                                }
                                            }
                                        }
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
    public View getRoot() {
        return this.f57086a;
    }
}
