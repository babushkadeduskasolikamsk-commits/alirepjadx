package p680vm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aliexpress.aer.core.mixer.experimental.view.NewAerMixerView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

/* renamed from: vm.d */
/* loaded from: classes4.dex */
public final class C22548d implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f67045a;

    /* renamed from: b */
    public final NewAerMixerView f67046b;

    public C22548d(FrameLayout frameLayout, NewAerMixerView newAerMixerView) {
        this.f67045a = frameLayout;
        this.f67046b = newAerMixerView;
    }

    /* renamed from: a */
    public static C22548d m71895a(View view) {
        int i11 = AbstractC22266d.f66025D;
        NewAerMixerView newAerMixerView = (NewAerMixerView) AbstractC17430b.m56959a(view, i11);
        if (newAerMixerView != null) {
            return new C22548d((FrameLayout) view, newAerMixerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C22548d m71896c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC22267e.f66094i, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m71895a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f67045a;
    }
}
