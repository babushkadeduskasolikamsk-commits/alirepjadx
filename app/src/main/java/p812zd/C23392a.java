package p812zd;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p741xd.AbstractC22971a;

/* renamed from: zd.a */
/* loaded from: classes4.dex */
public final class C23392a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f69697a;

    /* renamed from: b */
    public final TextView f69698b;

    /* renamed from: c */
    public final ErrorScreenView f69699c;

    /* renamed from: d */
    public final LinearLayout f69700d;

    /* renamed from: e */
    public final FrameLayout f69701e;

    /* renamed from: f */
    public final TextView f69702f;

    /* renamed from: g */
    public final AerTopNavigationBar f69703g;

    public C23392a(ConstraintLayout constraintLayout, TextView textView, ErrorScreenView errorScreenView, LinearLayout linearLayout, FrameLayout frameLayout, TextView textView2, AerTopNavigationBar aerTopNavigationBar) {
        this.f69697a = constraintLayout;
        this.f69698b = textView;
        this.f69699c = errorScreenView;
        this.f69700d = linearLayout;
        this.f69701e = frameLayout;
        this.f69702f = textView2;
        this.f69703g = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C23392a m74038a(View view) {
        int i11 = AbstractC22971a.f68167b;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC22971a.f68169d;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                i11 = AbstractC22971a.f68172g;
                LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                if (linearLayout != null) {
                    i11 = AbstractC22971a.f68178m;
                    FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                    if (frameLayout != null) {
                        i11 = AbstractC22971a.f68183r;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            i11 = AbstractC22971a.f68186u;
                            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                            if (aerTopNavigationBar != null) {
                                return new C23392a((ConstraintLayout) view, textView, errorScreenView, linearLayout, frameLayout, textView2, aerTopNavigationBar);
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
        return this.f69697a;
    }
}
