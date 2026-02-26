package coil.request;

import android.view.View;
import kotlinx.coroutines.InterfaceC18468s0;

/* renamed from: coil.request.q */
/* loaded from: classes3.dex */
public final class C3805q implements InterfaceC3791c {

    /* renamed from: a */
    public final View f13085a;

    /* renamed from: b */
    public volatile InterfaceC18468s0 f13086b;

    public C3805q(View view, InterfaceC18468s0 interfaceC18468s0) {
        this.f13085a = view;
        this.f13086b = interfaceC18468s0;
    }

    @Override // coil.request.InterfaceC3791c
    /* renamed from: a */
    public InterfaceC18468s0 mo16383a() {
        return this.f13086b;
    }

    /* renamed from: b */
    public void m16475b(InterfaceC18468s0 interfaceC18468s0) {
        this.f13086b = interfaceC18468s0;
    }
}
