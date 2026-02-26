package com.aliexpress.aer.login.p077ui.loginByEmail;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC0472t;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.AbstractC3707a;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1;
import com.aliexpress.aer.login.tools.dto.Credential;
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
import p040bl.InterfaceC3425n;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20219q;
import p563rq.AbstractC20861f;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import p818zj.C23423c;
import sk.C21573a;
import sk.InterfaceC21574b;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 s2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001PB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u00105R\u001b\u00109\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u001f\u001a\u0004\b8\u0010\tR\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010C\u001a\u00020>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR+\u0010L\u001a\u00020D2\u0006\u0010E\u001a\u00020D8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR&\u0010R\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR \u0010W\u001a\b\u0012\u0004\u0012\u00020\f0S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010T\u001a\u0004\bU\u0010VR \u0010^\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]RA\u0010e\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\f0M¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b(b\u0012\u0004\u0012\u00020\f0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010O\u001a\u0004\bd\u0010QR+\u0010j\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010G\u001a\u0004\bg\u0010\t\"\u0004\bh\u0010iR(\u0010n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010k\u0012\u0004\u0012\u00020\f0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010O\u001a\u0004\bm\u0010QR&\u0010r\u001a\u000e\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\f0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010O\u001a\u0004\bq\u0010Q¨\u0006t"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/loginByEmail/g1;", "Lbl/n;", "Lsk/b;", "<init>", "()V", "", "s", "()Z", "Landroid/content/Context;", "context", "", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lll/i;", "E0", "Lll/i;", "J5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordViewModel;", "F0", "Lkotlin/Lazy;", "I5", "()Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordViewModel;", "viewModel", "Lpi/q;", "G0", "Lby/kirich1409/viewbindingdelegate/f;", "F5", "()Lpi/q;", "binding", "Lik/b;", "H0", "H5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/data/repositories/c0;", "I0", "Lcom/aliexpress/aer/login/data/repositories/c0;", "layout", "Lcom/aliexpress/aer/login/tools/dto/Credential$Email;", "J0", "G5", "()Lcom/aliexpress/aer/login/tools/dto/Credential$Email;", "email", "K0", "K5", "isIdentify", "Lcom/aliexpress/aer/login/ui/loginByEmail/x;", "L0", "Lcom/aliexpress/aer/login/ui/loginByEmail/x;", "loginEnterPasswordAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "M0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lcom/aliexpress/aer/login/ui/loginByEmail/g1$a;", "<set-?>", "N0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/loginByEmail/g1$a;", "P0", "(Lcom/aliexpress/aer/login/ui/loginByEmail/g1$a;)V", "screenState", "Lkotlin/Function1;", "O0", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "applyLayout", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "onBack", "Landroidx/activity/result/d;", "", "Q0", "Landroidx/activity/result/d;", "H", "()Landroidx/activity/result/d;", "launcher", "Lik/a;", "Lkotlin/ParameterName;", "name", "command", "R0", "getExecuteNavigation", "executeNavigation", "S0", "p", "setLoading", "(Z)V", "isLoading", "Lcl/a;", "T0", "i", "setInputError", "Lcom/aliexpress/aer/login/ui/loginByEmail/g1$b;", "U0", "b", "displayToastError", "V0", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginEnterPasswordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginEnterPasswordFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,196:1\n106#2,15:197\n68#3,3:212\n58#4,23:215\n93#4,3:238\n*S KotlinDebug\n*F\n+ 1 LoginEnterPasswordFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFragment\n*L\n40#1:197,15\n42#1:212,3\n150#1:215,23\n150#1:238,3\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginEnterPasswordFragment extends AbstractC4830u implements InterfaceC5964g1, InterfaceC3425n, InterfaceC21574b {

    /* renamed from: E0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: G0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: H0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: I0, reason: from kotlin metadata */
    public C5674c0 layout;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Lazy email;

    /* renamed from: K0, reason: from kotlin metadata */
    public final Lazy isIdentify;

    /* renamed from: L0, reason: from kotlin metadata */
    public final C6088x loginEnterPasswordAnalytics;

    /* renamed from: M0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: N0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: P0, reason: from kotlin metadata */
    public final Function0 onBack;

    /* renamed from: Q0, reason: from kotlin metadata */
    public final AbstractC0467d launcher;

    /* renamed from: R0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: S0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: T0, reason: from kotlin metadata */
    public final Function1 setInputError;

    /* renamed from: U0, reason: from kotlin metadata */
    public final Function1 displayToastError;

    /* renamed from: W0 */
    public static final /* synthetic */ KProperty[] f20001W0 = {Reflection.property1(new PropertyReference1Impl(LoginEnterPasswordFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginEnterPasswordFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginEnterPasswordFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginEnterPasswordFragment.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: V0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginEnterPasswordFragment m23628a(Credential.Email email, boolean z11) {
            Intrinsics.checkNotNullParameter(email, "email");
            LoginEnterPasswordFragment loginEnterPasswordFragment = new LoginEnterPasswordFragment();
            loginEnterPasswordFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("EMAIL", email), TuplesKt.m57998to("IDENTIFY", Boolean.valueOf(z11))));
            return loginEnterPasswordFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$b */
    public static final class C5864b implements TextWatcher {
        public C5864b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            LoginEnterPasswordViewModel loginEnterPasswordViewModelMo19403j5 = LoginEnterPasswordFragment.this.mo19403j5();
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            loginEnterPasswordViewModelMo19403j5.m23727y0(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$c */
    public static final class C5865c extends AbstractC0472t {
        public C5865c() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            LoginEnterPasswordFragment.this.mo19403j5().m23720o();
        }
    }

    public LoginEnterPasswordFragment() {
        super(AbstractC23181c.f69019t);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginEnterPasswordFragment.m23601W5(this.f20431a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginEnterPasswordViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginEnterPasswordFragment, C20219q>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20219q invoke(@NotNull LoginEnterPasswordFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20219q.m64736a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginEnterPasswordFragment.m23593O5(this.f20207a);
            }
        });
        this.email = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginEnterPasswordFragment.m23587D5(this.f20209a);
            }
        });
        this.isIdentify = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LoginEnterPasswordFragment.m23590L5(this.f20210a));
            }
        });
        C6088x c6088x = new C6088x();
        this.loginEnterPasswordAnalytics = c6088x;
        this.analytics = new C4777h(c6088x.m24183e());
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.screenState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFragment.m23599U5(this.f20212a, (InterfaceC5964g1.a) obj);
            }
        });
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFragment.m23585B5(this.f20214a, (C5674c0) obj);
            }
        };
        this.onBack = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginEnterPasswordFragment.m23594P5(this.f20408a);
            }
        };
        AbstractC0467d abstractC0467dMo1131M0 = mo1131M0(new C21573a(), new InterfaceC0464a() { // from class: com.aliexpress.aer.login.ui.loginByEmail.o0
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                LoginEnterPasswordFragment.m23592N5(this.f20409a, (String) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.launcher = abstractC0467dMo1131M0;
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFragment.m23588E5(this.f20074a, (Function1) obj);
            }
        };
        this.isLoading = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFragment.m23591M5(this.f20170a, ((Boolean) obj).booleanValue());
            }
        });
        this.setInputError = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFragment.m23600V5(this.f20199a, (AbstractC3707a) obj);
            }
        };
        this.displayToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFragment.m23586C5(this.f20205a, (InterfaceC5964g1.b) obj);
            }
        };
    }

    /* renamed from: B5 */
    public static final Unit m23585B5(LoginEnterPasswordFragment loginEnterPasswordFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginEnterPasswordFragment.layout = it;
        C20219q c20219qM23617F5 = loginEnterPasswordFragment.m23617F5();
        c20219qM23617F5.f59399i.setText(it.m22904o());
        c20219qM23617F5.f59398h.setHint(it.m22897h());
        c20219qM23617F5.f59392b.setText(it.m22892c());
        c20219qM23617F5.f59393c.setText(it.m22901l());
        c20219qM23617F5.f59394d.setText(it.m22898i());
        return Unit.INSTANCE;
    }

    /* renamed from: C5 */
    public static final Unit m23586C5(LoginEnterPasswordFragment loginEnterPasswordFragment, InterfaceC5964g1.b error) {
        String strM23926a;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof InterfaceC5964g1.b.C23645b) {
            strM23926a = loginEnterPasswordFragment.m9539N2(AbstractC23182d.f69057P0);
        } else {
            if (!(error instanceof InterfaceC5964g1.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            strM23926a = ((InterfaceC5964g1.b.a) error).m23926a();
            if (strM23926a == null) {
                strM23926a = loginEnterPasswordFragment.m9539N2(AbstractC20861f.f61763a);
                Intrinsics.checkNotNullExpressionValue(strM23926a, "getString(...)");
            }
        }
        String str = strM23926a;
        Intrinsics.checkNotNull(str);
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = loginEnterPasswordFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: D5 */
    public static final Credential.Email m23587D5(LoginEnterPasswordFragment loginEnterPasswordFragment) {
        Parcelable parcelable = loginEnterPasswordFragment.m9616q4().getParcelable("EMAIL");
        Intrinsics.checkNotNull(parcelable);
        return (Credential.Email) parcelable;
    }

    /* renamed from: E5 */
    public static final Unit m23588E5(LoginEnterPasswordFragment loginEnterPasswordFragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(loginEnterPasswordFragment.m23589H5());
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    private final C15407b m23589H5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: L5 */
    public static final boolean m23590L5(LoginEnterPasswordFragment loginEnterPasswordFragment) {
        return loginEnterPasswordFragment.m9616q4().getBoolean("IDENTIFY");
    }

    /* renamed from: M5 */
    public static final Unit m23591M5(LoginEnterPasswordFragment loginEnterPasswordFragment, boolean z11) {
        loginEnterPasswordFragment.m23617F5().f59398h.setEnabled(!z11);
        loginEnterPasswordFragment.m23617F5().f59394d.setEnabled(!z11);
        if (z11) {
            loginEnterPasswordFragment.m23617F5().f59392b.m22457l();
        } else {
            loginEnterPasswordFragment.m23617F5().f59392b.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: N5 */
    public static final void m23592N5(LoginEnterPasswordFragment loginEnterPasswordFragment, String str) {
        if (str != null) {
            loginEnterPasswordFragment.mo19403j5().m23725v0(str);
        }
    }

    /* renamed from: O5 */
    public static final FragmentActivity m23593O5(LoginEnterPasswordFragment loginEnterPasswordFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginEnterPasswordFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: P5 */
    public static final Unit m23594P5(LoginEnterPasswordFragment loginEnterPasswordFragment) {
        FragmentManager fragmentManagerM9661l1;
        FragmentActivity fragmentActivityM9576d2 = loginEnterPasswordFragment.m9576d2();
        if (fragmentActivityM9576d2 != null && (fragmentManagerM9661l1 = fragmentActivityM9576d2.m9661l1()) != null) {
            if (fragmentManagerM9661l1.m9817z0() > 1) {
                fragmentManagerM9661l1.m9772i1();
            } else {
                FragmentActivity fragmentActivityM9576d22 = loginEnterPasswordFragment.m9576d2();
                if (fragmentActivityM9576d22 != null) {
                    fragmentActivityM9576d22.finish();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final void m23595Q5(LoginEnterPasswordFragment loginEnterPasswordFragment, View view) {
        loginEnterPasswordFragment.mo19403j5().m23724u0();
    }

    /* renamed from: R5 */
    public static final void m23596R5(LoginEnterPasswordFragment loginEnterPasswordFragment, View view) {
        loginEnterPasswordFragment.mo19403j5().m23726x0();
    }

    /* renamed from: S5 */
    public static final void m23597S5(LoginEnterPasswordFragment loginEnterPasswordFragment, View view) {
        loginEnterPasswordFragment.mo19403j5().m23728z0();
    }

    /* renamed from: T5 */
    public static final void m23598T5(LoginEnterPasswordFragment loginEnterPasswordFragment, View view) {
        loginEnterPasswordFragment.mo19403j5().m23720o();
    }

    /* renamed from: U5 */
    public static final Unit m23599U5(LoginEnterPasswordFragment loginEnterPasswordFragment, InterfaceC5964g1.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC5964g1.a.c) {
            loginEnterPasswordFragment.m23617F5().f59397g.setVisibility(8);
            loginEnterPasswordFragment.m23617F5().f59396f.setVisibility(8);
            loginEnterPasswordFragment.m23617F5().f59395e.setVisibility(0);
        } else if (state instanceof InterfaceC5964g1.a.b) {
            loginEnterPasswordFragment.m23617F5().f59397g.setVisibility(0);
            loginEnterPasswordFragment.m23617F5().f59396f.setVisibility(8);
            loginEnterPasswordFragment.m23617F5().f59395e.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC5964g1.a.C23644a)) {
                throw new NoWhenBranchMatchedException();
            }
            loginEnterPasswordFragment.m23617F5().f59397g.setVisibility(8);
            loginEnterPasswordFragment.m23617F5().f59396f.setVisibility(0);
            loginEnterPasswordFragment.m23617F5().f59395e.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: V5 */
    public static final Unit m23600V5(LoginEnterPasswordFragment loginEnterPasswordFragment, AbstractC3707a abstractC3707a) {
        C5674c0 c5674c0 = null;
        if (abstractC3707a instanceof AbstractC3707a.a) {
            SlidingHintAerInput slidingHintAerInput = loginEnterPasswordFragment.m23617F5().f59398h;
            C5674c0 c5674c02 = loginEnterPasswordFragment.layout;
            if (c5674c02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
            } else {
                c5674c0 = c5674c02;
            }
            slidingHintAerInput.setError(c5674c0.m22893d());
        } else if (abstractC3707a instanceof AbstractC3707a.c) {
            SlidingHintAerInput slidingHintAerInput2 = loginEnterPasswordFragment.m23617F5().f59398h;
            C5674c0 c5674c03 = loginEnterPasswordFragment.layout;
            if (c5674c03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
            } else {
                c5674c0 = c5674c03;
            }
            slidingHintAerInput2.setError(c5674c0.m22896g());
        } else if (abstractC3707a instanceof AbstractC3707a.b) {
            loginEnterPasswordFragment.m23617F5().f59398h.setError(((AbstractC3707a.b) abstractC3707a).m16009a());
        } else {
            if (abstractC3707a != null) {
                throw new NoWhenBranchMatchedException();
            }
            loginEnterPasswordFragment.m23617F5().f59398h.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: W5 */
    public static final C2169q0.b m23601W5(LoginEnterPasswordFragment loginEnterPasswordFragment) {
        return loginEnterPasswordFragment.m23621J5();
    }

    /* renamed from: F5 */
    public final C20219q m23617F5() {
        return (C20219q) this.binding.getValue(this, f20001W0[0]);
    }

    /* renamed from: G5 */
    public final Credential.Email m23618G5() {
        return (Credential.Email) this.email.getValue();
    }

    @Override // sk.InterfaceC21574b
    /* renamed from: H, reason: from getter */
    public AbstractC0467d getLauncher() {
        return this.launcher;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: I5, reason: merged with bridge method [inline-methods] */
    public LoginEnterPasswordViewModel mo19403j5() {
        return (LoginEnterPasswordViewModel) this.viewModel.getValue();
    }

    /* renamed from: J5 */
    public final C18951i m23621J5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* renamed from: K5 */
    public final boolean m23622K5() {
        return ((Boolean) this.isIdentify.getValue()).booleanValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        mo19403j5().m23723s0(m23618G5().getAddress(), m23622K5());
        m23617F5().f59398h.getEditText().addTextChangedListener(new C5864b());
        m23617F5().f59392b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFragment.m23595Q5(this.f20173a, view2);
            }
        });
        m23617F5().f59394d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFragment.m23596R5(this.f20188a, view2);
            }
        });
        if (m23618G5().getPassword().length() > 0) {
            m23617F5().f59398h.setText(m23618G5().getPassword());
        }
        m23617F5().f59396f.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFragment.m23597S5(this.f20190a, view2);
            }
        });
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        Intrinsics.checkNotNull(fragmentActivityM9576d2, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        ((LoginActivity) fragmentActivityM9576d2).m23452z2().setLeftButtonOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFragment.m23598T5(this.f20192a, view2);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = m9613p4().mo1132N0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178vM9551T2, new C5865c());
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: P0 */
    public void mo23623P0(InterfaceC5964g1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f20001W0[1], aVar);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: b, reason: from getter */
    public Function1 getDisplayToastError() {
        return this.displayToastError;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: g, reason: from getter */
    public Function0 getOnBack() {
        return this.onBack;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    public InterfaceC5964g1.a getScreenState() {
        return (InterfaceC5964g1.a) this.screenState.getValue(this, f20001W0[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: i, reason: from getter */
    public Function1 getSetInputError() {
        return this.setInputError;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52913f(this);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f20001W0[2])).booleanValue();
    }

    @Override // p040bl.InterfaceC3425n
    /* renamed from: s */
    public boolean mo15284s() {
        return true;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f20001W0[2], Boolean.valueOf(z11));
    }
}
