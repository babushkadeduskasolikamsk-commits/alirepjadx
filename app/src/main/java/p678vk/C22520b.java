package p678vk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.b */
/* loaded from: classes4.dex */
public final class C22520b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66899a;

    /* renamed from: b */
    public final ValidationCodeEditTextFresh f66900b;

    /* renamed from: c */
    public final Guideline f66901c;

    /* renamed from: d */
    public final AerTopNavigationBar f66902d;

    /* renamed from: e */
    public final RequestCodeAgainGroupFresh f66903e;

    /* renamed from: f */
    public final Guideline f66904f;

    /* renamed from: g */
    public final TextView f66905g;

    /* renamed from: h */
    public final ImageView f66906h;

    /* renamed from: i */
    public final TextView f66907i;

    public C22520b(ConstraintLayout constraintLayout, ValidationCodeEditTextFresh validationCodeEditTextFresh, Guideline guideline, AerTopNavigationBar aerTopNavigationBar, RequestCodeAgainGroupFresh requestCodeAgainGroupFresh, Guideline guideline2, TextView textView, ImageView imageView, TextView textView2) {
        this.f66899a = constraintLayout;
        this.f66900b = validationCodeEditTextFresh;
        this.f66901c = guideline;
        this.f66902d = aerTopNavigationBar;
        this.f66903e = requestCodeAgainGroupFresh;
        this.f66904f = guideline2;
        this.f66905g = textView;
        this.f66906h = imageView;
        this.f66907i = textView2;
    }

    /* renamed from: a */
    public static C22520b m71839a(View view) {
        int i11 = AbstractC21887d.f65107e;
        ValidationCodeEditTextFresh validationCodeEditTextFresh = (ValidationCodeEditTextFresh) AbstractC17430b.m56959a(view, i11);
        if (validationCodeEditTextFresh != null) {
            i11 = AbstractC21887d.f65115l;
            Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
            if (guideline != null) {
                i11 = AbstractC21887d.f65128y;
                AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                if (aerTopNavigationBar != null) {
                    i11 = AbstractC21887d.f65085M;
                    RequestCodeAgainGroupFresh requestCodeAgainGroupFresh = (RequestCodeAgainGroupFresh) AbstractC17430b.m56959a(view, i11);
                    if (requestCodeAgainGroupFresh != null) {
                        i11 = AbstractC21887d.f65090R;
                        Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                        if (guideline2 != null) {
                            i11 = AbstractC21887d.f65093U;
                            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView != null) {
                                i11 = AbstractC21887d.f65102b0;
                                ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                if (imageView != null) {
                                    i11 = AbstractC21887d.f65104c0;
                                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView2 != null) {
                                        return new C22520b((ConstraintLayout) view, validationCodeEditTextFresh, guideline, aerTopNavigationBar, requestCodeAgainGroupFresh, guideline2, textView, imageView, textView2);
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
        return this.f66899a;
    }
}
