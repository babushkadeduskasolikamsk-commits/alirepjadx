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

/* renamed from: vk.k */
/* loaded from: classes4.dex */
public final class C22529k implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f66982a;

    /* renamed from: b */
    public final FreshInput f66983b;

    /* renamed from: c */
    public final ErrorScreenView f66984c;

    /* renamed from: d */
    public final Guideline f66985d;

    /* renamed from: e */
    public final ConstraintLayout f66986e;

    /* renamed from: f */
    public final AerTopNavigationBar f66987f;

    /* renamed from: g */
    public final CircularProgressView f66988g;

    /* renamed from: h */
    public final Guideline f66989h;

    /* renamed from: i */
    public final AerButton f66990i;

    /* renamed from: j */
    public final TextView f66991j;

    /* renamed from: k */
    public final AerButton f66992k;

    /* renamed from: l */
    public final ImageView f66993l;

    /* renamed from: m */
    public final TextView f66994m;

    public C22529k(FrameLayout frameLayout, FreshInput freshInput, ErrorScreenView errorScreenView, Guideline guideline, ConstraintLayout constraintLayout, AerTopNavigationBar aerTopNavigationBar, CircularProgressView circularProgressView, Guideline guideline2, AerButton aerButton, TextView textView, AerButton aerButton2, ImageView imageView, TextView textView2) {
        this.f66982a = frameLayout;
        this.f66983b = freshInput;
        this.f66984c = errorScreenView;
        this.f66985d = guideline;
        this.f66986e = constraintLayout;
        this.f66987f = aerTopNavigationBar;
        this.f66988g = circularProgressView;
        this.f66989h = guideline2;
        this.f66990i = aerButton;
        this.f66991j = textView;
        this.f66992k = aerButton2;
        this.f66993l = imageView;
        this.f66994m = textView2;
    }

    /* renamed from: a */
    public static C22529k m71858a(View view) {
        int i11 = AbstractC21887d.f65114k;
        FreshInput freshInput = (FreshInput) AbstractC17430b.m56959a(view, i11);
        if (freshInput != null) {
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
                            i11 = AbstractC21887d.f65082J;
                            CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                            if (circularProgressView != null) {
                                i11 = AbstractC21887d.f65086N;
                                Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                if (guideline2 != null) {
                                    i11 = AbstractC21887d.f65088P;
                                    AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                                    if (aerButton != null) {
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
                                                        return new C22529k((FrameLayout) view, freshInput, errorScreenView, guideline, constraintLayout, aerTopNavigationBar, circularProgressView, guideline2, aerButton, textView, aerButton2, imageView, textView2);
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
        return this.f66982a;
    }
}
