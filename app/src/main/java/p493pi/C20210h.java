package p493pi;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.h */
/* loaded from: classes4.dex */
public final class C20210h implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59292a;

    /* renamed from: b */
    public final AerButton f59293b;

    /* renamed from: c */
    public final AerButton f59294c;

    /* renamed from: d */
    public final AerButton f59295d;

    /* renamed from: e */
    public final ErrorScreenView f59296e;

    /* renamed from: f */
    public final Guideline f59297f;

    /* renamed from: g */
    public final CircularProgressView f59298g;

    /* renamed from: h */
    public final ConstraintLayout f59299h;

    /* renamed from: i */
    public final AerTopNavigationBar f59300i;

    /* renamed from: j */
    public final Guideline f59301j;

    /* renamed from: k */
    public final TextView f59302k;

    /* renamed from: l */
    public final RoundImageView f59303l;

    /* renamed from: m */
    public final TextView f59304m;

    public C20210h(ConstraintLayout constraintLayout, AerButton aerButton, AerButton aerButton2, AerButton aerButton3, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, Guideline guideline2, TextView textView, RoundImageView roundImageView, TextView textView2) {
        this.f59292a = constraintLayout;
        this.f59293b = aerButton;
        this.f59294c = aerButton2;
        this.f59295d = aerButton3;
        this.f59296e = errorScreenView;
        this.f59297f = guideline;
        this.f59298g = circularProgressView;
        this.f59299h = constraintLayout2;
        this.f59300i = aerTopNavigationBar;
        this.f59301j = guideline2;
        this.f59302k = textView;
        this.f59303l = roundImageView;
        this.f59304m = textView2;
    }

    /* renamed from: a */
    public static C20210h m64718a(View view) {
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
                                        i11 = AbstractC23180b.f68914b1;
                                        Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                        if (guideline2 != null) {
                                            i11 = AbstractC23180b.f68932h1;
                                            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                            if (textView != null) {
                                                i11 = AbstractC23180b.f68977w1;
                                                RoundImageView roundImageView = (RoundImageView) AbstractC17430b.m56959a(view, i11);
                                                if (roundImageView != null) {
                                                    i11 = AbstractC23180b.f68983y1;
                                                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                    if (textView2 != null) {
                                                        return new C20210h((ConstraintLayout) view, aerButton, aerButton2, aerButton3, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, guideline2, textView, roundImageView, textView2);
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
        return this.f59292a;
    }
}
