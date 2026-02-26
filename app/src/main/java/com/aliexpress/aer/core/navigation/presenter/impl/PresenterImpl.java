package com.aliexpress.aer.core.navigation.presenter.impl;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.AbstractC2061h0;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import com.aliexpress.aer.core.navigation.presenter.C5138a;
import com.aliexpress.aer.core.navigation.presenter.C5139b;
import com.aliexpress.aer.core.navigation.presenter.C5140c;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5177l;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.google.android.material.bottomsheet.C10826b;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes.dex */
public final class PresenterImpl implements InterfaceC5141d {

    /* renamed from: k */
    public static final C5149a f17930k = new C5149a(null);

    /* renamed from: l */
    public static InterfaceC5178m f17931l;

    /* renamed from: b */
    public final FragmentActivity f17932b;

    /* renamed from: c */
    public final FragmentManager f17933c;

    /* renamed from: d */
    public final String f17934d;

    /* renamed from: e */
    public final C5164i f17935e;

    /* renamed from: f */
    public final BackstackManager f17936f;

    /* renamed from: g */
    public final C5166k f17937g;

    /* renamed from: h */
    public final InterfaceC18448n0 f17938h;

    /* renamed from: i */
    public final InterfaceC18308h1 f17939i;

    /* renamed from: j */
    public boolean f17940j;

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$a */
    public static final class C5149a {
        public /* synthetic */ C5149a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC5178m m21065a() {
            return PresenterImpl.f17931l;
        }

        /* renamed from: b */
        public final void m21066b(InterfaceC5178m interfaceC5178m) {
            PresenterImpl.f17931l = interfaceC5178m;
        }

        public C5149a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$b */
    /* loaded from: classes4.dex */
    public static final class C5150b implements InterfaceC5177l {

        /* renamed from: a */
        public final InterfaceC5141d f17945a;

        public C5150b(InterfaceC5141d presenter) {
            Intrinsics.checkNotNullParameter(presenter, "presenter");
            this.f17945a = presenter;
        }

        @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5177l
        /* renamed from: a */
        public void mo21067a(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            this.f17945a.mo21002k(screen, str, interfaceC5178m);
        }
    }

    public PresenterImpl(FragmentActivity activity, FragmentManager presenterFragmentManager, FragmentManager childFragmentManager, int i11, AbstractC5170o viewModel, String tag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(presenterFragmentManager, "presenterFragmentManager");
        Intrinsics.checkNotNullParameter(childFragmentManager, "childFragmentManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f17932b = activity;
        this.f17933c = childFragmentManager;
        this.f17934d = tag;
        this.f17935e = new C5164i(activity, viewModel.m21102R());
        BackstackManager backstackManager = new BackstackManager(presenterFragmentManager, i11);
        this.f17936f = backstackManager;
        this.f17937g = new C5166k(activity, i11);
        InterfaceC18448n0 interfaceC18448n0M59180a = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59438c().mo57683w0()));
        this.f17938h = interfaceC18448n0M59180a;
        final InterfaceC18287a1 interfaceC18287a1M21031j = backstackManager.m21031j();
        this.f17939i = AbstractC18300f.m58812e0(new InterfaceC18294d() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1

            /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1$2 */
            public static final class C51482 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f17943a;

                /* renamed from: b */
                public final /* synthetic */ PresenterImpl f17944b;

                @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1$2", m58029f = "PresenterImpl.kt", m58030i = {}, m58031l = {223}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes4.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C51482.this.emit(null, this);
                    }
                }

                public C51482(InterfaceC18297e interfaceC18297e, PresenterImpl presenterImpl) {
                    this.f17943a = interfaceC18297e;
                    this.f17944b = presenterImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1.C51482.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1.C51482.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.e r6 = r4.f17943a
                        kotlin.Unit r5 = (kotlin.Unit) r5
                        com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl r5 = r4.f17944b
                        com.aliexpress.aer.core.navigation.presenter.b r5 = com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl.m21047r(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$special$$inlined$map$1.C51482.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18287a1M21031j.mo7947a(new C51482(interfaceC18297e, this), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        }, interfaceC18448n0M59180a, InterfaceC18299e1.f53512a.m58775a(), new C5139b(null, CollectionsKt.emptyList()));
        this.f17940j = true;
    }

