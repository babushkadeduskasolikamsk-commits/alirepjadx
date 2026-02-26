package p812zd;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p741xd.AbstractC22971a;

/* renamed from: zd.b */
/* loaded from: classes4.dex */
public final class C23393b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f69704a;

    /* renamed from: b */
    public final Guideline f69705b;

    /* renamed from: c */
    public final ErrorScreenView f69706c;

    /* renamed from: d */
    public final LinearLayout f69707d;

    /* renamed from: e */
    public final AerTopNavigationBar f69708e;

    /* renamed from: f */
    public final FrameLayout f69709f;

    /* renamed from: g */
    public final Guideline f69710g;

    /* renamed from: h */
    public final TextView f69711h;

    /* renamed from: i */
    public final ImageView f69712i;

    /* renamed from: j */
    public final TextView f69713j;

    public C23393b(ConstraintLayout constraintLayout, Guideline guideline, ErrorScreenView errorScreenView, LinearLayout linearLayout, AerTopNavigationBar aerTopNavigationBar, FrameLayout frameLayout, Guideline guideline2, TextView textView, ImageView imageView, TextView textView2) {
        this.f69704a = constraintLayout;
        this.f69705b = guideline;
        this.f69706c = errorScreenView;
        this.f69707d = linearLayout;
        this.f69708e = aerTopNavigationBar;
        this.f69709f = frameLayout;
        this.f69710g = guideline2;
        this.f69711h = textView;
        this.f69712i = imageView;
        this.f69713j = textView2;
    }

    /* renamed from: a */
    public static C23393b m74040a(View view) {
        int i11 = AbstractC22971a.f68168c;
        Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
        if (guideline != null) {
            i11 = AbstractC22971a.f68169d;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                i11 = AbstractC22971a.f68173h;
                LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                if (linearLayout != null) {
                    i11 = AbstractC22971a.f68177l;
                    AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                    if (aerTopNavigationBar != null) {
                        i11 = AbstractC22971a.f68178m;
                        FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                        if (frameLayout != null) {
                            i11 = AbstractC22971a.f68179n;
                            Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                            if (guideline2 != null) {
                                i11 = AbstractC22971a.f68181p;
                                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView != null) {
                                    i11 = AbstractC22971a.f68184s;
                                    ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                    if (imageView != null) {
                                        i11 = AbstractC22971a.f68185t;
                                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView2 != null) {
                                            return new C23393b((ConstraintLayout) view, guideline, errorScreenView, linearLayout, aerTopNavigationBar, frameLayout, guideline2, textView, imageView, textView2);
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
        return this.f69704a;
    }
}
