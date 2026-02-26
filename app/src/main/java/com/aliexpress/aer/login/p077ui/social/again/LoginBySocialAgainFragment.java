package com.aliexpress.aer.login.p077ui.social.again;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.core.content.res.AbstractC1576a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.AbstractC5821i;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.social.AbstractC6768o;
import com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import hk.AbstractC15151a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20218p;
import p777yc.AbstractC23179a;
import p777yc.AbstractC23181c;
import p802z2.AbstractC23300b;
import summer.C21609c;
import summer.DidSetNotNull;

@Metadata(m57990d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 b2\u00020\u00012\u00020\u0002:\u0001KB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010,\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u0005098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R+\u0010G\u001a\u00020?2\u0006\u0010@\u001a\u00020?8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR&\u0010M\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR6\u0010T\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0006\u0012\u0004\u0018\u000105\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020\u00050N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR/\u0010[\u001a\u0004\u0018\u0001052\b\u0010@\u001a\u0004\u0018\u0001058V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR+\u0010a\u001a\u00020O2\u0006\u0010@\u001a\u00020O8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u0010B\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006c"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFragment;", "Lcom/aliexpress/aer/login/ui/i;", "Lcom/aliexpress/aer/login/ui/social/again/d0;", "<init>", "()V", "", "B5", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lll/i;", "R0", "Lll/i;", "A5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainViewModel;", "S0", "Lkotlin/Lazy;", "z5", "()Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainViewModel;", "viewModel", "Lpi/p;", "T0", "Lby/kirich1409/viewbindingdelegate/f;", "x5", "()Lpi/p;", "binding", "Lcom/aliexpress/aer/login/data/models/LoginFlow;", "U0", "Lcom/aliexpress/aer/login/data/models/LoginFlow;", "y5", "()Lcom/aliexpress/aer/login/data/models/LoginFlow;", "flow", "Lcom/aliexpress/aer/login/data/repositories/c0;", "V0", "Lcom/aliexpress/aer/login/data/repositories/c0;", "layout", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "W0", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "socialLoginMethod", "", "X0", "Ljava/lang/String;", "firstName", "Lkotlin/Function0;", "Y0", "Lkotlin/jvm/functions/Function0;", "m", "()Lkotlin/jvm/functions/Function0;", "displayNetworkError", "Lcom/aliexpress/aer/login/ui/social/again/d0$a;", "<set-?>", "Z0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/social/again/d0$a;", "O0", "(Lcom/aliexpress/aer/login/ui/social/again/d0$a;)V", "screenState", "Lkotlin/Function1;", "a1", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "applyLayout", "Lkotlin/Function3;", "", "b1", "Lkotlin/jvm/functions/Function3;", "K0", "()Lkotlin/jvm/functions/Function3;", "executeLoginBySocial", "c1", "Lsummer/DidSetNotNull;", "k", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "portraitUrl", "d1", "p", "()Z", "setLoading", "(Z)V", "isLoading", "e1", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginBySocialAgainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginBySocialAgainFragment.kt\ncom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,180:1\n106#2,15:181\n68#3,3:196\n262#4,2:199\n*S KotlinDebug\n*F\n+ 1 LoginBySocialAgainFragment.kt\ncom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainFragment\n*L\n34#1:181,15\n36#1:196,3\n154#1:199,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginBySocialAgainFragment extends AbstractC5821i implements InterfaceC6721d0 {

    /* renamed from: R0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: S0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: T0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: U0, reason: from kotlin metadata */
    public final LoginFlow flow;

    /* renamed from: V0, reason: from kotlin metadata */
    public C5674c0 layout;

    /* renamed from: W0, reason: from kotlin metadata */
    public LoginMethod.Social socialLoginMethod;

    /* renamed from: X0, reason: from kotlin metadata */
    public String firstName;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final Function0 displayNetworkError;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: a1, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: b1, reason: from kotlin metadata */
    public final Function3 executeLoginBySocial;

    /* renamed from: c1, reason: from kotlin metadata */
    public final DidSetNotNull portraitUrl;

    /* renamed from: d1, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: f1 */
    public static final /* synthetic */ KProperty[] f21469f1 = {Reflection.property1(new PropertyReference1Impl(LoginBySocialAgainFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginBySocialAgainFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginBySocialAgainFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginBySocialAgainFragment.class, "portraitUrl", "getPortraitUrl()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginBySocialAgainFragment.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: e1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginBySocialAgainFragment m25862a(LoginMethod.Social socialLoginMethod, String str, String str2, String analyticsPage) {
            Intrinsics.checkNotNullParameter(socialLoginMethod, "socialLoginMethod");
            Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
            LoginBySocialAgainFragment loginBySocialAgainFragment = new LoginBySocialAgainFragment();
            Bundle bundle = new Bundle();
            bundle.putString("social_login_method_key", AbstractC5773e.m23273d(socialLoginMethod));
            bundle.putString("first_name_key", str);
            bundle.putString("portrait_url_key", str2);
            bundle.putString("analytics_page_key", analyticsPage);
            loginBySocialAgainFragment.m9642z4(bundle);
            return loginBySocialAgainFragment;
        }

        public Companion() {
        }
    }

    public LoginBySocialAgainFragment() {
        super(AbstractC23181c.f69018s);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.social.again.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginBySocialAgainFragment.m25838J5(this.f21544a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginBySocialAgainViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginBySocialAgainFragment, C20218p>() { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20218p invoke(@NotNull LoginBySocialAgainFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20218p.m64734a(fragment.m9628u4());
            }
        });
        this.flow = LoginFlow.Social.f19320b;
        this.displayNetworkError = new Function0() { // from class: com.aliexpress.aer.login.ui.social.again.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginBySocialAgainFragment.m25851v5(this.f21546a);
            }
        };
        AbstractC5307e.a aVar = AbstractC5307e.f18371M0;
        this.screenState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFragment.m25837I5(this.f21547a, (InterfaceC6721d0.a) obj);
            }
        });
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFragment.m25850u5(this.f21548a, (C5674c0) obj);
            }
        };
        this.executeLoginBySocial = new Function3() { // from class: com.aliexpress.aer.login.ui.social.again.l
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return LoginBySocialAgainFragment.m25852w5(this.f21549a, (LoginMethod.Social) obj, (String) obj2, ((Boolean) obj3).booleanValue());
            }
        };
        this.portraitUrl = aVar.m21602b(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFragment.m25836H5(this.f21550a, (String) obj);
            }
        });
        this.isLoading = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFragment.m25834F5(this.f21551a, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: B5 */
    private final void m25830B5() {
        m25859x5().f59382e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginBySocialAgainFragment.m25831C5(this.f21534a, view);
            }
        });
        m25859x5().f59381d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginBySocialAgainFragment.m25832D5(this.f21539a, view);
            }
        });
        AerLinkButton aerLinkButton = m25859x5().f59379b;
        Intrinsics.checkNotNull(aerLinkButton);
        aerLinkButton.setVisibility(0);
        aerLinkButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginBySocialAgainFragment.m25833E5(this.f21543a, view);
            }
        });
        m25859x5().f59387j.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: C5 */
    public static final void m25831C5(LoginBySocialAgainFragment loginBySocialAgainFragment, View view) {
        loginBySocialAgainFragment.mo21600c5().m25939t0();
    }

    /* renamed from: D5 */
    public static final void m25832D5(LoginBySocialAgainFragment loginBySocialAgainFragment, View view) {
        loginBySocialAgainFragment.mo21600c5().m25938q0(loginBySocialAgainFragment.getFlow());
    }

    /* renamed from: E5 */
    public static final void m25833E5(LoginBySocialAgainFragment loginBySocialAgainFragment, View view) {
        loginBySocialAgainFragment.mo21600c5().m25937o0();
    }

    /* renamed from: F5 */
    public static final Unit m25834F5(LoginBySocialAgainFragment loginBySocialAgainFragment, boolean z11) {
        if (loginBySocialAgainFragment.mo19547p()) {
            loginBySocialAgainFragment.m25859x5().f59382e.m22457l();
        } else {
            loginBySocialAgainFragment.m25859x5().f59382e.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final void m25835G5(LoginBySocialAgainFragment loginBySocialAgainFragment, View view) {
        loginBySocialAgainFragment.mo21600c5().m25940w0();
    }

    /* renamed from: H5 */
    public static final Unit m25836H5(LoginBySocialAgainFragment loginBySocialAgainFragment, String portraitUrl) {
        Intrinsics.checkNotNullParameter(portraitUrl, "portraitUrl");
        loginBySocialAgainFragment.m25859x5().f59390m.m17335j(portraitUrl);
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m25837I5(LoginBySocialAgainFragment loginBySocialAgainFragment, InterfaceC6721d0.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC6721d0.a.c) {
            loginBySocialAgainFragment.m25859x5().f59385h.setVisibility(8);
            loginBySocialAgainFragment.m25859x5().f59384g.setVisibility(8);
            loginBySocialAgainFragment.m25859x5().f59383f.setVisibility(0);
        } else if (state instanceof InterfaceC6721d0.a.b) {
            loginBySocialAgainFragment.m25859x5().f59385h.setVisibility(0);
            loginBySocialAgainFragment.m25859x5().f59384g.setVisibility(8);
            loginBySocialAgainFragment.m25859x5().f59383f.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC6721d0.a.C23654a)) {
                throw new NoWhenBranchMatchedException();
            }
            loginBySocialAgainFragment.m25859x5().f59385h.setVisibility(8);
            loginBySocialAgainFragment.m25859x5().f59384g.setVisibility(0);
            loginBySocialAgainFragment.m25859x5().f59383f.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final C2169q0.b m25838J5(LoginBySocialAgainFragment loginBySocialAgainFragment) {
        return loginBySocialAgainFragment.m25853A5();
    }

    /* renamed from: u5 */
    public static final Unit m25850u5(LoginBySocialAgainFragment loginBySocialAgainFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginBySocialAgainFragment.layout = it;
        C20218p c20218pM25859x5 = loginBySocialAgainFragment.m25859x5();
        c20218pM25859x5.f59380c.setText(it.m22904o());
        c20218pM25859x5.f59382e.setText(it.m22892c());
        loginBySocialAgainFragment.m25859x5().f59387j.setText(AbstractC23300b.m73718a(it.m22899j(), 63));
        c20218pM25859x5.f59379b.setText(it.m22891b());
        c20218pM25859x5.f59381d.setText(it.m22890a());
        return Unit.INSTANCE;
    }

    /* renamed from: v5 */
    public static final Unit m25851v5(LoginBySocialAgainFragment loginBySocialAgainFragment) {
        AbstractC6074r.m24171b(loginBySocialAgainFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: w5 */
    public static final Unit m25852w5(LoginBySocialAgainFragment loginBySocialAgainFragment, LoginMethod.Social social, String str, boolean z11) {
        ProcessStateRequestBody.ProcessType processType = ProcessStateRequestBody.ProcessType.RELOGIN_BY_SNS;
        if (social == null) {
            social = LoginMethod.Social.C5748Vk.f19761a;
        }
        LoginBySocialAgainViewModel loginBySocialAgainViewModelMo21600c5 = loginBySocialAgainFragment.mo21600c5();
        FragmentActivity fragmentActivityM9613p4 = loginBySocialAgainFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        AbstractC6768o.m25967a(processType, social, str, z11, loginBySocialAgainViewModelMo21600c5, fragmentActivityM9613p4);
        return Unit.INSTANCE;
    }

    /* renamed from: A5 */
    public final C18951i m25853A5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6764k
    /* renamed from: K0, reason: from getter */
    public Function3 getExecuteLoginBySocial() {
        return this.executeLoginBySocial;
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        RoundImageView roundImageView = m25859x5().f59390m;
        Resources resourcesM9520G2 = m9520G2();
        int i11 = AbstractC23179a.f68851n;
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        roundImageView.setErrorDrawable(AbstractC1576a.m7004f(resourcesM9520G2, i11, fragmentActivityM9576d2 != null ? fragmentActivityM9576d2.getTheme() : null));
        m25859x5().f59384g.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.social.again.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginBySocialAgainFragment.m25835G5(this.f21538a, view2);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: O0 */
    public void mo25854O0(InterfaceC6721d0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f21469f1[1], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: f */
    public void mo25856f(String str) {
        this.portraitUrl.setValue(this, f21469f1[2], str);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    public InterfaceC6721d0.a getScreenState() {
        return (InterfaceC6721d0.a) this.screenState.getValue(this, f21469f1[1]);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        String string;
        LoginMethod.Social socialM23272c;
        String string2;
        super.mo9592i3(savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("social_login_method_key")) == null || (socialM23272c = AbstractC5773e.m23272c(string)) == null) {
            return;
        }
        this.socialLoginMethod = socialM23272c;
        Bundle bundleM9588h22 = m9588h2();
        this.firstName = bundleM9588h22 != null ? bundleM9588h22.getString("first_name_key") : null;
        Bundle bundleM9588h23 = m9588h2();
        String string3 = bundleM9588h23 != null ? bundleM9588h23.getString("portrait_url_key") : null;
        Bundle bundleM9588h24 = m9588h2();
        if (bundleM9588h24 == null || (string2 = bundleM9588h24.getString("analytics_page_key")) == null) {
            string2 = "Relogin";
        }
        String str = string2;
        LoginBySocialAgainViewModel loginBySocialAgainViewModelMo21600c5 = mo21600c5();
        LoginMethod.Social social = this.socialLoginMethod;
        Intrinsics.checkNotNull(social);
        String str2 = this.firstName;
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        loginBySocialAgainViewModelMo21600c5.m25936l0(social, str2, string3, str, contextM9619r4);
        m25830B5();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: k */
    public String mo25857k() {
        return (String) this.portraitUrl.getValue(this, f21469f1[2]);
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52911d(this);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: m, reason: from getter */
    public Function0 getDisplayNetworkError() {
        return this.displayNetworkError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f21469f1[3])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f21469f1[3], Boolean.valueOf(z11));
    }

    /* renamed from: x5 */
    public final C20218p m25859x5() {
        return (C20218p) this.binding.getValue(this, f21469f1[0]);
    }

    /* renamed from: y5, reason: from getter */
    public LoginFlow getFlow() {
        return this.flow;
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e
    /* renamed from: z5, reason: merged with bridge method [inline-methods] */
    public LoginBySocialAgainViewModel mo21600c5() {
        return (LoginBySocialAgainViewModel) this.viewModel.getValue();
    }
}
