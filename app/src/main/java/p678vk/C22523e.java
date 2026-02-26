package p678vk;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationRulesGroupView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.e */
/* loaded from: classes4.dex */
public final class C22523e implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f66934a;

    /* renamed from: b */
    public final SlidingHintAerInput f66935b;

    /* renamed from: c */
    public final SlidingHintAerInput f66936c;

    /* renamed from: d */
    public final ValidationRulesGroupView f66937d;

    /* renamed from: e */
    public final TextView f66938e;

    /* renamed from: f */
    public final AerButton f66939f;

    /* renamed from: g */
    public final TextView f66940g;

    /* renamed from: h */
    public final AerTopNavigationBar f66941h;

    public C22523e(LinearLayout linearLayout, SlidingHintAerInput slidingHintAerInput, SlidingHintAerInput slidingHintAerInput2, ValidationRulesGroupView validationRulesGroupView, TextView textView, AerButton aerButton, TextView textView2, AerTopNavigationBar aerTopNavigationBar) {
        this.f66934a = linearLayout;
        this.f66935b = slidingHintAerInput;
        this.f66936c = slidingHintAerInput2;
        this.f66937d = validationRulesGroupView;
        this.f66938e = textView;
        this.f66939f = aerButton;
        this.f66940g = textView2;
        this.f66941h = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C22523e m71845a(View view) {
        int i11 = AbstractC21887d.f65110g;
        SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
        if (slidingHintAerInput != null) {
            i11 = AbstractC21887d.f65073A;
            SlidingHintAerInput slidingHintAerInput2 = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
            if (slidingHintAerInput2 != null) {
                i11 = AbstractC21887d.f65074B;
                ValidationRulesGroupView validationRulesGroupView = (ValidationRulesGroupView) AbstractC17430b.m56959a(view, i11);
                if (validationRulesGroupView != null) {
                    i11 = AbstractC21887d.f65075C;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC21887d.f65087O;
                        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                        if (aerButton != null) {
                            i11 = AbstractC21887d.f65100a0;
                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView2 != null) {
                                i11 = AbstractC21887d.f65106d0;
                                AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                                if (aerTopNavigationBar != null) {
                                    return new C22523e((LinearLayout) view, slidingHintAerInput, slidingHintAerInput2, validationRulesGroupView, textView, aerButton, textView2, aerTopNavigationBar);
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
    public LinearLayout getRoot() {
        return this.f66934a;
    }
}
