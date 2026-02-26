package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;

/* loaded from: classes3.dex */
class FragmentStateAdapter$5 implements InterfaceC2172s {

    /* renamed from: a */
    public final /* synthetic */ Handler f10356a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f10357b;

    @Override // androidx.view.InterfaceC2172s
    /* renamed from: g */
    public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f10356a.removeCallbacks(this.f10357b);
            interfaceC2178v.mo1133U1().mo10260d(this);
        }
    }
}
