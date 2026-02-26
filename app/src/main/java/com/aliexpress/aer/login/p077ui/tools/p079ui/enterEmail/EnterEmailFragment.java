package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.AbstractC6948r;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.AbstractC6949s;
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
import p040bl.InterfaceC3417f;
import p040bl.InterfaceC3418g;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22252d;
import p678vk.C22528j;
import p818zj.C23423c;
import summer.C21609c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001GB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%RA\u00100\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\t0'¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\t0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R+\u00109\u001a\u0002012\u0006\u00102\u001a\u0002018V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R/\u0010@\u001a\u0004\u0018\u00010:2\b\u00102\u001a\u0004\u0018\u00010:8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R5\u0010E\u001a\u001d\u0012\u0013\u0012\u00110A¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(B\u0012\u0004\u0012\u00020\t0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010-\u001a\u0004\bD\u0010/¨\u0006H"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/m;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig;", "E0", "Lkotlin/Lazy;", "A5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig;", "config", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "F0", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "userCredentialsChangeAnalytics", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailViewModel;", "G0", "B5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailViewModel;", "viewModel", "Lcom/aliexpress/aer/core/analytics/h;", "H0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lvk/j;", "I0", "Lby/kirich1409/viewbindingdelegate/f;", "z5", "()Lvk/j;", "binding", "Lkotlin/Function1;", "Lbl/f;", "Lkotlin/ParameterName;", "name", "command", "J0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "", "<set-?>", "K0", "Lsummer/c;", "p", "()Z", "setLoading", "(Z)V", "isLoading", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/r;", "L0", "q", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/r;", "k1", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/r;)V", "inputError", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/s;", "error", "M0", "d", "showToastError", "N0", "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nEnterEmailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterEmailFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n106#2,15:126\n68#3,3:141\n58#4,23:144\n93#4,3:167\n1#5:170\n*S KotlinDebug\n*F\n+ 1 EnterEmailFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailFragment\n*L\n29#1:126,15\n33#1:141,3\n76#1:144,23\n76#1:167,3\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterEmailFragment extends AbstractC4830u implements InterfaceC6943m {

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: F0, reason: from kotlin metadata */
    public final UserCredentialsChangeAnalyticsImpl userCredentialsChangeAnalytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: I0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: K0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: L0, reason: from kotlin metadata */
    public final C21609c inputError;

    /* renamed from: M0, reason: from kotlin metadata */
    public final Function1 showToastError;

    /* renamed from: O0 */
    public static final /* synthetic */ KProperty[] f21897O0 = {Reflection.property1(new PropertyReference1Impl(EnterEmailFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/FragmentEnterEmailBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterEmailFragment.class, "isLoading", "isLoading()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterEmailFragment.class, "inputError", "getInputError()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/InputError;", 0))};

    /* renamed from: N0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnterEmailFragment m26496a(EnterEmailConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            EnterEmailFragment enterEmailFragment = new EnterEmailFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ENTER_EMAIL_CONFIG_EXTRA_KEY", config);
            enterEmailFragment.m9642z4(bundle);
            return enterEmailFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailFragment$b */
    public static final class C6929b implements TextWatcher {
        public C6929b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EnterEmailFragment.this.mo19403j5().m26510l0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public EnterEmailFragment() {
        super(AbstractC21888e.f65140k);
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterEmailFragment.m26488x5(this.f21918a);
            }
        });
        this.userCredentialsChangeAnalytics = new UserCredentialsChangeAnalyticsImpl();
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterEmailFragment.m26475L5(this.f21921a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(EnterEmailViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailFragment$special$$inlined$viewModels$default$4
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
        this.analytics = new C4777h("EnterEmail");
        this.binding = AbstractC3468e.m15365a(this, new Function1<EnterEmailFragment, C22528j>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22528j invoke(@NotNull EnterEmailFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22528j.m71856a(fragment.m9628u4());
            }
        });
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailFragment.m26489y5(this.f21922a, (Function1) obj);
            }
        };
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.isLoading = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailFragment.m26467D5(this.f21923a, ((Boolean) obj).booleanValue());
            }
        });
        this.inputError = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailFragment.m26466C5(this.f21924a, (AbstractC6948r) obj);
            }
        });
        this.showToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailFragment.m26474K5(this.f21925a, (AbstractC6949s) obj);
            }
        };
    }

    /* renamed from: C5 */
    public static final Unit m26466C5(EnterEmailFragment enterEmailFragment, AbstractC6948r abstractC6948r) {
        if (abstractC6948r instanceof AbstractC6948r.a) {
            enterEmailFragment.m26495z5().f66977c.setError(((AbstractC6948r.a) abstractC6948r).m26519a());
        } else if (Intrinsics.areEqual(abstractC6948r, AbstractC6948r.b.f21932a)) {
            enterEmailFragment.m26495z5().f66977c.setError(AbstractC21890g.f65196u);
        } else {
            if (abstractC6948r != null) {
                throw new NoWhenBranchMatchedException();
            }
            enterEmailFragment.m26495z5().f66977c.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: D5 */
    public static final Unit m26467D5(EnterEmailFragment enterEmailFragment, boolean z11) {
        enterEmailFragment.m26495z5().f66977c.setEnabled(!z11);
        enterEmailFragment.m26495z5().f66978d.setEnabled(!z11);
        if (z11) {
            enterEmailFragment.m26495z5().f66976b.m22457l();
        } else {
            enterEmailFragment.m26495z5().f66976b.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final void m26468E5(EnterEmailFragment enterEmailFragment, View view) {
        enterEmailFragment.mo19403j5().m26511m0();
    }

    /* renamed from: F5 */
    public static final Unit m26469F5(EnterEmailFragment enterEmailFragment) {
        enterEmailFragment.userCredentialsChangeAnalytics.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final Unit m26470G5(EnterEmailFragment enterEmailFragment) {
        enterEmailFragment.userCredentialsChangeAnalytics.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final boolean m26471H5(EnterEmailFragment enterEmailFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        enterEmailFragment.userCredentialsChangeAnalytics.m25995f("email");
        return false;
    }

    /* renamed from: I5 */
    public static final Unit m26472I5(EnterEmailFragment enterEmailFragment, KeyEvent keyEvent) {
        enterEmailFragment.mo19403j5().m26509k0(enterEmailFragment.m26495z5().f66977c.getText().toString());
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final void m26473J5(EnterEmailFragment enterEmailFragment, View view) {
        enterEmailFragment.mo19403j5().m26509k0(enterEmailFragment.m26495z5().f66977c.getText().toString());
        enterEmailFragment.userCredentialsChangeAnalytics.m25992a("email");
    }

    /* renamed from: K5 */
    public static final Unit m26474K5(EnterEmailFragment enterEmailFragment, AbstractC6949s error) {
        String strM9539N2;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof AbstractC6949s.a) {
            strM9539N2 = ((AbstractC6949s.a) error).m26520a();
            if (strM9539N2 == null) {
                strM9539N2 = enterEmailFragment.m9539N2(AbstractC20861f.f61763a);
                Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
            }
        } else {
            if (!Intrinsics.areEqual(error, AbstractC6949s.b.f21934a)) {
                throw new NoWhenBranchMatchedException();
            }
            strM9539N2 = enterEmailFragment.m9539N2(AbstractC20861f.f61763a);
            Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
        }
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = enterEmailFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        c23423c.m74140d(contextM9619r4, strM9539N2, true);
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final C2169q0.b m26475L5(EnterEmailFragment enterEmailFragment) {
        return enterEmailFragment.m26490A5().getViewModelFactory();
    }

    /* renamed from: x5 */
    public static final EnterEmailConfig m26488x5(EnterEmailFragment enterEmailFragment) {
        Parcelable parcelable = enterEmailFragment.m9616q4().getParcelable("ENTER_EMAIL_CONFIG_EXTRA_KEY");
        Intrinsics.checkNotNull(parcelable);
        return (EnterEmailConfig) parcelable;
    }

    /* renamed from: y5 */
    public static final Unit m26489y5(EnterEmailFragment enterEmailFragment, Function1 command) {
        InterfaceC3417f interfaceC3417fMo15272q;
        Intrinsics.checkNotNullParameter(command, "command");
        LayoutInflater.Factory factoryM9576d2 = enterEmailFragment.m9576d2();
        InterfaceC3418g interfaceC3418g = factoryM9576d2 instanceof InterfaceC3418g ? (InterfaceC3418g) factoryM9576d2 : null;
        if (interfaceC3418g != null && (interfaceC3417fMo15272q = interfaceC3418g.mo15272q()) != null) {
            command.invoke(interfaceC3417fMo15272q);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: A5 */
    public final EnterEmailConfig m26490A5() {
        return (EnterEmailConfig) this.config.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: B5, reason: merged with bridge method [inline-methods] */
    public EnterEmailViewModel mo19403j5() {
        return (EnterEmailViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        mo19403j5().m26508j0(m26490A5().getFlowSessionId());
        m26495z5().f66980f.setText(m26490A5().getUiConfig().mo19381s());
        m26495z5().f66977c.getEditText().addTextChangedListener(new C6929b());
        SlidingHintAerInput emailInput = m26495z5().f66977c;
        Intrinsics.checkNotNullExpressionValue(emailInput, "emailInput");
        AbstractC22252d.m70893b(emailInput, new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailFragment.m26472I5(this.f21926a, (KeyEvent) obj);
            }
        });
        m26495z5().f66976b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnterEmailFragment.m26473J5(this.f21927a, view2);
            }
        });
        m26495z5().f66978d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnterEmailFragment.m26468E5(this.f21928a, view2);
            }
        });
        m26495z5().f66981g.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterEmailFragment.m26469F5(this.f21929a);
            }
        });
        m26495z5().f66981g.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterEmailFragment.m26470G5(this.f21919a);
            }
        });
        m26495z5().f66977c.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return EnterEmailFragment.m26471H5(this.f21920a, view2, motionEvent);
            }
        });
        if (m26490A5().getPresetEmail() != null) {
            m26495z5().f66977c.setText(m26490A5().getPresetEmail());
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.InterfaceC6943m
    /* renamed from: d, reason: from getter */
    public Function1 getShowToastError() {
        return this.showToastError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.InterfaceC6943m
    /* renamed from: k1 */
    public void mo26493k1(AbstractC6948r abstractC6948r) {
        this.inputError.setValue(this, f21897O0[2], abstractC6948r);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f21897O0[1])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.InterfaceC6943m
    /* renamed from: q */
    public AbstractC6948r mo26494q() {
        return (AbstractC6948r) this.inputError.getValue(this, f21897O0[2]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f21897O0[1], Boolean.valueOf(z11));
    }

    /* renamed from: z5 */
    public final C22528j m26495z5() {
        return (C22528j) this.binding.getValue(this, f21897O0[0]);
    }
}
