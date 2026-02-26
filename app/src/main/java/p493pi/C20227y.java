package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.y */
/* loaded from: classes4.dex */
public final class C20227y implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59496a;

    /* renamed from: b */
    public final AerButton f59497b;

    /* renamed from: c */
    public final FrameLayout f59498c;

    public C20227y(FrameLayout frameLayout, AerButton aerButton, FrameLayout frameLayout2) {
        this.f59496a = frameLayout;
        this.f59497b = aerButton;
        this.f59498c = frameLayout2;
    }

    /* renamed from: a */
    public static C20227y m64752a(View view) {
        int i11 = AbstractC23180b.f68907Z;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C20227y(frameLayout, aerButton, frameLayout);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f59496a;
    }
}
