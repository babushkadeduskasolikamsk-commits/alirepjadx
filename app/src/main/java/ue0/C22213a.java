package ue0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import te0.AbstractC21851a;
import te0.AbstractC21852b;

/* renamed from: ue0.a */
/* loaded from: classes3.dex */
public final class C22213a implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f65908a;

    /* renamed from: b */
    public final FrameLayout f65909b;

    /* renamed from: c */
    public final FrameLayout f65910c;

    public C22213a(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.f65908a = frameLayout;
        this.f65909b = frameLayout2;
        this.f65910c = frameLayout3;
    }

    /* renamed from: a */
    public static C22213a m70851a(View view) {
        int i11 = AbstractC21851a.f64905a;
        FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
        if (frameLayout != null) {
            i11 = AbstractC21851a.f64906b;
            FrameLayout frameLayout2 = (FrameLayout) AbstractC17430b.m56959a(view, i11);
            if (frameLayout2 != null) {
                return new C22213a((FrameLayout) view, frameLayout, frameLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C22213a m70852c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21852b.f64907a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m70851a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f65908a;
    }
}
