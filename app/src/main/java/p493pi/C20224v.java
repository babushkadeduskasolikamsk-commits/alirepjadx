package p493pi;

import android.view.View;
import android.widget.FrameLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p777yc.AbstractC23180b;

/* renamed from: pi.v */
/* loaded from: classes4.dex */
public final class C20224v implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f59460a;

    /* renamed from: b */
    public final AerButton f59461b;

    /* renamed from: c */
    public final FrameLayout f59462c;

    public C20224v(FrameLayout frameLayout, AerButton aerButton, FrameLayout frameLayout2) {
        this.f59460a = frameLayout;
        this.f59461b = aerButton;
        this.f59462c = frameLayout2;
    }

    /* renamed from: a */
    public static C20224v m64746a(View view) {
        int i11 = AbstractC23180b.f68963s;
        AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
        if (aerButton == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C20224v(frameLayout, aerButton, frameLayout);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f59460a;
    }
}
