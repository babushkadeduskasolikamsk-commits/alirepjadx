package p680vm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.reviews.product.p084ui.DetailizationView;
import com.aliexpress.aer.reviews.product.p084ui.ReviewPicturesLayout;
import com.aliexpress.aer.reviews.product.p084ui.ReviewTextInputLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;

/* renamed from: vm.h */
/* loaded from: classes4.dex */
public final class C22552h implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f67063a;

    /* renamed from: b */
    public final AppCompatCheckBox f67064b;

    /* renamed from: c */
    public final C22550f f67065c;

    /* renamed from: d */
    public final ReviewTextInputLayout f67066d;

    /* renamed from: e */
    public final AppCompatTextView f67067e;

    /* renamed from: f */
    public final DetailizationView f67068f;

    /* renamed from: g */
    public final C22553i f67069g;

    /* renamed from: h */
    public final ReviewPicturesLayout f67070h;

    /* renamed from: i */
    public final AppCompatRatingBar f67071i;

    /* renamed from: j */
    public final C22555k f67072j;

    /* renamed from: k */
    public final AppCompatTextView f67073k;

    /* renamed from: l */
    public final ScrollView f67074l;

    /* renamed from: m */
    public final AerButton f67075m;

    /* renamed from: n */
    public final FrameLayout f67076n;

    public C22552h(ConstraintLayout constraintLayout, AppCompatCheckBox appCompatCheckBox, C22550f c22550f, ReviewTextInputLayout reviewTextInputLayout, AppCompatTextView appCompatTextView, DetailizationView detailizationView, C22553i c22553i, ReviewPicturesLayout reviewPicturesLayout, AppCompatRatingBar appCompatRatingBar, C22555k c22555k, AppCompatTextView appCompatTextView2, ScrollView scrollView, AerButton aerButton, FrameLayout frameLayout) {
        this.f67063a = constraintLayout;
        this.f67064b = appCompatCheckBox;
        this.f67065c = c22550f;
        this.f67066d = reviewTextInputLayout;
        this.f67067e = appCompatTextView;
        this.f67068f = detailizationView;
        this.f67069g = c22553i;
        this.f67070h = reviewPicturesLayout;
        this.f67071i = appCompatRatingBar;
        this.f67072j = c22555k;
        this.f67073k = appCompatTextView2;
        this.f67074l = scrollView;
        this.f67075m = aerButton;
        this.f67076n = frameLayout;
    }

    /* renamed from: a */
    public static C22552h m71904a(View view) {
        View viewM56959a;
        View viewM56959a2;
        View viewM56959a3;
        int i11 = AbstractC22266d.f66048a;
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) AbstractC17430b.m56959a(view, i11);
        if (appCompatCheckBox != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC22266d.f66052c))) != null) {
            C22550f c22550fM71900a = C22550f.m71900a(viewM56959a);
            i11 = AbstractC22266d.f66070l;
            ReviewTextInputLayout reviewTextInputLayout = (ReviewTextInputLayout) AbstractC17430b.m56959a(view, i11);
            if (reviewTextInputLayout != null) {
                i11 = AbstractC22266d.f66072m;
                AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                if (appCompatTextView != null) {
                    i11 = AbstractC22266d.f66078s;
                    DetailizationView detailizationView = (DetailizationView) AbstractC17430b.m56959a(view, i11);
                    if (detailizationView != null && (viewM56959a2 = AbstractC17430b.m56959a(view, (i11 = AbstractC22266d.f66024C))) != null) {
                        C22553i c22553iM71906a = C22553i.m71906a(viewM56959a2);
                        i11 = AbstractC22266d.f66034M;
                        ReviewPicturesLayout reviewPicturesLayout = (ReviewPicturesLayout) AbstractC17430b.m56959a(view, i11);
                        if (reviewPicturesLayout != null) {
                            i11 = AbstractC22266d.f66035N;
                            AppCompatRatingBar appCompatRatingBar = (AppCompatRatingBar) AbstractC17430b.m56959a(view, i11);
                            if (appCompatRatingBar != null && (viewM56959a3 = AbstractC17430b.m56959a(view, (i11 = AbstractC22266d.f66036O))) != null) {
                                C22555k c22555kM71910a = C22555k.m71910a(viewM56959a3);
                                i11 = AbstractC22266d.f66039R;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                                if (appCompatTextView2 != null) {
                                    i11 = AbstractC22266d.f66053c0;
                                    ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                    if (scrollView != null) {
                                        i11 = AbstractC22266d.f66057e0;
                                        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                                        if (aerButton != null) {
                                            i11 = AbstractC22266d.f66059f0;
                                            FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                                            if (frameLayout != null) {
                                                return new C22552h((ConstraintLayout) view, appCompatCheckBox, c22550fM71900a, reviewTextInputLayout, appCompatTextView, detailizationView, c22553iM71906a, reviewPicturesLayout, appCompatRatingBar, c22555kM71910a, appCompatTextView2, scrollView, aerButton, frameLayout);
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
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f67063a;
    }
}
