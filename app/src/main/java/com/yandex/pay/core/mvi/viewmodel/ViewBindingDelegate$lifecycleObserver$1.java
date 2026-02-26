package com.yandex.pay.core.mvi.viewmodel;

import a70.AbstractC0140b;
import android.os.Handler;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import com.yandex.pay.core.mvi.viewmodel.ViewBindingDelegate$lifecycleObserver$1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m57991d2 = {"com/yandex/pay/core/mvi/viewmodel/ViewBindingDelegate$lifecycleObserver$1", "Landroidx/lifecycle/i;", "Landroidx/lifecycle/v;", "owner", "", "onDestroy", "(Landroidx/lifecycle/v;)V", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "mainHandler", "core-mvi_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ViewBindingDelegate$lifecycleObserver$1 implements InterfaceC2152i {

    /* renamed from: a, reason: from kotlin metadata */
    public final Handler mainHandler;

    /* renamed from: c */
    public static final void m48017c(AbstractC0140b this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AbstractC0140b.m480a(this$0);
    }

    @Override // androidx.view.InterfaceC2152i
    /* renamed from: b */
    public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10350a(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public void onDestroy(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        owner.mo1133U1().mo10260d(this);
        final AbstractC0140b abstractC0140b = null;
        if (this.mainHandler.post(new Runnable(abstractC0140b) { // from class: a70.a
            @Override // java.lang.Runnable
            public final void run() {
                ViewBindingDelegate$lifecycleObserver$1.m48017c(null);
            }
        })) {
            return;
        }
        AbstractC0140b.m480a(null);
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
}
