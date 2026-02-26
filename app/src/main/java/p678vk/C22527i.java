package p678vk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.i */
/* loaded from: classes4.dex */
public final class C22527i implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66966a;

    /* renamed from: b */
    public final Guideline f66967b;

    /* renamed from: c */
    public final AerButton f66968c;

    /* renamed from: d */
    public final AerTopNavigationBar f66969d;

    /* renamed from: e */
    public final Guideline f66970e;

    /* renamed from: f */
    public final TextView f66971f;

    /* renamed from: g */
    public final ImageView f66972g;

    /* renamed from: h */
    public final TextView f66973h;

    /* renamed from: i */
    public final Guideline f66974i;

    public C22527i(ConstraintLayout constraintLayout, Guideline guideline, AerButton aerButton, AerTopNavigationBar aerTopNavigationBar, Guideline guideline2, TextView textView, ImageView imageView, TextView textView2, Guideline guideline3) {
        this.f66966a = constraintLayout;
        this.f66967b = guideline;
        this.f66968c = aerButton;
        this.f66969d = aerTopNavigationBar;
        this.f66970e = guideline2;
        this.f66971f = textView;
        this.f66972g = imageView;
        this.f66973h = textView2;
        this.f66974i = guideline3;
    }

    /* renamed from: a */
    public static C22527i m71854a(View view) {
        int i11 = AbstractC21887d.f65115l;
        Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
        if (guideline != null) {
            i11 = AbstractC21887d.f65122s;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC21887d.f65128y;
                AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                if (aerTopNavigationBar != null) {
                    i11 = AbstractC21887d.f65090R;
                    Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                    if (guideline2 != null) {
                        i11 = AbstractC21887d.f65093U;
                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView != null) {
                            i11 = AbstractC21887d.f65094V;
                            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView != null) {
                                i11 = AbstractC21887d.f65104c0;
                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView2 != null) {
                                    i11 = AbstractC21887d.f65108e0;
                                    Guideline guideline3 = (Guideline) AbstractC17430b.m56959a(view, i11);
                                    if (guideline3 != null) {
                                        return new C22527i((ConstraintLayout) view, guideline, aerButton, aerTopNavigationBar, guideline2, textView, imageView, textView2, guideline3);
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
        return this.f66966a;
    }
}
