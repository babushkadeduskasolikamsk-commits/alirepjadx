package p192em;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aliexpress.aer.notifications.onboarding.AbstractC7126b;
import p321j4.InterfaceC17429a;

/* renamed from: em.c */
/* loaded from: classes4.dex */
public final class C14272c implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f42122a;

    /* renamed from: b */
    public final FrameLayout f42123b;

    public C14272c(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f42122a = frameLayout;
        this.f42123b = frameLayout2;
    }

    /* renamed from: a */
    public static C14272c m50366a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C14272c(frameLayout, frameLayout);
    }

    /* renamed from: c */
    public static C14272c m50367c(LayoutInflater layoutInflater) {
        return m50368d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C14272c m50368d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC7126b.f22451c, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m50366a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f42122a;
    }
}
