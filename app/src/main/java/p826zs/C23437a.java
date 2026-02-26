package p826zs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p321j4.InterfaceC17429a;
import p756xs.AbstractC23036b;

/* renamed from: zs.a */
/* loaded from: classes4.dex */
public final class C23437a implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f69847a;

    /* renamed from: b */
    public final FrameLayout f69848b;

    public C23437a(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f69847a = frameLayout;
        this.f69848b = frameLayout2;
    }

    /* renamed from: a */
    public static C23437a m74180a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C23437a(frameLayout, frameLayout);
    }

    /* renamed from: c */
    public static C23437a m74181c(LayoutInflater layoutInflater) {
        return m74182d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C23437a m74182d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC23036b.f68394a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m74180a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f69847a;
    }
}
