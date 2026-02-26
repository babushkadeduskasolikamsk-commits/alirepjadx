package p493pi;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.p077ui.snsList.SnsListHorizontalView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.AgreementTextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.b0 */
/* loaded from: classes4.dex */
public final class C20201b0 implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59191a;

    /* renamed from: b */
    public final AgreementTextView f59192b;

    /* renamed from: c */
    public final AerButton f59193c;

    /* renamed from: d */
    public final AerButton f59194d;

    /* renamed from: e */
    public final View f59195e;

    /* renamed from: f */
    public final ErrorScreenView f59196f;

    /* renamed from: g */
    public final AerLinkButton f59197g;

    /* renamed from: h */
    public final ProgressBar f59198h;

    /* renamed from: i */
    public final ScrollView f59199i;

    /* renamed from: j */
    public final TextView f59200j;

    /* renamed from: k */
    public final SlidingHintAerInput f59201k;

    /* renamed from: l */
    public final SnsListHorizontalView f59202l;

    /* renamed from: m */
    public final TextView f59203m;

    public C20201b0(ConstraintLayout constraintLayout, AgreementTextView agreementTextView, AerButton aerButton, AerButton aerButton2, View view, ErrorScreenView errorScreenView, AerLinkButton aerLinkButton, ProgressBar progressBar, ScrollView scrollView, TextView textView, SlidingHintAerInput slidingHintAerInput, SnsListHorizontalView snsListHorizontalView, TextView textView2) {
        this.f59191a = constraintLayout;
        this.f59192b = agreementTextView;
        this.f59193c = aerButton;
        this.f59194d = aerButton2;
        this.f59195e = view;
        this.f59196f = errorScreenView;
        this.f59197g = aerLinkButton;
        this.f59198h = progressBar;
        this.f59199i = scrollView;
        this.f59200j = textView;
        this.f59201k = slidingHintAerInput;
        this.f59202l = snsListHorizontalView;
        this.f59203m = textView2;
    }

    /* renamed from: a */
    public static C20201b0 m64700a(View view) {
        View viewM56959a;
        int i11 = AbstractC23180b.f68912b;
        AgreementTextView agreementTextView = (AgreementTextView) AbstractC17430b.m56959a(view, i11);
        if (agreementTextView != null) {
            i11 = AbstractC23180b.f68918d;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC23180b.f68960r;
                AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                if (aerButton2 != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC23180b.f68855B))) != null) {
                    i11 = AbstractC23180b.f68873I;
                    ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                    if (errorScreenView != null) {
                        i11 = AbstractC23180b.f68889Q;
                        AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                        if (aerLinkButton != null) {
                            i11 = AbstractC23180b.f68901W;
                            ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                            if (progressBar != null) {
                                i11 = AbstractC23180b.f68859C0;
                                ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                if (scrollView != null) {
                                    i11 = AbstractC23180b.f68874I0;
                                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView != null) {
                                        i11 = AbstractC23180b.f68886O0;
                                        SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                                        if (slidingHintAerInput != null) {
                                            i11 = AbstractC23180b.f68941k1;
                                            SnsListHorizontalView snsListHorizontalView = (SnsListHorizontalView) AbstractC17430b.m56959a(view, i11);
                                            if (snsListHorizontalView != null) {
                                                i11 = AbstractC23180b.f68968t1;
                                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                if (textView2 != null) {
                                                    return new C20201b0((ConstraintLayout) view, agreementTextView, aerButton, aerButton2, viewM56959a, errorScreenView, aerLinkButton, progressBar, scrollView, textView, slidingHintAerInput, snsListHorizontalView, textView2);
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
        return this.f59191a;
    }
}
