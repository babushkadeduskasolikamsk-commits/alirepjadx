package p192em;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aliexpress.aer.notifications.onboarding.AbstractC7126b;
import p321j4.InterfaceC17429a;

/* renamed from: em.b */
/* loaded from: classes4.dex */
public final class C14271b implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f42120a;

    /* renamed from: b */
    public final FrameLayout f42121b;

    public C14271b(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f42120a = frameLayout;
        this.f42121b = frameLayout2;
    }

    /* renamed from: a */
    public static C14271b m50362a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C14271b(frameLayout, frameLayout);
    }

    /* renamed from: c */
    public static C14271b m50363c(LayoutInflater layoutInflater) {
        return m50364d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C14271b m50364d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC7126b.f22450b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m50362a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f42120a;
    }
}
