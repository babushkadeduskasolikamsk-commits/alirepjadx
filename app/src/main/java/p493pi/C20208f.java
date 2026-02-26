package p493pi;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.f */
/* loaded from: classes4.dex */
public final class C20208f implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59266a;

    /* renamed from: b */
    public final AerButton f59267b;

    /* renamed from: c */
    public final AerButton f59268c;

    /* renamed from: d */
    public final AerButton f59269d;

    /* renamed from: e */
    public final ErrorScreenView f59270e;

    /* renamed from: f */
    public final Guideline f59271f;

    /* renamed from: g */
    public final CircularProgressView f59272g;

    /* renamed from: h */
    public final ConstraintLayout f59273h;

    /* renamed from: i */
    public final AerTopNavigationBar f59274i;

    /* renamed from: j */
    public final FreshInput f59275j;

    /* renamed from: k */
    public final Guideline f59276k;

    /* renamed from: l */
    public final AerButton f59277l;

    /* renamed from: m */
    public final TextView f59278m;

    /* renamed from: n */
    public final RoundImageView f59279n;

    /* renamed from: o */
    public final TextView f59280o;

    public C20208f(ConstraintLayout constraintLayout, AerButton aerButton, AerButton aerButton2, AerButton aerButton3, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, FreshInput freshInput, Guideline guideline2, AerButton aerButton4, TextView textView, RoundImageView roundImageView, TextView textView2) {
        this.f59266a = constraintLayout;
        this.f59267b = aerButton;
        this.f59268c = aerButton2;
        this.f59269d = aerButton3;
        this.f59270e = errorScreenView;
        this.f59271f = guideline;
        this.f59272g = circularProgressView;
        this.f59273h = constraintLayout2;
        this.f59274i = aerTopNavigationBar;
        this.f59275j = freshInput;
        this.f59276k = guideline2;
        this.f59277l = aerButton4;
        this.f59278m = textView;
        this.f59279n = roundImageView;
        this.f59280o = textView2;
    }

    /* renamed from: a */
    public static C20208f m64714a(View view) {
        int i11 = AbstractC23180b.f68930h;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC23180b.f68933i;
            AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton2 != null) {
                i11 = AbstractC23180b.f68963s;
                AerButton aerButton3 = (AerButton) AbstractC17430b.m56959a(view, i11);
                if (aerButton3 != null) {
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
                                        i11 = AbstractC23180b.f68884N0;
                                        FreshInput freshInput = (FreshInput) AbstractC17430b.m56959a(view, i11);
                                        if (freshInput != null) {
                                            i11 = AbstractC23180b.f68914b1;
                                            Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                            if (guideline2 != null) {
                                                i11 = AbstractC23180b.f68926f1;
                                                AerButton aerButton4 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                                if (aerButton4 != null) {
                                                    i11 = AbstractC23180b.f68932h1;
                                                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                                    if (textView != null) {
                                                        i11 = AbstractC23180b.f68977w1;
                                                        RoundImageView roundImageView = (RoundImageView) AbstractC17430b.m56959a(view, i11);
                                                        if (roundImageView != null) {
                                                            i11 = AbstractC23180b.f68983y1;
                                                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                            if (textView2 != null) {
                                                                return new C20208f((ConstraintLayout) view, aerButton, aerButton2, aerButton3, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, freshInput, guideline2, aerButton4, textView, roundImageView, textView2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f59266a;
    }
}
