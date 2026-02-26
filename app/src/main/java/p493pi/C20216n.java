package p493pi;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.n */
/* loaded from: classes4.dex */
public final class C20216n implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59363a;

    /* renamed from: b */
    public final ValidationCodeEditTextFresh f59364b;

    /* renamed from: c */
    public final ErrorScreenView f59365c;

    /* renamed from: d */
    public final Guideline f59366d;

    /* renamed from: e */
    public final CircularProgressView f59367e;

    /* renamed from: f */
    public final ConstraintLayout f59368f;

    /* renamed from: g */
    public final AerTopNavigationBar f59369g;

    /* renamed from: h */
    public final RequestCodeAgainGroupFresh f59370h;

    /* renamed from: i */
    public final Guideline f59371i;

    /* renamed from: j */
    public final TextView f59372j;

    /* renamed from: k */
    public final ImageView f59373k;

    /* renamed from: l */
    public final TextView f59374l;

    public C20216n(ConstraintLayout constraintLayout, ValidationCodeEditTextFresh validationCodeEditTextFresh, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, RequestCodeAgainGroupFresh requestCodeAgainGroupFresh, Guideline guideline2, TextView textView, ImageView imageView, TextView textView2) {
        this.f59363a = constraintLayout;
        this.f59364b = validationCodeEditTextFresh;
        this.f59365c = errorScreenView;
        this.f59366d = guideline;
        this.f59367e = circularProgressView;
        this.f59368f = constraintLayout2;
        this.f59369g = aerTopNavigationBar;
        this.f59370h = requestCodeAgainGroupFresh;
        this.f59371i = guideline2;
        this.f59372j = textView;
        this.f59373k = imageView;
        this.f59374l = textView2;
    }

    /* renamed from: a */
    public static C20216n m64730a(View view) {
        int i11 = AbstractC23180b.f68939k;
        ValidationCodeEditTextFresh validationCodeEditTextFresh = (ValidationCodeEditTextFresh) AbstractC17430b.m56959a(view, i11);
        if (validationCodeEditTextFresh != null) {
            i11 = AbstractC23180b.f68877K;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                i11 = AbstractC23180b.f68895T;
                Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
                if (guideline != null) {
                    i11 = AbstractC23180b.f68903X;
                    CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                    if (circularProgressView != null) {
                        i11 = AbstractC23180b.f68862D0;
                        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                        if (constraintLayout != null) {
                            i11 = AbstractC23180b.f68868F0;
                            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                            if (aerTopNavigationBar != null) {
                                i11 = AbstractC23180b.f68908Z0;
                                RequestCodeAgainGroupFresh requestCodeAgainGroupFresh = (RequestCodeAgainGroupFresh) AbstractC17430b.m56959a(view, i11);
                                if (requestCodeAgainGroupFresh != null) {
                                    i11 = AbstractC23180b.f68914b1;
                                    Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                    if (guideline2 != null) {
                                        i11 = AbstractC23180b.f68932h1;
                                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView != null) {
                                            i11 = AbstractC23180b.f68977w1;
                                            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                            if (imageView != null) {
                                                i11 = AbstractC23180b.f68983y1;
                                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                if (textView2 != null) {
                                                    return new C20216n((ConstraintLayout) view, validationCodeEditTextFresh, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, requestCodeAgainGroupFresh, guideline2, textView, imageView, textView2);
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
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f59363a;
    }
}
