package p493pi;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.z */
/* loaded from: classes4.dex */
public final class C20228z implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59499a;

    /* renamed from: b */
    public final ConstraintLayout f59500b;

    /* renamed from: c */
    public final RecyclerView f59501c;

    /* renamed from: d */
    public final SlidingHintAerInput f59502d;

    /* renamed from: e */
    public final ErrorScreenView f59503e;

    /* renamed from: f */
    public final AerLinkButton f59504f;

    /* renamed from: g */
    public final ProgressBar f59505g;

    /* renamed from: h */
    public final AerButton f59506h;

    /* renamed from: i */
    public final TextView f59507i;

    /* renamed from: j */
    public final TextView f59508j;

    /* renamed from: k */
    public final AerTopNavigationBar f59509k;

    public C20228z(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, SlidingHintAerInput slidingHintAerInput, ErrorScreenView errorScreenView, AerLinkButton aerLinkButton, ProgressBar progressBar, AerButton aerButton, TextView textView, TextView textView2, AerTopNavigationBar aerTopNavigationBar) {
        this.f59499a = constraintLayout;
        this.f59500b = constraintLayout2;
        this.f59501c = recyclerView;
        this.f59502d = slidingHintAerInput;
        this.f59503e = errorScreenView;
        this.f59504f = aerLinkButton;
        this.f59505g = progressBar;
        this.f59506h = aerButton;
        this.f59507i = textView;
        this.f59508j = textView2;
        this.f59509k = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C20228z m64754a(View view) {
        int i11 = AbstractC23180b.f68957q;
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
        if (constraintLayout != null) {
            i11 = AbstractC23180b.f68858C;
            RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
            if (recyclerView != null) {
                i11 = AbstractC23180b.f68861D;
                SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                if (slidingHintAerInput != null) {
                    i11 = AbstractC23180b.f68875J;
                    ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                    if (errorScreenView != null) {
                        i11 = AbstractC23180b.f68872H0;
                        AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                        if (aerLinkButton != null) {
                            i11 = AbstractC23180b.f68894S0;
                            ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                            if (progressBar != null) {
                                i11 = AbstractC23180b.f68904X0;
                                AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                                if (aerButton != null) {
                                    i11 = AbstractC23180b.f68953o1;
                                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView != null) {
                                        i11 = AbstractC23180b.f68971u1;
                                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView2 != null) {
                                            i11 = AbstractC23180b.f68854A1;
                                            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                                            if (aerTopNavigationBar != null) {
                                                return new C20228z((ConstraintLayout) view, constraintLayout, recyclerView, slidingHintAerInput, errorScreenView, aerLinkButton, progressBar, aerButton, textView, textView2, aerTopNavigationBar);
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
        return this.f59499a;
    }
}
