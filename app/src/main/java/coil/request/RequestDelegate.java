package coil.request;

import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\u0003\u0082\u0001\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcoil/request/RequestDelegate;", "Landroidx/lifecycle/i;", "<init>", "()V", "", "a", "d", "c", "Lcoil/request/BaseRequestDelegate;", "Lcoil/request/ViewTargetRequestDelegate;", "coil-base_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes3.dex */
public abstract class RequestDelegate implements InterfaceC2152i {
    public /* synthetic */ RequestDelegate(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public void mo16347a() {
    }

    @Override // androidx.view.InterfaceC2152i
    /* renamed from: b */
    public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10350a(this, interfaceC2178v);
    }

    /* renamed from: c */
    public void mo16344c() {
    }

    /* renamed from: d */
    public void mo16345d() {
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10351b(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10352c(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onResume(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10353d(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onStart(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10354e(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onStop(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10355f(this, interfaceC2178v);
    }

    private RequestDelegate() {
    }
}
