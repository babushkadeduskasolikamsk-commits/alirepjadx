package p678vk;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.h */
/* loaded from: classes4.dex */
public final class C22526h implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f66953a;

    /* renamed from: b */
    public final AerButton f66954b;

    /* renamed from: c */
    public final ErrorScreenView f66955c;

    /* renamed from: d */
    public final Guideline f66956d;

    /* renamed from: e */
    public final ConstraintLayout f66957e;

    /* renamed from: f */
    public final AerTopNavigationBar f66958f;

    /* renamed from: g */
    public final FreshInput f66959g;

    /* renamed from: h */
    public final CircularProgressView f66960h;

    /* renamed from: i */
    public final Guideline f66961i;

    /* renamed from: j */
    public final TextView f66962j;

    /* renamed from: k */
    public final AerButton f66963k;

    /* renamed from: l */
    public final ImageView f66964l;

    /* renamed from: m */
    public final TextView f66965m;

    public C22526h(FrameLayout frameLayout, AerButton aerButton, ErrorScreenView errorScreenView, Guideline guideline, ConstraintLayout constraintLayout, AerTopNavigationBar aerTopNavigationBar, FreshInput freshInput, CircularProgressView circularProgressView, Guideline guideline2, TextView textView, AerButton aerButton2, ImageView imageView, TextView textView2) {
        this.f66953a = frameLayout;
        this.f66954b = aerButton;
        this.f66955c = errorScreenView;
        this.f66956d = guideline;
        this.f66957e = constraintLayout;
        this.f66958f = aerTopNavigationBar;
        this.f66959g = freshInput;
        this.f66960h = circularProgressView;
        this.f66961i = guideline2;
        this.f66962j = textView;
        this.f66963k = aerButton2;
        this.f66964l = imageView;
        this.f66965m = textView2;
    }

    /* renamed from: a */
    public static C22526h m71852a(View view) {
        int i11 = AbstractC21887d.f65111h;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC21887d.f65119p;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                i11 = AbstractC21887d.f65124u;
                Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
                if (guideline != null) {
                    i11 = AbstractC21887d.f65127x;
                    ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                    if (constraintLayout != null) {
                        i11 = AbstractC21887d.f65128y;
                        AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                        if (aerTopNavigationBar != null) {
                            i11 = AbstractC21887d.f65080H;
                            FreshInput freshInput = (FreshInput) AbstractC17430b.m56959a(view, i11);
                            if (freshInput != null) {
                                i11 = AbstractC21887d.f65082J;
                                CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                                if (circularProgressView != null) {
                                    i11 = AbstractC21887d.f65086N;
                                    Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                    if (guideline2 != null) {
                                        i11 = AbstractC21887d.f65093U;
                                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView != null) {
                                            i11 = AbstractC21887d.f65095W;
                                            AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                            if (aerButton2 != null) {
                                                i11 = AbstractC21887d.f65102b0;
                                                ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                                if (imageView != null) {
                                                    i11 = AbstractC21887d.f65104c0;
                                                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                    if (textView2 != null) {
                                                        return new C22526h((FrameLayout) view, aerButton, errorScreenView, guideline, constraintLayout, aerTopNavigationBar, freshInput, circularProgressView, guideline2, textView, aerButton2, imageView, textView2);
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
        return this.f66953a;
    }
}
