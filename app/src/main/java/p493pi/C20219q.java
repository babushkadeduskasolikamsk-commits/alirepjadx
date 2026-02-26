package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.q */
/* loaded from: classes4.dex */
public final class C20219q implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59391a;

    /* renamed from: b */
    public final AerButton f59392b;

    /* renamed from: c */
    public final TextView f59393c;

    /* renamed from: d */
    public final AerLinkButton f59394d;

    /* renamed from: e */
    public final ConstraintLayout f59395e;

    /* renamed from: f */
    public final ErrorScreenView f59396f;

    /* renamed from: g */
    public final ProgressBar f59397g;

    /* renamed from: h */
    public final SlidingHintAerInput f59398h;

    /* renamed from: i */
    public final TextView f59399i;

    public C20219q(FrameLayout frameLayout, AerButton aerButton, TextView textView, AerLinkButton aerLinkButton, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, SlidingHintAerInput slidingHintAerInput, TextView textView2) {
        this.f59391a = frameLayout;
        this.f59392b = aerButton;
        this.f59393c = textView;
        this.f59394d = aerLinkButton;
        this.f59395e = constraintLayout;
        this.f59396f = errorScreenView;
        this.f59397g = progressBar;
        this.f59398h = slidingHintAerInput;
        this.f59399i = textView2;
    }

    /* renamed from: a */
    public static C20219q m64736a(View view) {
        int i11 = AbstractC23180b.f68942l;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC23180b.f68978x;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC23180b.f68883N;
                AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton != null) {
                    i11 = AbstractC23180b.f68976w0;
                    ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                    if (constraintLayout != null) {
                        i11 = AbstractC23180b.f68979x0;
                        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                        if (errorScreenView != null) {
                            i11 = AbstractC23180b.f68982y0;
                            ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                            if (progressBar != null) {
                                i11 = AbstractC23180b.f68882M0;
                                SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                                if (slidingHintAerInput != null) {
                                    i11 = AbstractC23180b.f68971u1;
                                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView2 != null) {
                                        return new C20219q((FrameLayout) view, aerButton, textView, aerLinkButton, constraintLayout, errorScreenView, progressBar, slidingHintAerInput, textView2);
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
    public FrameLayout getRoot() {
        return this.f59391a;
    }
}
