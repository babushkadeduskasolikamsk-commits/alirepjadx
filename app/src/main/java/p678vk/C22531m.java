package p678vk;

import android.view.View;
import android.widget.ProgressBar;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;

/* renamed from: vk.m */
/* loaded from: classes4.dex */
public final class C22531m implements InterfaceC17429a {

    /* renamed from: a */
    public final View f66999a;

    /* renamed from: b */
    public final ProgressBar f67000b;

    /* renamed from: c */
    public final AerLinkButton f67001c;

    /* renamed from: d */
    public final AerLinkButton f67002d;

    public C22531m(View view, ProgressBar progressBar, AerLinkButton aerLinkButton, AerLinkButton aerLinkButton2) {
        this.f66999a = view;
        this.f67000b = progressBar;
        this.f67001c = aerLinkButton;
        this.f67002d = aerLinkButton2;
    }

    /* renamed from: a */
    public static C22531m m71862a(View view) {
        int i11 = AbstractC21887d.f65081I;
        ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
        if (progressBar != null) {
            i11 = AbstractC21887d.f65083K;
            AerLinkButton aerLinkButton = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
            if (aerLinkButton != null) {
                i11 = AbstractC21887d.f65097Y;
                AerLinkButton aerLinkButton2 = (AerLinkButton) AbstractC17430b.m56959a(view, i11);
                if (aerLinkButton2 != null) {
                    return new C22531m(view, progressBar, aerLinkButton, aerLinkButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f66999a;
    }
}
