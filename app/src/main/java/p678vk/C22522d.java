package p678vk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationRulesGroupFreshView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.d */
/* loaded from: classes4.dex */
public final class C22522d implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66920a;

    /* renamed from: b */
    public final AerButton f66921b;

    /* renamed from: c */
    public final ErrorScreenView f66922c;

    /* renamed from: d */
    public final Guideline f66923d;

    /* renamed from: e */
    public final CircularProgressView f66924e;

    /* renamed from: f */
    public final ConstraintLayout f66925f;

    /* renamed from: g */
    public final AerTopNavigationBar f66926g;

    /* renamed from: h */
    public final FreshInput f66927h;

    /* renamed from: i */
    public final FreshInput f66928i;

    /* renamed from: j */
    public final ValidationRulesGroupFreshView f66929j;

    /* renamed from: k */
    public final Guideline f66930k;

    /* renamed from: l */
    public final TextView f66931l;

    /* renamed from: m */
    public final ImageView f66932m;

    /* renamed from: n */
    public final TextView f66933n;

    public C22522d(ConstraintLayout constraintLayout, AerButton aerButton, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, FreshInput freshInput, FreshInput freshInput2, ValidationRulesGroupFreshView validationRulesGroupFreshView, Guideline guideline2, TextView textView, ImageView imageView, TextView textView2) {
        this.f66920a = constraintLayout;
        this.f66921b = aerButton;
        this.f66922c = errorScreenView;
        this.f66923d = guideline;
        this.f66924e = circularProgressView;
        this.f66925f = constraintLayout2;
        this.f66926g = aerTopNavigationBar;
        this.f66927h = freshInput;
        this.f66928i = freshInput2;
        this.f66929j = validationRulesGroupFreshView;
        this.f66930k = guideline2;
        this.f66931l = textView;
        this.f66932m = imageView;
        this.f66933n = textView2;
    }

    /* renamed from: a */
    public static C22522d m71843a(View view) {
        int i11 = AbstractC21887d.f65112i;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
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
                                i11 = AbstractC21887d.f65076D;
                                FreshInput freshInput = (FreshInput) AbstractC17430b.m56959a(view, i11);
                                if (freshInput != null) {
                                    i11 = AbstractC21887d.f65077E;
                                    FreshInput freshInput2 = (FreshInput) AbstractC17430b.m56959a(view, i11);
                                    if (freshInput2 != null) {
                                        i11 = AbstractC21887d.f65078F;
                                        ValidationRulesGroupFreshView validationRulesGroupFreshView = (ValidationRulesGroupFreshView) AbstractC17430b.m56959a(view, i11);
                                        if (validationRulesGroupFreshView != null) {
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
                                                            return new C22522d((ConstraintLayout) view, aerButton, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, freshInput, freshInput2, validationRulesGroupFreshView, guideline2, textView, imageView, textView2);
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
    public ConstraintLayout getRoot() {
        return this.f66920a;
    }
}
