package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.i */
/* loaded from: classes4.dex */
public final class C20211i implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59305a;

    /* renamed from: b */
    public final AerButton f59306b;

    /* renamed from: c */
    public final SlidingHintAerInput f59307c;

    /* renamed from: d */
    public final AerLinkButton f59308d;

    /* renamed from: e */
    public final LinearLayout f59309e;

    /* renamed from: f */
    public final TextView f59310f;

    /* renamed from: g */
    public final TextView f59311g;

    /* renamed from: h */
    public final ConstraintLayout f59312h;

    /* renamed from: i */
    public final ErrorScreenView f59313i;

    /* renamed from: j */
    public final ProgressBar f59314j;

    /* renamed from: k */
    public final SlidingHintAerInput f59315k;

    /* renamed from: l */
    public final ScrollView f59316l;

    /* renamed from: m */
    public final AerButton f59317m;

    public C20211i(FrameLayout frameLayout, AerButton aerButton, SlidingHintAerInput slidingHintAerInput, AerLinkButton aerLinkButton, LinearLayout linearLayout, TextView textView, TextView textView2, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, SlidingHintAerInput slidingHintAerInput2, ScrollView scrollView, AerButton aerButton2) {
        this.f59305a = frameLayout;
        this.f59306b = aerButton;
        this.f59307c = slidingHintAerInput;
        this.f59308d = aerLinkButton;
        this.f59309e = linearLayout;
        this.f59310f = textView;
        this.f59311g = textView2;
        this.f59312h = constraintLayout;
        this.f59313i = errorScreenView;
        this.f59314j = progressBar;
        this.f59315k = slidingHintAerInput2;
        this.f59316l = scrollView;
        this.f59317m = aerButton2;
    }

    /* renamed from: a */
    public static C20211i m64720a(View view) {
        int i11 = AbstractC23180b.f68924f;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC23180b.f68861D;
            SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
            if (slidingHintAerInput != null) {
                i11 = AbstractC23180b.f68883N;
                AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton != null) {
                    i11 = AbstractC23180b.f68899V;
                    LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                    if (linearLayout != null) {
                        i11 = AbstractC23180b.f68910a0;
                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView != null) {
                            i11 = AbstractC23180b.f68913b0;
                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView2 != null) {
                                i11 = AbstractC23180b.f68940k0;
                                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                                if (constraintLayout != null) {
                                    i11 = AbstractC23180b.f68943l0;
                                    ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                                    if (errorScreenView != null) {
                                        i11 = AbstractC23180b.f68946m0;
                                        ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                                        if (progressBar != null) {
                                            i11 = AbstractC23180b.f68882M0;
                                            SlidingHintAerInput slidingHintAerInput2 = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                                            if (slidingHintAerInput2 != null) {
                                                i11 = AbstractC23180b.f68923e1;
                                                ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                                if (scrollView != null) {
                                                    i11 = AbstractC23180b.f68938j1;
                                                    AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                                    if (aerButton2 != null) {
                                                        return new C20211i((FrameLayout) view, aerButton, slidingHintAerInput, aerLinkButton, linearLayout, textView, textView2, constraintLayout, errorScreenView, progressBar, slidingHintAerInput2, scrollView, aerButton2);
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
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f59305a;
    }
}
