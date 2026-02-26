package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsUiState;
import com.aliexpress.aer.login.p077ui.social.AbstractC6768o;
import com.aliexpress.aer.login.tools.LoginMethod;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3426o;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20214l;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23181c;
import p818zj.C23423c;

@Metadata(m57990d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b0\u00101R\u001a\u00108\u001a\u0002038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010>\u001a\u0002098\u0014X\u0094\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006A"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lbl/o;", "<init>", "()V", "", "q5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "s", "()Z", "I3", "E3", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsUiState;", "uiState", "p5", "(Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsUiState;)V", "Lll/i;", "A0", "Lll/i;", "u5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFreshViewModel;", "B0", "Lkotlin/Lazy;", "t5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFreshViewModel;", "viewModel", "Lpi/l;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "r5", "()Lpi/l;", "binding", "Lik/b;", "D0", "s5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "F0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "G0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBindPhoneWithSnsFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneWithSnsFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,201:1\n106#2,15:202\n68#3,3:217\n*S KotlinDebug\n*F\n+ 1 BindPhoneWithSnsFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFreshFragment\n*L\n37#1:202,15\n39#1:217,3\n*E\n"})
/* loaded from: classes4.dex */
public final class BindPhoneWithSnsFreshFragment extends AbstractC4774e implements InterfaceC3426o {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: F0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: H0 */
    public static final /* synthetic */ KProperty[] f20610H0 = {Reflection.property1(new PropertyReference1Impl(BindPhoneWithSnsFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginByPhoneBindSnsFreshFragmentBinding;", 0))};

    /* renamed from: G0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final BindPhoneWithSnsFreshFragment m24544a(SnsProfile snsProfile, String str, RegistrationParams registrationSuggestionParams) {
            Intrinsics.checkNotNullParameter(registrationSuggestionParams, "registrationSuggestionParams");
            BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment = new BindPhoneWithSnsFreshFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("sns_profile_key", snsProfile);
            bundle.putString("flow_session_id", str);
            bundle.putParcelable("registration_suggestion_params", registrationSuggestionParams);
            bindPhoneWithSnsFreshFragment.m9642z4(bundle);
            return bindPhoneWithSnsFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment$b */
    public /* synthetic */ class C6169b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20617a;

        static {
            int[] iArr = new int[BindPhoneWithSnsUiState.ScreenState.values().length];
            try {
                iArr[BindPhoneWithSnsUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BindPhoneWithSnsUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BindPhoneWithSnsUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20617a = iArr;
        }
    }

    public BindPhoneWithSnsFreshFragment() {
        super(AbstractC23181c.f69014o);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.q1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithSnsFreshFragment.m24539z5(this.f20728a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(BindPhoneWithSnsFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<BindPhoneWithSnsFreshFragment, C20214l>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20214l invoke(@NotNull BindPhoneWithSnsFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20214l.m64726a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.r1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithSnsFreshFragment.m24535v5(this.f20730a);
            }
        });
        this.analytics = new C4777h("AccountAccess");
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: q5 */
    private final void m24533q5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new BindPhoneWithSnsFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: s5 */
    private final C15407b m24534s5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: v5 */
    public static final FragmentActivity m24535v5(BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = bindPhoneWithSnsFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: w5 */
    public static final void m24536w5(BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment, View view) {
        bindPhoneWithSnsFreshFragment.m24542t5().m24563g0();
    }

    /* renamed from: x5 */
    public static final void m24537x5(BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment, View view) {
        bindPhoneWithSnsFreshFragment.m24542t5().m24565j0();
    }

    /* renamed from: y5 */
    public static final void m24538y5(BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment, View view) {
        bindPhoneWithSnsFreshFragment.m24542t5().m24564i0();
    }

    /* renamed from: z5 */
    public static final C2169q0.b m24539z5(BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment) {
        return bindPhoneWithSnsFreshFragment.m24543u5();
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
        BindPhoneWithSnsFreshViewModel bindPhoneWithSnsFreshViewModelM24542t5 = m24542t5();
        Bundle bundleM9588h2 = m9588h2();
        Serializable serializable = bundleM9588h2 != null ? bundleM9588h2.getSerializable("sns_profile_key") : null;
        SnsProfile snsProfile = serializable instanceof SnsProfile ? (SnsProfile) serializable : null;
        Bundle bundleM9588h22 = m9588h2();
        String string = bundleM9588h22 != null ? bundleM9588h22.getString("flow_session_id") : null;
        Bundle bundleM9588h23 = m9588h2();
        bindPhoneWithSnsFreshViewModelM24542t5.m24562b0(snsProfile, string, bundleM9588h23 != null ? (RegistrationParams) bundleM9588h23.getParcelable("registration_suggestion_params") : null);
        C20214l c20214lM24541r5 = m24541r5();
        m24541r5().f59342b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithSnsFreshFragment.m24536w5(this.f20732a, view2);
            }
        });
        m24541r5().f59349i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithSnsFreshFragment.m24537x5(this.f20734a, view2);
            }
        });
        c20214lM24541r5.f59343c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithSnsFreshFragment.m24538y5(this.f20736a, view2);
            }
        });
        m24533q5();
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
        AbstractC15151a.m52886a().mo52887a().mo52915h(this);
    }

    /* renamed from: p5 */
    public final void m24540p5(BindPhoneWithSnsUiState uiState) {
        C20214l c20214lM24541r5 = m24541r5();
        int i11 = C6169b.f20617a[uiState.m24572e().ordinal()];
        if (i11 == 1) {
            CircularProgressView loadingView = c20214lM24541r5.f59345e;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = c20214lM24541r5.f59343c;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ConstraintLayout mainContainer = c20214lM24541r5.f59346f;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            CircularProgressView loadingView2 = c20214lM24541r5.f59345e;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = c20214lM24541r5.f59343c;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ConstraintLayout mainContainer2 = c20214lM24541r5.f59346f;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CircularProgressView loadingView3 = c20214lM24541r5.f59345e;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = c20214lM24541r5.f59343c;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ConstraintLayout mainContainer3 = c20214lM24541r5.f59346f;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        }
        c20214lM24541r5.f59342b.setEnabled(!uiState.m24576i());
        c20214lM24541r5.f59349i.setEnabled(!uiState.m24576i());
        if (uiState.m24576i()) {
            c20214lM24541r5.f59342b.m22457l();
            c20214lM24541r5.f59349i.m22457l();
        } else {
            c20214lM24541r5.f59342b.m22456k();
            c20214lM24541r5.f59349i.m22456k();
        }
        TranslationProvider translationProviderM24575h = uiState.m24575h();
        if (translationProviderM24575h != null) {
            TextView textView = c20214lM24541r5.f59352l;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            textView.setText(translationProviderM24575h.m23377g(contextM9619r4, "bx_moduleLogin_byEmailBindPhone_title"));
            TextView textView2 = c20214lM24541r5.f59350j;
            Context contextM9619r42 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
            textView2.setText(translationProviderM24575h.m23377g(contextM9619r42, "bx_moduleLogin_bySnsBindPhone_subTitle"));
            AerButton aerButton = c20214lM24541r5.f59342b;
            Context contextM9619r43 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r43, "requireContext(...)");
            aerButton.setText(translationProviderM24575h.m23377g(contextM9619r43, "bx_moduleLogin_bySnsBindPhone_loginButton"));
            AerButton aerButton2 = c20214lM24541r5.f59349i;
            Context contextM9619r44 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r44, "requireContext(...)");
            aerButton2.setText(translationProviderM24575h.m23377g(contextM9619r44, "bx_moduleLogin_byEmailBindPhone_skipButton"));
            LoginMethod.Social socialM24573f = uiState.m24573f();
            if (socialM24573f != null) {
                C6180b2 c6180b2 = C6180b2.f20672a;
                Context contextM9619r45 = m9619r4();
                Intrinsics.checkNotNullExpressionValue(contextM9619r45, "requireContext(...)");
                String strM24631b = c6180b2.m24631b(contextM9619r45, socialM24573f);
                AerButton aerButton3 = c20214lM24541r5.f59342b;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Context contextM9619r46 = m9619r4();
                Intrinsics.checkNotNullExpressionValue(contextM9619r46, "requireContext(...)");
                String str = String.format(translationProviderM24575h.m23377g(contextM9619r46, "bx_moduleLogin_bySnsBindPhone_loginButton"), Arrays.copyOf(new Object[]{strM24631b}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                aerButton3.setText(str);
                TextView textView3 = c20214lM24541r5.f59350j;
                Context contextM9619r47 = m9619r4();
                Intrinsics.checkNotNullExpressionValue(contextM9619r47, "requireContext(...)");
                String str2 = String.format(translationProviderM24575h.m23377g(contextM9619r47, "bx_moduleLogin_bySnsBindPhone_subTitle"), Arrays.copyOf(new Object[]{strM24631b}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView3.setText(str2);
            }
        }
        BindPhoneWithSnsUiState.C6171a c6171aM24571d = uiState.m24571d();
        if (c6171aM24571d != null) {
            LoginMethod.Social socialM24578b = c6171aM24571d.m24578b();
            String strM24577a = c6171aM24571d.m24577a();
            BindPhoneWithSnsFreshViewModel bindPhoneWithSnsFreshViewModelM24542t5 = m24542t5();
            FragmentActivity fragmentActivityM9613p4 = m9613p4();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
            AbstractC6768o.m25968b(null, socialM24578b, strM24577a, false, bindPhoneWithSnsFreshViewModelM24542t5, fragmentActivityM9613p4, 9, null);
            m24542t5().clean();
        }
        BindPhoneWithSnsUiState.AbstractC6172b abstractC6172bM24574g = uiState.m24574g();
        if (abstractC6172bM24574g != null) {
            if (!(abstractC6172bM24574g instanceof BindPhoneWithSnsUiState.AbstractC6172b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            String strM24579a = ((BindPhoneWithSnsUiState.AbstractC6172b.a) abstractC6172bM24574g).m24579a();
            if (strM24579a == null) {
                strM24579a = m9539N2(AbstractC20861f.f61763a);
                Intrinsics.checkNotNullExpressionValue(strM24579a, "getString(...)");
            }
            String str3 = strM24579a;
            Intrinsics.checkNotNull(str3);
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r48 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r48, "requireContext(...)");
            C23423c.m74134f(c23423c, contextM9619r48, str3, false, 4, null);
            m24542t5().clean();
        }
        Function1 function1M24570c = uiState.m24570c();
        if (function1M24570c != null) {
            function1M24570c.invoke(m24534s5());
            m24542t5().clean();
        }
    }

    /* renamed from: r5 */
    public final C20214l m24541r5() {
        return (C20214l) this.binding.getValue(this, f20610H0[0]);
    }

    @Override // p040bl.InterfaceC3426o
    /* renamed from: s */
    public boolean mo15285s() {
        return false;
    }

    /* renamed from: t5 */
    public final BindPhoneWithSnsFreshViewModel m24542t5() {
        return (BindPhoneWithSnsFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: u5 */
    public final C18951i m24543u5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
