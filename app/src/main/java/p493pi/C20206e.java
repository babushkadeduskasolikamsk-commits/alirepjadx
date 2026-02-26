package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.e */
/* loaded from: classes4.dex */
public final class C20206e implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59240a;

    /* renamed from: b */
    public final ConstraintLayout f59241b;

    /* renamed from: c */
    public final AerLinkButton f59242c;

    /* renamed from: d */
    public final TextView f59243d;

    /* renamed from: e */
    public final AerLinkButton f59244e;

    /* renamed from: f */
    public final TextView f59245f;

    /* renamed from: g */
    public final AerLinkButton f59246g;

    /* renamed from: h */
    public final AerButton f59247h;

    /* renamed from: i */
    public final ScrollView f59248i;

    /* renamed from: j */
    public final ErrorScreenView f59249j;

    /* renamed from: k */
    public final ProgressBar f59250k;

    /* renamed from: l */
    public final SlidingHintAerInput f59251l;

    /* renamed from: m */
    public final Barrier f59252m;

    /* renamed from: n */
    public final RoundImageView f59253n;

    public C20206e(FrameLayout frameLayout, ConstraintLayout constraintLayout, AerLinkButton aerLinkButton, TextView textView, AerLinkButton aerLinkButton2, TextView textView2, AerLinkButton aerLinkButton3, AerButton aerButton, ScrollView scrollView, ErrorScreenView errorScreenView, ProgressBar progressBar, SlidingHintAerInput slidingHintAerInput, Barrier barrier, RoundImageView roundImageView) {
        this.f59240a = frameLayout;
        this.f59241b = constraintLayout;
        this.f59242c = aerLinkButton;
        this.f59243d = textView;
        this.f59244e = aerLinkButton2;
        this.f59245f = textView2;
        this.f59246g = aerLinkButton3;
        this.f59247h = aerButton;
        this.f59248i = scrollView;
        this.f59249j = errorScreenView;
        this.f59250k = progressBar;
        this.f59251l = slidingHintAerInput;
        this.f59252m = barrier;
        this.f59253n = roundImageView;
    }

    /* renamed from: a */
    public static C20206e m64710a(View view) {
        int i11 = AbstractC23180b.f68945m;
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
        if (constraintLayout != null) {
            i11 = AbstractC23180b.f68972v;
            AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
            if (aerLinkButton != null) {
                i11 = AbstractC23180b.f68864E;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    i11 = AbstractC23180b.f68883N;
                    AerLinkButton aerLinkButton2 = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                    if (aerLinkButton2 != null) {
                        i11 = AbstractC23180b.f68887P;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            i11 = AbstractC23180b.f68905Y;
                            AerLinkButton aerLinkButton3 = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                            if (aerLinkButton3 != null) {
                                i11 = AbstractC23180b.f68907Z;
                                AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                                if (aerButton != null) {
                                    i11 = AbstractC23180b.f68922e0;
                                    ScrollView scrollView = (ScrollView) AbstractC17430b.m56959a(view, i11);
                                    if (scrollView != null) {
                                        i11 = AbstractC23180b.f68925f0;
                                        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                                        if (errorScreenView != null) {
                                            i11 = AbstractC23180b.f68928g0;
                                            ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                                            if (progressBar != null) {
                                                i11 = AbstractC23180b.f68882M0;
                                                SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                                                if (slidingHintAerInput != null) {
                                                    i11 = AbstractC23180b.f68863D1;
                                                    Barrier barrier = (Barrier) AbstractC17430b.m56959a(view, i11);
                                                    if (barrier != null) {
                                                        i11 = AbstractC23180b.f68866E1;
                                                        RoundImageView roundImageView = (RoundImageView) AbstractC17430b.m56959a(view, i11);
                                                        if (roundImageView != null) {
                                                            return new C20206e((FrameLayout) view, constraintLayout, aerLinkButton, textView, aerLinkButton2, textView2, aerLinkButton3, aerButton, scrollView, errorScreenView, progressBar, slidingHintAerInput, barrier, roundImageView);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f59240a;
    }
}
