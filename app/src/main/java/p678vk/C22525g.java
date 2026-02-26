package p678vk;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.g */
/* loaded from: classes4.dex */
public final class C22525g implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66944a;

    /* renamed from: b */
    public final ErrorScreenView f66945b;

    /* renamed from: c */
    public final LinearLayout f66946c;

    /* renamed from: d */
    public final AerLinkButton f66947d;

    /* renamed from: e */
    public final SlidingHintAerInput f66948e;

    /* renamed from: f */
    public final ProgressBar f66949f;

    /* renamed from: g */
    public final AerButton f66950g;

    /* renamed from: h */
    public final TextView f66951h;

    /* renamed from: i */
    public final AerTopNavigationBar f66952i;

    public C22525g(ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, LinearLayout linearLayout, AerLinkButton aerLinkButton, SlidingHintAerInput slidingHintAerInput, ProgressBar progressBar, AerButton aerButton, TextView textView, AerTopNavigationBar aerTopNavigationBar) {
        this.f66944a = constraintLayout;
        this.f66945b = errorScreenView;
        this.f66946c = linearLayout;
        this.f66947d = aerLinkButton;
        this.f66948e = slidingHintAerInput;
        this.f66949f = progressBar;
        this.f66950g = aerButton;
        this.f66951h = textView;
        this.f66952i = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C22525g m71850a(View view) {
        int i11 = AbstractC21887d.f65117n;
        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
        if (errorScreenView != null) {
            i11 = AbstractC21887d.f65126w;
            LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
            if (linearLayout != null) {
                i11 = AbstractC21887d.f65129z;
                AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton != null) {
                    i11 = AbstractC21887d.f65079G;
                    SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
                    if (slidingHintAerInput != null) {
                        i11 = AbstractC21887d.f65081I;
                        ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                        if (progressBar != null) {
                            i11 = AbstractC21887d.f65092T;
                            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                            if (aerButton != null) {
                                i11 = AbstractC21887d.f65100a0;
                                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView != null) {
                                    i11 = AbstractC21887d.f65106d0;
                                    AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                                    if (aerTopNavigationBar != null) {
                                        return new C22525g((ConstraintLayout) view, errorScreenView, linearLayout, aerLinkButton, slidingHintAerInput, progressBar, aerButton, textView, aerTopNavigationBar);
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
        return this.f66944a;
    }
}
