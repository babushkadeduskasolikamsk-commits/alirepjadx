package com.yandex.pay.core.mvi;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1707u0;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC0472t;
import androidx.view.AbstractC0474v;
import androidx.view.InterfaceC2178v;
import com.yandex.pay.core.mvi.components.StoreExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import s60.AbstractC21448b;
import u60.AbstractC22049d;
import w60.InterfaceC22683a;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u00042\u00020\u0005B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\t2\b\b\u0001\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0019\u001a\u00020\u00188\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R \u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"8$X¤\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m57991d2 = {"Lcom/yandex/pay/core/mvi/BaseFragment;", "", "STATE", "SIDE_EFFECT", "Landroidx/fragment/app/Fragment;", "Lw60/a;", "<init>", "()V", "state", "", "Q4", "(Ljava/lang/Object;)V", "sideEffect", "S4", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "statusBarColor", "", "isDarkText", "R4", "(IZ)V", "t0", "I", "N4", "()I", "Lcom/yandex/pay/core/mvi/c;", "O4", "()Lcom/yandex/pay/core/mvi/c;", "viewModel", "core-mvi_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseFragment<STATE, SIDE_EFFECT> extends Fragment implements InterfaceC22683a {

    /* renamed from: t0, reason: from kotlin metadata */
    public final int statusBarColor = AbstractC21448b.f63503k;

    /* renamed from: P4 */
    public static final Unit m47993P4(BaseFragment this$0, AbstractC0472t addCallback) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        this$0.m47995O4();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        ViewCompat.m7230R0(view, this);
        Intrinsics.checkNotNullExpressionValue(m9619r4().getResources(), "getResources(...)");
        m47997R4(getStatusBarColor(), !AbstractC22049d.m70300h(r8));
        m47995O4();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        StoreExtensionsKt.m48000b(null, interfaceC2178vM9551T2, null, new BaseFragment$onViewCreated$1(this), new BaseFragment$onViewCreated$2(this), 2, null);
    }

    /* renamed from: N4, reason: from getter */
    public int getStatusBarColor() {
        return this.statusBarColor;
    }

    /* renamed from: O4 */
    public abstract AbstractC13487c m47995O4();

    /* renamed from: Q4 */
    public void m47996Q4(Object state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    /* renamed from: R4 */
    public void m47997R4(int statusBarColor, boolean isDarkText) {
        m9613p4().getWindow().setStatusBarColor(m9619r4().getColor(statusBarColor));
        C1707u0 c1707u0M7660a = AbstractC1691m0.m7660a(m9613p4().getWindow(), m9613p4().getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(c1707u0M7660a, "getInsetsController(...)");
        c1707u0M7660a.m7710e(isDarkText);
    }

    /* renamed from: S4 */
    public void m47998S4(Object sideEffect) {
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC0474v.m1274b(m9613p4().mo1132N0(), this, false, new Function1() { // from class: com.yandex.pay.core.mvi.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFragment.m47993P4(this.f40170a, (AbstractC0472t) obj);
            }
        }, 2, null);
    }

    @Override // androidx.core.view.InterfaceC1706u
    /* renamed from: x0 */
    public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
        return InterfaceC22683a.a.m72260a(this, view, windowInsetsCompat);
    }
}
