package vi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p624ti.AbstractC21877d;
import p624ti.AbstractC21878e;

/* renamed from: vi.b */
/* loaded from: classes4.dex */
public final class C22512b implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66864a;

    /* renamed from: b */
    public final AerButton f66865b;

    /* renamed from: c */
    public final TextView f66866c;

    /* renamed from: d */
    public final ImageButton f66867d;

    /* renamed from: e */
    public final Guideline f66868e;

    /* renamed from: f */
    public final Guideline f66869f;

    /* renamed from: g */
    public final TextView f66870g;

    /* renamed from: h */
    public final TextView f66871h;

    /* renamed from: i */
    public final TextView f66872i;

    public C22512b(ConstraintLayout constraintLayout, AerButton aerButton, TextView textView, ImageButton imageButton, Guideline guideline, Guideline guideline2, TextView textView2, TextView textView3, TextView textView4) {
        this.f66864a = constraintLayout;
        this.f66865b = aerButton;
        this.f66866c = textView;
        this.f66867d = imageButton;
        this.f66868e = guideline;
        this.f66869f = guideline2;
        this.f66870g = textView2;
        this.f66871h = textView3;
        this.f66872i = textView4;
    }

    /* renamed from: a */
    public static C22512b m71827a(View view) {
        int i11 = AbstractC21877d.f64989a;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC21877d.f64995g;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC21877d.f65004p;
                ImageButton imageButton = (ImageButton) AbstractC17430b.m56959a(view, i11);
                if (imageButton != null) {
                    i11 = AbstractC21877d.f65008t;
                    Guideline guideline = (Guideline) AbstractC17430b.m56959a(view, i11);
                    if (guideline != null) {
                        i11 = AbstractC21877d.f65009u;
                        Guideline guideline2 = (Guideline) AbstractC17430b.m56959a(view, i11);
                        if (guideline2 != null) {
                            i11 = AbstractC21877d.f64980E;
                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView2 != null) {
                                i11 = AbstractC21877d.f64982G;
                                TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView3 != null) {
                                    i11 = AbstractC21877d.f64983H;
                                    TextView textView4 = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView4 != null) {
                                        return new C22512b((ConstraintLayout) view, aerButton, textView, imageButton, guideline, guideline2, textView2, textView3, textView4);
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

    /* renamed from: c */
    public static C22512b m71828c(LayoutInflater layoutInflater) {
        return m71829d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C22512b m71829d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21878e.f65017c, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m71827a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f66864a;
    }
}
