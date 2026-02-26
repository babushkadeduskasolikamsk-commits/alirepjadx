package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yandex.pay.core.widgets.plus.card.SmallPlusCardView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.h */
/* loaded from: classes4.dex */
public final class C21795h implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f64268a;

    /* renamed from: b */
    public final SmallPlusCardView f64269b;

    public C21795h(FrameLayout frameLayout, SmallPlusCardView smallPlusCardView) {
        this.f64268a = frameLayout;
        this.f64269b = smallPlusCardView;
    }

    /* renamed from: a */
    public static C21795h m69683a(View view) {
        int i11 = AbstractC21460b.f63590V;
        SmallPlusCardView smallPlusCardView = (SmallPlusCardView) AbstractC17430b.m56959a(view, i11);
        if (smallPlusCardView != null) {
            return new C21795h((FrameLayout) view, smallPlusCardView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21795h m69684c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63649h, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69683a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f64268a;
    }
}
