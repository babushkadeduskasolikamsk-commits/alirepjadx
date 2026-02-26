package com.yandex.pay.core.mvi;

import android.os.Bundle;
import android.view.View;
import androidx.view.InterfaceC2178v;
import com.google.android.material.bottomsheet.C10826b;
import com.yandex.pay.core.mvi.components.StoreExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0004B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\f\u0010\nJ!\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00138$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m57991d2 = {"Lcom/yandex/pay/core/mvi/BaseBottomSheetDialogFragment;", "", "STATE", "SIDE_EFFECT", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "state", "", "j5", "(Ljava/lang/Object;)V", "sideEffect", "k5", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/yandex/pay/core/mvi/b;", "i5", "()Lcom/yandex/pay/core/mvi/b;", "viewModel", "core-mvi_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseBottomSheetDialogFragment<STATE, SIDE_EFFECT> extends C10826b {
    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m47989i5();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        StoreExtensionsKt.m48000b(null, interfaceC2178vM9551T2, null, new BaseBottomSheetDialogFragment$onViewCreated$1(this), new BaseBottomSheetDialogFragment$onViewCreated$2(this), 2, null);
    }

    /* renamed from: i5 */
    public abstract AbstractC13486b m47989i5();

    /* renamed from: j5 */
    public void m47990j5(Object state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    /* renamed from: k5 */
    public void m47991k5(Object sideEffect) {
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
    }
}
