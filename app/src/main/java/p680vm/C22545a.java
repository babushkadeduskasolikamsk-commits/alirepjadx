package p680vm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.reviews.delivery.p082ui.DeliveryReviewOptionsNewLayout;
import com.aliexpress.aer.reviews.delivery.p082ui.DeliveryReviewTextInputLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;

/* renamed from: vm.a */
/* loaded from: classes4.dex */
public final class C22545a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f67021a;

    /* renamed from: b */
    public final C22551g f67022b;

    /* renamed from: c */
    public final DeliveryReviewTextInputLayout f67023c;

    /* renamed from: d */
    public final AppCompatRatingBar f67024d;

    /* renamed from: e */
    public final DeliveryReviewOptionsNewLayout f67025e;

    /* renamed from: f */
    public final AppCompatTextView f67026f;

    /* renamed from: g */
    public final AppCompatTextView f67027g;

    /* renamed from: h */
    public final ScrollView f67028h;

    /* renamed from: i */
    public final AerButton f67029i;

    /* renamed from: j */
    public final FrameLayout f67030j;

    public C22545a(ConstraintLayout constraintLayout, C22551g c22551g, DeliveryReviewTextInputLayout deliveryReviewTextInputLayout, AppCompatRatingBar appCompatRatingBar, DeliveryReviewOptionsNewLayout deliveryReviewOptionsNewLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ScrollView scrollView, AerButton aerButton, FrameLayout frameLayout) {
        this.f67021a = constraintLayout;
        this.f67022b = c22551g;
        this.f67023c = deliveryReviewTextInputLayout;
        this.f67024d = appCompatRatingBar;
        this.f67025e = deliveryReviewOptionsNewLayout;
        this.f67026f = appCompatTextView;
        this.f67027g = appCompatTextView2;
        this.f67028h = scrollView;
        this.f67029i = aerButton;
        this.f67030j = frameLayout;
    }

    /* renamed from: a */
    public static C22545a m71889a(View view) {
        int i11 = AbstractC22266d.f66052c;
        View viewM56959a = AbstractC17430b.m56959a(view, i11);
        if (viewM56959a != null) {
            C22551g c22551gM71902a = C22551g.m71902a(viewM56959a);
            i11 = AbstractC22266d.f66070l;
            DeliveryReviewTextInputLayout deliveryReviewTextInputLayout = (DeliveryReviewTextInputLayout) AbstractC17430b.m56959a(view, i11);
            if (deliveryReviewTextInputLayout != null) {
                i11 = AbstractC22266d.f66077r;
                AppCompatRatingBar appCompatRatingBar = (AppCompatRatingBar) AbstractC17430b.m56959a(view, i11);
                if (appCompatRatingBar != null) {
                    i11 = AbstractC22266d.f66028G;
                    DeliveryReviewOptionsNewLayout deliveryReviewOptionsNewLayout = (DeliveryReviewOptionsNewLayout) AbstractC17430b.m56959a(view, i11);
                    if (deliveryReviewOptionsNewLayout != null) {
                        i11 = AbstractC22266d.f66039R;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                        if (appCompatTextView != null) {
                            i11 = AbstractC22266d.f66051b0;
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
                                            return new C22545a((ConstraintLayout) view, c22551gM71902a, deliveryReviewTextInputLayout, appCompatRatingBar, deliveryReviewOptionsNewLayout, appCompatTextView, appCompatTextView2, scrollView, aerButton, frameLayout);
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
        return this.f67021a;
    }
}
