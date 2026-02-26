package p493pi;

import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.snsList.SnsListHorizontalView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.AgreementTextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.c0 */
/* loaded from: classes4.dex */
public final class C20203c0 implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59213a;

    /* renamed from: b */
    public final AgreementTextView f59214b;

    /* renamed from: c */
    public final AerButton f59215c;

    /* renamed from: d */
    public final AerButton f59216d;

    /* renamed from: e */
    public final AerButton f59217e;

    /* renamed from: f */
    public final FreshInput f59218f;

    /* renamed from: g */
    public final View f59219g;

    /* renamed from: h */
    public final ErrorScreenView f59220h;

    /* renamed from: i */
    public final Guideline f59221i;

    /* renamed from: j */
    public final CircularProgressView f59222j;

    /* renamed from: k */
    public final ScrollView f59223k;

    /* renamed from: l */
    public final AerTopNavigationBar f59224l;

    /* renamed from: m */
    public final Guideline f59225m;

    /* renamed from: n */
    public final SnsListHorizontalView f59226n;

    /* renamed from: o */
    public final ImageView f59227o;

    /* renamed from: p */
    public final TextView f59228p;

    public C20203c0(ConstraintLayout constraintLayout, AgreementTextView agreementTextView, AerButton aerButton, AerButton aerButton2, AerButton aerButton3, FreshInput freshInput, View view, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ScrollView scrollView, AerTopNavigationBar aerTopNavigationBar, Guideline guideline2, SnsListHorizontalView snsListHorizontalView, ImageView imageView, TextView textView) {
        this.f59213a = constraintLayout;
        this.f59214b = agreementTextView;
        this.f59215c = aerButton;
        this.f59216d = aerButton2;
        this.f59217e = aerButton3;
        this.f59218f = freshInput;
        this.f59219g = view;
        this.f59220h = errorScreenView;
        this.f59221i = guideline;
        this.f59222j = circularProgressView;
        this.f59223k = scrollView;
        this.f59224l = aerTopNavigationBar;
        this.f59225m = guideline2;
        this.f59226n = snsListHorizontalView;
        this.f59227o = imageView;
        this.f59228p = textView;
    }

    /* renamed from: a */
    public static C20203c0 m64704a(View view) {
        View viewM56959a;
        int i11 = AbstractC23180b.f68915c;
        AgreementTextView agreementTextView = (AgreementTextView) AbstractC17430b.m56959a(view, i11);
        if (agreementTextView != null) {
            i11 = AbstractC23180b.f68930h;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC23180b.f68933i;
                AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                if (aerButton2 != null) {
                    i11 = AbstractC23180b.f68963s;
                    AerButton aerButton3 = (AerButton) AbstractC17430b.m56959a(view, i11);
                    if (aerButton3 != null) {
                        i11 = AbstractC23180b.f68981y;
                        FreshInput freshInput = (FreshInput) AbstractC17430b.m56959a(view, i11);
                        if (freshInput != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC23180b.f68855B))) != null) {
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
                                        ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                        if (scrollView != null) {
                                            i11 = AbstractC23180b.f68868F0;
                                            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                                            if (aerTopNavigationBar != null) {
                                                i11 = AbstractC23180b.f68914b1;
                                                Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                                if (guideline2 != null) {
                                                    i11 = AbstractC23180b.f68947m1;
                                                    SnsListHorizontalView snsListHorizontalView = (SnsListHorizontalView) AbstractC17430b.m56959a(view, i11);
                                                    if (snsListHorizontalView != null) {
                                                        i11 = AbstractC23180b.f68977w1;
                                                        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                                        if (imageView != null) {
                                                            i11 = AbstractC23180b.f68983y1;
                                                            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                                            if (textView != null) {
                                                                return new C20203c0((ConstraintLayout) view, agreementTextView, aerButton, aerButton2, aerButton3, freshInput, viewM56959a, errorScreenView, guideline, circularProgressView, scrollView, aerTopNavigationBar, guideline2, snsListHorizontalView, imageView, textView);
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
        return this.f59213a;
    }
}
