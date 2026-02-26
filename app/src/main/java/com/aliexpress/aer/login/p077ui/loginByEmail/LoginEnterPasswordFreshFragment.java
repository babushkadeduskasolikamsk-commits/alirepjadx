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
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC0472t;
import androidx.view.AbstractC2180w;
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
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordUiState;
import com.aliexpress.aer.login.tools.dto.Credential;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import p040bl.InterfaceC3425n;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20220r;
import p777yc.AbstractC23181c;
import sk.C21573a;
import sk.InterfaceC21574b;

@Metadata(m57990d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001SB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b6\u00107R\u001b\u0010;\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b:\u0010\bR\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010E\u001a\u00020@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010K\u001a\u00020F8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR \u0010Q\u001a\b\u0012\u0004\u0012\u00020F0L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006T"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lsk/b;", "Lbl/n;", "<init>", "()V", "", "s", "()Z", "Landroid/content/Context;", "context", "", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "u5", "Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordUiState;", "uiState", "t5", "(Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordUiState;)V", "Lll/i;", "A0", "Lll/i;", "A5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshViewModel;", "B0", "Lkotlin/Lazy;", "z5", "()Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshViewModel;", "viewModel", "Lpi/r;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "w5", "()Lpi/r;", "binding", "Lik/b;", "D0", "y5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/tools/dto/Credential$Email;", "E0", "x5", "()Lcom/aliexpress/aer/login/tools/dto/Credential$Email;", "email", "F0", "B5", "isIdentify", "Lcom/aliexpress/aer/login/ui/loginByEmail/x;", "G0", "Lcom/aliexpress/aer/login/ui/loginByEmail/x;", "loginEnterPasswordAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "H0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "I0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Landroidx/activity/result/d;", "J0", "Landroidx/activity/result/d;", "H", "()Landroidx/activity/result/d;", "launcher", "K0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginEnterPasswordFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginEnterPasswordFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,217:1\n106#2,15:218\n68#3,3:233\n58#4,23:236\n93#4,3:259\n*S KotlinDebug\n*F\n+ 1 LoginEnterPasswordFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshFragment\n*L\n43#1:218,15\n45#1:233,3\n77#1:236,23\n77#1:259,3\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginEnterPasswordFreshFragment extends AbstractC4774e implements InterfaceC21574b, InterfaceC3425n {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy email;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy isIdentify;

    /* renamed from: G0, reason: from kotlin metadata */
    public final C6088x loginEnterPasswordAnalytics;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: I0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: J0, reason: from kotlin metadata */
    public final AbstractC0467d launcher;

    /* renamed from: L0 */
    public static final /* synthetic */ KProperty[] f20022L0 = {Reflection.property1(new PropertyReference1Impl(LoginEnterPasswordFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginEnterPasswordFreshFragmentBinding;", 0))};

    /* renamed from: K0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginEnterPasswordFreshFragment m23657a(Credential.Email email, boolean z11) {
            Intrinsics.checkNotNullParameter(email, "email");
            LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment = new LoginEnterPasswordFreshFragment();
            loginEnterPasswordFreshFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("EMAIL", email), TuplesKt.m57998to("IDENTIFY", Boolean.valueOf(z11))));
            return loginEnterPasswordFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$b */
    public /* synthetic */ class C5873b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20033a;

        static {
            int[] iArr = new int[LoginEnterPasswordUiState.ScreenState.values().length];
            try {
                iArr[LoginEnterPasswordUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginEnterPasswordUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginEnterPasswordUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20033a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$c */
    public static final class C5874c extends AbstractC0472t {
        public C5874c() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            LoginEnterPasswordFreshFragment.this.m23656z5().m23683o();
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$d */
    public static final class C5876d implements TextWatcher {
        public C5876d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            LoginEnterPasswordFreshViewModel loginEnterPasswordFreshViewModelM23656z5 = LoginEnterPasswordFreshFragment.this.m23656z5();
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            loginEnterPasswordFreshViewModelM23656z5.m23684o0(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public LoginEnterPasswordFreshFragment() {
        super(AbstractC23181c.f69020u);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.q0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginEnterPasswordFreshFragment.m23637J5(this.f20411a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginEnterPasswordFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginEnterPasswordFreshFragment, C20220r>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20220r invoke(@NotNull LoginEnterPasswordFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20220r.m64738a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginEnterPasswordFreshFragment.m23632E5(this.f20412a);
            }
        });
        this.email = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginEnterPasswordFreshFragment.m23649v5(this.f20413a);
            }
        });
        this.isIdentify = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LoginEnterPasswordFreshFragment.m23630C5(this.f20419a));
            }
        });
        C6088x c6088x = new C6088x();
        this.loginEnterPasswordAnalytics = c6088x;
        this.analytics = new C4777h(c6088x.m24183e());
        this.localTrackerPageName = c6088x.m24183e();
        AbstractC0467d abstractC0467dMo1131M0 = mo1131M0(new C21573a(), new InterfaceC0464a() { // from class: com.aliexpress.aer.login.ui.loginByEmail.u0
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                LoginEnterPasswordFreshFragment.m23631D5(this.f20420a, (String) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.launcher = abstractC0467dMo1131M0;
    }

    /* renamed from: B5 */
    private final boolean m23629B5() {
        return ((Boolean) this.isIdentify.getValue()).booleanValue();
    }

    /* renamed from: C5 */
    public static final boolean m23630C5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment) {
        return loginEnterPasswordFreshFragment.m9616q4().getBoolean("IDENTIFY");
    }

    /* renamed from: D5 */
    public static final void m23631D5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment, String str) {
        if (str != null) {
            loginEnterPasswordFreshFragment.m23656z5().m23681l0(str);
        }
    }

    /* renamed from: E5 */
    public static final FragmentActivity m23632E5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginEnterPasswordFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: F5 */
    public static final void m23633F5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment, View view) {
        loginEnterPasswordFreshFragment.m23656z5().m23680k0();
    }

    /* renamed from: G5 */
    public static final void m23634G5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment, View view) {
        loginEnterPasswordFreshFragment.m23656z5().m23682n0();
    }

    /* renamed from: H5 */
    public static final void m23635H5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment, View view) {
        loginEnterPasswordFreshFragment.m23656z5().m23685p0();
    }

    /* renamed from: I5 */
    public static final void m23636I5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment, View view) {
        loginEnterPasswordFreshFragment.m23656z5().m23683o();
    }

    /* renamed from: J5 */
    public static final C2169q0.b m23637J5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment) {
        return loginEnterPasswordFreshFragment.m23652A5();
    }

    /* renamed from: v5 */
    public static final Credential.Email m23649v5(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment) {
        Parcelable parcelable = loginEnterPasswordFreshFragment.m9616q4().getParcelable("EMAIL");
        Intrinsics.checkNotNull(parcelable);
        return (Credential.Email) parcelable;
    }

    /* renamed from: x5 */
    private final Credential.Email m23650x5() {
        return (Credential.Email) this.email.getValue();
    }

    /* renamed from: y5 */
    private final C15407b m23651y5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: A5 */
    public final C18951i m23652A5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        AbstractC15417a.m53525a(this);
    }

    @Override // sk.InterfaceC21574b
    /* renamed from: H, reason: from getter */
    public AbstractC0467d getLauncher() {
        return this.launcher;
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
        m23656z5().m23679i0(m23650x5().getAddress(), m23629B5());
        C20220r c20220rM23655w5 = m23655w5();
        c20220rM23655w5.f59407h.getEditText().addTextChangedListener(new C5876d());
        c20220rM23655w5.f59401b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFreshFragment.m23633F5(this.f20421a, view2);
            }
        });
        c20220rM23655w5.f59409j.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFreshFragment.m23634G5(this.f20426a, view2);
            }
        });
        if (m23650x5().getPassword().length() > 0) {
            m23655w5().f59407h.setText(m23650x5().getPassword());
        }
        c20220rM23655w5.f59402c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFreshFragment.m23635H5(this.f20428a, view2);
            }
        });
        c20220rM23655w5.f59406g.setLeftButtonOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginEnterPasswordFreshFragment.m23636I5(this.f20430a, view2);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = m9613p4().mo1132N0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178vM9551T2, new C5874c());
        m23654u5();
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
        AbstractC15151a.m52886a().mo52887a().mo52923p(this);
    }

    @Override // p040bl.InterfaceC3425n
    /* renamed from: s */
    public boolean mo15284s() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012e  */
    /* renamed from: t5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m23653t5(com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordUiState r9) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshFragment.m23653t5(com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState):void");
    }

    /* renamed from: u5 */
    public final void m23654u5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new LoginEnterPasswordFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: w5 */
    public final C20220r m23655w5() {
        return (C20220r) this.binding.getValue(this, f20022L0[0]);
    }

    /* renamed from: z5 */
    public final LoginEnterPasswordFreshViewModel m23656z5() {
        return (LoginEnterPasswordFreshViewModel) this.viewModel.getValue();
    }
}
