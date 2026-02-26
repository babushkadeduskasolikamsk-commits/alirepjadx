package bo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.webview.presentation.view.AerCustomWebView;
import com.aliexpress.aer.webview.presentation.view.AerInAppBrowserToolbar;
import com.aliexpress.aer.webview.presentation.view.AerSwipeRefreshLayout;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p715wn.AbstractC22788b;
import p715wn.AbstractC22789c;

/* renamed from: bo.a */
/* loaded from: classes4.dex */
public final class C3436a implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f12017a;

    /* renamed from: b */
    public final LinearLayout f12018b;

    /* renamed from: c */
    public final AerSwipeRefreshLayout f12019c;

    /* renamed from: d */
    public final ErrorScreenView f12020d;

    /* renamed from: e */
    public final AerInAppBrowserToolbar f12021e;

    /* renamed from: f */
    public final AerCustomWebView f12022f;

    /* renamed from: g */
    public final FrameLayout f12023g;

    /* renamed from: h */
    public final View f12024h;

    /* renamed from: i */
    public final LinearProgressIndicator f12025i;

    public C3436a(LinearLayout linearLayout, LinearLayout linearLayout2, AerSwipeRefreshLayout aerSwipeRefreshLayout, ErrorScreenView errorScreenView, AerInAppBrowserToolbar aerInAppBrowserToolbar, AerCustomWebView aerCustomWebView, FrameLayout frameLayout, View view, LinearProgressIndicator linearProgressIndicator) {
        this.f12017a = linearLayout;
        this.f12018b = linearLayout2;
        this.f12019c = aerSwipeRefreshLayout;
        this.f12020d = errorScreenView;
        this.f12021e = aerInAppBrowserToolbar;
        this.f12022f = aerCustomWebView;
        this.f12023g = frameLayout;
        this.f12024h = view;
        this.f12025i = linearProgressIndicator;
    }

    /* renamed from: a */
    public static C3436a m15307a(View view) {
        View viewM56959a;
        LinearLayout linearLayout = (LinearLayout) view;
        int i11 = AbstractC22788b.f67661a;
        AerSwipeRefreshLayout aerSwipeRefreshLayout = (AerSwipeRefreshLayout) AbstractC17430b.m56959a(view, i11);
        if (aerSwipeRefreshLayout != null) {
            i11 = AbstractC22788b.f67667g;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                i11 = AbstractC22788b.f67668h;
                AerInAppBrowserToolbar aerInAppBrowserToolbar = (AerInAppBrowserToolbar) AbstractC17430b.m56959a(view, i11);
                if (aerInAppBrowserToolbar != null) {
                    i11 = AbstractC22788b.f67669i;
                    AerCustomWebView aerCustomWebView = (AerCustomWebView) AbstractC17430b.m56959a(view, i11);
                    if (aerCustomWebView != null) {
                        i11 = AbstractC22788b.f67670j;
                        FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                        if (frameLayout != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC22788b.f67671k))) != null) {
                            i11 = AbstractC22788b.f67673m;
                            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) AbstractC17430b.m56959a(view, i11);
                            if (linearProgressIndicator != null) {
                                return new C3436a(linearLayout, linearLayout, aerSwipeRefreshLayout, errorScreenView, aerInAppBrowserToolbar, aerCustomWebView, frameLayout, viewM56959a, linearProgressIndicator);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C3436a m15308c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC22789c.f67675b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m15307a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12017a;
    }
}
