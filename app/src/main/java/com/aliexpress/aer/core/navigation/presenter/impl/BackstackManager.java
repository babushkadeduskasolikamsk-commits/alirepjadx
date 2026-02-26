package com.aliexpress.aer.core.navigation.presenter.impl;

import androidx.core.util.InterfaceC1607b;
import androidx.fragment.app.AbstractC2059g0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.InterfaceC2067k0;
import androidx.view.AbstractC2150h;
import androidx.view.BackEventCompat;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18367v0;

/* loaded from: classes.dex */
public final class BackstackManager {

    /* renamed from: a */
    public final FragmentManager f17918a;

    /* renamed from: b */
    public final int f17919b;

    /* renamed from: c */
    public final C5147a f17920c;

    /* renamed from: d */
    public final InterfaceC18367v0 f17921d;

    /* renamed from: e */
    public final InterfaceC18287a1 f17922e;

    /* renamed from: f */
    public final BackstackManager$currentBackstackLifecycleObserver$1 f17923f;

    /* renamed from: g */
    public C5159d f17924g;

    /* renamed from: h */
    public final InterfaceC1607b f17925h;

    /* renamed from: i */
    public final InterfaceC2067k0 f17926i;

    /* renamed from: j */
    public FragmentManager f17927j;

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.BackstackManager$a */
    public final class C5147a implements FragmentManager.InterfaceC2030n {
        public C5147a() {
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: a */
        public /* synthetic */ void mo9845a(BackEventCompat backEventCompat) {
            AbstractC2059g0.m9934c(this, backEventCompat);
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: b */
        public /* synthetic */ void mo9846b(Fragment fragment, boolean z11) {
            AbstractC2059g0.m9933b(this, fragment, z11);
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: c */
        public void mo9847c(Fragment fragment, boolean z11) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            BackstackManager.this.f17921d.mo58744b(Unit.INSTANCE);
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        /* renamed from: d */
        public /* synthetic */ void mo9848d() {
            AbstractC2059g0.m9932a(this);
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
        public void onBackStackChanged() {
        }
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [com.aliexpress.aer.core.navigation.presenter.impl.BackstackManager$currentBackstackLifecycleObserver$1] */
    public BackstackManager(FragmentManager presenterFragmentManager, int i11) {
        Intrinsics.checkNotNullParameter(presenterFragmentManager, "presenterFragmentManager");
        this.f17918a = presenterFragmentManager;
        this.f17919b = i11;
        this.f17920c = new C5147a();
        InterfaceC18367v0 interfaceC18367v0M58764b = AbstractC18290b1.m58764b(1, 0, null, 6, null);
        this.f17921d = interfaceC18367v0M58764b;
        this.f17922e = AbstractC18300f.m58809d(interfaceC18367v0M58764b);
        this.f17923f = new InterfaceC2152i() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.BackstackManager$currentBackstackLifecycleObserver$1
            @Override // androidx.view.InterfaceC2152i
            /* renamed from: b */
            public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10350a(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public void onDestroy(InterfaceC2178v owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                C5159d c5159dM21035n = this.f17929a.m21035n();
                this.f17929a.m21043x();
                if (Intrinsics.areEqual(c5159dM21035n, this.f17929a.m21035n())) {
                    this.f17929a.m21041u(null);
                }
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
        };
        this.f17925h = new InterfaceC1607b() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.e
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                BackstackManager.m21026h(this.f17961a, (Boolean) obj);
            }
        };
        this.f17926i = new InterfaceC2067k0() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.f
            @Override // androidx.fragment.app.InterfaceC2067k0
            /* renamed from: a */
            public final void mo9662a(FragmentManager fragmentManager, Fragment fragment) {
                BackstackManager.m21027q(this.f17962a, fragmentManager, fragment);
            }
        };
        this.f17927j = presenterFragmentManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* renamed from: h */
    public static final void m21026h(BackstackManager backstackManager, Boolean bool) {
        C5159d next;
        List listM9705F0 = backstackManager.f17927j.m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        Iterator it = listM9705F0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            }
            next = it.next();
            Fragment fragment = (Fragment) next;
            if (!fragment.m9568a3() && (fragment instanceof C5159d)) {
                break;
            }
        }
        C5159d c5159d = next instanceof C5159d ? next : null;
        if (c5159d == null || !c5159d.m9562Y2()) {
            return;
        }
        backstackManager.m21039s(c5159d);
    }

    /* renamed from: q */
    public static final void m21027q(BackstackManager backstackManager, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        backstackManager.m21029g(fragment);
        backstackManager.m21043x();
    }

    /* renamed from: w */
    public static final Fragment m21028w(Fragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m9640z2();
    }

    /* renamed from: g */
    public final void m21029g(Fragment fragment) {
        if (fragment instanceof C5159d) {
            ((C5159d) fragment).getHiddenChangedListeners().add(this.f17925h);
        }
    }

    /* renamed from: i */
    public final void m21030i() {
        this.f17927j.m9803u1(this.f17926i);
        m21036o().m9806v1(this.f17920c);
    }

    /* renamed from: j */
    public final InterfaceC18287a1 m21031j() {
        return this.f17922e;
    }

    /* renamed from: k */
    public final int m21032k() {
        C5159d c5159d = this.f17924g;
        return c5159d != null ? c5159d.m9623t2() : this.f17919b;
    }

    /* renamed from: l */
    public final FragmentManager m21033l() {
        return this.f17927j;
    }

    /* renamed from: m */
    public final int m21034m() {
        C5159d c5159d = this.f17924g;
        return c5159d != null ? c5159d.m21079M4() : this.f17919b;
    }

    /* renamed from: n */
    public final C5159d m21035n() {
        return this.f17924g;
    }

    /* renamed from: o */
    public final FragmentManager m21036o() {
        FragmentManager fragmentManagerM9591i2;
        C5159d c5159d = this.f17924g;
        return (c5159d == null || (fragmentManagerM9591i2 = c5159d.m9591i2()) == null) ? this.f17918a : fragmentManagerM9591i2;
    }

    /* renamed from: p */
    public final void m21037p() {
        m21042v();
        m21043x();
        if (this.f17924g == null) {
            m21038r();
        }
    }

    /* renamed from: r */
    public final void m21038r() {
        m21036o().m9783n(this.f17920c);
        this.f17921d.mo58744b(Unit.INSTANCE);
    }

    /* renamed from: s */
    public final void m21039s(C5159d backstackFragment) {
        Intrinsics.checkNotNullParameter(backstackFragment, "backstackFragment");
        m21041u(backstackFragment);
    }

    /* renamed from: t */
    public final void m21040t(FragmentManager fragmentManager) {
        this.f17927j.m9803u1(this.f17926i);
        this.f17927j = fragmentManager;
        fragmentManager.m9780m(this.f17926i);
    }

    /* renamed from: u */
    public final void m21041u(C5159d c5159d) {
        Lifecycle lifecycleMo1133U1;
        Lifecycle lifecycleMo1133U12;
        m21036o().m9806v1(this.f17920c);
        C5159d c5159d2 = this.f17924g;
        if (c5159d2 != null && (lifecycleMo1133U12 = c5159d2.mo1133U1()) != null) {
            lifecycleMo1133U12.mo10260d(this.f17923f);
        }
        this.f17924g = c5159d;
        if (c5159d != null && (lifecycleMo1133U1 = c5159d.mo1133U1()) != null) {
            lifecycleMo1133U1.mo10257a(this.f17923f);
        }
        m21038r();
    }

    /* renamed from: v */
    public final void m21042v() {
        Object obj;
        Object next;
        boolean z11;
        FragmentManager fragmentManagerM9502A2;
        List listM9705F0 = this.f17918a.m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        Iterator it = listM9705F0.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((Fragment) next) instanceof C5159d) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Fragment fragment = (Fragment) next;
        boolean z12 = true;
        if (fragment == null || (fragmentManagerM9502A2 = fragment.m9502A2()) == null) {
            z11 = false;
        } else {
            m21040t(fragmentManagerM9502A2);
            z11 = true;
        }
        List listM9705F02 = this.f17918a.m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F02, "getFragments(...)");
        Iterator it2 = SequencesKt.generateSequence(CollectionsKt.firstOrNull(listM9705F02), (Function1<? super Object, ? extends Object>) new Function1() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BackstackManager.m21028w((Fragment) obj2);
            }
        }).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((Fragment) next2) instanceof C5159d) {
                obj = next2;
                break;
            }
        }
        Fragment fragment2 = (Fragment) obj;
        if (fragment2 != null) {
            FragmentManager fragmentManagerM9502A22 = fragment2.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A22, "getParentFragmentManager(...)");
            m21040t(fragmentManagerM9502A22);
        } else {
            z12 = z11;
        }
        if (!z12) {
            m21040t(this.f17918a);
        }
        List<Fragment> listM9705F03 = this.f17927j.m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F03, "getFragments(...)");
        for (Fragment fragment3 : listM9705F03) {
            Intrinsics.checkNotNull(fragment3);
            m21029g(fragment3);
        }
    }

    /* renamed from: x */
    public final void m21043x() {
        this.f17925h.accept(Boolean.TRUE);
    }
}
