package p678vk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.c */
/* loaded from: classes4.dex */
public final class C22521c implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66908a;

    /* renamed from: b */
    public final ValidationCodeEditTextFresh f66909b;

    /* renamed from: c */
    public final ErrorScreenView f66910c;

    /* renamed from: d */
    public final Guideline f66911d;

    /* renamed from: e */
    public final CircularProgressView f66912e;

    /* renamed from: f */
    public final ConstraintLayout f66913f;

    /* renamed from: g */
    public final AerTopNavigationBar f66914g;

    /* renamed from: h */
    public final RequestCodeAgainGroupFresh f66915h;

    /* renamed from: i */
    public final Guideline f66916i;

    /* renamed from: j */
    public final TextView f66917j;

    /* renamed from: k */
    public final ImageView f66918k;

    /* renamed from: l */
    public final TextView f66919l;

    public C22521c(ConstraintLayout constraintLayout, ValidationCodeEditTextFresh validationCodeEditTextFresh, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, RequestCodeAgainGroupFresh requestCodeAgainGroupFresh, Guideline guideline2, TextView textView, ImageView imageView, TextView textView2) {
        this.f66908a = constraintLayout;
        this.f66909b = validationCodeEditTextFresh;
        this.f66910c = errorScreenView;
        this.f66911d = guideline;
        this.f66912e = circularProgressView;
        this.f66913f = constraintLayout2;
        this.f66914g = aerTopNavigationBar;
        this.f66915h = requestCodeAgainGroupFresh;
        this.f66916i = guideline2;
        this.f66917j = textView;
        this.f66918k = imageView;
        this.f66919l = textView2;
    }

    /* renamed from: a */
    public static C22521c m71841a(View view) {
        int i11 = AbstractC21887d.f65107e;
        ValidationCodeEditTextFresh validationCodeEditTextFresh = (ValidationCodeEditTextFresh) AbstractC17430b.m56959a(view, i11);
        if (validationCodeEditTextFresh != null) {
            i11 = AbstractC21887d.f65119p;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                i11 = AbstractC21887d.f65124u;
                Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
                if (guideline != null) {
                    i11 = AbstractC21887d.f65125v;
                    CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                    if (circularProgressView != null) {
                        i11 = AbstractC21887d.f65127x;
                        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                        if (constraintLayout != null) {
                            i11 = AbstractC21887d.f65128y;
                            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                            if (aerTopNavigationBar != null) {
                                i11 = AbstractC21887d.f65085M;
                                RequestCodeAgainGroupFresh requestCodeAgainGroupFresh = (RequestCodeAgainGroupFresh) AbstractC17430b.m56959a(view, i11);
                                if (requestCodeAgainGroupFresh != null) {
                                    i11 = AbstractC21887d.f65086N;
                                    Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                    if (guideline2 != null) {
                                        i11 = AbstractC21887d.f65089Q;
                                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView != null) {
                                            i11 = AbstractC21887d.f65102b0;
                                            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                            if (imageView != null) {
                                                i11 = AbstractC21887d.f65104c0;
                                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                if (textView2 != null) {
                                                    return new C22521c((ConstraintLayout) view, validationCodeEditTextFresh, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, requestCodeAgainGroupFresh, guideline2, textView, imageView, textView2);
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
    public ConstraintLayout getRoot() {
        return this.f66908a;
    }
}
