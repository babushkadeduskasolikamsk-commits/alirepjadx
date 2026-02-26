package p493pi;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.e0 */
/* loaded from: classes4.dex */
public final class C20207e0 implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59254a;

    /* renamed from: b */
    public final AerButton f59255b;

    /* renamed from: c */
    public final ErrorScreenView f59256c;

    /* renamed from: d */
    public final Guideline f59257d;

    /* renamed from: e */
    public final CircularProgressView f59258e;

    /* renamed from: f */
    public final ConstraintLayout f59259f;

    /* renamed from: g */
    public final AerTopNavigationBar f59260g;

    /* renamed from: h */
    public final Guideline f59261h;

    /* renamed from: i */
    public final AerButton f59262i;

    /* renamed from: j */
    public final TextView f59263j;

    /* renamed from: k */
    public final ImageView f59264k;

    /* renamed from: l */
    public final TextView f59265l;

    public C20207e0(ConstraintLayout constraintLayout, AerButton aerButton, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, Guideline guideline2, AerButton aerButton2, TextView textView, ImageView imageView, TextView textView2) {
        this.f59254a = constraintLayout;
        this.f59255b = aerButton;
        this.f59256c = errorScreenView;
        this.f59257d = guideline;
        this.f59258e = circularProgressView;
        this.f59259f = constraintLayout2;
        this.f59260g = aerTopNavigationBar;
        this.f59261h = guideline2;
        this.f59262i = aerButton2;
        this.f59263j = textView;
        this.f59264k = imageView;
        this.f59265l = textView2;
    }

    /* renamed from: a */
    public static C20207e0 m64712a(View view) {
        int i11 = AbstractC23180b.f68963s;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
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
                                    i11 = AbstractC23180b.f68926f1;
                                    AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                    if (aerButton2 != null) {
                                        i11 = AbstractC23180b.f68932h1;
                                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView != null) {
                                            i11 = AbstractC23180b.f68977w1;
                                            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                            if (imageView != null) {
                                                i11 = AbstractC23180b.f68983y1;
                                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                if (textView2 != null) {
                                                    return new C20207e0((ConstraintLayout) view, aerButton, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, guideline2, aerButton2, textView, imageView, textView2);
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
        return this.f59254a;
    }
}
