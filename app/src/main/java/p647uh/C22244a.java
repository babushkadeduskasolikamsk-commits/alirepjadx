package p647uh;

import android.view.View;
import android.widget.FrameLayout;
import p321j4.InterfaceC17429a;

/* renamed from: uh.a */
/* loaded from: classes4.dex */
public final class C22244a implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f65962a;

    /* renamed from: b */
    public final FrameLayout f65963b;

    public C22244a(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f65962a = frameLayout;
        this.f65963b = frameLayout2;
    }

    /* renamed from: a */
    public static C22244a m70884a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C22244a(frameLayout, frameLayout);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f65962a;
    }
}
