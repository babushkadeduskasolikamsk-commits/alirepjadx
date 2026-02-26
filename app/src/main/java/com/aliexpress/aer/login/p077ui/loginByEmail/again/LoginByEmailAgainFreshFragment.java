package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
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
import cl.C3712f;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import il.AbstractC15419c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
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
import p493pi.C20208f;
import p517qf.AbstractC20471a;
import p777yc.AbstractC23179a;
import p777yc.AbstractC23181c;

@Metadata(m57990d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00109\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010?\u001a\u00020:8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006B"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "v5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "I3", "E3", "Lcom/aliexpress/aer/login/ui/loginByEmail/LoginByEmailUiState;", "uiState", "u5", "(Lcom/aliexpress/aer/login/ui/loginByEmail/LoginByEmailUiState;)V", "Lll/i;", "A0", "Lll/i;", "z5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFreshViewModel;", "B0", "Lkotlin/Lazy;", "y5", "()Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFreshViewModel;", "viewModel", "Lpi/f;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "w5", "()Lpi/f;", "binding", "Lik/b;", "D0", "x5", "()Lik/b;", "navigator", "Lcl/f;", "E0", "Lcl/f;", "onKeyboardListener", "Lcom/aliexpress/aer/core/analytics/h;", "F0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "G0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "H0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginByEmailAgainFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByEmailAgainFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,252:1\n106#2,15:253\n68#3,3:268\n262#4,2:271\n262#4,2:273\n*S KotlinDebug\n*F\n+ 1 LoginByEmailAgainFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFreshFragment\n*L\n41#1:253,15\n43#1:268,3\n49#1:271,2\n50#1:273,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByEmailAgainFreshFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: F0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: I0 */
    public static final /* synthetic */ KProperty[] f20096I0 = {Reflection.property1(new PropertyReference1Impl(LoginByEmailAgainFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginByEmailAgainFreshFragmentBinding;", 0))};

    /* renamed from: H0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginByEmailAgainFreshFragment m23818a(String str, String str2, String str3, String analyticsPage) {
            Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
            LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment = new LoginByEmailAgainFreshFragment();
            Bundle bundle = new Bundle();
            bundle.putString("email_key", str);
            bundle.putString("first_name_key", str2);
            bundle.putString("portrait_url_key", str3);
            bundle.putString("analytics_page_key", analyticsPage);
            loginByEmailAgainFreshFragment.m9642z4(bundle);
            return loginByEmailAgainFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$b */
    public /* synthetic */ class C5894b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20104a;

        static {
            int[] iArr = new int[LoginByEmailUiState.ScreenState.values().length];
            try {
                iArr[LoginByEmailUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginByEmailUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginByEmailUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20104a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$c */
    public static final class C5895c extends AbstractC20471a {
        public C5895c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            LoginByEmailAgainFreshFragment.this.m23816y5().m23839z0(string);
        }
    }

    public LoginByEmailAgainFreshFragment() {
        super(AbstractC23181c.f69008i);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainFreshFragment.m23799J5(this.f20133a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginByEmailAgainFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginByEmailAgainFreshFragment, C20208f>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20208f invoke(@NotNull LoginByEmailAgainFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20208f.m64714a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainFreshFragment.m23790A5(this.f20135a);
            }
        });
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFreshFragment.m23791B5(this.f20137a, ((Boolean) obj).booleanValue());
            }
        });
        this.analytics = new C4777h("AccountAccess");
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: A5 */
    public static final FragmentActivity m23790A5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginByEmailAgainFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: B5 */
    public static final Unit m23791B5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, boolean z11) {
        C20208f c20208fM23815w5 = loginByEmailAgainFreshFragment.m23815w5();
        AerButton bottomButton = c20208fM23815w5.f59267b;
        Intrinsics.checkNotNullExpressionValue(bottomButton, "bottomButton");
        bottomButton.setVisibility(!z11 ? 0 : 8);
        AerButton bottomSecondaryButton = c20208fM23815w5.f59268c;
        Intrinsics.checkNotNullExpressionValue(bottomSecondaryButton, "bottomSecondaryButton");
        bottomSecondaryButton.setVisibility(z11 ? 8 : 0);
        return Unit.INSTANCE;
    }

    /* renamed from: C5 */
    public static final void m23792C5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, View view) {
        loginByEmailAgainFreshFragment.m23816y5().m23837w0();
    }

    /* renamed from: D5 */
    public static final void m23793D5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, View view) {
        loginByEmailAgainFreshFragment.m23816y5().m23835t0();
    }

    /* renamed from: E5 */
    public static final void m23794E5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, View view) {
        loginByEmailAgainFreshFragment.m23816y5().m23831B0();
    }

    /* renamed from: F5 */
    public static final Unit m23795F5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, KeyEvent keyEvent) {
        loginByEmailAgainFreshFragment.m23816y5().m23838y0();
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final void m23796G5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, View view) {
        loginByEmailAgainFreshFragment.m23816y5().m23830A0();
    }

    /* renamed from: H5 */
    public static final void m23797H5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, View view) {
        loginByEmailAgainFreshFragment.m23816y5().m23838y0();
    }

    /* renamed from: I5 */
    public static final void m23798I5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment, View view) {
        PasswordRecoveryAnalyticsImpl.f21580a.m25988g();
        loginByEmailAgainFreshFragment.m23816y5().m23836v0();
    }

    /* renamed from: J5 */
    public static final C2169q0.b m23799J5(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment) {
        return loginByEmailAgainFreshFragment.m23817z5();
    }

    /* renamed from: v5 */
    private final void m23812v5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new LoginByEmailAgainFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: x5 */
    private final C15407b m23813x5() {
        return (C15407b) this.navigator.getValue();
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
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("email_key")) == null) {
            string = "";
        }
        Bundle bundleM9588h22 = m9588h2();
        String string2 = bundleM9588h22 != null ? bundleM9588h22.getString("first_name_key") : null;
        Bundle bundleM9588h23 = m9588h2();
        String string3 = bundleM9588h23 != null ? bundleM9588h23.getString("portrait_url_key") : null;
        m23816y5().m23834r0(string, string2);
        this.onKeyboardListener.m16026b(this);
        C20208f c20208fM23815w5 = m23815w5();
        RoundImageView roundImageView = c20208fM23815w5.f59279n;
        Resources resources = roundImageView.getResources();
        int i11 = AbstractC23179a.f68850m;
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        roundImageView.setErrorDrawable(AbstractC1576a.m7004f(resources, i11, fragmentActivityM9576d2 != null ? fragmentActivityM9576d2.getTheme() : null));
        roundImageView.m17335j(string3);
        FreshInput freshInput = c20208fM23815w5.f59275j;
        freshInput.getEditText().addTextChangedListener(new C5895c());
        Intrinsics.checkNotNull(freshInput);
        AbstractC15419c.m53528b(freshInput, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFreshFragment.m23795F5(this.f20166a, (KeyEvent) obj);
            }
        });
        freshInput.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByEmailAgainFreshFragment.m23796G5(this.f20167a, view2);
            }
        });
        c20208fM23815w5.f59269d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByEmailAgainFreshFragment.m23797H5(this.f20168a, view2);
            }
        });
        c20208fM23815w5.f59277l.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByEmailAgainFreshFragment.m23798I5(this.f20169a, view2);
            }
        });
        c20208fM23815w5.f59267b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByEmailAgainFreshFragment.m23792C5(this.f20128a, view2);
            }
        });
        c20208fM23815w5.f59268c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByEmailAgainFreshFragment.m23793D5(this.f20129a, view2);
            }
        });
        c20208fM23815w5.f59270e.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByEmailAgainFreshFragment.m23794E5(this.f20131a, view2);
            }
        });
        m23812v5();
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
        AbstractC15151a.m52886a().mo52887a().mo52927t(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0157  */
    /* renamed from: u5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m23814u5(com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState r9) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.again.LoginByEmailAgainFreshFragment.m23814u5(com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState):void");
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
    }

    /* renamed from: w5 */
    public final C20208f m23815w5() {
        return (C20208f) this.binding.getValue(this, f20096I0[0]);
    }

    /* renamed from: y5 */
    public final LoginByEmailAgainFreshViewModel m23816y5() {
        return (LoginByEmailAgainFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: z5 */
    public final C18951i m23817z5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
