package p647uh;

import android.view.View;
import android.widget.FrameLayout;
import com.aliexpress.aer.core.redirect.AbstractC5260o;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: uh.b */
/* loaded from: classes4.dex */
public final class C22245b implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f65964a;

    /* renamed from: b */
    public final ErrorScreenView f65965b;

    /* renamed from: c */
    public final CircularProgressView f65966c;

    public C22245b(FrameLayout frameLayout, ErrorScreenView errorScreenView, CircularProgressView circularProgressView) {
        this.f65964a = frameLayout;
        this.f65965b = errorScreenView;
        this.f65966c = circularProgressView;
    }

    /* renamed from: a */
    public static C22245b m70886a(View view) {
        int i11 = AbstractC5260o.f18195a;
        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
        if (errorScreenView != null) {
            i11 = AbstractC5260o.f18196b;
            CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
            if (circularProgressView != null) {
                return new C22245b((FrameLayout) view, errorScreenView, circularProgressView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f65964a;
    }
}
