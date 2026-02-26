package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.d0 */
/* loaded from: classes4.dex */
public final class C20205d0 implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59232a;

    /* renamed from: b */
    public final AerButton f59233b;

    /* renamed from: c */
    public final TextView f59234c;

    /* renamed from: d */
    public final AerLinkButton f59235d;

    /* renamed from: e */
    public final ConstraintLayout f59236e;

    /* renamed from: f */
    public final ErrorScreenView f59237f;

    /* renamed from: g */
    public final ProgressBar f59238g;

    /* renamed from: h */
    public final TextView f59239h;

    public C20205d0(FrameLayout frameLayout, AerButton aerButton, TextView textView, AerLinkButton aerLinkButton, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, TextView textView2) {
        this.f59232a = frameLayout;
        this.f59233b = aerButton;
        this.f59234c = textView;
        this.f59235d = aerLinkButton;
        this.f59236e = constraintLayout;
        this.f59237f = errorScreenView;
        this.f59238g = progressBar;
        this.f59239h = textView2;
    }

    /* renamed from: a */
    public static C20205d0 m64708a(View view) {
        int i11 = AbstractC23180b.f68969u;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC23180b.f68984z;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC23180b.f68905Y;
                AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton != null) {
                    i11 = AbstractC23180b.f68898U0;
                    ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                    if (constraintLayout != null) {
                        i11 = AbstractC23180b.f68900V0;
                        ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                        if (errorScreenView != null) {
                            i11 = AbstractC23180b.f68902W0;
                            ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                            if (progressBar != null) {
                                i11 = AbstractC23180b.f68971u1;
                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView2 != null) {
                                    return new C20205d0((FrameLayout) view, aerButton, textView, aerLinkButton, constraintLayout, errorScreenView, progressBar, textView2);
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
        return this.f59232a;
    }
}
