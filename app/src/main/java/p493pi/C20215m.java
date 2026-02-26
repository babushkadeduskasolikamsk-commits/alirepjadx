package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroup;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.m */
/* loaded from: classes4.dex */
public final class C20215m implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59353a;

    /* renamed from: b */
    public final ValidationCodeEditText f59354b;

    /* renamed from: c */
    public final TextView f59355c;

    /* renamed from: d */
    public final ConstraintLayout f59356d;

    /* renamed from: e */
    public final ErrorScreenView f59357e;

    /* renamed from: f */
    public final ProgressBar f59358f;

    /* renamed from: g */
    public final TextView f59359g;

    /* renamed from: h */
    public final RequestCodeAgainGroup f59360h;

    /* renamed from: i */
    public final FrameLayout f59361i;

    /* renamed from: j */
    public final TextView f59362j;

    public C20215m(FrameLayout frameLayout, ValidationCodeEditText validationCodeEditText, TextView textView, ConstraintLayout constraintLayout, ErrorScreenView errorScreenView, ProgressBar progressBar, TextView textView2, RequestCodeAgainGroup requestCodeAgainGroup, FrameLayout frameLayout2, TextView textView3) {
        this.f59353a = frameLayout;
        this.f59354b = validationCodeEditText;
        this.f59355c = textView;
        this.f59356d = constraintLayout;
        this.f59357e = errorScreenView;
        this.f59358f = progressBar;
        this.f59359g = textView2;
        this.f59360h = requestCodeAgainGroup;
        this.f59361i = frameLayout2;
        this.f59362j = textView3;
    }

    /* renamed from: a */
    public static C20215m m64728a(View view) {
        int i11 = AbstractC23180b.f68936j;
        ValidationCodeEditText validationCodeEditText = (ValidationCodeEditText) AbstractC17430b.m56959a(view, i11);
        if (validationCodeEditText != null) {
            i11 = AbstractC23180b.f68871H;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC23180b.f68958q0;
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                if (constraintLayout != null) {
                    i11 = AbstractC23180b.f68961r0;
                    ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                    if (errorScreenView != null) {
                        i11 = AbstractC23180b.f68964s0;
                        ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                        if (progressBar != null) {
                            i11 = AbstractC23180b.f68888P0;
                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView2 != null) {
                                i11 = AbstractC23180b.f68906Y0;
                                RequestCodeAgainGroup requestCodeAgainGroup = (RequestCodeAgainGroup) AbstractC17430b.m56959a(view, i11);
                                if (requestCodeAgainGroup != null) {
                                    i11 = AbstractC23180b.f68956p1;
                                    FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                                    if (frameLayout != null) {
                                        i11 = AbstractC23180b.f68971u1;
                                        TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView3 != null) {
                                            return new C20215m((FrameLayout) view, validationCodeEditText, textView, constraintLayout, errorScreenView, progressBar, textView2, requestCodeAgainGroup, frameLayout, textView3);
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
        return this.f59353a;
    }
}
