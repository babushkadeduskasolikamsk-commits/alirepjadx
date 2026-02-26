package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.os.AbstractC1586d;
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
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import gl.C14921d;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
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
import p301ik.C15416k;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20199a0;
import p517qf.AbstractC20471a;
import p777yc.AbstractC23181c;

@Metadata(m57990d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u00100R\u001a\u00107\u001a\u0002028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u0010=\u001a\u0002088\u0014X\u0094\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006H"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "y5", "Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryUiState;", "uiState", "w5", "(Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryUiState;)V", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "I3", "E3", "Lll/i;", "A0", "Lll/i;", "C5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshViewModel;", "B0", "Lkotlin/Lazy;", "B5", "()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshViewModel;", "viewModel", "Lpi/a0;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "z5", "()Lpi/a0;", "binding", "Lik/k;", "D0", "A5", "()Lik/k;", "navigator", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "F0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lgl/d;", "G0", "Lgl/d;", "emailDomainSuggestionsAdapter", "Lcl/f;", "H0", "Lcl/f;", "onKeyboardListener", "I0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPasswordRecoveryFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordRecoveryFreshFragment.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,248:1\n106#2,15:249\n68#3,3:264\n262#4,2:267\n*S KotlinDebug\n*F\n+ 1 PasswordRecoveryFreshFragment.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshFragment\n*L\n43#1:249,15\n45#1:264,3\n55#1:267,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PasswordRecoveryFreshFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: F0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: G0, reason: from kotlin metadata */
    public C14921d emailDomainSuggestionsAdapter;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: J0 */
    public static final /* synthetic */ KProperty[] f21098J0 = {Reflection.property1(new PropertyReference1Impl(PasswordRecoveryFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/PasswordRecoveryFreshFragmentBinding;", 0))};

    /* renamed from: I0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final PasswordRecoveryFreshFragment m25301a(String email) {
            Intrinsics.checkNotNullParameter(email, "email");
            Bundle bundleM7068b = AbstractC1586d.m7068b(TuplesKt.m57998to("EMAIL", email));
            PasswordRecoveryFreshFragment passwordRecoveryFreshFragment = new PasswordRecoveryFreshFragment();
            passwordRecoveryFreshFragment.m9642z4(bundleM7068b);
            return passwordRecoveryFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$b */
    public /* synthetic */ class C6472b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21107a;

        static {
            int[] iArr = new int[PasswordRecoveryUiState.ScreenState.values().length];
            try {
                iArr[PasswordRecoveryUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PasswordRecoveryUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PasswordRecoveryUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21107a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$c */
    public static final class C6473c extends AbstractC20471a {
        public C6473c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            PasswordRecoveryFreshFragment.this.m25297B5().m25317e0(string);
        }
    }

    public PasswordRecoveryFreshFragment() {
        super(AbstractC23181c.f68992F);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFreshFragment.m25280N5(this.f21177a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(PasswordRecoveryFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<PasswordRecoveryFreshFragment, C20199a0>() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20199a0 invoke(@NotNull PasswordRecoveryFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20199a0.m64696a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53516e(new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFreshFragment.m25270D5(this.f21180a);
            }
        });
        this.analytics = new C4777h(PasswordRecoveryAnalyticsImpl.f21580a.getPageName());
        this.localTrackerPageName = getAnalytics().m19967x();
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFreshFragment.m25271E5(this.f21184a, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: A5 */
    private final C15416k m25269A5() {
        return (C15416k) this.navigator.getValue();
    }

    /* renamed from: D5 */
    public static final FragmentActivity m25270D5(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = passwordRecoveryFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* renamed from: E5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit m25271E5(com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment r2, boolean r3) {
        /*
            pi.a0 r0 = r2.m25300z5()
            androidx.recyclerview.widget.RecyclerView r0 = r0.f59173c
            java.lang.String r1 = "emailDomainSuggestionsRecycler"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = 0
            if (r3 == 0) goto L30
            gl.d r3 = r2.emailDomainSuggestionsAdapter
            if (r3 != 0) goto L18
            java.lang.String r3 = "emailDomainSuggestionsAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r3 = 0
        L18:
            int r3 = r3.mo11122g()
            if (r3 <= 0) goto L30
            pi.a0 r2 = r2.m25300z5()
            com.aliexpress.aer.kernel.design.input.FreshInput r2 = r2.f59174d
            android.widget.EditText r2 = r2.getEditText()
            boolean r2 = r2.isFocused()
            if (r2 == 0) goto L30
            r2 = 1
            goto L31
        L30:
            r2 = 0
        L31:
            if (r2 == 0) goto L34
            goto L36
        L34:
            r1 = 8
        L36:
            r0.setVisibility(r1)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment.m25271E5(com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment, boolean):kotlin.Unit");
    }

    /* renamed from: F5 */
    public static final void m25272F5(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment, View view) {
        passwordRecoveryFreshFragment.m25297B5().m25321j0();
    }

    /* renamed from: G5 */
    public static final Unit m25273G5() {
        PasswordRecoveryAnalyticsImpl.f21580a.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final Unit m25274H5() {
        PasswordRecoveryAnalyticsImpl.f21580a.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m25275I5(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        passwordRecoveryFreshFragment.m25297B5().m25318f0(it);
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final boolean m25276J5(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        PasswordRecoveryAnalyticsImpl.f21580a.m25987f();
        return false;
    }

    /* renamed from: K5 */
    public static final void m25277K5(final PasswordRecoveryFreshFragment passwordRecoveryFreshFragment, View view) {
        OneTimePassword.f19836a.m23319j(passwordRecoveryFreshFragment, new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFreshFragment.m25278L5(this.f21179a);
            }
        });
    }

    /* renamed from: L5 */
    public static final Unit m25278L5(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment) {
        PasswordRecoveryAnalyticsImpl.f21580a.m25989h();
        passwordRecoveryFreshFragment.m25297B5().m25320i0();
        return Unit.INSTANCE;
    }

    /* renamed from: M5 */
    public static final void m25279M5(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment, View view) {
        passwordRecoveryFreshFragment.m25297B5().m25319g0();
    }

    /* renamed from: N5 */
    public static final C2169q0.b m25280N5(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment) {
        return passwordRecoveryFreshFragment.m25298C5();
    }

    /* renamed from: x5 */
    public static final void m25295x5(C20199a0 c20199a0) {
        c20199a0.f59173c.m11860t1(0);
    }

    /* renamed from: y5 */
    private final void m25296y5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new PasswordRecoveryFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: B5 */
    public final PasswordRecoveryFreshViewModel m25297B5() {
        return (PasswordRecoveryFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: C5 */
    public final C18951i m25298C5() {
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
        C20199a0 c20199a0M25300z5 = m25300z5();
        c20199a0M25300z5.f59179i.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFreshFragment.m25273G5();
            }
        });
        c20199a0M25300z5.f59179i.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PasswordRecoveryFreshFragment.m25274H5();
            }
        });
        C14921d c14921d = new C14921d(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFreshFragment.m25275I5(this.f21143a, (String) obj);
            }
        });
        this.emailDomainSuggestionsAdapter = c14921d;
        c20199a0M25300z5.f59173c.setAdapter(c14921d);
        c20199a0M25300z5.f59174d.getEditText().addTextChangedListener(new C6473c());
        c20199a0M25300z5.f59174d.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.b0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return PasswordRecoveryFreshFragment.m25276J5(view2, motionEvent);
            }
        });
        c20199a0M25300z5.f59172b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PasswordRecoveryFreshFragment.m25277K5(this.f21144a, view2);
            }
        });
        c20199a0M25300z5.f59181k.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PasswordRecoveryFreshFragment.m25279M5(this.f21146a, view2);
            }
        });
        this.onKeyboardListener.m16026b(this);
        c20199a0M25300z5.f59175e.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PasswordRecoveryFreshFragment.m25272F5(this.f21147a, view2);
            }
        });
        m25296y5();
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
        AbstractC15151a.m52886a().mo52887a().mo52912e(this);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        String string;
        super.mo791o3(savedInstanceState);
        if (savedInstanceState == null) {
            Bundle bundleM9588h2 = m9588h2();
            if (bundleM9588h2 == null || (string = bundleM9588h2.getString("EMAIL")) == null) {
                string = "";
            }
            m25297B5().m25316a0(string);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0150  */
    /* renamed from: w5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25299w5(com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryUiState r9) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment.m25299w5(com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState):void");
    }

    /* renamed from: z5 */
    public final C20199a0 m25300z5() {
        return (C20199a0) this.binding.getValue(this, f21098J0[0]);
    }
}
