package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.C3712f;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import gl.C14921d;
import hk.AbstractC15151a;
import java.util.List;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p301ik.AbstractC15412g;
import p301ik.C15416k;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20228z;
import p517qf.AbstractC20471a;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import p818zj.C23423c;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001hB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R+\u0010C\u001a\u00020;2\u0006\u0010<\u001a\u00020;8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010J\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0004\u0012\u00020\u00050D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR7\u0010Q\u001a\b\u0012\u0004\u0012\u00020E0K2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020E0K8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010>\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PRA\u0010X\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u00050D¢\u0006\f\bS\u0012\b\bT\u0012\u0004\b\b(U\u0012\u0004\u0012\u00020\u00050D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010G\u001a\u0004\bW\u0010IR&\u0010[\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00050D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010G\u001a\u0004\bZ\u0010IR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R/\u0010f\u001a\u0004\u0018\u00010`2\b\u0010<\u001a\u0004\u0018\u00010`8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010>\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR&\u0010i\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00050D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010G\u001a\u0004\bh\u0010I¨\u0006k"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/l0;", "<init>", "()V", "", "N5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lll/i;", "E0", "Lll/i;", "M5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryViewModel;", "F0", "Lkotlin/Lazy;", "L5", "()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryViewModel;", "viewModel", "Lcom/aliexpress/aer/core/analytics/h;", "G0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lpi/z;", "H0", "Lby/kirich1409/viewbindingdelegate/f;", "J5", "()Lpi/z;", "binding", "Lik/k;", "I0", "K5", "()Lik/k;", "navigator", "Lgl/d;", "J0", "Lgl/d;", "emailDomainSuggestionsAdapter", "Lcom/aliexpress/aer/login/data/repositories/c0;", "K0", "Lcom/aliexpress/aer/login/data/repositories/c0;", "layout", "Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/l0$b;", "<set-?>", "L0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/l0$b;", "l0", "(Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/l0$b;)V", "screenState", "Lkotlin/Function1;", "", "M0", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "displayToastError", "", "N0", MtopJSBridge.MtopJSParam.f38572V, "()Ljava/util/List;", "n", "(Ljava/util/List;)V", "emailDomainSuggestions", "Lrk/b;", "Lkotlin/ParameterName;", "name", "command", "O0", "x1", "executePasswordRecoveryNavigation", "P0", "v1", "completeEmail", "Lcl/f;", "Q0", "Lcl/f;", "onKeyboardListener", "Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/l0$a;", "R0", "a0", "()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/l0$a;", "J1", "(Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/l0$a;)V", "emailValidationError", "S0", "a", "applyLayout", "T0", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPasswordRecoveryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordRecoveryFragment.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,201:1\n106#2,15:202\n68#3,3:217\n*S KotlinDebug\n*F\n+ 1 PasswordRecoveryFragment.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFragment\n*L\n34#1:202,15\n38#1:217,3\n*E\n"})
/* loaded from: classes4.dex */
public final class PasswordRecoveryFragment extends AbstractC4830u implements InterfaceC6500l0 {

    /* renamed from: E0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: G0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: H0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: I0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: J0, reason: from kotlin metadata */
    public C14921d emailDomainSuggestionsAdapter;

    /* renamed from: K0, reason: from kotlin metadata */
    public C5674c0 layout;

    /* renamed from: L0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: M0, reason: from kotlin metadata */
    public final Function1 displayToastError;

    /* renamed from: N0, reason: from kotlin metadata */
    public final C21609c emailDomainSuggestions;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Function1 executePasswordRecoveryNavigation;

    /* renamed from: P0, reason: from kotlin metadata */
    public final Function1 completeEmail;

    /* renamed from: Q0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: R0, reason: from kotlin metadata */
    public final C21609c emailValidationError;

    /* renamed from: S0, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: U0 */
    public static final /* synthetic */ KProperty[] f21080U0 = {Reflection.property1(new PropertyReference1Impl(PasswordRecoveryFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/PasswordRecoveryFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(PasswordRecoveryFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(PasswordRecoveryFragment.class, "emailDomainSuggestions", "getEmailDomainSuggestions()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(PasswordRecoveryFragment.class, "emailValidationError", "getEmailValidationError()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryView$EmailValidationError;", 0))};

    /* renamed from: T0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final PasswordRecoveryFragment m25268a(String email) {
            Intrinsics.checkNotNullParameter(email, "email");
            PasswordRecoveryFragment passwordRecoveryFragment = new PasswordRecoveryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("email_key", email);
            passwordRecoveryFragment.m9642z4(bundle);
            return passwordRecoveryFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment$b */
    public static final class C6464b extends AbstractC20471a {
        public C6464b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            PasswordRecoveryFragment.this.mo19403j5().m25351n0(string);
        }
    }

    public PasswordRecoveryFragment() {
        super(AbstractC23181c.f68991E);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFragment.m25240Z5(this.f21142a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(PasswordRecoveryViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment$special$$inlined$viewModels$default$4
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
        this.analytics = new C4777h(PasswordRecoveryAnalyticsImpl.f21580a.getPageName());
        this.binding = AbstractC3468e.m15365a(this, new Function1<PasswordRecoveryFragment, C20228z>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20228z invoke(@NotNull PasswordRecoveryFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20228z.m64754a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53516e(new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFragment.m25237W5(this.f21156a);
            }
        });
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.screenState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25239Y5(this.f21157a, (InterfaceC6500l0.b) obj);
            }
        });
        this.displayToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25223F5(this.f21161a, (String) obj);
            }
        };
        this.emailDomainSuggestions = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25224G5(this.f21167a, (List) obj);
            }
        });
        this.executePasswordRecoveryNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25226I5(this.f21168a, (Function1) obj);
            }
        };
        this.completeEmail = new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25222E5(this.f21171a, (String) obj);
            }
        };
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25238X5(this.f21174a, ((Boolean) obj).booleanValue());
            }
        });
        this.emailValidationError = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25225H5(this.f21175a, (InterfaceC6500l0.a) obj);
            }
        });
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25221D5(this.f21176a, (C5674c0) obj);
            }
        };
    }

    /* renamed from: D5 */
    public static final Unit m25221D5(PasswordRecoveryFragment passwordRecoveryFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        passwordRecoveryFragment.layout = it;
        C20228z c20228zM25257J5 = passwordRecoveryFragment.m25257J5();
        c20228zM25257J5.f59508j.setText(it.m22904o());
        c20228zM25257J5.f59507i.setText(it.m22901l());
        c20228zM25257J5.f59502d.setHint(it.m22897h());
        c20228zM25257J5.f59506h.setText(it.m22892c());
        c20228zM25257J5.f59504f.setText(it.m22898i());
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final Unit m25222E5(PasswordRecoveryFragment passwordRecoveryFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        passwordRecoveryFragment.m25257J5().f59502d.setText(it);
        passwordRecoveryFragment.m25257J5().f59502d.getEditText().setSelection(it.length());
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    public static final Unit m25223F5(PasswordRecoveryFragment passwordRecoveryFragment, String str) {
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = passwordRecoveryFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        if (str == null) {
            str = passwordRecoveryFragment.m9539N2(AbstractC23182d.f69060S);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        c23423c.m74140d(contextM9619r4, str, true);
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final Unit m25224G5(PasswordRecoveryFragment passwordRecoveryFragment, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C14921d c14921d = passwordRecoveryFragment.emailDomainSuggestionsAdapter;
        if (c14921d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emailDomainSuggestionsAdapter");
            c14921d = null;
        }
        c14921d.m12438M(passwordRecoveryFragment.mo25265v());
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final Unit m25225H5(PasswordRecoveryFragment passwordRecoveryFragment, InterfaceC6500l0.a aVar) {
        if (aVar instanceof InterfaceC6500l0.a.C23651a) {
            SlidingHintAerInput slidingHintAerInput = passwordRecoveryFragment.m25257J5().f59502d;
            C5674c0 c5674c0 = passwordRecoveryFragment.layout;
            if (c5674c0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                c5674c0 = null;
            }
            slidingHintAerInput.setError(c5674c0.m22896g());
        } else if (aVar instanceof InterfaceC6500l0.a.b) {
            passwordRecoveryFragment.m25257J5().f59502d.setError(((InterfaceC6500l0.a.b) aVar).m25375a());
        } else {
            if (aVar != null) {
                throw new NoWhenBranchMatchedException();
            }
            passwordRecoveryFragment.m25257J5().f59502d.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m25226I5(PasswordRecoveryFragment passwordRecoveryFragment, Function1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.invoke(passwordRecoveryFragment.m25227K5());
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    private final C15416k m25227K5() {
        return (C15416k) this.navigator.getValue();
    }

    /* renamed from: N5 */
    private final void m25228N5() {
        m25257J5().f59509k.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFragment.m25229O5();
            }
        });
        m25257J5().f59509k.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFragment.m25230P5();
            }
        });
        this.emailDomainSuggestionsAdapter = new C14921d(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFragment.m25231Q5(this.f21145a, (String) obj);
            }
        });
        RecyclerView recyclerView = m25257J5().f59501c;
        C14921d c14921d = this.emailDomainSuggestionsAdapter;
        if (c14921d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emailDomainSuggestionsAdapter");
            c14921d = null;
        }
        recyclerView.setAdapter(c14921d);
        m25257J5().f59502d.getEditText().addTextChangedListener(new C6464b());
        m25257J5().f59502d.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return PasswordRecoveryFragment.m25232R5(view, motionEvent);
            }
        });
        m25257J5().f59506h.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordRecoveryFragment.m25233S5(this.f21148a, view);
            }
        });
        m25257J5().f59504f.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordRecoveryFragment.m25235U5(this.f21149a, view);
            }
        });
        m25257J5().f59503e.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordRecoveryFragment.m25236V5(this.f21150a, view);
            }
        });
        this.onKeyboardListener.m16026b(this);
    }

    /* renamed from: O5 */
    public static final Unit m25229O5() {
        PasswordRecoveryAnalyticsImpl.f21580a.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: P5 */
    public static final Unit m25230P5() {
        PasswordRecoveryAnalyticsImpl.f21580a.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final Unit m25231Q5(PasswordRecoveryFragment passwordRecoveryFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        passwordRecoveryFragment.mo19403j5().m25352o0(it);
        return Unit.INSTANCE;
    }

    /* renamed from: R5 */
    public static final boolean m25232R5(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        PasswordRecoveryAnalyticsImpl.f21580a.m25987f();
        return false;
    }

    /* renamed from: S5 */
    public static final void m25233S5(final PasswordRecoveryFragment passwordRecoveryFragment, View view) {
        OneTimePassword.f19836a.m23319j(passwordRecoveryFragment, new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFragment.m25234T5(this.f21153a);
            }
        });
    }

    /* renamed from: T5 */
    public static final Unit m25234T5(PasswordRecoveryFragment passwordRecoveryFragment) {
        PasswordRecoveryAnalyticsImpl.f21580a.m25989h();
        passwordRecoveryFragment.mo19403j5().m25354r0();
        return Unit.INSTANCE;
    }

    /* renamed from: U5 */
    public static final void m25235U5(PasswordRecoveryFragment passwordRecoveryFragment, View view) {
        passwordRecoveryFragment.mo19403j5().m25353p0();
    }

    /* renamed from: V5 */
    public static final void m25236V5(PasswordRecoveryFragment passwordRecoveryFragment, View view) {
        passwordRecoveryFragment.mo19403j5().m25355s0();
    }

    /* renamed from: W5 */
    public static final FragmentActivity m25237W5(PasswordRecoveryFragment passwordRecoveryFragment) {
        FragmentActivity fragmentActivityM9613p4 = passwordRecoveryFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* renamed from: X5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit m25238X5(com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFragment r1, boolean r2) {
        /*
            pi.z r0 = r1.m25257J5()
            androidx.recyclerview.widget.RecyclerView r0 = r0.f59501c
            if (r2 == 0) goto L2a
            gl.d r2 = r1.emailDomainSuggestionsAdapter
            if (r2 != 0) goto L12
            java.lang.String r2 = "emailDomainSuggestionsAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r2 = 0
        L12:
            int r2 = r2.mo11122g()
            if (r2 <= 0) goto L2a
            pi.z r1 = r1.m25257J5()
            com.aliexpress.aer.kernel.design.input.SlidingHintAerInput r1 = r1.f59502d
            android.widget.EditText r1 = r1.getEditText()
            boolean r1 = r1.isFocused()
            if (r1 == 0) goto L2a
            r1 = 0
            goto L2c
        L2a:
            r1 = 8
        L2c:
            r0.setVisibility(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFragment.m25238X5(com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFragment, boolean):kotlin.Unit");
    }

    /* renamed from: Y5 */
    public static final Unit m25239Y5(PasswordRecoveryFragment passwordRecoveryFragment, InterfaceC6500l0.b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC6500l0.b.c) {
            passwordRecoveryFragment.m25257J5().f59505g.setVisibility(8);
            passwordRecoveryFragment.m25257J5().f59503e.setVisibility(8);
            passwordRecoveryFragment.m25257J5().f59500b.setVisibility(0);
        } else if (state instanceof InterfaceC6500l0.b.C23652b) {
            passwordRecoveryFragment.m25257J5().f59505g.setVisibility(0);
            passwordRecoveryFragment.m25257J5().f59503e.setVisibility(8);
            passwordRecoveryFragment.m25257J5().f59500b.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC6500l0.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
            passwordRecoveryFragment.m25257J5().f59505g.setVisibility(8);
            passwordRecoveryFragment.m25257J5().f59503e.setVisibility(0);
            passwordRecoveryFragment.m25257J5().f59500b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Z5 */
    public static final C2169q0.b m25240Z5(PasswordRecoveryFragment passwordRecoveryFragment) {
        return passwordRecoveryFragment.m25259M5();
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: J1 */
    public void mo25256J1(InterfaceC6500l0.a aVar) {
        this.emailValidationError.setValue(this, f21080U0[3], aVar);
    }

    /* renamed from: J5 */
    public final C20228z m25257J5() {
        return (C20228z) this.binding.getValue(this, f21080U0[0]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: L5, reason: merged with bridge method [inline-methods] */
    public PasswordRecoveryViewModel mo19403j5() {
        return (PasswordRecoveryViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        OneTimePassword.f19836a.m23318h(this);
        m25228N5();
    }

    /* renamed from: M5 */
    public final C18951i m25259M5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: a0 */
    public InterfaceC6500l0.a mo25261a0() {
        return (InterfaceC6500l0.a) this.emailValidationError.getValue(this, f21080U0[3]);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: b, reason: from getter */
    public Function1 getDisplayToastError() {
        return this.displayToastError;
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    public InterfaceC6500l0.b getScreenState() {
        return (InterfaceC6500l0.b) this.screenState.getValue(this, f21080U0[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: l0 */
    public void mo25263l0(InterfaceC6500l0.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.screenState.setValue(this, f21080U0[1], bVar);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52922o(this);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: n */
    public void mo25264n(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.emailDomainSuggestions.setValue(this, f21080U0[2], list);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        String string;
        super.mo791o3(savedInstanceState);
        if (savedInstanceState == null) {
            Bundle bundleM9588h2 = m9588h2();
            if (bundleM9588h2 == null || (string = bundleM9588h2.getString("email_key")) == null) {
                string = "";
            }
            mo19403j5().m25350j0(string);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: v */
    public List mo25265v() {
        return (List) this.emailDomainSuggestions.getValue(this, f21080U0[2]);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: v1, reason: from getter */
    public Function1 getCompleteEmail() {
        return this.completeEmail;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
    }

    @Override // p301ik.InterfaceC15413h
    /* renamed from: x1, reason: from getter */
    public Function1 getExecutePasswordRecoveryNavigation() {
        return this.executePasswordRecoveryNavigation;
    }
}
