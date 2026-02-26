package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.content.res.AbstractC1576a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import cl.C3712f;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5956e;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.loginByEmail.C5881a;
import com.aliexpress.aer.login.p077ui.loginByEmail.PasswordValidationError;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p493pi.C20206e;
import p517qf.AbstractC20471a;
import p649uj.AbstractC22252d;
import p777yc.AbstractC23179a;
import p777yc.AbstractC23181c;
import summer.C21609c;
import summer.DidSetNotNull;

@Metadata(m57990d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 i2\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R+\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020,8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R&\u0010:\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0005058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R/\u0010A\u001a\u0004\u0018\u00010$2\b\u0010-\u001a\u0004\u0018\u00010$8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R&\u0010D\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0005058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bC\u00109R/\u0010K\u001a\u0004\u0018\u00010E2\b\u0010-\u001a\u0004\u0018\u00010E8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010/\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR/\u0010R\u001a\u0004\u0018\u00010L2\b\u0010-\u001a\u0004\u0018\u00010L8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010/\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR \u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR \u0010[\u001a\b\u0012\u0004\u0012\u00020\u00050S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010U\u001a\u0004\bZ\u0010WR \u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010U\u001a\u0004\b]\u0010WR+\u0010e\u001a\u00020_2\u0006\u0010-\u001a\u00020_8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010/\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006j"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFragment;", "Lcom/aliexpress/aer/login/ui/loginByEmail/e;", "Lcom/aliexpress/aer/login/ui/loginByEmail/again/l0;", "<init>", "()V", "", "O5", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lpi/e;", "S0", "Lpi/e;", "_binding", "Lcom/aliexpress/aer/login/data/models/LoginFlow;", "T0", "Lcom/aliexpress/aer/login/data/models/LoginFlow;", "M5", "()Lcom/aliexpress/aer/login/data/models/LoginFlow;", "flow", "Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainViewModel;", "U0", "Lkotlin/Lazy;", "N5", "()Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainViewModel;", "viewModel", "Lcom/aliexpress/aer/login/data/repositories/c0;", "V0", "Lcom/aliexpress/aer/login/data/repositories/c0;", "layout", "", "W0", "Ljava/lang/String;", "firstName", "Lcl/f;", "X0", "Lcl/f;", "onKeyboardListener", "Lcom/aliexpress/aer/login/ui/loginByEmail/again/l0$a;", "<set-?>", "Y0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/loginByEmail/again/l0$a;", "c0", "(Lcom/aliexpress/aer/login/ui/loginByEmail/again/l0$a;)V", "screenState", "Lkotlin/Function1;", "Z0", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "applyLayout", "a1", "Lsummer/DidSetNotNull;", "k", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "portraitUrl", "b1", "B", "displayPassword", "Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", "c1", "J", "()Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", "B1", "(Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;)V", "passwordError", "Lcom/aliexpress/aer/login/ui/loginByEmail/a;", "d1", "Y", "()Lcom/aliexpress/aer/login/ui/loginByEmail/a;", "s0", "(Lcom/aliexpress/aer/login/ui/loginByEmail/a;)V", "accountBusinessError", "Lkotlin/Function0;", "e1", "Lkotlin/jvm/functions/Function0;", "j", "()Lkotlin/jvm/functions/Function0;", "displayUndefinedError", "f1", "F", "displayAccountBlocked", "g1", "o", "displayNoNetworkError", "", "h1", "p", "()Z", "setLoading", "(Z)V", "isLoading", "L5", "()Lpi/e;", "binding", "i1", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginByEmailAgainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByEmailAgainFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,225:1\n106#2,15:226\n262#3,2:241\n262#3,2:243\n262#3,2:245\n*S KotlinDebug\n*F\n+ 1 LoginByEmailAgainFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFragment\n*L\n33#1:226,15\n192#1:241,2\n45#1:243,2\n46#1:245,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByEmailAgainFragment extends AbstractC5956e implements InterfaceC5920l0 {

    /* renamed from: S0, reason: from kotlin metadata */
    public C20206e _binding;

    /* renamed from: T0, reason: from kotlin metadata */
    public final LoginFlow flow;

    /* renamed from: U0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: V0, reason: from kotlin metadata */
    public C5674c0 layout;

    /* renamed from: W0, reason: from kotlin metadata */
    public String firstName;

    /* renamed from: X0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: a1, reason: from kotlin metadata */
    public final DidSetNotNull portraitUrl;

    /* renamed from: b1, reason: from kotlin metadata */
    public final Function1 displayPassword;

    /* renamed from: c1, reason: from kotlin metadata */
    public final C21609c passwordError;

    /* renamed from: d1, reason: from kotlin metadata */
    public final C21609c accountBusinessError;

    /* renamed from: e1, reason: from kotlin metadata */
    public final Function0 displayUndefinedError;

    /* renamed from: f1, reason: from kotlin metadata */
    public final Function0 displayAccountBlocked;

    /* renamed from: g1, reason: from kotlin metadata */
    public final Function0 displayNoNetworkError;

    /* renamed from: h1, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: j1 */
    public static final /* synthetic */ KProperty[] f20076j1 = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByEmailAgainFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByEmailAgainFragment.class, "portraitUrl", "getPortraitUrl()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByEmailAgainFragment.class, "passwordError", "getPasswordError()Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByEmailAgainFragment.class, "accountBusinessError", "getAccountBusinessError()Lcom/aliexpress/aer/login/ui/loginByEmail/AccountBusinessError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByEmailAgainFragment.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: i1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginByEmailAgainFragment m23789a(String str, String str2, String str3, String analyticsPage) {
            Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
            LoginByEmailAgainFragment loginByEmailAgainFragment = new LoginByEmailAgainFragment();
            Bundle bundle = new Bundle();
            bundle.putString("email_key", str);
            bundle.putString("first_name_key", str2);
            bundle.putString("portrait_url_key", str3);
            bundle.putString("analytics_page_key", analyticsPage);
            loginByEmailAgainFragment.m9642z4(bundle);
            return loginByEmailAgainFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFragment$b */
    public /* synthetic */ class C5885b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20093a;

        static {
            int[] iArr = new int[PasswordValidationError.values().length];
            try {
                iArr[PasswordValidationError.Empty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PasswordValidationError.Wrong.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20093a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFragment$c */
    public static final class C5886c extends AbstractC20471a {
        public C5886c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            LoginByEmailAgainFragment.this.mo21600c5().m23855O0(string);
        }
    }

    public LoginByEmailAgainFragment() {
        super(AbstractC23181c.f69007h);
        this.flow = LoginFlow.Email.f19316b;
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainFragment.m23765b6(this.f20161a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginByEmailAgainViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFragment$special$$inlined$viewModels$default$4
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
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23760W5(this.f20134a, ((Boolean) obj).booleanValue());
            }
        });
        AbstractC5307e.a aVar = AbstractC5307e.f18371M0;
        this.screenState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23764a6(this.f20136a, (InterfaceC5920l0.a) obj);
            }
        });
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23747G5(this.f20138a, (C5674c0) obj);
            }
        };
        this.portraitUrl = aVar.m21602b(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23763Z5(this.f20139a, (String) obj);
            }
        });
        this.displayPassword = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23750J5(this.f20140a, (String) obj);
            }
        };
        this.passwordError = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23762Y5(this.f20142a, (PasswordValidationError) obj);
            }
        });
        this.accountBusinessError = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23746F5(this.f20143a, (C5881a) obj);
            }
        });
        this.displayUndefinedError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainFragment.m23751K5(this.f20149a);
            }
        };
        this.displayAccountBlocked = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainFragment.m23748H5(this.f20153a);
            }
        };
        this.displayNoNetworkError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainFragment.m23749I5(this.f20164a);
            }
        };
        this.isLoading = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23759V5(this.f20165a, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: F5 */
    public static final Unit m23746F5(LoginByEmailAgainFragment loginByEmailAgainFragment, C5881a c5881a) {
        if (loginByEmailAgainFragment.mo23563Y() != null) {
            loginByEmailAgainFragment.m23781L5().f59251l.setError(c5881a != null ? c5881a.m23740a() : null);
        } else {
            loginByEmailAgainFragment.m23781L5().f59251l.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final Unit m23747G5(LoginByEmailAgainFragment loginByEmailAgainFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginByEmailAgainFragment.layout = it;
        C20206e c20206eM23781L5 = loginByEmailAgainFragment.m23781L5();
        c20206eM23781L5.f59245f.setText(it.m22904o());
        c20206eM23781L5.f59243d.setText(it.m22901l());
        c20206eM23781L5.f59247h.setText(it.m22892c());
        c20206eM23781L5.f59251l.setHint(it.m22897h());
        c20206eM23781L5.f59244e.setText(it.m22894e());
        c20206eM23781L5.f59242c.setText(it.m22891b());
        c20206eM23781L5.f59246g.setText(it.m22890a());
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final Unit m23748H5(LoginByEmailAgainFragment loginByEmailAgainFragment) {
        AbstractC6074r.m24170a(loginByEmailAgainFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m23749I5(LoginByEmailAgainFragment loginByEmailAgainFragment) {
        AbstractC6074r.m24171b(loginByEmailAgainFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final Unit m23750J5(LoginByEmailAgainFragment loginByEmailAgainFragment, String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        loginByEmailAgainFragment.m23781L5().f59251l.setText(password);
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final Unit m23751K5(LoginByEmailAgainFragment loginByEmailAgainFragment) {
        AbstractC6074r.m24172c(loginByEmailAgainFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: O5 */
    private final void m23752O5() {
        this.onKeyboardListener.m16026b(this);
        RoundImageView roundImageView = m23781L5().f59253n;
        Resources resourcesM9520G2 = m9520G2();
        int i11 = AbstractC23179a.f68851n;
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        roundImageView.setErrorDrawable(AbstractC1576a.m7004f(resourcesM9520G2, i11, fragmentActivityM9576d2 != null ? fragmentActivityM9576d2.getTheme() : null));
        m23781L5().f59251l.getEditText().addTextChangedListener(new C5886c());
        SlidingHintAerInput passwordInput = m23781L5().f59251l;
        Intrinsics.checkNotNullExpressionValue(passwordInput, "passwordInput");
        AbstractC22252d.m70893b(passwordInput, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFragment.m23753P5(this.f20132a, (KeyEvent) obj);
            }
        });
        m23781L5().f59251l.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByEmailAgainFragment.m23754Q5(this.f20154a, view);
            }
        });
        m23781L5().f59247h.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByEmailAgainFragment.m23755R5(this.f20156a, view);
            }
        });
        m23781L5().f59244e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByEmailAgainFragment.m23756S5(this.f20157a, view);
            }
        });
        m23781L5().f59246g.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByEmailAgainFragment.m23757T5(this.f20158a, view);
            }
        });
        AerLinkButton aerLinkButton = m23781L5().f59242c;
        Intrinsics.checkNotNull(aerLinkButton);
        aerLinkButton.setVisibility(0);
        aerLinkButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByEmailAgainFragment.m23758U5(this.f20159a, view);
            }
        });
    }

    /* renamed from: P5 */
    public static final Unit m23753P5(LoginByEmailAgainFragment loginByEmailAgainFragment, KeyEvent keyEvent) {
        loginByEmailAgainFragment.mo21600c5().m23854N0();
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final void m23754Q5(LoginByEmailAgainFragment loginByEmailAgainFragment, View view) {
        loginByEmailAgainFragment.mo21600c5().m23856P0();
    }

    /* renamed from: R5 */
    public static final void m23755R5(LoginByEmailAgainFragment loginByEmailAgainFragment, View view) {
        loginByEmailAgainFragment.mo21600c5().m23854N0();
    }

    /* renamed from: S5 */
    public static final void m23756S5(LoginByEmailAgainFragment loginByEmailAgainFragment, View view) {
        PasswordRecoveryAnalyticsImpl.f21580a.m25988g();
        loginByEmailAgainFragment.mo21600c5().m23852K0();
    }

    /* renamed from: T5 */
    public static final void m23757T5(LoginByEmailAgainFragment loginByEmailAgainFragment, View view) {
        loginByEmailAgainFragment.mo21600c5().m23853L0(loginByEmailAgainFragment.getFlow());
    }

    /* renamed from: U5 */
    public static final void m23758U5(LoginByEmailAgainFragment loginByEmailAgainFragment, View view) {
        loginByEmailAgainFragment.mo21600c5().m23851I0();
    }

    /* renamed from: V5 */
    public static final Unit m23759V5(LoginByEmailAgainFragment loginByEmailAgainFragment, boolean z11) {
        loginByEmailAgainFragment.m23781L5().f59251l.setEnabled(!loginByEmailAgainFragment.mo19547p());
        if (loginByEmailAgainFragment.mo19547p()) {
            loginByEmailAgainFragment.m23781L5().f59247h.m22457l();
        } else {
            loginByEmailAgainFragment.m23781L5().f59247h.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: W5 */
    public static final Unit m23760W5(LoginByEmailAgainFragment loginByEmailAgainFragment, boolean z11) {
        AerLinkButton loginAnotherAccountButton = loginByEmailAgainFragment.m23781L5().f59246g;
        Intrinsics.checkNotNullExpressionValue(loginAnotherAccountButton, "loginAnotherAccountButton");
        loginAnotherAccountButton.setVisibility(!z11 ? 0 : 8);
        AerLinkButton createNewAccountButton = loginByEmailAgainFragment.m23781L5().f59242c;
        Intrinsics.checkNotNullExpressionValue(createNewAccountButton, "createNewAccountButton");
        createNewAccountButton.setVisibility(z11 ? 8 : 0);
        return Unit.INSTANCE;
    }

    /* renamed from: X5 */
    public static final void m23761X5(LoginByEmailAgainFragment loginByEmailAgainFragment, View view) {
        loginByEmailAgainFragment.mo21600c5().m23857Q0();
    }

    /* renamed from: Y5 */
    public static final Unit m23762Y5(LoginByEmailAgainFragment loginByEmailAgainFragment, PasswordValidationError passwordValidationError) {
        PasswordValidationError passwordValidationErrorMo23562J = loginByEmailAgainFragment.mo23562J();
        int i11 = passwordValidationErrorMo23562J == null ? -1 : C5885b.f20093a[passwordValidationErrorMo23562J.ordinal()];
        if (i11 != -1) {
            C5674c0 c5674c0 = null;
            if (i11 == 1) {
                SlidingHintAerInput slidingHintAerInput = loginByEmailAgainFragment.m23781L5().f59251l;
                C5674c0 c5674c02 = loginByEmailAgainFragment.layout;
                if (c5674c02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                } else {
                    c5674c0 = c5674c02;
                }
                slidingHintAerInput.setError(c5674c0.m22893d());
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                SlidingHintAerInput slidingHintAerInput2 = loginByEmailAgainFragment.m23781L5().f59251l;
                C5674c0 c5674c03 = loginByEmailAgainFragment.layout;
                if (c5674c03 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                } else {
                    c5674c0 = c5674c03;
                }
                slidingHintAerInput2.setError(c5674c0.m22896g());
            }
        } else {
            loginByEmailAgainFragment.m23781L5().f59251l.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Z5 */
    public static final Unit m23763Z5(LoginByEmailAgainFragment loginByEmailAgainFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginByEmailAgainFragment.m23781L5().f59253n.m17335j(loginByEmailAgainFragment.mo23787k());
        return Unit.INSTANCE;
    }

    /* renamed from: a6 */
    public static final Unit m23764a6(LoginByEmailAgainFragment loginByEmailAgainFragment, InterfaceC5920l0.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC5920l0.a.c) {
            loginByEmailAgainFragment.m23781L5().f59250k.setVisibility(8);
            loginByEmailAgainFragment.m23781L5().f59249j.setVisibility(8);
            loginByEmailAgainFragment.m23781L5().f59248i.setVisibility(0);
        } else if (state instanceof InterfaceC5920l0.a.b) {
            loginByEmailAgainFragment.m23781L5().f59250k.setVisibility(0);
            loginByEmailAgainFragment.m23781L5().f59249j.setVisibility(8);
            loginByEmailAgainFragment.m23781L5().f59248i.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC5920l0.a.C23643a)) {
                throw new NoWhenBranchMatchedException();
            }
            loginByEmailAgainFragment.m23781L5().f59250k.setVisibility(8);
            loginByEmailAgainFragment.m23781L5().f59249j.setVisibility(0);
            loginByEmailAgainFragment.m23781L5().f59248i.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: b6 */
    public static final C2169q0.b m23765b6(LoginByEmailAgainFragment loginByEmailAgainFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginByEmailAgainFragment.m9613p4();
        Intrinsics.checkNotNull(fragmentActivityM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        return new C5936t0((LoginActivity) fragmentActivityM9613p4, new C5899b());
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: B, reason: from getter */
    public Function1 getDisplayPassword() {
        return this.displayPassword;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: B1 */
    public void mo23560B1(PasswordValidationError passwordValidationError) {
        this.passwordError.setValue(this, f20076j1[2], passwordValidationError);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: F, reason: from getter */
    public Function0 getDisplayAccountBlocked() {
        return this.displayAccountBlocked;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: J */
    public PasswordValidationError mo23562J() {
        return (PasswordValidationError) this.passwordError.getValue(this, f20076j1[2]);
    }

    /* renamed from: L5 */
    public final C20206e m23781L5() {
        C20206e c20206e = this._binding;
        Intrinsics.checkNotNull(c20206e);
        return c20206e;
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        this._binding = C20206e.m64710a(view);
        m23781L5().f59249j.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByEmailAgainFragment.m23761X5(this.f20160a, view2);
            }
        });
    }

    /* renamed from: M5, reason: from getter */
    public LoginFlow getFlow() {
        return this.flow;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5956e
    /* renamed from: N5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public LoginByEmailAgainViewModel mo23788k5() {
        return (LoginByEmailAgainViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: Y */
    public C5881a mo23563Y() {
        return (C5881a) this.accountBusinessError.getValue(this, f20076j1[3]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: c0 */
    public void mo23785c0(InterfaceC5920l0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f20076j1[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: f */
    public void mo23786f(String str) {
        this.portraitUrl.setValue(this, f20076j1[1], str);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    public InterfaceC5920l0.a getScreenState() {
        return (InterfaceC5920l0.a) this.screenState.getValue(this, f20076j1[0]);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        String string;
        super.mo9592i3(savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("email_key")) == null) {
            string = "";
        }
        Bundle bundleM9588h22 = m9588h2();
        this.firstName = bundleM9588h22 != null ? bundleM9588h22.getString("first_name_key") : null;
        Bundle bundleM9588h23 = m9588h2();
        mo21600c5().m23850G0(string, this.firstName, bundleM9588h23 != null ? bundleM9588h23.getString("portrait_url_key") : null);
        m23752O5();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: j, reason: from getter */
    public Function0 getDisplayUndefinedError() {
        return this.displayUndefinedError;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: k */
    public String mo23787k() {
        return (String) this.portraitUrl.getValue(this, f20076j1[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: o, reason: from getter */
    public Function0 getDisplayNoNetworkError() {
        return this.displayNoNetworkError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f20076j1[4])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: s0 */
    public void mo23567s0(C5881a c5881a) {
        this.accountBusinessError.setValue(this, f20076j1[3], c5881a);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f20076j1[4], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
        this._binding = null;
    }
}
