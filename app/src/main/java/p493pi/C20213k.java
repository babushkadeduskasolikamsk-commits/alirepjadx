package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.k */
/* loaded from: classes4.dex */
public final class C20213k implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59333a;

    /* renamed from: b */
    public final ConstraintLayout f59334b;

    /* renamed from: c */
    public final ErrorScreenView f59335c;

    /* renamed from: d */
    public final ProgressBar f59336d;

    /* renamed from: e */
    public final AerButton f59337e;

    /* renamed from: f */
    public final AerButton f59338f;

    /* renamed from: g */
    public final TextView f59339g;

    /* renamed from: h */
    public final TextView f59340h;

    public C20213k(FrameLayout frameLayout, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, AerButton aerButton, AerButton aerButton2, TextView textView, TextView textView2) {
        this.f59333a = frameLayout;
        this.f59334b = constraintLayout;
        this.f59335c = errorScreenView;
        this.f59336d = progressBar;
        this.f59337e = aerButton;
        this.f59338f = aerButton2;
        this.f59339g = textView;
        this.f59340h = textView2;
    }

    /* renamed from: a */
    public static C20213k m64724a(View view) {
        int i11 = AbstractC23180b.f68949n0;
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
        if (constraintLayout != null) {
            i11 = AbstractC23180b.f68952o0;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                i11 = AbstractC23180b.f68955p0;
                ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                if (progressBar != null) {
                    i11 = AbstractC23180b.f68938j1;
                    AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                    if (aerButton != null) {
                        i11 = AbstractC23180b.f68944l1;
                        AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                        if (aerButton2 != null) {
                            i11 = AbstractC23180b.f68950n1;
                            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView != null) {
                                i11 = AbstractC23180b.f68968t1;
                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView2 != null) {
                                    return new C20213k((FrameLayout) view, constraintLayout, errorScreenView, progressBar, aerButton, aerButton2, textView, textView2);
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
    public FrameLayout getRoot() {
        return this.f59333a;
    }
}
