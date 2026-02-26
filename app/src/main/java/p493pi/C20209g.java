package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.g */
/* loaded from: classes4.dex */
public final class C20209g implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59281a;

    /* renamed from: b */
    public final AerLinkButton f59282b;

    /* renamed from: c */
    public final TextView f59283c;

    /* renamed from: d */
    public final AerLinkButton f59284d;

    /* renamed from: e */
    public final AerButton f59285e;

    /* renamed from: f */
    public final ConstraintLayout f59286f;

    /* renamed from: g */
    public final ErrorScreenView f59287g;

    /* renamed from: h */
    public final ProgressBar f59288h;

    /* renamed from: i */
    public final TextView f59289i;

    /* renamed from: j */
    public final Barrier f59290j;

    /* renamed from: k */
    public final RoundImageView f59291k;

    public C20209g(FrameLayout frameLayout, AerLinkButton aerLinkButton, TextView textView, AerLinkButton aerLinkButton2, AerButton aerButton, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, TextView textView2, Barrier barrier, RoundImageView roundImageView) {
        this.f59281a = frameLayout;
        this.f59282b = aerLinkButton;
        this.f59283c = textView;
        this.f59284d = aerLinkButton2;
        this.f59285e = aerButton;
        this.f59286f = constraintLayout;
        this.f59287g = errorScreenView;
        this.f59288h = progressBar;
        this.f59289i = textView2;
        this.f59290j = barrier;
        this.f59291k = roundImageView;
    }

    /* renamed from: a */
    public static C20209g m64716a(View view) {
        int i11 = AbstractC23180b.f68972v;
        AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
        if (aerLinkButton != null) {
            i11 = AbstractC23180b.f68887P;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC23180b.f68905Y;
                AerLinkButton aerLinkButton2 = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton2 != null) {
                    i11 = AbstractC23180b.f68907Z;
                    AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                    if (aerButton != null) {
                        i11 = AbstractC23180b.f68931h0;
                        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                        if (constraintLayout != null) {
                            i11 = AbstractC23180b.f68934i0;
                            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                            if (errorScreenView != null) {
                                i11 = AbstractC23180b.f68937j0;
                                ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                                if (progressBar != null) {
                                    i11 = AbstractC23180b.f68888P0;
                                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView2 != null) {
                                        i11 = AbstractC23180b.f68863D1;
                                        Barrier barrier = (Barrier) AbstractC17430b.m56959a(view, i11);
                                        if (barrier != null) {
                                            i11 = AbstractC23180b.f68866E1;
                                            RoundImageView roundImageView = (RoundImageView) AbstractC17430b.m56959a(view, i11);
                                            if (roundImageView != null) {
                                                return new C20209g((FrameLayout) view, aerLinkButton, textView, aerLinkButton2, aerButton, constraintLayout, errorScreenView, progressBar, textView2, barrier, roundImageView);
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
    public FrameLayout getRoot() {
        return this.f59281a;
    }
}