    /* renamed from: I */
    public static final void m21044I(final DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k, final Fragment fragment, final String str, final InterfaceC5178m interfaceC5178m) {
        dialogInterfaceOnCancelListenerC2066k.mo1133U1().mo10257a(new InterfaceC2152i() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl$showDialogFragment$2$1
            @Override // androidx.view.InterfaceC2152i
            /* renamed from: b */
            public void mo9208b(InterfaceC2178v owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                ((InterfaceC5175j) dialogInterfaceOnCancelListenerC2066k).mo20627C0().mo21002k(fragment, str, interfaceC5178m);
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
        });
    }

    /* renamed from: x */
    public static final FragmentManager m21050x(FragmentManager it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Fragment fragmentM9937b = AbstractC2061h0.m9937b(it);
        if (fragmentM9937b != null) {
            return fragmentM9937b.m9502A2();
        }
        return null;
    }

    /* renamed from: A */
    public final FragmentActivity m21051A() {
        return this.f17932b;
    }

    /* renamed from: B */
    public final FragmentManager m21052B() {
        return this.f17936f.m21033l();
    }

    /* renamed from: C */
    public final int m21053C() {
        return this.f17936f.m21034m();
    }

    /* renamed from: D */
    public final C5159d m21054D() {
        return this.f17936f.m21035n();
    }

    /* renamed from: E */
    public final FragmentManager m21055E() {
        return this.f17936f.m21036o();
    }

    /* renamed from: F */
    public final void m21056F() {
        this.f17936f.m21037p();
        this.f17935e.m21084c();
    }

    /* renamed from: G */
    public final void m21057G(FragmentManager fragmentManager, int i11, Fragment fragment, String str, InterfaceC5178m interfaceC5178m) {
        this.f17935e.m21087f(fragment, interfaceC5178m);
        fragmentManager.m9794r().m10025q(i11, fragment, str).m10028u(true).m10022g(str).mo9919h();
    }

