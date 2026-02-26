package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.p */
/* loaded from: classes4.dex */
public final class C20218p implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59378a;

    /* renamed from: b */
    public final AerLinkButton f59379b;

    /* renamed from: c */
    public final TextView f59380c;

    /* renamed from: d */
    public final AerLinkButton f59381d;

    /* renamed from: e */
    public final AerButton f59382e;

    /* renamed from: f */
    public final ConstraintLayout f59383f;

    /* renamed from: g */
    public final ErrorScreenView f59384g;

    /* renamed from: h */
    public final ProgressBar f59385h;

    /* renamed from: i */
    public final CardView f59386i;

    /* renamed from: j */
    public final TextView f59387j;

    /* renamed from: k */
    public final ConstraintLayout f59388k;

    /* renamed from: l */
    public final Barrier f59389l;

    /* renamed from: m */
    public final RoundImageView f59390m;

    public C20218p(FrameLayout frameLayout, AerLinkButton aerLinkButton, TextView textView, AerLinkButton aerLinkButton2, AerButton aerButton, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, CardView cardView, TextView textView2, ConstraintLayout constraintLayout2, Barrier barrier, RoundImageView roundImageView) {
        this.f59378a = frameLayout;
        this.f59379b = aerLinkButton;
        this.f59380c = textView;
        this.f59381d = aerLinkButton2;
        this.f59382e = aerButton;
        this.f59383f = constraintLayout;
        this.f59384g = errorScreenView;
        this.f59385h = progressBar;
        this.f59386i = cardView;
        this.f59387j = textView2;
        this.f59388k = constraintLayout2;
        this.f59389l = barrier;
        this.f59390m = roundImageView;
    }

    /* renamed from: a */
    public static C20218p m64734a(View view) {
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
                        i11 = AbstractC23180b.f68967t0;
                        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                        if (constraintLayout != null) {
                            i11 = AbstractC23180b.f68970u0;
                            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                            if (errorScreenView != null) {
                                i11 = AbstractC23180b.f68973v0;
                                ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                                if (progressBar != null) {
                                    i11 = AbstractC23180b.f68959q1;
                                    CardView cardView = (CardView) AbstractC17430b.m56959a(view, i11);
                                    if (cardView != null) {
                                        i11 = AbstractC23180b.f68962r1;
                                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView2 != null) {
                                            i11 = AbstractC23180b.f68857B1;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                                            if (constraintLayout2 != null) {
                                                i11 = AbstractC23180b.f68863D1;
                                                Barrier barrier = (Barrier) AbstractC17430b.m56959a(view, i11);
                                                if (barrier != null) {
                                                    i11 = AbstractC23180b.f68866E1;
                                                    RoundImageView roundImageView = (RoundImageView) AbstractC17430b.m56959a(view, i11);
                                                    if (roundImageView != null) {
                                                        return new C20218p((FrameLayout) view, aerLinkButton, textView, aerLinkButton2, aerButton, constraintLayout, errorScreenView, progressBar, cardView, textView2, constraintLayout2, barrier, roundImageView);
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
    public FrameLayout getRoot() {
        return this.f59378a;
    }
}
