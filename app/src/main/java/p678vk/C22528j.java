package p678vk;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.j */
/* loaded from: classes4.dex */
public final class C22528j implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f66975a;

    /* renamed from: b */
    public final AerButton f66976b;

    /* renamed from: c */
    public final SlidingHintAerInput f66977c;

    /* renamed from: d */
    public final AerLinkButton f66978d;

    /* renamed from: e */
    public final TextView f66979e;

    /* renamed from: f */
    public final TextView f66980f;

    /* renamed from: g */
    public final AerTopNavigationBar f66981g;

    public C22528j(ConstraintLayout constraintLayout, AerButton aerButton, SlidingHintAerInput slidingHintAerInput, AerLinkButton aerLinkButton, TextView textView, TextView textView2, AerTopNavigationBar aerTopNavigationBar) {
        this.f66975a = constraintLayout;
        this.f66976b = aerButton;
        this.f66977c = slidingHintAerInput;
        this.f66978d = aerLinkButton;
        this.f66979e = textView;
        this.f66980f = textView2;
        this.f66981g = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C22528j m71856a(View view) {
        int i11 = AbstractC21887d.f65109f;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC21887d.f65113j;
            SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
            if (slidingHintAerInput != null) {
                i11 = AbstractC21887d.f65121r;
                AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton != null) {
                    i11 = AbstractC21887d.f65091S;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC21887d.f65100a0;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            i11 = AbstractC21887d.f65106d0;
                            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
                            if (aerTopNavigationBar != null) {
                                return new C22528j((ConstraintLayout) view, aerButton, slidingHintAerInput, aerLinkButton, textView, textView2, aerTopNavigationBar);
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
        return this.f66975a;
    }
}
