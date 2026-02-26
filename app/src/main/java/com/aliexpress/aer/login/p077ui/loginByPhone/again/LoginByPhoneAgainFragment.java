package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.res.AbstractC1576a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.loginByPhone.AbstractC6143b;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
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
import p493pi.C20209g;
import p777yc.AbstractC23179a;
import p777yc.AbstractC23181c;
import p818zj.C23423c;
import summer.C21609c;
import summer.DidSetNotNull;

@Metadata(m57990d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R+\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020(8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R&\u00106\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0005018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R+\u0010=\u001a\u0002072\u0006\u0010)\u001a\u0002078V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R/\u0010D\u001a\u0004\u0018\u00010$2\b\u0010)\u001a\u0004\u0018\u00010$8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR \u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050E8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR(\u0010M\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0004\u0012\u00020\u0005018\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\bL\u00105R\u0014\u0010P\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006R"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainFragment;", "Lcom/aliexpress/aer/login/ui/loginByPhone/b;", "Lcom/aliexpress/aer/login/ui/loginByPhone/again/a0;", "<init>", "()V", "", "B5", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lpi/g;", "R0", "Lpi/g;", "_binding", "Lcom/aliexpress/aer/login/data/models/LoginFlow;", "S0", "Lcom/aliexpress/aer/login/data/models/LoginFlow;", "z5", "()Lcom/aliexpress/aer/login/data/models/LoginFlow;", "flow", "Lcom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainViewModel;", "T0", "Lkotlin/Lazy;", "A5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainViewModel;", "viewModel", "Lcom/aliexpress/aer/login/data/repositories/c0;", "U0", "Lcom/aliexpress/aer/login/data/repositories/c0;", "layout", "", "V0", "Ljava/lang/String;", "firstName", "Lcom/aliexpress/aer/login/ui/loginByPhone/again/a0$a;", "<set-?>", "W0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/loginByPhone/again/a0$a;", "R", "(Lcom/aliexpress/aer/login/ui/loginByPhone/again/a0$a;)V", "screenState", "Lkotlin/Function1;", "X0", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "applyLayout", "", "Y0", "p", "()Z", "setLoading", "(Z)V", "isLoading", "Z0", "Lsummer/DidSetNotNull;", "k", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "portraitUrl", "Lkotlin/Function0;", "a1", "Lkotlin/jvm/functions/Function0;", "m", "()Lkotlin/jvm/functions/Function0;", "displayNetworkError", "b1", "w0", "displayError", "y5", "()Lpi/g;", "binding", "c1", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginByPhoneAgainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByPhoneAgainFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,172:1\n106#2,15:173\n262#3,2:188\n*S KotlinDebug\n*F\n+ 1 LoginByPhoneAgainFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainFragment\n*L\n27#1:173,15\n142#1:188,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByPhoneAgainFragment extends AbstractC6143b implements InterfaceC6109a0 {

    /* renamed from: R0, reason: from kotlin metadata */
    public C20209g _binding;

    /* renamed from: S0, reason: from kotlin metadata */
    public final LoginFlow flow;

    /* renamed from: T0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: U0, reason: from kotlin metadata */
    public C5674c0 layout;

    /* renamed from: V0, reason: from kotlin metadata */
    public String firstName;

    /* renamed from: W0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: X0, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final DidSetNotNull portraitUrl;

    /* renamed from: a1, reason: from kotlin metadata */
    public final Function0 displayNetworkError;

    /* renamed from: b1, reason: from kotlin metadata */
    public final Function1 displayError;

    /* renamed from: d1 */
    public static final /* synthetic */ KProperty[] f20456d1 = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneAgainFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneAgainFragment.class, "isLoading", "isLoading()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneAgainFragment.class, "portraitUrl", "getPortraitUrl()Ljava/lang/String;", 0))};

    /* renamed from: c1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginByPhoneAgainFragment m24269a(String str, String str2, String str3, String str4, String analyticsPage) {
            Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
            LoginByPhoneAgainFragment loginByPhoneAgainFragment = new LoginByPhoneAgainFragment();
            Bundle bundle = new Bundle();
            bundle.putString("country_number_key", str);
            bundle.putString("phone_number_key", str2);
            bundle.putString("first_name_key", str3);
            bundle.putString("portrait_url_key", str4);
            bundle.putString("analytics_page_key", analyticsPage);
            loginByPhoneAgainFragment.m9642z4(bundle);
            return loginByPhoneAgainFragment;
        }

        public Companion() {
        }
    }

    public LoginByPhoneAgainFragment() {
        super(AbstractC23181c.f69009j);
        this.flow = LoginFlow.Call.f19314b;
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneAgainFragment.m24244K5();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginByPhoneAgainViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFragment$special$$inlined$viewModels$default$4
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
        AbstractC5307e.a aVar = AbstractC5307e.f18371M0;
        this.screenState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainFragment.m24243J5(this.f20510a, (InterfaceC6109a0.a) obj);
            }
        });
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainFragment.m24257v5(this.f20511a, (C5674c0) obj);
            }
        };
        this.isLoading = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainFragment.m24240G5(this.f20513a, ((Boolean) obj).booleanValue());
            }
        });
        this.portraitUrl = aVar.m21602b(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainFragment.m24242I5(this.f20514a, (String) obj);
            }
        });
        this.displayNetworkError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneAgainFragment.m24259x5(this.f20515a);
            }
        };
        this.displayError = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainFragment.m24258w5(this.f20516a, (String) obj);
            }
        };
    }

    /* renamed from: B5 */
    private final void m24235B5() {
        RoundImageView roundImageView = m24267y5().f59291k;
        Resources resourcesM9520G2 = m9520G2();
        int i11 = AbstractC23179a.f68851n;
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        roundImageView.setErrorDrawable(AbstractC1576a.m7004f(resourcesM9520G2, i11, fragmentActivityM9576d2 != null ? fragmentActivityM9576d2.getTheme() : null));
        m24267y5().f59285e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByPhoneAgainFragment.m24236C5(this.f20517a, view);
            }
        });
        m24267y5().f59284d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByPhoneAgainFragment.m24238E5(this.f20518a, view);
            }
        });
        AerLinkButton aerLinkButton = m24267y5().f59282b;
        Intrinsics.checkNotNull(aerLinkButton);
        aerLinkButton.setVisibility(0);
        aerLinkButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginByPhoneAgainFragment.m24239F5(this.f20508a, view);
            }
        });
    }

    /* renamed from: C5 */
    public static final void m24236C5(final LoginByPhoneAgainFragment loginByPhoneAgainFragment, View view) {
        OneTimePassword.f19836a.m23319j(loginByPhoneAgainFragment, new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneAgainFragment.m24237D5(this.f20509a);
            }
        });
    }

    /* renamed from: D5 */
    public static final Unit m24237D5(LoginByPhoneAgainFragment loginByPhoneAgainFragment) {
        loginByPhoneAgainFragment.mo23788k5().m24328L0();
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final void m24238E5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, View view) {
        loginByPhoneAgainFragment.mo23788k5().m24327J0(loginByPhoneAgainFragment.getFlow());
    }

    /* renamed from: F5 */
    public static final void m24239F5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, View view) {
        loginByPhoneAgainFragment.mo23788k5().m24326H0();
    }

    /* renamed from: G5 */
    public static final Unit m24240G5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, boolean z11) {
        if (loginByPhoneAgainFragment.mo19547p()) {
            loginByPhoneAgainFragment.m24267y5().f59285e.m22457l();
        } else {
            loginByPhoneAgainFragment.m24267y5().f59285e.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final void m24241H5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, View view) {
        loginByPhoneAgainFragment.mo23788k5().m24329M0();
    }

    /* renamed from: I5 */
    public static final Unit m24242I5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, String portraitUrl) {
        Intrinsics.checkNotNullParameter(portraitUrl, "portraitUrl");
        loginByPhoneAgainFragment.m24267y5().f59291k.m17335j(portraitUrl);
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final Unit m24243J5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, InterfaceC6109a0.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC6109a0.a.c) {
            loginByPhoneAgainFragment.m24267y5().f59288h.setVisibility(8);
            loginByPhoneAgainFragment.m24267y5().f59287g.setVisibility(8);
            loginByPhoneAgainFragment.m24267y5().f59286f.setVisibility(0);
        } else if (state instanceof InterfaceC6109a0.a.b) {
            loginByPhoneAgainFragment.m24267y5().f59288h.setVisibility(0);
            loginByPhoneAgainFragment.m24267y5().f59287g.setVisibility(8);
            loginByPhoneAgainFragment.m24267y5().f59286f.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC6109a0.a.C23647a)) {
                throw new NoWhenBranchMatchedException();
            }
            loginByPhoneAgainFragment.m24267y5().f59288h.setVisibility(8);
            loginByPhoneAgainFragment.m24267y5().f59287g.setVisibility(0);
            loginByPhoneAgainFragment.m24267y5().f59286f.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final C2169q0.b m24244K5() {
        return new C6125i0(new C6110b());
    }

    /* renamed from: v5 */
    public static final Unit m24257v5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginByPhoneAgainFragment.layout = it;
        C20209g c20209gM24267y5 = loginByPhoneAgainFragment.m24267y5();
        c20209gM24267y5.f59283c.setText(it.m22904o());
        c20209gM24267y5.f59289i.setText(it.m22901l());
        c20209gM24267y5.f59285e.setText(it.m22892c());
        c20209gM24267y5.f59282b.setText(it.m22891b());
        c20209gM24267y5.f59284d.setText(it.m22890a());
        return Unit.INSTANCE;
    }

    /* renamed from: w5 */
    public static final Unit m24258w5(LoginByPhoneAgainFragment loginByPhoneAgainFragment, String str) {
        if (str == null || str.length() == 0) {
            AbstractC6074r.m24172c(loginByPhoneAgainFragment);
        } else {
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = loginByPhoneAgainFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: x5 */
    public static final Unit m24259x5(LoginByPhoneAgainFragment loginByPhoneAgainFragment) {
        AbstractC6074r.m24171b(loginByPhoneAgainFragment);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e
    /* renamed from: A5, reason: merged with bridge method [inline-methods] */
    public LoginByPhoneAgainViewModel mo23788k5() {
        return (LoginByPhoneAgainViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        OneTimePassword.f19836a.m23318h(this);
        this._binding = C20209g.m64716a(view);
        m24267y5().f59287g.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByPhoneAgainFragment.m24241H5(this.f20507a, view2);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: R */
    public void mo24261R(InterfaceC6109a0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f20456d1[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: f */
    public void mo24263f(String str) {
        this.portraitUrl.setValue(this, f20456d1[2], str);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    public InterfaceC6109a0.a getScreenState() {
        return (InterfaceC6109a0.a) this.screenState.getValue(this, f20456d1[0]);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        String string;
        String string2;
        super.mo9592i3(savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        String str = "";
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("country_number_key")) == null) {
            string = "";
        }
        Bundle bundleM9588h22 = m9588h2();
        if (bundleM9588h22 != null && (string2 = bundleM9588h22.getString("phone_number_key")) != null) {
            str = string2;
        }
        Bundle bundleM9588h23 = m9588h2();
        this.firstName = bundleM9588h23 != null ? bundleM9588h23.getString("first_name_key") : null;
        Bundle bundleM9588h24 = m9588h2();
        mo23788k5().m24324E0(string, str, this.firstName, bundleM9588h24 != null ? bundleM9588h24.getString("portrait_url_key") : null);
        m24235B5();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: k */
    public String mo24264k() {
        return (String) this.portraitUrl.getValue(this, f20456d1[2]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: m, reason: from getter */
    public Function0 getDisplayNetworkError() {
        return this.displayNetworkError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f20456d1[1])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f20456d1[1], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this._binding = null;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: w0, reason: from getter */
    public Function1 getDisplayError() {
        return this.displayError;
    }

    /* renamed from: y5 */
    public final C20209g m24267y5() {
        C20209g c20209g = this._binding;
        Intrinsics.checkNotNull(c20209g);
        return c20209g;
    }

    /* renamed from: z5, reason: from getter */
    public LoginFlow getFlow() {
        return this.flow;
    }
}
