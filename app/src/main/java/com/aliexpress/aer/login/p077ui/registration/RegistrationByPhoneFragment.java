package com.aliexpress.aer.login.p077ui.registration;

import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.AbstractC3707a;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView;
import com.aliexpress.aer.login.p077ui.snsList.SnsListHorizontalView;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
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
import p301ik.C15407b;
import p394ll.AbstractC18949g;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20201b0;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import p802z2.AbstractC23300b;
import p818zj.C23423c;
import pk.AbstractC20232c;
import pk.C20231b;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001mB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001a\u001a\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R&\u0010A\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R \u0010G\u001a\b\u0012\u0004\u0012\u00020\u00070B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FRA\u0010N\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00070;¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010>\u001a\u0004\bM\u0010@R(\u0010R\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010O\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010>\u001a\u0004\bQ\u0010@R+\u0010[\u001a\u00020S2\u0006\u0010T\u001a\u00020S8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR+\u0010b\u001a\u00020\\2\u0006\u0010T\u001a\u00020\\8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010V\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR,\u0010g\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0c\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010>\u001a\u0004\bf\u0010@R,\u0010k\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020h0c\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010>\u001a\u0004\bj\u0010@R&\u0010n\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00070;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010>\u001a\u0004\bm\u0010@¨\u0006p"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView;", "<init>", "()V", "Landroid/content/Context;", "context", "", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lll/i;", "E0", "Lll/i;", "N5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneViewModel;", "F0", "Lkotlin/Lazy;", "M5", "()Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneViewModel;", "viewModel", "Lcom/aliexpress/aer/login/ui/registration/a;", "G0", "Lcom/aliexpress/aer/login/ui/registration/a;", "registrationByPhoneAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "H0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lpi/b0;", "I0", "Lby/kirich1409/viewbindingdelegate/f;", "K5", "()Lpi/b0;", "binding", "Lik/b;", "J0", "L5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/data/repositories/c0;", "K0", "Lcom/aliexpress/aer/login/data/repositories/c0;", "layout", "Lpk/b;", "L0", "Lpk/b;", "maskValidator", "Lkotlin/Function1;", "Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView$a;", "M0", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "showToastError", "Lkotlin/Function0;", "N0", "Lkotlin/jvm/functions/Function0;", "A", "()Lkotlin/jvm/functions/Function0;", "showNoNetwork", "Lik/a;", "Lkotlin/ParameterName;", "name", "command", "O0", "getExecuteNavigation", "executeNavigation", "Lcl/a;", "P0", "i", "setInputError", "Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView$ScreenContentState;", "<set-?>", "Q0", "Lsummer/c;", "h", "()Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView$ScreenContentState;", "G1", "(Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView$ScreenContentState;)V", "screenContentState", "", "R0", "t", "()Z", "z", "(Z)V", "isLoadingWithVisibleContent", "", "Lcom/aliexpress/aer/login/tools/mask/PhoneMask;", "S0", "x", "applyPhoneMasks", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "T0", "l", "applySnsList", "U0", "a", "applyLayout", "V0", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRegistrationByPhoneFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationByPhoneFragment.kt\ncom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,187:1\n106#2,15:188\n68#3,3:203\n*S KotlinDebug\n*F\n+ 1 RegistrationByPhoneFragment.kt\ncom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFragment\n*L\n42#1:188,15\n48#1:203,3\n*E\n"})
/* loaded from: classes4.dex */
public final class RegistrationByPhoneFragment extends AbstractC4830u implements RegistrationByPhoneView {

    /* renamed from: E0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: G0, reason: from kotlin metadata */
    public final C6549a registrationByPhoneAnalytics;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: I0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: K0, reason: from kotlin metadata */
    public C5674c0 layout;

    /* renamed from: L0, reason: from kotlin metadata */
    public final C20231b maskValidator;

    /* renamed from: M0, reason: from kotlin metadata */
    public final Function1 showToastError;

    /* renamed from: N0, reason: from kotlin metadata */
    public final Function0 showNoNetwork;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: P0, reason: from kotlin metadata */
    public final Function1 setInputError;

    /* renamed from: Q0, reason: from kotlin metadata */
    public final C21609c screenContentState;

    /* renamed from: R0, reason: from kotlin metadata */
    public final C21609c isLoadingWithVisibleContent;

    /* renamed from: S0, reason: from kotlin metadata */
    public final Function1 applyPhoneMasks;

    /* renamed from: T0, reason: from kotlin metadata */
    public final Function1 applySnsList;

    /* renamed from: U0, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: W0 */
    public static final /* synthetic */ KProperty[] f21187W0 = {Reflection.property1(new PropertyReference1Impl(RegistrationByPhoneFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/RegistrationByPhoneFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(RegistrationByPhoneFragment.class, "screenContentState", "getScreenContentState()Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView$ScreenContentState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(RegistrationByPhoneFragment.class, "isLoadingWithVisibleContent", "isLoadingWithVisibleContent()Z", 0))};

    /* renamed from: V0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final RegistrationByPhoneFragment m25437a() {
            return new RegistrationByPhoneFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFragment$b */
    public /* synthetic */ class C6535b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21205a;

        static {
            int[] iArr = new int[RegistrationByPhoneView.ScreenContentState.values().length];
            try {
                iArr[RegistrationByPhoneView.ScreenContentState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegistrationByPhoneView.ScreenContentState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegistrationByPhoneView.ScreenContentState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21205a = iArr;
        }
    }

    public RegistrationByPhoneFragment() {
        super(AbstractC23181c.f68993G);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.registration.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFragment.m25408c6(this.f21303a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(RegistrationByPhoneViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFragment$special$$inlined$viewModels$default$4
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
        C6549a c6549a = new C6549a();
        this.registrationByPhoneAnalytics = c6549a;
        this.analytics = new C4777h(c6549a.m25614c());
        this.binding = AbstractC3468e.m15365a(this, new Function1<RegistrationByPhoneFragment, C20201b0>() { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20201b0 invoke(@NotNull RegistrationByPhoneFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20201b0.m64700a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.registration.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFragment.m25395P5(this.f21311a);
            }
        });
        this.maskValidator = new C20231b();
        this.showToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.registration.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25407b6(this.f21270a, (RegistrationByPhoneView.AbstractC6546a) obj);
            }
        };
        this.showNoNetwork = new Function0() { // from class: com.aliexpress.aer.login.ui.registration.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFragment.m25406a6(this.f21272a);
            }
        };
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.registration.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25392J5(this.f21274a, (Function1) obj);
            }
        };
        this.setInputError = new Function1() { // from class: com.aliexpress.aer.login.ui.registration.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25405Z5(this.f21276a, (AbstractC3707a) obj);
            }
        };
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.screenContentState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25404Y5(this.f21278a, (RegistrationByPhoneView.ScreenContentState) obj);
            }
        });
        this.isLoadingWithVisibleContent = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25394O5(this.f21280a, ((Boolean) obj).booleanValue());
            }
        });
        this.applyPhoneMasks = new Function1() { // from class: com.aliexpress.aer.login.ui.registration.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25389G5(this.f21282a, (List) obj);
            }
        };
        this.applySnsList = new Function1() { // from class: com.aliexpress.aer.login.ui.registration.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25391I5(this.f21283a, (List) obj);
            }
        };
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.registration.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFragment.m25388F5(this.f21304a, (C5674c0) obj);
            }
        };
    }

    /* renamed from: F5 */
    public static final Unit m25388F5(RegistrationByPhoneFragment registrationByPhoneFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        registrationByPhoneFragment.layout = it;
        C20201b0 c20201b0M25426K5 = registrationByPhoneFragment.m25426K5();
        c20201b0M25426K5.f59203m.setText(it.m22904o());
        c20201b0M25426K5.f59201k.setHint(it.m22897h());
        c20201b0M25426K5.f59194d.setText(it.m22892c());
        c20201b0M25426K5.f59200j.setText(it.m22900k());
        c20201b0M25426K5.f59193c.setText(it.m22898i());
        c20201b0M25426K5.f59197g.setText(it.m22895f());
        c20201b0M25426K5.f59192b.setText(AbstractC23300b.m73718a(it.m22902m(), 63));
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final Unit m25389G5(final RegistrationByPhoneFragment registrationByPhoneFragment, List masks) {
        Intrinsics.checkNotNullParameter(masks, "masks");
        SlidingHintAerInput phoneInput = registrationByPhoneFragment.m25426K5().f59201k;
        Intrinsics.checkNotNullExpressionValue(phoneInput, "phoneInput");
        AbstractC20232c.m64767a(phoneInput, masks, new C20231b.a() { // from class: com.aliexpress.aer.login.ui.registration.m
            @Override // pk.C20231b.a
            /* renamed from: a */
            public final void mo25618a(String str, PhoneMask phoneMask) {
                RegistrationByPhoneFragment.m25390H5(this.f21286a, str, phoneMask);
            }
        }, registrationByPhoneFragment.maskValidator);
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final void m25390H5(RegistrationByPhoneFragment registrationByPhoneFragment, String text, PhoneMask phoneMask) {
        Intrinsics.checkNotNullParameter(text, "text");
        registrationByPhoneFragment.mo19403j5().m25588Z0(text, phoneMask);
    }

    /* renamed from: I5 */
    public static final Unit m25391I5(RegistrationByPhoneFragment registrationByPhoneFragment, List snsList) {
        Intrinsics.checkNotNullParameter(snsList, "snsList");
        SnsListHorizontalView snsListHorizontalView = registrationByPhoneFragment.m25426K5().f59202l;
        Context contextM9619r4 = registrationByPhoneFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        snsListHorizontalView.m25762G(AbstractC18949g.m60857b(contextM9619r4, snsList), registrationByPhoneFragment.mo19403j5());
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final Unit m25392J5(RegistrationByPhoneFragment registrationByPhoneFragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(registrationByPhoneFragment.m25393L5());
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    private final C15407b m25393L5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: O5 */
    public static final Unit m25394O5(RegistrationByPhoneFragment registrationByPhoneFragment, boolean z11) {
        registrationByPhoneFragment.m25426K5().f59201k.setEnabled(!z11);
        if (z11) {
            registrationByPhoneFragment.m25426K5().f59194d.m22457l();
        } else {
            registrationByPhoneFragment.m25426K5().f59194d.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: P5 */
    public static final FragmentActivity m25395P5(RegistrationByPhoneFragment registrationByPhoneFragment) {
        FragmentActivity fragmentActivityM9613p4 = registrationByPhoneFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: Q5 */
    public static final void m25396Q5(final RegistrationByPhoneFragment registrationByPhoneFragment, View view) {
        OneTimePassword.f19836a.m23319j(registrationByPhoneFragment, new Function0() { // from class: com.aliexpress.aer.login.ui.registration.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFragment.m25397R5(this.f21284a);
            }
        });
    }

    /* renamed from: R5 */
    public static final Unit m25397R5(RegistrationByPhoneFragment registrationByPhoneFragment) {
        registrationByPhoneFragment.mo19403j5().m25585R0();
        return Unit.INSTANCE;
    }

    /* renamed from: S5 */
    public static final void m25398S5(RegistrationByPhoneFragment registrationByPhoneFragment, View view) {
        registrationByPhoneFragment.mo19403j5().m25590b1();
    }

    /* renamed from: T5 */
    public static final void m25399T5(RegistrationByPhoneFragment registrationByPhoneFragment, View view) {
        registrationByPhoneFragment.mo19403j5().m25584P0();
    }

    /* renamed from: U5 */
    public static final void m25400U5(RegistrationByPhoneFragment registrationByPhoneFragment, View view) {
        registrationByPhoneFragment.mo19403j5().m25587U0();
    }

    /* renamed from: V5 */
    public static final Unit m25401V5(RegistrationByPhoneFragment registrationByPhoneFragment) {
        registrationByPhoneFragment.mo19403j5().m25591c1();
        return Unit.INSTANCE;
    }

    /* renamed from: W5 */
    public static final Unit m25402W5(RegistrationByPhoneFragment registrationByPhoneFragment) {
        registrationByPhoneFragment.mo19403j5().m25586S0();
        return Unit.INSTANCE;
    }

    /* renamed from: X5 */
    public static final boolean m25403X5(RegistrationByPhoneFragment registrationByPhoneFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        registrationByPhoneFragment.mo19403j5().m25589a1();
        return false;
    }

    /* renamed from: Y5 */
    public static final Unit m25404Y5(RegistrationByPhoneFragment registrationByPhoneFragment, RegistrationByPhoneView.ScreenContentState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        int i11 = C6535b.f21205a[screenState.ordinal()];
        if (i11 == 1) {
            ProgressBar loadingView = registrationByPhoneFragment.m25426K5().f59198h;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = registrationByPhoneFragment.m25426K5().f59196f;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ScrollView mainContainer = registrationByPhoneFragment.m25426K5().f59199i;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            ProgressBar loadingView2 = registrationByPhoneFragment.m25426K5().f59198h;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = registrationByPhoneFragment.m25426K5().f59196f;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ScrollView mainContainer2 = registrationByPhoneFragment.m25426K5().f59199i;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ProgressBar loadingView3 = registrationByPhoneFragment.m25426K5().f59198h;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = registrationByPhoneFragment.m25426K5().f59196f;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ScrollView mainContainer3 = registrationByPhoneFragment.m25426K5().f59199i;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Z5 */
    public static final Unit m25405Z5(RegistrationByPhoneFragment registrationByPhoneFragment, AbstractC3707a abstractC3707a) {
        String strM16009a;
        if (abstractC3707a == null) {
            registrationByPhoneFragment.m25426K5().f59201k.m22608g();
        } else {
            C5674c0 c5674c0 = null;
            if (abstractC3707a instanceof AbstractC3707a.a) {
                C5674c0 c5674c02 = registrationByPhoneFragment.layout;
                if (c5674c02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                } else {
                    c5674c0 = c5674c02;
                }
                strM16009a = c5674c0.m22893d();
            } else if (abstractC3707a instanceof AbstractC3707a.c) {
                C5674c0 c5674c03 = registrationByPhoneFragment.layout;
                if (c5674c03 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                } else {
                    c5674c0 = c5674c03;
                }
                strM16009a = c5674c0.m22896g();
            } else {
                if (!(abstractC3707a instanceof AbstractC3707a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                strM16009a = ((AbstractC3707a.b) abstractC3707a).m16009a();
            }
            registrationByPhoneFragment.m25426K5().f59201k.setError(strM16009a);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: a6 */
    public static final Unit m25406a6(RegistrationByPhoneFragment registrationByPhoneFragment) {
        AbstractC6074r.m24171b(registrationByPhoneFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: b6 */
    public static final Unit m25407b6(RegistrationByPhoneFragment registrationByPhoneFragment, RegistrationByPhoneView.AbstractC6546a error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (!(error instanceof RegistrationByPhoneView.AbstractC6546a.a)) {
            throw new NoWhenBranchMatchedException();
        }
        String strM25535a = ((RegistrationByPhoneView.AbstractC6546a.a) error).m25535a();
        if (strM25535a == null) {
            strM25535a = registrationByPhoneFragment.m9539N2(AbstractC23182d.f69060S);
            Intrinsics.checkNotNullExpressionValue(strM25535a, "getString(...)");
        }
        String str = strM25535a;
        Intrinsics.checkNotNull(str);
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = registrationByPhoneFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: c6 */
    public static final C2169q0.b m25408c6(RegistrationByPhoneFragment registrationByPhoneFragment) {
        return registrationByPhoneFragment.m25428N5();
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: A, reason: from getter */
    public Function0 getShowNoNetwork() {
        return this.showNoNetwork;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: G1 */
    public void mo25425G1(RegistrationByPhoneView.ScreenContentState screenContentState) {
        Intrinsics.checkNotNullParameter(screenContentState, "<set-?>");
        this.screenContentState.setValue(this, f21187W0[1], screenContentState);
    }

    /* renamed from: K5 */
    public final C20201b0 m25426K5() {
        return (C20201b0) this.binding.getValue(this, f21187W0[0]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        OneTimePassword.f19836a.m23318h(this);
        m25426K5().f59194d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFragment.m25396Q5(this.f21268a, view2);
            }
        });
        m25426K5().f59196f.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFragment.m25398S5(this.f21287a, view2);
            }
        });
        m25426K5().f59193c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFragment.m25399T5(this.f21294a, view2);
            }
        });
        m25426K5().f59197g.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.registration.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationByPhoneFragment.m25400U5(this.f21296a, view2);
            }
        });
        m25426K5().f59192b.setMovementMethod(LinkMovementMethod.getInstance());
        m25426K5().f59192b.setOnUserAgreementClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.registration.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFragment.m25401V5(this.f21300a);
            }
        });
        m25426K5().f59192b.setOnDetailClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.registration.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationByPhoneFragment.m25402W5(this.f21301a);
            }
        });
        m25426K5().f59201k.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.registration.s
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return RegistrationByPhoneFragment.m25403X5(this.f21302a, view2, motionEvent);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: M5, reason: merged with bridge method [inline-methods] */
    public RegistrationByPhoneViewModel mo19403j5() {
        return (RegistrationByPhoneViewModel) this.viewModel.getValue();
    }

    /* renamed from: N5 */
    public final C18951i m25428N5() {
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

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: d, reason: from getter */
    public Function1 getShowToastError() {
        return this.showToastError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: h */
    public RegistrationByPhoneView.ScreenContentState mo25431h() {
        return (RegistrationByPhoneView.ScreenContentState) this.screenContentState.getValue(this, f21187W0[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: i, reason: from getter */
    public Function1 getSetInputError() {
        return this.setInputError;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: l, reason: from getter */
    public Function1 getApplySnsList() {
        return this.applySnsList;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52920m(this);
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: t */
    public boolean mo25434t() {
        return ((Boolean) this.isLoadingWithVisibleContent.getValue(this, f21187W0[2])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: x, reason: from getter */
    public Function1 getApplyPhoneMasks() {
        return this.applyPhoneMasks;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: z */
    public void mo25436z(boolean z11) {
        this.isLoadingWithVisibleContent.setValue(this, f21187W0[2], Boolean.valueOf(z11));
    }
}
