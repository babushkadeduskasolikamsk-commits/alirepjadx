package p493pi;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.c */
/* loaded from: classes4.dex */
public final class C20202c implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f59204a;

    /* renamed from: b */
    public final AerButton f59205b;

    /* renamed from: c */
    public final Guideline f59206c;

    /* renamed from: d */
    public final ConstraintLayout f59207d;

    /* renamed from: e */
    public final Guideline f59208e;

    /* renamed from: f */
    public final ConstraintLayout f59209f;

    /* renamed from: g */
    public final TextView f59210g;

    /* renamed from: h */
    public final ImageView f59211h;

    /* renamed from: i */
    public final TextView f59212i;

    public C20202c(ConstraintLayout constraintLayout, AerButton aerButton, Guideline guideline, ConstraintLayout constraintLayout2, Guideline guideline2, ConstraintLayout constraintLayout3, TextView textView, ImageView imageView, TextView textView2) {
        this.f59204a = constraintLayout;
        this.f59205b = aerButton;
        this.f59206c = guideline;
        this.f59207d = constraintLayout2;
        this.f59208e = guideline2;
        this.f59209f = constraintLayout3;
        this.f59210g = textView;
        this.f59211h = imageView;
        this.f59212i = textView2;
    }

    /* renamed from: a */
    public static C20202c m64702a(View view) {
        int i11 = AbstractC23180b.f68963s;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC23180b.f68895T;
            Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
            if (guideline != null) {
                i11 = AbstractC23180b.f68862D0;
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                if (constraintLayout != null) {
                    i11 = AbstractC23180b.f68914b1;
                    Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                    if (guideline2 != null) {
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                        i11 = AbstractC23180b.f68932h1;
                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView != null) {
                            i11 = AbstractC23180b.f68977w1;
                            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView != null) {
                                i11 = AbstractC23180b.f68983y1;
                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView2 != null) {
                                    return new C20202c(constraintLayout2, aerButton, guideline, constraintLayout, guideline2, constraintLayout2, textView, imageView, textView2);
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
        return this.f59204a;
    }
}
