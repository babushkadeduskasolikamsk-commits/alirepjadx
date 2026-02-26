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

/* renamed from: pi.l */
/* loaded from: classes4.dex */
public final class C20214l implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59341a;

    /* renamed from: b */
    public final AerButton f59342b;

    /* renamed from: c */
    public final ErrorScreenView f59343c;

    /* renamed from: d */
    public final Guideline f59344d;

    /* renamed from: e */
    public final CircularProgressView f59345e;

    /* renamed from: f */
    public final ConstraintLayout f59346f;

    /* renamed from: g */
    public final AerTopNavigationBar f59347g;

    /* renamed from: h */
    public final Guideline f59348h;

    /* renamed from: i */
    public final AerButton f59349i;

    /* renamed from: j */
    public final TextView f59350j;

    /* renamed from: k */
    public final ImageView f59351k;

    /* renamed from: l */
    public final TextView f59352l;

    public C20214l(ConstraintLayout constraintLayout, AerButton aerButton, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, Guideline guideline2, AerButton aerButton2, TextView textView, ImageView imageView, TextView textView2) {
        this.f59341a = constraintLayout;
        this.f59342b = aerButton;
        this.f59343c = errorScreenView;
        this.f59344d = guideline;
        this.f59345e = circularProgressView;
        this.f59346f = constraintLayout2;
        this.f59347g = aerTopNavigationBar;
        this.f59348h = guideline2;
        this.f59349i = aerButton2;
        this.f59350j = textView;
        this.f59351k = imageView;
        this.f59352l = textView2;
    }

    /* renamed from: a */
    public static C20214l m64726a(View view) {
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
                                                    return new C20214l((ConstraintLayout) view, aerButton, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, guideline2, aerButton2, textView, imageView, textView2);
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
        return this.f59341a;
    }
}
