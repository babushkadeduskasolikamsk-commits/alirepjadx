package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionUiState;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20207e0;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import p818zj.C23423c;

@Metadata(m57990d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 D2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010=\u001a\u0002088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010C\u001a\u00020>8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006F"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "q5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionUiState;", "uiState", "p5", "(Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionUiState;)V", "Lll/i;", "A0", "Lll/i;", "v5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel;", "B0", "Lkotlin/Lazy;", "u5", "()Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel;", "viewModel", "Lpi/e0;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "r5", "()Lpi/e0;", "binding", "Lik/b;", "D0", "s5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/data/models/RegistrationParams;", "E0", "t5", "()Lcom/aliexpress/aer/login/data/models/RegistrationParams;", "registrationParams", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/a;", "F0", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/a;", "registrationSuggestionAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "G0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "H0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "I0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRegistrationSuggestionFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationSuggestionFreshFragment.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,153:1\n106#2,15:154\n68#3,3:169\n*S KotlinDebug\n*F\n+ 1 RegistrationSuggestionFreshFragment.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshFragment\n*L\n34#1:154,15\n36#1:169,3\n*E\n"})
/* loaded from: classes4.dex */
public final class RegistrationSuggestionFreshFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy registrationParams;

    /* renamed from: F0, reason: from kotlin metadata */
    public final C6636a registrationSuggestionAnalytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: H0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: J0 */
    public static final /* synthetic */ KProperty[] f21335J0 = {Reflection.property1(new PropertyReference1Impl(RegistrationSuggestionFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/RegistrationSuggestionFreshFragmentBinding;", 0))};

    /* renamed from: I0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final RegistrationSuggestionFreshFragment m25678a(RegistrationParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment = new RegistrationSuggestionFreshFragment();
            registrationSuggestionFreshFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("params", params)));
            return registrationSuggestionFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$b */
    public /* synthetic */ class C6629b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21344a;

        static {
            int[] iArr = new int[RegistrationSuggestionUiState.ScreenState.values().length];
            try {
                iArr[RegistrationSuggestionUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegistrationSuggestionUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegistrationSuggestionUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21344a = iArr;
        }
    }

    public RegistrationSuggestionFreshFragment() {
        super(AbstractC23181c.f68996J);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationSuggestionFreshFragment.m25659B5(this.f21405a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(RegistrationSuggestionFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC20042a = (AbstractC20042a) function04.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, function0);
        this.binding = AbstractC3468e.m15365a(this, new Function1<RegistrationSuggestionFreshFragment, C20207e0>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20207e0 invoke(@NotNull RegistrationSuggestionFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20207e0.m64712a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationSuggestionFreshFragment.m25670w5(this.f21406a);
            }
        });
        this.registrationParams = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationSuggestionFreshFragment.m25658A5(this.f21407a);
            }
        });
        C6636a c6636a = new C6636a();
        this.registrationSuggestionAnalytics = c6636a;
        this.analytics = new C4777h(c6636a.m25738d());
        this.localTrackerPageName = c6636a.m25738d();
    }

    /* renamed from: A5 */
    public static final RegistrationParams m25658A5(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment) {
        Parcelable parcelable = registrationSuggestionFreshFragment.m9616q4().getParcelable("params");
        Intrinsics.checkNotNull(parcelable);
        return (RegistrationParams) parcelable;
    }

    /* renamed from: B5 */
    public static final C2169q0.b m25659B5(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment) {
        return registrationSuggestionFreshFragment.m25677v5();
    }

    /* renamed from: q5 */
    private final void m25667q5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new RegistrationSuggestionFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: s5 */
    private final C15407b m25668s5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: t5 */
    private final RegistrationParams m25669t5() {
        return (RegistrationParams) this.registrationParams.getValue();
    }

    /* renamed from: w5 */
    public static final FragmentActivity m25670w5(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = registrationSuggestionFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: x5 */
    public static final void m25671x5(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment, View view) {
        registrationSuggestionFreshFragment.m25676u5().m25695f0();
    }

    /* renamed from: y5 */
    public static final void m25672y5(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment, View view) {
        registrationSuggestionFreshFragment.m25676u5().m25694e0();
    }

    /* renamed from: z5 */
    public static final void m25673z5(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment, View view) {
        registrationSuggestionFreshFragment.m25676u5().m25696h0();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        AbstractC15417a.m53525a(this);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        AbstractC15417a.m53526b(this);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m25676u5().m25693c0(m25669t5());
        C20207e0 c20207e0M25675r5 = m25675r5();
        c20207e0M25675r5.f59255b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationSuggestionFreshFragment.m25671x5(this.f21408a, view2);
            }
        });
        c20207e0M25675r5.f59262i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationSuggestionFreshFragment.m25672y5(this.f21409a, view2);
            }
        });
        c20207e0M25675r5.f59256c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationSuggestionFreshFragment.m25673z5(this.f21410a, view2);
            }
        });
        m25667q5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4, reason: from getter */
    public String getLocalTrackerPageName() {
        return this.localTrackerPageName;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52919l(this);
    }

    /* renamed from: p5 */
    public final void m25674p5(RegistrationSuggestionUiState uiState) {
        String strM25712a;
        C20207e0 c20207e0M25675r5 = m25675r5();
        int i11 = C6629b.f21344a[uiState.m25709e().ordinal()];
        if (i11 == 1) {
            CircularProgressView loadingView = c20207e0M25675r5.f59258e;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = c20207e0M25675r5.f59256c;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ConstraintLayout mainContainer = c20207e0M25675r5.f59259f;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            CircularProgressView loadingView2 = c20207e0M25675r5.f59258e;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = c20207e0M25675r5.f59256c;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ConstraintLayout mainContainer2 = c20207e0M25675r5.f59259f;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CircularProgressView loadingView3 = c20207e0M25675r5.f59258e;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = c20207e0M25675r5.f59256c;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ConstraintLayout mainContainer3 = c20207e0M25675r5.f59259f;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        }
        c20207e0M25675r5.f59262i.setEnabled(!uiState.m25711g());
        if (uiState.m25711g()) {
            c20207e0M25675r5.f59255b.m22457l();
        } else {
            c20207e0M25675r5.f59255b.m22456k();
        }
        C5674c0 c5674c0M25708d = uiState.m25708d();
        if (c5674c0M25708d != null) {
            c20207e0M25675r5.f59265l.setText(c5674c0M25708d.m22904o());
            c20207e0M25675r5.f59263j.setText(c5674c0M25708d.m22901l());
            c20207e0M25675r5.f59255b.setText(c5674c0M25708d.m22892c());
            c20207e0M25675r5.f59262i.setText(c5674c0M25708d.m22898i());
        }
        RegistrationSuggestionUiState.AbstractC6633a abstractC6633aM25710f = uiState.m25710f();
        if (abstractC6633aM25710f != null) {
            if (abstractC6633aM25710f instanceof RegistrationSuggestionUiState.AbstractC6633a.b) {
                strM25712a = m9539N2(AbstractC23182d.f69057P0);
            } else {
                if (!(abstractC6633aM25710f instanceof RegistrationSuggestionUiState.AbstractC6633a.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                strM25712a = ((RegistrationSuggestionUiState.AbstractC6633a.a) abstractC6633aM25710f).m25712a();
                if (strM25712a == null) {
                    strM25712a = m9539N2(AbstractC20861f.f61763a);
                    Intrinsics.checkNotNullExpressionValue(strM25712a, "getString(...)");
                }
            }
            String str = strM25712a;
            Intrinsics.checkNotNull(str);
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
            m25676u5().clean();
        }
        Function1 function1M25707c = uiState.m25707c();
        if (function1M25707c != null) {
            function1M25707c.invoke(m25668s5());
            m25676u5().clean();
        }
    }

    /* renamed from: r5 */
    public final C20207e0 m25675r5() {
        return (C20207e0) this.binding.getValue(this, f21335J0[0]);
    }

    /* renamed from: u5 */
    public final RegistrationSuggestionFreshViewModel m25676u5() {
        return (RegistrationSuggestionFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: v5 */
    public final C18951i m25677v5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