    /* renamed from: H */
    public final void m21058H(final DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k, final Fragment fragment, final String str, final InterfaceC5178m interfaceC5178m) {
        if (fragment == null) {
            this.f17935e.m21087f(dialogInterfaceOnCancelListenerC2066k, interfaceC5178m);
            dialogInterfaceOnCancelListenerC2066k.mo75d5(this.f17933c, null);
        } else if (dialogInterfaceOnCancelListenerC2066k instanceof InterfaceC5175j) {
            dialogInterfaceOnCancelListenerC2066k.mo75d5(this.f17933c, null);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.m
                @Override // java.lang.Runnable
                public final void run() {
                    PresenterImpl.m21044I(dialogInterfaceOnCancelListenerC2066k, fragment, str, interfaceC5178m);
                }
            });
        } else {
            throw new IllegalArgumentException(("Provided dialog fragment class should be an inheritor of " + InterfaceC5175j.class.getSimpleName()).toString());
        }
    }

    /* renamed from: J */
    public final void m21059J(C5159d c5159d) {
        this.f17936f.m21039s(c5159d);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: a */
    public void mo20992a(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, C5138a activityFactory) {
        Intrinsics.checkNotNullParameter(activityFactory, "activityFactory");
        Intent intent = new Intent(this.f17932b, (Class<?>) activityFactory.m20987a());
        intent.putExtras(activityFactory.m20988b());
        intent.putExtra("aer:navigation:tag", str);
        this.f17935e.m21088g(activityFactory.m20987a(), intent, fragment, interfaceC5178m);
        this.f17932b.startActivity(intent);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: b */
    public void mo20993b(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.f17935e.m21087f(screen, interfaceC5178m);
        this.f17937g.m21098e(screen, str);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: c */
    public void mo20994c(String tag) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(tag, "tag");
        List listM20989a = mo20999h().m20989a();
        if (listM20989a.isEmpty()) {
            return;
        }
        List listSubList = listM20989a.subList(0, CollectionsKt.getLastIndex(listM20989a));
        ListIterator listIterator = listSubList.listIterator(listSubList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                numValueOf = null;
                break;
            }
            int iPreviousIndex = listIterator.previousIndex();
            if (Intrinsics.areEqual(((C5140c) listIterator.previous()).m20991a(), tag)) {
                numValueOf = Integer.valueOf(iPreviousIndex);
                break;
            }
        }
        if (numValueOf != null) {
            int lastIndex = CollectionsKt.getLastIndex(listM20989a) - numValueOf.intValue();
            for (int i11 = 0; i11 < lastIndex; i11++) {
                m21055E().m9772i1();
            }
        }
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: d */
    public void mo20995d() {
        if (m21062w(false)) {
            return;
        }
        if (mo20999h().m20989a().size() > 1) {
            m21055E().m9779l1();
        } else {
            m21064z();
        }
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: e */
    public void mo20996e(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle fragmentData, Function1 bottomSheetFragmentBuilder) {
        Intrinsics.checkNotNullParameter(fragmentData, "fragmentData");
        Intrinsics.checkNotNullParameter(bottomSheetFragmentBuilder, "bottomSheetFragmentBuilder");
        m21058H((C10826b) bottomSheetFragmentBuilder.invoke(fragmentData), fragment, str, interfaceC5178m);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: f */
    public void mo20997f() {
        int size = mo20999h().m20989a().size();
        if (size <= 1) {
            return;
        }
        FragmentManager fragmentManagerM21055E = m21055E();
        int i11 = size - 1;
        for (int i12 = 0; i12 < i11; i12++) {
            fragmentManagerM21055E.m9776k1(null, 0);
        }
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: g */
    public InterfaceC18308h1 mo20998g() {
        return this.f17939i;
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: h */
    public C5139b mo20999h() {
        return InterfaceC5141d.b.m21007a(this);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: i */
    public void mo21000i(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle fragmentData, Function1 dialogFragmentBuilder) {
        Intrinsics.checkNotNullParameter(fragmentData, "fragmentData");
        Intrinsics.checkNotNullParameter(dialogFragmentBuilder, "dialogFragmentBuilder");
        m21058H((DialogInterfaceOnCancelListenerC2066k) dialogFragmentBuilder.invoke(fragmentData), fragment, str, interfaceC5178m);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    public boolean isActive() {
        return this.f17940j;
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: j */
    public Fragment mo21001j() {
        int iM9817z0 = m21055E().m9817z0() - 1;
        if (iM9817z0 < 0) {
            return null;
        }
        FragmentManager.InterfaceC2026j interfaceC2026jM9814y0 = m21055E().m9814y0(iM9817z0);
        Intrinsics.checkNotNullExpressionValue(interfaceC2026jM9814y0, "getBackStackEntryAt(...)");
        return AbstractC2061h0.m9936a(interfaceC2026jM9814y0);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: k */
    public void mo21002k(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        m21057G(m21055E(), m21053C(), screen, str, interfaceC5178m);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: l */
    public void mo21003l(String backstackTag, Function1 emptyBackStackCallback) {
        Intrinsics.checkNotNullParameter(backstackTag, "backstackTag");
        Intrinsics.checkNotNullParameter(emptyBackStackCallback, "emptyBackStackCallback");
        m21061v();
        C5159d c5159dM21054D = m21054D();
        String strM9543P2 = c5159dM21054D != null ? c5159dM21054D.m9543P2() : null;
        if (Intrinsics.areEqual(strM9543P2, backstackTag)) {
            return;
        }
        Fragment fragmentM9792q0 = m21052B().m9792q0(backstackTag);
        C5159d c5159d = fragmentM9792q0 != null ? (C5159d) fragmentM9792q0 : new C5159d();
        Fragment fragmentM9792q02 = m21052B().m9792q0(strM9543P2);
        boolean z11 = false;
        if (fragmentM9792q02 != null && fragmentM9792q02.m9562Y2()) {
            z11 = true;
        }
        boolean zM9562Y2 = c5159d.m9562Y2();
        AbstractC2075o0 abstractC2075o0M9794r = m21052B().m9794r();
        if (z11) {
            abstractC2075o0M9794r.mo9924n(fragmentM9792q02);
        }
        if (zM9562Y2) {
            abstractC2075o0M9794r.mo9927v(c5159d);
        } else {
            abstractC2075o0M9794r.m10018c(this.f17936f.m21032k(), c5159d, backstackTag);
        }
        abstractC2075o0M9794r.mo9921j();
        m21059J(c5159d);
        if (m21055E().m9705F0().isEmpty()) {
            emptyBackStackCallback.invoke(new C5150b(this));
        }
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: m */
    public boolean mo21004m() {
        Object objPrevious;
        Dialog dialogM9958S4;
        List listM9705F0 = m21055E().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        ListIterator listIterator = listM9705F0.listIterator(listM9705F0.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            Fragment fragment = (Fragment) objPrevious;
            if (!(fragment instanceof DialogInterfaceOnCancelListenerC2066k) || ((dialogM9958S4 = ((DialogInterfaceOnCancelListenerC2066k) fragment).m9958S4()) != null && dialogM9958S4.isShowing())) {
                break;
            }
        }
        Fragment fragment2 = (Fragment) objPrevious;
        Fragment fragmentM9640z2 = fragment2 != null ? fragment2.m9640z2() : null;
        if ((fragment2 instanceof DialogInterfaceOnCancelListenerC2066k) || (fragmentM9640z2 instanceof DialogInterfaceOnCancelListenerC2066k)) {
            return false;
        }
        boolean zM21094a = this.f17937g.m21094a();
        if (zM21094a) {
            this.f17940j = false;
        }
        return zM21094a;
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: n */
    public boolean mo21005n() {
        return m21061v();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: o */
    public void mo21006o(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (!mo20999h().m20989a().isEmpty()) {
            m21055E().m9772i1();
        }
        mo21002k(screen, str, interfaceC5178m);
    }

    public String toString() {
        return "PresenterImpl(tag='" + this.f17934d + "', activity=" + this.f17932b + ")";
    }

    /* renamed from: u */
    public final C5139b m21060u() {
        FragmentManager.InterfaceC2026j interfaceC2026jM9814y0;
        String strM21095b;
        C5159d c5159dM21054D = m21054D();
        String strM9543P2 = c5159dM21054D != null ? c5159dM21054D.m9543P2() : null;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int iM9817z0 = m21055E().m9817z0();
        do {
            iM9817z0--;
            if (-1 >= iM9817z0) {
                break;
            }
            interfaceC2026jM9814y0 = m21055E().m9814y0(iM9817z0);
            Intrinsics.checkNotNullExpressionValue(interfaceC2026jM9814y0, "getBackStackEntryAt(...)");
            strM21095b = this.f17937g.m21095b(interfaceC2026jM9814y0.getName());
            listCreateListBuilder.add(new C5140c(strM21095b));
        } while (Intrinsics.areEqual(interfaceC2026jM9814y0.getName(), strM21095b));
        return new C5139b(strM9543P2, CollectionsKt.asReversed(CollectionsKt.build(listCreateListBuilder)));
    }

    /* renamed from: v */
    public final boolean m21061v() {
        return m21062w(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m21062w(boolean r7) {
        /*
            r6 = this;
            androidx.fragment.app.FragmentManager r0 = r6.f17933c
            com.aliexpress.aer.core.navigation.presenter.impl.l r1 = new com.aliexpress.aer.core.navigation.presenter.impl.l
            r1.<init>()
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.generateSequence(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L35
            java.lang.Object r1 = r0.next()
            r4 = r1
            androidx.fragment.app.FragmentManager r4 = (androidx.fragment.app.FragmentManager) r4
            androidx.fragment.app.Fragment r4 = androidx.fragment.app.AbstractC2061h0.m9937b(r4)
            boolean r5 = r4 instanceof androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
            if (r5 == 0) goto Lf
            androidx.fragment.app.k r4 = (androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k) r4
            android.app.Dialog r4 = r4.m9958S4()
            if (r4 == 0) goto Lf
            boolean r4 = r4.isShowing()
            if (r4 != r3) goto Lf
            goto L36
        L35:
            r1 = r2
        L36:
            androidx.fragment.app.FragmentManager r1 = (androidx.fragment.app.FragmentManager) r1
            if (r1 == 0) goto L3e
            androidx.fragment.app.Fragment r2 = androidx.fragment.app.AbstractC2061h0.m9937b(r1)
        L3e:
            boolean r0 = r2 instanceof androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
            r1 = 0
            if (r0 == 0) goto L63
            if (r7 != 0) goto L5b
            r7 = r2
            androidx.fragment.app.k r7 = (androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k) r7
            androidx.fragment.app.FragmentManager r0 = r7.m9591i2()
            int r0 = r0.m9817z0()
            if (r0 > r3) goto L53
            goto L5b
        L53:
            androidx.fragment.app.FragmentManager r7 = r7.m9591i2()
            r7.m9772i1()
            goto L60
        L5b:
            androidx.fragment.app.k r2 = (androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k) r2
            r2.mo9955P4()
        L60:
            r6.f17940j = r1
            return r3
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl.m21062w(boolean):boolean");
    }

    /* renamed from: y */
    public final void m21063y() {
        this.f17940j = false;
        this.f17936f.m21030i();
        this.f17935e.m21089h();
        AbstractC18452o0.m59184e(this.f17938h, null, 1, null);
    }

    /* renamed from: z */
    public void m21064z() {
        if (m21061v() || mo21004m()) {
            return;
        }
        this.f17940j = false;
        this.f17932b.finish();
    }
}
