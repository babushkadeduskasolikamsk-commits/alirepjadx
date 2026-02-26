package com.aliexpress.aer.core.mixer.experimental.view.delegates;

import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.aliexpress.aer.core.mixer.experimental.view.functions.system.C5063i;
import com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger;
import com.taobao.process.interaction.utils.MonitorContants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p297ig.C15390b;
import p297ig.InterfaceC15389a;
import p487p7.AbstractC20092b;
import p487p7.InterfaceC20091a;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010'\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\"\"\u0004\b\u0019\u0010$R$\u0010,\u001a\u00020(2\u0006\u0010 \u001a\u00020(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b\u001d\u0010+¨\u0006-"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/delegates/SystemBarSavedState;", "Lig/a;", "Lcom/alibaba/aliexpress/masonry/track/visibility/b;", "Landroidx/lifecycle/i;", "Landroidx/lifecycle/Lifecycle;", MonitorContants.IpcTypeLifeCycle, "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/i;", "systemBarChanger", "Lig/b;", "store", "<init>", "(Landroidx/lifecycle/Lifecycle;Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/i;Lig/b;)V", "Lcom/alibaba/aliexpress/masonry/track/visibility/VisibilityLifecycle;", "visibilityLifecycle", "", "e", "(Lcom/alibaba/aliexpress/masonry/track/visibility/VisibilityLifecycle;)V", "Lp7/a;", "lifecycleOwner", "W0", "(Lp7/a;)V", "Landroidx/lifecycle/v;", "owner", "onDestroy", "(Landroidx/lifecycle/v;)V", "a", "Landroidx/lifecycle/Lifecycle;", "b", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/i;", "c", "Lig/b;", "", "value", "h", "()I", "d", "(I)V", "statusBarColor", "f", "navBarColor", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle;", "i", "()Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle;", "(Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle;)V", "statusBarStyle", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class SystemBarSavedState implements InterfaceC15389a, InterfaceC4090b, InterfaceC2152i {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lifecycle lifecycle;

    /* renamed from: b, reason: from kotlin metadata */
    public final C5063i systemBarChanger;

    /* renamed from: c, reason: from kotlin metadata */
    public final C15390b store;

    public SystemBarSavedState(Lifecycle lifecycle, C5063i systemBarChanger, C15390b store) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(systemBarChanger, "systemBarChanger");
        Intrinsics.checkNotNullParameter(store, "store");
        this.lifecycle = lifecycle;
        this.systemBarChanger = systemBarChanger;
        this.store = store;
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: G0 */
    public /* synthetic */ void mo17184G0(InterfaceC20091a interfaceC20091a, VisibilityLifecycle.VisibleState visibleState) {
        AbstractC20092b.m64444b(this, interfaceC20091a, visibleState);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: L0 */
    public /* synthetic */ void mo17185L0(InterfaceC20091a interfaceC20091a) {
        AbstractC20092b.m64443a(this, interfaceC20091a);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: W0 */
    public void mo17186W0(InterfaceC20091a lifecycleOwner) {
        this.systemBarChanger.mo20891b(m20843i());
        this.systemBarChanger.mo20898a(m20841f());
        this.systemBarChanger.mo20899c(m20842h());
    }

    @Override // p297ig.InterfaceC15389a
    /* renamed from: a */
    public void mo20837a(int i11) {
        this.store.mo20837a(i11);
        this.systemBarChanger.mo20898a(i11);
    }

    @Override // androidx.view.InterfaceC2152i
    /* renamed from: b */
    public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10350a(this, interfaceC2178v);
    }

    @Override // p297ig.InterfaceC15389a
    /* renamed from: c */
    public void mo20838c(ColorSystemElementsChanger.BarStyle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.store.mo20838c(value);
        this.systemBarChanger.mo20891b(value);
    }

    @Override // p297ig.InterfaceC15389a
    /* renamed from: d */
    public void mo20839d(int i11) {
        this.store.mo20839d(i11);
        this.systemBarChanger.mo20899c(i11);
    }

    /* renamed from: e */
    public final void m20840e(VisibilityLifecycle visibilityLifecycle) {
        Intrinsics.checkNotNullParameter(visibilityLifecycle, "visibilityLifecycle");
        visibilityLifecycle.mo17178b(this);
        this.lifecycle.mo10257a(this);
    }

    /* renamed from: f */
    public int m20841f() {
        return this.store.m53444b();
    }

    /* renamed from: h */
    public int m20842h() {
        return this.store.m53445e();
    }

    /* renamed from: i */
    public ColorSystemElementsChanger.BarStyle m20843i() {
        return this.store.m53446f();
    }

    @Override // androidx.view.InterfaceC2152i
    public void onDestroy(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.lifecycle.mo10260d(this);
        AbstractC2150h.m10351b(this, owner);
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
