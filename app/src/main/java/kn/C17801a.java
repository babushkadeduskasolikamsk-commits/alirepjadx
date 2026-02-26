package kn;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentContainerView;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: kn.a */
/* loaded from: classes4.dex */
public final class C17801a implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f53122a;

    /* renamed from: b */
    public final FragmentContainerView f53123b;

    /* renamed from: c */
    public final FrameLayout f53124c;

    public C17801a(FrameLayout frameLayout, FragmentContainerView fragmentContainerView, FrameLayout frameLayout2) {
        this.f53122a = frameLayout;
        this.f53123b = fragmentContainerView;
        this.f53124c = frameLayout2;
    }

    /* renamed from: a */
    public static C17801a m57974a(View view) {
        int i11 = AbstractC7412e0.f23116m;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) AbstractC17430b.m56959a(view, i11);
        if (fragmentContainerView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C17801a(frameLayout, fragmentContainerView, frameLayout);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f53122a;
    }
}
