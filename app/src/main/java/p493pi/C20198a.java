package p493pi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;

/* renamed from: pi.a */
/* loaded from: classes4.dex */
public final class C20198a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59166a;

    /* renamed from: b */
    public final ErrorScreenView f59167b;

    /* renamed from: c */
    public final FrameLayout f59168c;

    /* renamed from: d */
    public final CircularProgressView f59169d;

    /* renamed from: e */
    public final AerTopNavigationBar f59170e;

    public C20198a(ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, FrameLayout frameLayout, CircularProgressView circularProgressView, AerTopNavigationBar aerTopNavigationBar) {
        this.f59166a = constraintLayout;
        this.f59167b = errorScreenView;
        this.f59168c = frameLayout;
        this.f59169d = circularProgressView;
        this.f59170e = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C20198a m64692a(View view) {
        int i11 = AbstractC23180b.f68873I;
        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
        if (errorScreenView != null) {
            i11 = AbstractC23180b.f68885O;
            FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
            if (frameLayout != null) {
                i11 = AbstractC23180b.f68892R0;
                CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                if (circularProgressView != null) {
                    i11 = AbstractC23180b.f68854A1;
                    AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                    if (aerTopNavigationBar != null) {
                        return new C20198a((ConstraintLayout) view, errorScreenView, frameLayout, circularProgressView, aerTopNavigationBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20198a m64693c(LayoutInflater layoutInflater) {
        return m64694d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C20198a m64694d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC23181c.f69003d, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m64692a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f59166a;
    }
}
