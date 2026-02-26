package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.AbstractC2094x;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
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
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.loginUnified.C6368a;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.AgreementTextView;
import gl.C14921d;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20226x;
import p777yc.AbstractC23181c;
import pk.AbstractC20244o;
import pk.C20247r;

@Metadata(m57990d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 J2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010C\u001a\u00020>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010I\u001a\u00020D8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006L"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "D5", "Lcom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedUiState;", "uiState", "z5", "(Lcom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedUiState;)V", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "I3", "E3", "Lll/i;", "A0", "Lll/i;", "I5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshViewModel;", "B0", "Lkotlin/Lazy;", "H5", "()Lcom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshViewModel;", "viewModel", "Lpi/x;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "F5", "()Lpi/x;", "binding", "Lik/b;", "D0", "G5", "()Lik/b;", "navigator", "Lcl/f;", "E0", "Lcl/f;", "onKeyboardListener", "Lgl/d;", "F0", "Lgl/d;", "emailDomainSuggestionsAdapter", "Lkotlin/Function0;", "G0", "Lkotlin/jvm/functions/Function0;", "closeButtonClickEvent", "Lcom/aliexpress/aer/core/analytics/h;", "H0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "I0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "J0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginUnifiedFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginUnifiedFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,278:1\n106#2,15:279\n68#3,3:294\n58#4,23:297\n93#4,3:320\n262#5,2:323\n262#5,2:325\n262#5,2:327\n262#5,2:329\n*S KotlinDebug\n*F\n+ 1 LoginUnifiedFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshFragment\n*L\n49#1:279,15\n51#1:294,3\n111#1:297,23\n111#1:320,3\n57#1:323,2\n58#1:325,2\n59#1:327,2\n60#1:329,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginUnifiedFreshFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: F0, reason: from kotlin metadata */
    public final C14921d emailDomainSuggestionsAdapter;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Function0 closeButtonClickEvent;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: I0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: K0 */
    public static final /* synthetic */ KProperty[] f20974K0 = {Reflection.property1(new PropertyReference1Impl(LoginUnifiedFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginUnifiedFreshFragmentBinding;", 0))};

    /* renamed from: J0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginUnifiedFreshFragment m25127a() {
            return new LoginUnifiedFreshFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$b */
    public /* synthetic */ class C6383b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20984a;

        static {
            int[] iArr = new int[LoginUnifiedUiState.ScreenState.values().length];
            try {
                iArr[LoginUnifiedUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginUnifiedUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginUnifiedUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20984a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$c */
    public static final class C6384c implements C20247r.a {
        public C6384c() {
        }

        @Override // pk.C20247r.a
        /* renamed from: a */
        public void mo24993a(AbstractC20244o credential) {
            Intrinsics.checkNotNullParameter(credential, "credential");
            LoginUnifiedFreshFragment.this.m25124H5().m25172C0(credential);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$d */
    public static final class C6386d implements TextWatcher {
        public C6386d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginUnifiedFreshFragment.this.m25124H5().m25176M0(String.valueOf(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public LoginUnifiedFreshFragment() {
        super(AbstractC23181c.f68988B);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFreshFragment.m25105T5(this.f21013a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginUnifiedFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginUnifiedFreshFragment, C20226x>() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20226x invoke(@NotNull LoginUnifiedFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20226x.m64750a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFreshFragment.m25095J5(this.f21025a);
            }
        });
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshFragment.m25097L5(this.f21026a, ((Boolean) obj).booleanValue());
            }
        });
        this.emailDomainSuggestionsAdapter = new C14921d(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshFragment.m25093E5(this.f21027a, (String) obj);
            }
        });
        this.closeButtonClickEvent = new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFreshFragment.m25091C5(this.f21028a);
            }
        };
        this.analytics = new C4777h(new C6368a().m25082c());
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: A5 */
    public static final void m25089A5(C20226x c20226x) {
        c20226x.f59485h.m11860t1(0);
    }

    /* renamed from: B5 */
    public static final Unit m25090B5(C5674c0 c5674c0, LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
        AgreementBottomSheet agreementBottomSheetM25088a = AgreementBottomSheet.INSTANCE.m25088a(c5674c0.m22903n());
        agreementBottomSheetM25088a.mo75d5(loginUnifiedFreshFragment.m9622s4(), agreementBottomSheetM25088a.getClass().getCanonicalName());
        return Unit.INSTANCE;
    }

    /* renamed from: C5 */
    public static final Unit m25091C5(LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
        loginUnifiedFreshFragment.m25124H5().m25181x0();
        return Unit.INSTANCE;
    }

    /* renamed from: D5 */
    private final void m25092D5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new LoginUnifiedFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: E5 */
    public static final Unit m25093E5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, String suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        FreshInput freshInput = loginUnifiedFreshFragment.m25123F5().f59483f;
        String str = StringsKt.substringBefore(freshInput.getEditText().getText().toString(), '@', "") + "@" + suggestion;
        freshInput.setText(str);
        freshInput.getEditText().setSelection(str.length());
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    private final C15407b m25094G5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: J5 */
    public static final FragmentActivity m25095J5(LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginUnifiedFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: K5 */
    public static final Unit m25096K5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("EMAIL_FROM_PASSWORD_RECOVERY");
        if (string == null) {
            string = "";
        }
        if (!StringsKt.isBlank(string)) {
            loginUnifiedFreshFragment.m25123F5().f59483f.setText(string);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final Unit m25097L5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, boolean z11) {
        C20226x c20226xM25123F5 = loginUnifiedFreshFragment.m25123F5();
        AerButton bottomButton = c20226xM25123F5.f59480c;
        Intrinsics.checkNotNullExpressionValue(bottomButton, "bottomButton");
        bottomButton.setVisibility(!z11 ? 0 : 8);
        AerButton bottomSecondaryButton = c20226xM25123F5.f59481d;
        Intrinsics.checkNotNullExpressionValue(bottomSecondaryButton, "bottomSecondaryButton");
        bottomSecondaryButton.setVisibility(!z11 ? 0 : 8);
        AgreementTextView agreementText = c20226xM25123F5.f59479b;
        Intrinsics.checkNotNullExpressionValue(agreementText, "agreementText");
        agreementText.setVisibility(!z11 ? 0 : 8);
        RecyclerView emailDomainSuggestionsRecycler = c20226xM25123F5.f59485h;
        Intrinsics.checkNotNullExpressionValue(emailDomainSuggestionsRecycler, "emailDomainSuggestionsRecycler");
        emailDomainSuggestionsRecycler.setVisibility(z11 && loginUnifiedFreshFragment.emailDomainSuggestionsAdapter.mo11122g() > 0 && loginUnifiedFreshFragment.m25123F5().f59483f.getEditText().isFocused() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* renamed from: M5 */
    public static final void m25098M5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, View view) {
        loginUnifiedFreshFragment.m25124H5().m25182y0();
    }

    /* renamed from: N5 */
    public static final void m25099N5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, View view) {
        loginUnifiedFreshFragment.m25124H5().m25177N0();
    }

    /* renamed from: O5 */
    public static final void m25100O5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, View view) {
        loginUnifiedFreshFragment.m25124H5().m25171A0();
    }

    /* renamed from: P5 */
    public static final void m25101P5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, View view) {
        loginUnifiedFreshFragment.m25124H5().m25175H0();
    }

    /* renamed from: Q5 */
    public static final Unit m25102Q5(LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
        loginUnifiedFreshFragment.m25124H5().m25178O0();
        return Unit.INSTANCE;
    }

    /* renamed from: R5 */
    public static final Unit m25103R5(LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
        loginUnifiedFreshFragment.m25124H5().m25174F0();
        return Unit.INSTANCE;
    }

    /* renamed from: S5 */
    public static final boolean m25104S5(LoginUnifiedFreshFragment loginUnifiedFreshFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        loginUnifiedFreshFragment.m25124H5().m25173E0();
        return false;
    }

    /* renamed from: T5 */
    public static final C2169q0.b m25105T5(LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
        return loginUnifiedFreshFragment.m25125I5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        AbstractC15417a.m53525a(this);
    }

    /* renamed from: F5 */
    public final C20226x m25123F5() {
        return (C20226x) this.binding.getValue(this, f20974K0[0]);
    }

    /* renamed from: H5 */
    public final LoginUnifiedFreshViewModel m25124H5() {
        return (LoginUnifiedFreshViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        AbstractC15417a.m53526b(this);
    }

    /* renamed from: I5 */
    public final C18951i m25125I5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        this.onKeyboardListener.m16026b(this);
        if (Build.VERSION.SDK_INT >= 26) {
            EditText editText = m25123F5().f59483f.getEditText();
            editText.setImportantForAutofill(1);
            editText.setAutofillHints(new String[]{"emailAddress", "phone"});
            EditText editText2 = m25123F5().f59487j;
            editText2.setImportantForAutofill(1);
            editText2.setAutofillHints(new String[]{"password"});
            Intrinsics.checkNotNull(editText2);
            editText2.addTextChangedListener(new C6386d());
        }
        C20226x c20226xM25123F5 = m25123F5();
        c20226xM25123F5.f59485h.setAdapter(this.emailDomainSuggestionsAdapter);
        c20226xM25123F5.f59482e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFreshFragment.m25098M5(this.f21032a, view2);
            }
        });
        c20226xM25123F5.f59486i.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFreshFragment.m25099N5(this.f21033a, view2);
            }
        });
        c20226xM25123F5.f59480c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFreshFragment.m25100O5(this.f21034a, view2);
            }
        });
        c20226xM25123F5.f59481d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFreshFragment.m25101P5(this.f21014a, view2);
            }
        });
        AgreementTextView agreementTextView = c20226xM25123F5.f59479b;
        agreementTextView.setMovementMethod(LinkMovementMethod.getInstance());
        agreementTextView.setOnUserAgreementClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFreshFragment.m25102Q5(this.f21021a);
            }
        });
        agreementTextView.setOnDetailClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFreshFragment.m25103R5(this.f21022a);
            }
        });
        c20226xM25123F5.f59491n.m22445h(this.closeButtonClickEvent);
        c20226xM25123F5.f59483f.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return LoginUnifiedFreshFragment.m25104S5(this.f21023a, view2, motionEvent);
            }
        });
        m25092D5();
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
        AbstractC15151a.m52886a().mo52887a().mo52908a(this);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        AbstractC2094x.m10118c(this, "PASSWORD_RECOVERY_REQUEST", new Function2() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LoginUnifiedFreshFragment.m25096K5(this.f21024a, (String) obj, (Bundle) obj2);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* renamed from: z5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25126z5(com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedUiState r11) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshFragment.m25126z5(com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState):void");
    }
}
