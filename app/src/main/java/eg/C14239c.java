package eg;

import ag.AbstractC0215g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.aer.core.mixer.experimental.view.NewAerMixerView;
import p321j4.InterfaceC17429a;

/* renamed from: eg.c */
/* loaded from: classes.dex */
public final class C14239c implements InterfaceC17429a {

    /* renamed from: a */
    public final NewAerMixerView f42062a;

    /* renamed from: b */
    public final NewAerMixerView f42063b;

    public C14239c(NewAerMixerView newAerMixerView, NewAerMixerView newAerMixerView2) {
        this.f42062a = newAerMixerView;
        this.f42063b = newAerMixerView2;
    }

    /* renamed from: a */
    public static C14239c m50303a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        NewAerMixerView newAerMixerView = (NewAerMixerView) view;
        return new C14239c(newAerMixerView, newAerMixerView);
    }

    /* renamed from: c */
    public static C14239c m50304c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC0215g.f522d, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m50303a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public NewAerMixerView getRoot() {
        return this.f42062a;
    }
}
