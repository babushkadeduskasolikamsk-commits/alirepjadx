package p493pi;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.j */
/* loaded from: classes4.dex */
public final class C20212j implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59318a;

    /* renamed from: b */
    public final AerButton f59319b;

    /* renamed from: c */
    public final FreshInput f59320c;

    /* renamed from: d */
    public final ErrorScreenView f59321d;

    /* renamed from: e */
    public final Guideline f59322e;

    /* renamed from: f */
    public final CircularProgressView f59323f;

    /* renamed from: g */
    public final ConstraintLayout f59324g;

    /* renamed from: h */
    public final AerTopNavigationBar f59325h;

    /* renamed from: i */
    public final FreshInput f59326i;

    /* renamed from: j */
    public final Guideline f59327j;

    /* renamed from: k */
    public final AerButton f59328k;

    /* renamed from: l */
    public final TextView f59329l;

    /* renamed from: m */
    public final AerButton f59330m;

    /* renamed from: n */
    public final ImageView f59331n;

    /* renamed from: o */
    public final TextView f59332o;

    public C20212j(ConstraintLayout constraintLayout, AerButton aerButton, FreshInput freshInput, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, FreshInput freshInput2, Guideline guideline2, AerButton aerButton2, TextView textView, AerButton aerButton3, ImageView imageView, TextView textView2) {
        this.f59318a = constraintLayout;
        this.f59319b = aerButton;
        this.f59320c = freshInput;
        this.f59321d = errorScreenView;
        this.f59322e = guideline;
        this.f59323f = circularProgressView;
        this.f59324g = constraintLayout2;
        this.f59325h = aerTopNavigationBar;
        this.f59326i = freshInput2;
        this.f59327j = guideline2;
        this.f59328k = aerButton2;
        this.f59329l = textView;
        this.f59330m = aerButton3;
        this.f59331n = imageView;
        this.f59332o = textView2;
    }

    /* renamed from: a */
    public static C20212j m64722a(View view) {
        int i11 = AbstractC23180b.f68963s;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC23180b.f68981y;
            FreshInput freshInput = (FreshInput) AbstractC17430b.m56959a(view, i11);
            if (freshInput != null) {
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
                                    FreshInput freshInput2 = (FreshInput) AbstractC17430b.m56959a(view, i11);
                                    if (freshInput2 != null) {
                                        i11 = AbstractC23180b.f68914b1;
                                        Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                        if (guideline2 != null) {
                                            i11 = AbstractC23180b.f68926f1;
                                            AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                            if (aerButton2 != null) {
                                                i11 = AbstractC23180b.f68932h1;
                                                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                                if (textView != null) {
                                                    i11 = AbstractC23180b.f68965s1;
                                                    AerButton aerButton3 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                                    if (aerButton3 != null) {
                                                        i11 = AbstractC23180b.f68977w1;
                                                        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                                        if (imageView != null) {
                                                            i11 = AbstractC23180b.f68983y1;
                                                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                            if (textView2 != null) {
                                                                return new C20212j((ConstraintLayout) view, aerButton, freshInput, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, freshInput2, guideline2, aerButton2, textView, aerButton3, imageView, textView2);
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
        return this.f59318a;
    }
}
