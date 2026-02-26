package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.d */
/* loaded from: classes4.dex */
public final class C20204d implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59229a;

    /* renamed from: b */
    public final FrameLayout f59230b;

    /* renamed from: c */
    public final AerButton f59231c;

    public C20204d(FrameLayout frameLayout, FrameLayout frameLayout2, AerButton aerButton) {
        this.f59229a = frameLayout;
        this.f59230b = frameLayout2;
        this.f59231c = aerButton;
    }

    /* renamed from: a */
    public static C20204d m64706a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i11 = AbstractC23180b.f68911a1;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton != null) {
            return new C20204d(frameLayout, frameLayout, aerButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f59229a;
    }
}
