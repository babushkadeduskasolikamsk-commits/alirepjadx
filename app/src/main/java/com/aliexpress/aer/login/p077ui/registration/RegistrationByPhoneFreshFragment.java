package com.aliexpress.aer.login.p077ui.registration;

import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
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
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.AgreementTextView;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import hk.AbstractC15151a;
import il.AbstractC15417a;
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
import p493pi.C20203c0;
import p777yc.AbstractC23181c;
import pk.C20231b;

@Metadata(m57990d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 H2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00109\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010?\u001a\u00020:8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "x5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "I3", "E3", "Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneUiState;", "uiState", "v5", "(Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneUiState;)V", "Lll/i;", "A0", "Lll/i;", "B5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFreshViewModel;", "B0", "Lkotlin/Lazy;", "A5", "()Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFreshViewModel;", "viewModel", "Lpi/c0;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "y5", "()Lpi/c0;", "binding", "Lik/b;", "D0", "z5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/ui/registration/a;", "E0", "Lcom/aliexpress/aer/login/ui/registration/a;", "registrationByPhoneAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "F0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "G0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lpk/b;", "H0", "Lpk/b;", "maskValidator", "Lcl/f;", "I0", "Lcl/f;", "onKeyboardListener", "J0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRegistrationByPhoneFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationByPhoneFreshFragment.kt\ncom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,226:1\n106#2,15:227\n68#3,3:242\n262#4,2:245\n262#4,2:247\n262#4,2:249\n*S KotlinDebug\n*F\n+ 1 RegistrationByPhoneFreshFragment.kt\ncom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFreshFragment\n*L\n43#1:227,15\n45#1:242,3\n58#1:245,2\n59#1:247,2\n60#1:249,2\n*E\n"})
/* loaded from: classes4.dex */
public final class RegistrationByPhoneFreshFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C6549a registrationByPhoneAnalytics;

    /* renamed from: F0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C20231b maskValidator;

    /* renamed from: I0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: K0 */
    public static final /* synthetic */ KProperty[] f21207K0 = {Reflection.property1(new PropertyReference1Impl(RegistrationByPhoneFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/RegistrationByPhoneFreshFragmentBinding;", 0))};

    /* renamed from: J0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final RegistrationByPhoneFreshFragment m25469a() {
            return new RegistrationByPhoneFreshFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshFragment$b */
    public /* synthetic */ class C6543b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21217a;

        static {
            int[] iArr = new int[RegistrationByPhoneUiState.ScreenState.values().length];
            try {
                iArr[RegistrationByPhoneUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegistrationByPhoneUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegistrationByPhoneUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21217a = iArr;
        }
    }

    public RegistrationByPhoneFreshFragment() {
        super(AbstractC23181c.f68994H);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.registration.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFreshFragment.m25448M5(this.f21313a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(RegistrationByPhoneFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<RegistrationByPhoneFreshFragment, C20203c0>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20203c0 invoke(@NotNull RegistrationByPhoneFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20203c0.m64704a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.registration.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFreshFragment.m25438C5(this.f21265a);
            }
        });
        C6549a c6549a = new C6549a();
        this.registrationByPhoneAnalytics = c6549a;
        this.analytics = new C4777h(c6549a.m25614c());
        this.localTrackerPageName = getAnalytics().m19967x();
        this.maskValidator = new C20231b();
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshFragment.m25439D5(this.f21267a, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: C5 */
    public static final FragmentActivity m25438C5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = registrationByPhoneFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: D5 */
    public static final Unit m25439D5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment, boolean z11) {
        C20203c0 c20203c0M25468y5 = registrationByPhoneFreshFragment.m25468y5();
        AerButton bottomButton = c20203c0M25468y5.f59215c;
        Intrinsics.checkNotNullExpressionValue(bottomButton, "bottomButton");
        bottomButton.setVisibility(!z11 ? 0 : 8);
        AerButton bottomSecondaryButton = c20203c0M25468y5.f59216d;
        Intrinsics.checkNotNullExpressionValue(bottomSecondaryButton, "bottomSecondaryButton");
        bottomSecondaryButton.setVisibility(!z11 ? 0 : 8);
        AgreementTextView agreementText = c20203c0M25468y5.f59214b;
        Intrinsics.checkNotNullExpressionValue(agreementText, "agreementText");
        agreementText.setVisibility(z11 ? 8 : 0);
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final Unit m25440E5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment) {
        registrationByPhoneFreshFragment.m25465A5().m25521N0();
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    public static final Unit m25441F5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment) {
        registrationByPhoneFreshFragment.m25465A5().m25516C0();
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final boolean m25442G5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        registrationByPhoneFreshFragment.m25465A5().m25519L0();
        return false;
    }

    /* renamed from: H5 */
    public static final void m25443H5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment, View view) {
        registrationByPhoneFreshFragment.m25465A5().m25520M0();
    }

    /* renamed from: I5 */
    public static final void m25444I5(final RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment, View view) {
        OneTimePassword.f19836a.m23319j(registrationByPhoneFreshFragment, new Function0() { // from class: com.aliexpress.aer.login.ui.registration.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFreshFragment.m25445J5(this.f21319a);
            }
        });
    }

    /* renamed from: J5 */
    public static final Unit m25445J5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment) {
        registrationByPhoneFreshFragment.m25465A5().m25515B0();
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final void m25446K5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment, View view) {
        registrationByPhoneFreshFragment.m25465A5().m25523z0();
    }

    /* renamed from: L5 */
    public static final void m25447L5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment, View view) {
        registrationByPhoneFreshFragment.m25465A5().m25517F0();
    }

    /* renamed from: M5 */
    public static final C2169q0.b m25448M5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment) {
        return registrationByPhoneFreshFragment.m25466B5();
    }

    /* renamed from: w5 */
    public static final void m25462w5(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment, String text, PhoneMask phoneMask) {
        Intrinsics.checkNotNullParameter(text, "text");
        registrationByPhoneFreshFragment.m25465A5().m25518K0(text, phoneMask);
    }

    /* renamed from: x5 */
    private final void m25463x5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new RegistrationByPhoneFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: z5 */
    private final C15407b m25464z5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: A5 */
    public final RegistrationByPhoneFreshViewModel m25465A5() {
        return (RegistrationByPhoneFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: B5 */
    public final C18951i m25466B5() {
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
        OneTimePassword.f19836a.m23318h(this);
        this.onKeyboardListener.m16026b(this);
        C20203c0 c20203c0M25468y5 = m25468y5();
        c20203c0M25468y5.f59217e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFreshFragment.m25444I5(this.f21271a, view2);
            }
        });
        c20203c0M25468y5.f59215c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFreshFragment.m25446K5(this.f21273a, view2);
            }
        });
        c20203c0M25468y5.f59216d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFreshFragment.m25447L5(this.f21275a, view2);
            }
        });
        AgreementTextView agreementTextView = c20203c0M25468y5.f59214b;
        agreementTextView.setMovementMethod(LinkMovementMethod.getInstance());
        agreementTextView.setOnUserAgreementClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.registration.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFreshFragment.m25440E5(this.f21277a);
            }
        });
        agreementTextView.setOnDetailClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.registration.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFreshFragment.m25441F5(this.f21279a);
            }
        });
        c20203c0M25468y5.f59218f.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.registration.i0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return RegistrationByPhoneFreshFragment.m25442G5(this.f21281a, view2, motionEvent);
            }
        });
        c20203c0M25468y5.f59220h.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFreshFragment.m25443H5(this.f21315a, view2);
            }
        });
        m25463x5();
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
        AbstractC15151a.m52886a().mo52887a().mo52921n(this);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* renamed from: v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25467v5(com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneUiState r11) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshFragment.m25467v5(com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState):void");
    }

    /* renamed from: y5 */
    public final C20203c0 m25468y5() {
        return (C20203c0) this.binding.getValue(this, f21207K0[0]);
    }
}
