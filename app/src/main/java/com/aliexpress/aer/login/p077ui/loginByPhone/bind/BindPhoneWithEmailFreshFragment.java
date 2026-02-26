package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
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
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import il.AbstractC15419c;
import java.io.Serializable;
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
import p040bl.InterfaceC3426o;
import p252h.AbstractC14982b;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.AbstractC18950h;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20212j;
import p517qf.AbstractC20471a;
import p777yc.AbstractC23181c;

@Metadata(m57990d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001EB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u00102R\u001a\u00109\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010?\u001a\u00020:8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lbl/o;", "<init>", "()V", "", "u5", "Lcom/aliexpress/aer/login/ui/loginByEmail/LoginByEmailUiState;", "uiState", "t5", "(Lcom/aliexpress/aer/login/ui/loginByEmail/LoginByEmailUiState;)V", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "", "s", "()Z", "I3", "E3", "Lll/i;", "A0", "Lll/i;", "y5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshViewModel;", "B0", "Lkotlin/Lazy;", "x5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshViewModel;", "viewModel", "Lpi/j;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "v5", "()Lpi/j;", "binding", "Lik/b;", "D0", "w5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "F0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lcl/f;", "G0", "Lcl/f;", "onKeyboardListener", "H0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBindPhoneWithEmailFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneWithEmailFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,248:1\n106#2,15:249\n68#3,3:264\n262#4,2:267\n*S KotlinDebug\n*F\n+ 1 BindPhoneWithEmailFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshFragment\n*L\n46#1:249,15\n48#1:264,3\n56#1:267,2\n*E\n"})
/* loaded from: classes4.dex */
public final class BindPhoneWithEmailFreshFragment extends AbstractC4774e implements InterfaceC3426o {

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
    public final C3712f onKeyboardListener;

    /* renamed from: I0 */
    public static final /* synthetic */ KProperty[] f20550I0 = {Reflection.property1(new PropertyReference1Impl(BindPhoneWithEmailFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginByPhoneBindEmailFreshFragmentBinding;", 0))};

    /* renamed from: H0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final BindPhoneWithEmailFreshFragment m24423a(String str, SuggestedAccount account, RegistrationParams registrationSuggestionParams) {
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(registrationSuggestionParams, "registrationSuggestionParams");
            BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment = new BindPhoneWithEmailFreshFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("flow_session_id", str);
            bundle.putSerializable("suggested_account", account);
            bundle.putParcelable("registration_suggestion_params", registrationSuggestionParams);
            bindPhoneWithEmailFreshFragment.m9642z4(bundle);
            return bindPhoneWithEmailFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$b */
    public /* synthetic */ class C6154b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20558a;

        static {
            int[] iArr = new int[LoginByEmailUiState.ScreenState.values().length];
            try {
                iArr[LoginByEmailUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginByEmailUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginByEmailUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20558a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$c */
    public static final class C6155c extends AbstractC20471a {
        public C6155c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            BindPhoneWithEmailFreshFragment.this.m24421x5().m24445z0(string);
        }
    }

    public BindPhoneWithEmailFreshFragment() {
        super(AbstractC23181c.f69012m);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailFreshFragment.m24404H5(this.f20741a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(BindPhoneWithEmailFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<BindPhoneWithEmailFreshFragment, C20212j>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20212j invoke(@NotNull BindPhoneWithEmailFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20212j.m64722a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailFreshFragment.m24419z5(this.f20743a);
            }
        });
        this.analytics = new C4777h("AccountAccess");
        this.localTrackerPageName = getAnalytics().m19967x();
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFreshFragment.m24397A5(this.f20664a, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: A5 */
    public static final Unit m24397A5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, boolean z11) {
        AerButton tertiaryButton = bindPhoneWithEmailFreshFragment.m24420v5().f59330m;
        Intrinsics.checkNotNullExpressionValue(tertiaryButton, "tertiaryButton");
        tertiaryButton.setVisibility(!z11 ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* renamed from: B5 */
    public static final Unit m24398B5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, KeyEvent keyEvent) {
        bindPhoneWithEmailFreshFragment.m24421x5().m24443x0();
        return Unit.INSTANCE;
    }

    /* renamed from: C5 */
    public static final void m24399C5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, View view) {
        bindPhoneWithEmailFreshFragment.m24421x5().m24437A0();
    }

    /* renamed from: D5 */
    public static final void m24400D5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, View view) {
        bindPhoneWithEmailFreshFragment.m24421x5().m24443x0();
    }

    /* renamed from: E5 */
    public static final void m24401E5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, View view) {
        bindPhoneWithEmailFreshFragment.m24421x5().m24444y0();
    }

    /* renamed from: F5 */
    public static final void m24402F5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, View view) {
        bindPhoneWithEmailFreshFragment.m24421x5().m24439C0();
    }

    /* renamed from: G5 */
    public static final void m24403G5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment, View view) {
        bindPhoneWithEmailFreshFragment.m24421x5().m24438B0();
    }

    /* renamed from: H5 */
    public static final C2169q0.b m24404H5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment) {
        return bindPhoneWithEmailFreshFragment.m24422y5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0172  */
    /* renamed from: t5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m24416t5(com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState r10) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment.m24416t5(com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState):void");
    }

    /* renamed from: u5 */
    private final void m24417u5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new BindPhoneWithEmailFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: w5 */
    private final C15407b m24418w5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: z5 */
    public static final FragmentActivity m24419z5(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = bindPhoneWithEmailFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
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
        String email;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        BindPhoneWithEmailFreshViewModel bindPhoneWithEmailFreshViewModelM24421x5 = m24421x5();
        Bundle bundleM9588h2 = m9588h2();
        String strM60859a = null;
        Serializable serializable = bundleM9588h2 != null ? bundleM9588h2.getSerializable("flow_session_id") : null;
        String str = serializable instanceof String ? (String) serializable : null;
        Bundle bundleM9588h22 = m9588h2();
        Serializable serializable2 = bundleM9588h22 != null ? bundleM9588h22.getSerializable("suggested_account") : null;
        SuggestedAccount suggestedAccount = serializable2 instanceof SuggestedAccount ? (SuggestedAccount) serializable2 : null;
        Bundle bundleM9588h23 = m9588h2();
        RegistrationParams registrationParams = bundleM9588h23 != null ? (RegistrationParams) bundleM9588h23.getParcelable("registration_suggestion_params") : null;
        if (!AbstractC14982b.m52392a(registrationParams)) {
            registrationParams = null;
        }
        bindPhoneWithEmailFreshViewModelM24421x5.m24442t0(str, suggestedAccount, registrationParams);
        Bundle bundleM9588h24 = m9588h2();
        Serializable serializable3 = bundleM9588h24 != null ? bundleM9588h24.getSerializable("suggested_account") : null;
        SuggestedAccount suggestedAccount2 = serializable3 instanceof SuggestedAccount ? (SuggestedAccount) serializable3 : null;
        C20212j c20212jM24420v5 = m24420v5();
        FreshInput freshInput = c20212jM24420v5.f59320c;
        if (suggestedAccount2 != null && (email = suggestedAccount2.getEmail()) != null) {
            strM60859a = AbstractC18950h.m60859a(email, 2);
        }
        freshInput.setText(strM60859a);
        FreshInput freshInput2 = c20212jM24420v5.f59326i;
        freshInput2.getEditText().addTextChangedListener(new C6155c());
        Intrinsics.checkNotNull(freshInput2);
        AbstractC15419c.m53528b(freshInput2, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFreshFragment.m24398B5(this.f20669a, (KeyEvent) obj);
            }
        });
        freshInput2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithEmailFreshFragment.m24399C5(this.f20673a, view2);
            }
        });
        c20212jM24420v5.f59319b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithEmailFreshFragment.m24400D5(this.f20681a, view2);
            }
        });
        c20212jM24420v5.f59328k.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithEmailFreshFragment.m24401E5(this.f20685a, view2);
            }
        });
        c20212jM24420v5.f59330m.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithEmailFreshFragment.m24402F5(this.f20688a, view2);
            }
        });
        c20212jM24420v5.f59321d.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithEmailFreshFragment.m24403G5(this.f20692a, view2);
            }
        });
        this.onKeyboardListener.m16026b(this);
        m24417u5();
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
        AbstractC15151a.m52886a().mo52887a().mo52916i(this);
    }

    @Override // p040bl.InterfaceC3426o
    /* renamed from: s */
    public boolean mo15285s() {
        return false;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
    }

    /* renamed from: v5 */
    public final C20212j m24420v5() {
        return (C20212j) this.binding.getValue(this, f20550I0[0]);
    }

    /* renamed from: x5 */
    public final BindPhoneWithEmailFreshViewModel m24421x5() {
        return (BindPhoneWithEmailFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: y5 */
    public final C18951i m24422y5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
