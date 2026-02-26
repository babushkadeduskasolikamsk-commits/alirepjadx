package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0;
import hk.AbstractC15151a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20205d0;
import p563rq.AbstractC20861f;
import p777yc.AbstractC23181c;
import p818zj.C23423c;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u00100R+\u0010:\u001a\u0002022\u0006\u00103\u001a\u0002028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R&\u0010A\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010G\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR2\u0010K\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00070;\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010@R+\u0010R\u001a\u00020L2\u0006\u00103\u001a\u00020L8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bM\u00105\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR(\u0010V\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010S\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010>\u001a\u0004\bU\u0010@¨\u0006X"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/b0;", "<init>", "()V", "Landroid/content/Context;", "context", "", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lll/i;", "E0", "Lll/i;", "D5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionViewModel;", "F0", "Lkotlin/Lazy;", "C5", "()Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionViewModel;", "viewModel", "Lpi/d0;", "G0", "Lby/kirich1409/viewbindingdelegate/f;", "z5", "()Lpi/d0;", "binding", "Lik/b;", "H0", "A5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/a;", "I0", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/a;", "registrationSuggestionAnalytics", "Lcom/aliexpress/aer/login/data/models/RegistrationParams;", "J0", "B5", "()Lcom/aliexpress/aer/login/data/models/RegistrationParams;", "registrationParams", "Lcom/aliexpress/aer/login/ui/registrationSuggestion/b0$a;", "<set-?>", "K0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/registrationSuggestion/b0$a;", "t1", "(Lcom/aliexpress/aer/login/ui/registrationSuggestion/b0$a;)V", "screenState", "Lkotlin/Function1;", "Lcom/aliexpress/aer/login/data/repositories/c0;", "L0", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "applyLayout", "Lcom/aliexpress/aer/core/analytics/h;", "M0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lik/a;", "N0", "getExecuteNavigation", "executeNavigation", "", "O0", "p", "()Z", "setLoading", "(Z)V", "isLoading", "", "P0", "b", "displayToastError", "Q0", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRegistrationSuggestionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationSuggestionFragment.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,117:1\n106#2,15:118\n68#3,3:133\n*S KotlinDebug\n*F\n+ 1 RegistrationSuggestionFragment.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFragment\n*L\n28#1:118,15\n30#1:133,3\n*E\n"})
/* loaded from: classes4.dex */
public final class RegistrationSuggestionFragment extends AbstractC4830u implements InterfaceC6639b0 {

    /* renamed from: E0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: G0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: H0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: I0, reason: from kotlin metadata */
    public final C6636a registrationSuggestionAnalytics;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Lazy registrationParams;

    /* renamed from: K0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: L0, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: M0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: N0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: O0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: P0, reason: from kotlin metadata */
    public final Function1 displayToastError;

    /* renamed from: R0 */
    public static final /* synthetic */ KProperty[] f21321R0 = {Reflection.property1(new PropertyReference1Impl(RegistrationSuggestionFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/RegistrationSuggestionFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(RegistrationSuggestionFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(RegistrationSuggestionFragment.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: Q0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final RegistrationSuggestionFragment m25657a(RegistrationParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            RegistrationSuggestionFragment registrationSuggestionFragment = new RegistrationSuggestionFragment();
            registrationSuggestionFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("params", params)));
            return registrationSuggestionFragment;
        }

        public Companion() {
        }
    }

    public RegistrationSuggestionFragment() {
        super(AbstractC23181c.f68995I);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationSuggestionFragment.m25635L5(this.f21387a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(RegistrationSuggestionViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<RegistrationSuggestionFragment, C20205d0>() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20205d0 invoke(@NotNull RegistrationSuggestionFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20205d0.m64708a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationSuggestionFragment.m25629F5(this.f21389a);
            }
        });
        C6636a c6636a = new C6636a();
        this.registrationSuggestionAnalytics = c6636a;
        this.registrationParams = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationSuggestionFragment.m25633J5(this.f21390a);
            }
        });
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.screenState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionFragment.m25634K5(this.f21392a, (InterfaceC6639b0.a) obj);
            }
        });
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionFragment.m25647w5(this.f21393a, (C5674c0) obj);
            }
        };
        this.analytics = new C4777h(c6636a.m25738d());
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionFragment.m25649y5(this.f21394a, (Function1) obj);
            }
        };
        this.isLoading = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionFragment.m25628E5(this.f21395a, ((Boolean) obj).booleanValue());
            }
        });
        this.displayToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionFragment.m25648x5(this.f21396a, (String) obj);
            }
        };
    }

    /* renamed from: A5 */
    private final C15407b m25627A5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: E5 */
    public static final Unit m25628E5(RegistrationSuggestionFragment registrationSuggestionFragment, boolean z11) {
        if (z11) {
            registrationSuggestionFragment.m25656z5().f59233b.m22457l();
        } else {
            registrationSuggestionFragment.m25656z5().f59233b.m22456k();
        }
        registrationSuggestionFragment.m25656z5().f59235d.setEnabled(!z11);
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    public static final FragmentActivity m25629F5(RegistrationSuggestionFragment registrationSuggestionFragment) {
        FragmentActivity fragmentActivityM9613p4 = registrationSuggestionFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: G5 */
    public static final void m25630G5(RegistrationSuggestionFragment registrationSuggestionFragment, View view) {
        registrationSuggestionFragment.mo19403j5().m25726n0();
    }

    /* renamed from: H5 */
    public static final void m25631H5(RegistrationSuggestionFragment registrationSuggestionFragment, View view) {
        registrationSuggestionFragment.mo19403j5().m25727p0();
    }

    /* renamed from: I5 */
    public static final void m25632I5(RegistrationSuggestionFragment registrationSuggestionFragment, View view) {
        registrationSuggestionFragment.mo19403j5().m25725m0();
    }

    /* renamed from: J5 */
    public static final RegistrationParams m25633J5(RegistrationSuggestionFragment registrationSuggestionFragment) {
        Parcelable parcelable = registrationSuggestionFragment.m9616q4().getParcelable("params");
        Intrinsics.checkNotNull(parcelable);
        return (RegistrationParams) parcelable;
    }

    /* renamed from: K5 */
    public static final Unit m25634K5(RegistrationSuggestionFragment registrationSuggestionFragment, InterfaceC6639b0.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC6639b0.a.c) {
            registrationSuggestionFragment.m25656z5().f59238g.setVisibility(8);
            registrationSuggestionFragment.m25656z5().f59237f.setVisibility(8);
            registrationSuggestionFragment.m25656z5().f59236e.setVisibility(0);
        } else if (state instanceof InterfaceC6639b0.a.b) {
            registrationSuggestionFragment.m25656z5().f59238g.setVisibility(0);
            registrationSuggestionFragment.m25656z5().f59237f.setVisibility(8);
            registrationSuggestionFragment.m25656z5().f59236e.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC6639b0.a.C23653a)) {
                throw new NoWhenBranchMatchedException();
            }
            registrationSuggestionFragment.m25656z5().f59238g.setVisibility(8);
            registrationSuggestionFragment.m25656z5().f59237f.setVisibility(0);
            registrationSuggestionFragment.m25656z5().f59236e.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final C2169q0.b m25635L5(RegistrationSuggestionFragment registrationSuggestionFragment) {
        return registrationSuggestionFragment.m25652D5();
    }

    /* renamed from: w5 */
    public static final Unit m25647w5(RegistrationSuggestionFragment registrationSuggestionFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C20205d0 c20205d0M25656z5 = registrationSuggestionFragment.m25656z5();
        c20205d0M25656z5.f59239h.setText(it.m22904o());
        c20205d0M25656z5.f59234c.setText(it.m22901l());
        c20205d0M25656z5.f59233b.setText(it.m22892c());
        c20205d0M25656z5.f59235d.setText(it.m22898i());
        return Unit.INSTANCE;
    }

    /* renamed from: x5 */
    public static final Unit m25648x5(RegistrationSuggestionFragment registrationSuggestionFragment, String str) {
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = registrationSuggestionFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        if (str == null) {
            str = registrationSuggestionFragment.m9539N2(AbstractC20861f.f61763a);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: y5 */
    public static final Unit m25649y5(RegistrationSuggestionFragment registrationSuggestionFragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(registrationSuggestionFragment.m25627A5());
        return Unit.INSTANCE;
    }

    /* renamed from: B5 */
    public final RegistrationParams m25650B5() {
        return (RegistrationParams) this.registrationParams.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: C5, reason: merged with bridge method [inline-methods] */
    public RegistrationSuggestionViewModel mo19403j5() {
        return (RegistrationSuggestionViewModel) this.viewModel.getValue();
    }

    /* renamed from: D5 */
    public final C18951i m25652D5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        mo19403j5().m25724k0(m25650B5());
        C20205d0 c20205d0M25656z5 = m25656z5();
        c20205d0M25656z5.f59233b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationSuggestionFragment.m25632I5(this.f21403a, view2);
            }
        });
        c20205d0M25656z5.f59235d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationSuggestionFragment.m25630G5(this.f21404a, view2);
            }
        });
        c20205d0M25656z5.f59237f.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationSuggestionFragment.m25631H5(this.f21388a, view2);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    /* renamed from: b, reason: from getter */
    public Function1 getDisplayToastError() {
        return this.displayToastError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    public InterfaceC6639b0.a getScreenState() {
        return (InterfaceC6639b0.a) this.screenState.getValue(this, f21321R0[1]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52910c(this);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f21321R0[2])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f21321R0[2], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    /* renamed from: t1 */
    public void mo25655t1(InterfaceC6639b0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f21321R0[1], aVar);
    }

    /* renamed from: z5 */
    public final C20205d0 m25656z5() {
        return (C20205d0) this.binding.getValue(this, f21321R0[0]);
    }
}
