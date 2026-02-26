package p812zd;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p741xd.AbstractC22971a;

/* renamed from: zd.c */
/* loaded from: classes4.dex */
public final class C23394c implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f69714a;

    /* renamed from: b */
    public final AerButton f69715b;

    /* renamed from: c */
    public final AerTopNavigationBar f69716c;

    /* renamed from: d */
    public final TextView f69717d;

    /* renamed from: e */
    public final TextView f69718e;

    public C23394c(ConstraintLayout constraintLayout, AerButton aerButton, AerTopNavigationBar aerTopNavigationBar, TextView textView, TextView textView2) {
        this.f69714a = constraintLayout;
        this.f69715b = aerButton;
        this.f69716c = aerTopNavigationBar;
        this.f69717d = textView;
        this.f69718e = textView2;
    }

    /* renamed from: a */
    public static C23394c m74042a(View view) {
        int i11 = AbstractC22971a.f68166a;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            i11 = AbstractC22971a.f68176k;
            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
            if (aerTopNavigationBar != null) {
                i11 = AbstractC22971a.f68180o;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    i11 = AbstractC22971a.f68182q;
                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView2 != null) {
                        return new C23394c((ConstraintLayout) view, aerButton, aerTopNavigationBar, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f69714a;
    }
}
