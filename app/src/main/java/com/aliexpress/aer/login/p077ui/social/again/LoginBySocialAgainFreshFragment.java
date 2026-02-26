package com.aliexpress.aer.login.p077ui.social.again;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.AbstractC1576a;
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
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.social.AbstractC6768o;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainUiState;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import hk.AbstractC15151a;
import il.AbstractC15417a;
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
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20210h;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23179a;
import p777yc.AbstractC23181c;
import p818zj.C23423c;

@Metadata(m57990d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0014X\u0094\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006="}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "q5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainUiState;", "uiState", "p5", "(Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainUiState;)V", "Lll/i;", "A0", "Lll/i;", "u5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFreshViewModel;", "B0", "Lkotlin/Lazy;", "t5", "()Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFreshViewModel;", "viewModel", "Lpi/h;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "r5", "()Lpi/h;", "binding", "Lik/b;", "D0", "s5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "F0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "G0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginBySocialAgainFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginBySocialAgainFreshFragment.kt\ncom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,213:1\n106#2,15:214\n68#3,3:229\n*S KotlinDebug\n*F\n+ 1 LoginBySocialAgainFreshFragment.kt\ncom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFreshFragment\n*L\n38#1:214,15\n40#1:229,3\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginBySocialAgainFreshFragment extends AbstractC4774e {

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
    public static final /* synthetic */ KProperty[] f21484H0 = {Reflection.property1(new PropertyReference1Impl(LoginBySocialAgainFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginByPhoneAgainFreshFragmentBinding;", 0))};

    /* renamed from: G0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginBySocialAgainFreshFragment m25882a(LoginMethod.Social socialLoginMethod, String str, String str2, String analyticsPage) {
            Intrinsics.checkNotNullParameter(socialLoginMethod, "socialLoginMethod");
            Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
            LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment = new LoginBySocialAgainFreshFragment();
            Bundle bundle = new Bundle();
            bundle.putString("social_login_method_key", AbstractC5773e.m23273d(socialLoginMethod));
            bundle.putString("first_name_key", str);
            bundle.putString("portrait_url_key", str2);
            bundle.putString("analytics_page_key", analyticsPage);
            loginBySocialAgainFreshFragment.m9642z4(bundle);
            return loginBySocialAgainFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFreshFragment$b */
    public /* synthetic */ class C6710b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21491a;

        static {
            int[] iArr = new int[LoginBySocialAgainUiState.ScreenState.values().length];
            try {
                iArr[LoginBySocialAgainUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginBySocialAgainUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginBySocialAgainUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21491a = iArr;
        }
    }

    public LoginBySocialAgainFreshFragment() {
        super(AbstractC23181c.f69010k);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.social.again.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginBySocialAgainFreshFragment.m25863A5(this.f21555a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginBySocialAgainFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginBySocialAgainFreshFragment, C20210h>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20210h invoke(@NotNull LoginBySocialAgainFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20210h.m64718a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.social.again.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginBySocialAgainFreshFragment.m25874v5(this.f21556a);
            }
        });
        this.analytics = new C4777h("AccountAccess");
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: A5 */
    public static final C2169q0.b m25863A5(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment) {
        return loginBySocialAgainFreshFragment.m25881u5();
    }

    /* renamed from: q5 */
    private final void m25871q5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new LoginBySocialAgainFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: r5 */
    private final C20210h m25872r5() {
        return (C20210h) this.binding.getValue(this, f21484H0[0]);
    }

    /* renamed from: s5 */
    private final C15407b m25873s5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: v5 */
    public static final FragmentActivity m25874v5(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginBySocialAgainFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: w5 */
    public static final void m25875w5(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment, View view) {
        loginBySocialAgainFreshFragment.m25880t5().m25905k0();
    }

    /* renamed from: x5 */
    public static final void m25876x5(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment, View view) {
        loginBySocialAgainFreshFragment.m25880t5().m25904h0();
    }

    /* renamed from: y5 */
    public static final void m25877y5(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment, View view) {
        loginBySocialAgainFreshFragment.m25880t5().m25903f0();
    }

    /* renamed from: z5 */
    public static final void m25878z5(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment, View view) {
        loginBySocialAgainFreshFragment.m25880t5().m25906n0();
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
        String string;
        LoginMethod.Social socialM23272c;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("social_login_method_key")) == null || (socialM23272c = AbstractC5773e.m23272c(string)) == null) {
            return;
        }
        Bundle bundleM9588h22 = m9588h2();
        String string3 = bundleM9588h22 != null ? bundleM9588h22.getString("first_name_key") : null;
        Bundle bundleM9588h23 = m9588h2();
        String string4 = bundleM9588h23 != null ? bundleM9588h23.getString("portrait_url_key") : null;
        Bundle bundleM9588h24 = m9588h2();
        if (bundleM9588h24 == null || (string2 = bundleM9588h24.getString("analytics_page_key")) == null) {
            string2 = "Relogin";
        }
        String str = string2;
        LoginBySocialAgainFreshViewModel loginBySocialAgainFreshViewModelM25880t5 = m25880t5();
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        loginBySocialAgainFreshViewModelM25880t5.m25901c0(socialM23272c, string3, string4, str, contextM9619r4);
        C20210h c20210hM25872r5 = m25872r5();
        RoundImageView roundImageView = c20210hM25872r5.f59303l;
        Resources resources = roundImageView.getResources();
        int i11 = AbstractC23179a.f68850m;
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        roundImageView.setErrorDrawable(AbstractC1576a.m7004f(resources, i11, fragmentActivityM9576d2 != null ? fragmentActivityM9576d2.getTheme() : null));
        roundImageView.m17335j(string4);
        c20210hM25872r5.f59295d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginBySocialAgainFreshFragment.m25875w5(this.f21557a, view2);
            }
        });
        c20210hM25872r5.f59293b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginBySocialAgainFreshFragment.m25876x5(this.f21558a, view2);
            }
        });
        c20210hM25872r5.f59294c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginBySocialAgainFreshFragment.m25877y5(this.f21559a, view2);
            }
        });
        c20210hM25872r5.f59296e.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginBySocialAgainFreshFragment.m25878z5(this.f21560a, view2);
            }
        });
        m25871q5();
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
        AbstractC15151a.m52886a().mo52887a().mo52925r(this);
    }

    /* renamed from: p5 */
    public final void m25879p5(LoginBySocialAgainUiState uiState) {
        C20210h c20210hM25872r5 = m25872r5();
        int i11 = C6710b.f21491a[uiState.m25913f().ordinal()];
        if (i11 == 1) {
            CircularProgressView loadingView = c20210hM25872r5.f59298g;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = c20210hM25872r5.f59296e;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ConstraintLayout mainContainer = c20210hM25872r5.f59299h;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            CircularProgressView loadingView2 = c20210hM25872r5.f59298g;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = c20210hM25872r5.f59296e;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ConstraintLayout mainContainer2 = c20210hM25872r5.f59299h;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CircularProgressView loadingView3 = c20210hM25872r5.f59298g;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = c20210hM25872r5.f59296e;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ConstraintLayout mainContainer3 = c20210hM25872r5.f59299h;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        }
        LoginBySocialAgainUiState.C6712a c6712aM25912e = uiState.m25912e();
        if (c6712aM25912e != null) {
            ProcessStateRequestBody.ProcessType processType = ProcessStateRequestBody.ProcessType.RELOGIN_BY_SNS;
            LoginMethod.Social socialM25917b = c6712aM25912e.m25917b();
            String strM25916a = c6712aM25912e.m25916a();
            LoginBySocialAgainFreshViewModel loginBySocialAgainFreshViewModelM25880t5 = m25880t5();
            FragmentActivity fragmentActivityM9613p4 = m9613p4();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
            AbstractC6768o.m25968b(processType, socialM25917b, strM25916a, false, loginBySocialAgainFreshViewModelM25880t5, fragmentActivityM9613p4, 8, null);
            m25880t5().clean();
        }
        c20210hM25872r5.f59295d.setEnabled(!uiState.m25915h());
        c20210hM25872r5.f59293b.setEnabled(!uiState.m25915h());
        c20210hM25872r5.f59294c.setEnabled(!uiState.m25915h());
        if (uiState.m25915h()) {
            c20210hM25872r5.f59295d.m22457l();
            c20210hM25872r5.f59293b.m22457l();
            c20210hM25872r5.f59294c.m22457l();
        } else {
            c20210hM25872r5.f59295d.m22456k();
            c20210hM25872r5.f59293b.m22456k();
            c20210hM25872r5.f59294c.m22456k();
        }
        C5674c0 c5674c0M25911d = uiState.m25911d();
        if (c5674c0M25911d != null) {
            c20210hM25872r5.f59304m.setText(c5674c0M25911d.m22904o());
            c20210hM25872r5.f59302k.setText(c5674c0M25911d.m22901l());
            c20210hM25872r5.f59295d.setText(c5674c0M25911d.m22892c());
            c20210hM25872r5.f59293b.setText(c5674c0M25911d.m22890a());
            c20210hM25872r5.f59294c.setText(c5674c0M25911d.m22891b());
        }
        LoginBySocialAgainUiState.AbstractC6713b abstractC6713bM25914g = uiState.m25914g();
        if (abstractC6713bM25914g != null) {
            if (!(abstractC6713bM25914g instanceof LoginBySocialAgainUiState.AbstractC6713b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            String strM25918a = ((LoginBySocialAgainUiState.AbstractC6713b.a) abstractC6713bM25914g).m25918a();
            if (strM25918a == null) {
                strM25918a = m9539N2(AbstractC20861f.f61763a);
                Intrinsics.checkNotNullExpressionValue(strM25918a, "getString(...)");
            }
            String str = strM25918a;
            Intrinsics.checkNotNull(str);
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
            m25880t5().clean();
        }
        Function1 function1M25910c = uiState.m25910c();
        if (function1M25910c != null) {
            function1M25910c.invoke(m25873s5());
            m25880t5().clean();
        }
    }

    /* renamed from: t5 */
    public final LoginBySocialAgainFreshViewModel m25880t5() {
        return (LoginBySocialAgainFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: u5 */
    public final C18951i m25881u5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
