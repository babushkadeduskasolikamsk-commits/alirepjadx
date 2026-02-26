package p493pi;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.a0 */
/* loaded from: classes4.dex */
public final class C20199a0 implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59171a;

    /* renamed from: b */
    public final AerButton f59172b;

    /* renamed from: c */
    public final RecyclerView f59173c;

    /* renamed from: d */
    public final FreshInput f59174d;

    /* renamed from: e */
    public final ErrorScreenView f59175e;

    /* renamed from: f */
    public final Guideline f59176f;

    /* renamed from: g */
    public final CircularProgressView f59177g;

    /* renamed from: h */
    public final ConstraintLayout f59178h;

    /* renamed from: i */
    public final AerTopNavigationBar f59179i;

    /* renamed from: j */
    public final Guideline f59180j;

    /* renamed from: k */
    public final AerButton f59181k;

    /* renamed from: l */
    public final TextView f59182l;

    /* renamed from: m */
    public final ImageView f59183m;

    /* renamed from: n */
    public final TextView f59184n;

    public C20199a0(ConstraintLayout constraintLayout, AerButton aerButton, RecyclerView recyclerView, FreshInput freshInput, ErrorScreenView errorScreenView, Guideline guideline, CircularProgressView circularProgressView, ConstraintLayout constraintLayout2, AerTopNavigationBar aerTopNavigationBar, Guideline guideline2, AerButton aerButton2, TextView textView, ImageView imageView, TextView textView2) {
        this.f59171a = constraintLayout;
        this.f59172b = aerButton;
        this.f59173c = recyclerView;
        this.f59174d = freshInput;
        this.f59175e = errorScreenView;
        this.f59176f = guideline;
        this.f59177g = circularProgressView;
        this.f59178h = constraintLayout2;
        this.f59179i = aerTopNavigationBar;
        this.f59180j = guideline2;
        this.f59181k = aerButton2;
        this.f59182l = textView;
        this.f59183m = imageView;
        this.f59184n = textView2;
    }

    /* renamed from: a */
    public static C20199a0 m64696a(View view) {
        int i11 = AbstractC23180b.f68963s;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC23180b.f68867F;
            RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
            if (recyclerView != null) {
                i11 = AbstractC23180b.f68869G;
                FreshInput freshInput = (FreshInput) AbstractC17430b.m56959a(view, i11);
                if (freshInput != null) {
                    i11 = AbstractC23180b.f68877K;
                    ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                    if (errorScreenView != null) {
                        i11 = AbstractC23180b.f68895T;
                        Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
                        if (guideline != null) {
                            i11 = AbstractC23180b.f68903X;
                            CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                            if (circularProgressView != null) {
                                i11 = AbstractC23180b.f68862D0;
                                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                                if (constraintLayout != null) {
                                    i11 = AbstractC23180b.f68868F0;
                                    AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                                    if (aerTopNavigationBar != null) {
                                        i11 = AbstractC23180b.f68914b1;
                                        Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                        if (guideline2 != null) {
                                            i11 = AbstractC23180b.f68926f1;
                                            AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                            if (aerButton2 != null) {
                                                i11 = AbstractC23180b.f68932h1;
                                                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                                                if (textView != null) {
                                                    i11 = AbstractC23180b.f68977w1;
                                                    ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                                    if (imageView != null) {
                                                        i11 = AbstractC23180b.f68983y1;
                                                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                                        if (textView2 != null) {
                                                            return new C20199a0((ConstraintLayout) view, aerButton, recyclerView, freshInput, errorScreenView, guideline, circularProgressView, constraintLayout, aerTopNavigationBar, guideline2, aerButton2, textView, imageView, textView2);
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
        return this.f59171a;
    }
}
