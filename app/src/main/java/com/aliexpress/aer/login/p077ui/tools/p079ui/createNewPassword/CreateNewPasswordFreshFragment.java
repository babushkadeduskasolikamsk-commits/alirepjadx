package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordUiState;
import il.AbstractC15417a;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p040bl.C3423l;
import p040bl.C3424m;
import p040bl.InterfaceC3415d;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22255g;
import p678vk.C22522d;
import p818zj.C23423c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0014X\u0094\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006="}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "r5", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordUiState;", "uiState", "q5", "(Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordUiState;)V", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordFreshViewModel;", "A0", "Lkotlin/Lazy;", "w5", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordFreshViewModel;", "viewModel", "Lvk/d;", "B0", "Lby/kirich1409/viewbindingdelegate/f;", "t5", "()Lvk/d;", "binding", "Lbl/d;", "C0", "Lkotlin/properties/ReadOnlyProperty;", "v5", "()Lbl/d;", "navigator", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordConfig;", "D0", "u5", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordConfig;", "config", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "E0", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "userCredentialsChangeAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "F0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "G0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "H0", "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nCreateNewPasswordFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateNewPasswordFreshFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 NavigatorRegistry.kt\ncom/aliexpress/aer/login/ui/tools/navigation/NavigatorRegistryKt\n+ 5 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,192:1\n106#2,15:193\n68#3,3:208\n50#4:211\n58#5,23:212\n93#5,3:235\n58#5,23:238\n93#5,3:261\n*S KotlinDebug\n*F\n+ 1 CreateNewPasswordFreshFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordFreshFragment\n*L\n32#1:193,15\n34#1:208,3\n36#1:211\n79#1:212,23\n79#1:235,3\n83#1:238,23\n83#1:261,3\n*E\n"})
/* loaded from: classes4.dex */
public final class CreateNewPasswordFreshFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: B0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: C0, reason: from kotlin metadata */
    public final ReadOnlyProperty navigator;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: E0, reason: from kotlin metadata */
    public final UserCredentialsChangeAnalyticsImpl userCredentialsChangeAnalytics;

    /* renamed from: F0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: I0 */
    public static final /* synthetic */ KProperty[] f21733I0 = {Reflection.property1(new PropertyReference1Impl(CreateNewPasswordFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/CreateNewPasswordFreshFragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(CreateNewPasswordFreshFragment.class, "navigator", "getNavigator()Lcom/aliexpress/aer/login/ui/tools/navigation/CreateNewPasswordNavigator;", 0))};

    /* renamed from: H0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final CreateNewPasswordFreshFragment m26253a(CreateNewPasswordConfig config, InterfaceC3415d navigator) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            CreateNewPasswordFreshFragment createNewPasswordFreshFragment = new CreateNewPasswordFreshFragment();
            C3424m.f11988a.m15283d(navigator);
            Bundle bundle = new Bundle();
            bundle.putParcelable("config", config);
            createNewPasswordFreshFragment.m9642z4(bundle);
            return createNewPasswordFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$b */
    public /* synthetic */ class C6851b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21741a;

        static {
            int[] iArr = new int[CreateNewPasswordUiState.ScreenState.values().length];
            try {
                iArr[CreateNewPasswordUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreateNewPasswordUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreateNewPasswordUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21741a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$c */
    public static final class C6852c extends AbstractC0472t {
        public C6852c() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            CreateNewPasswordFreshFragment.this.userCredentialsChangeAnalytics.mo19578b();
            FragmentActivity fragmentActivityM9576d2 = CreateNewPasswordFreshFragment.this.m9576d2();
            if (fragmentActivityM9576d2 != null) {
                fragmentActivityM9576d2.finish();
            }
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$d */
    public static final class C6854d implements TextWatcher {
        public C6854d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CreateNewPasswordFreshFragment.this.m26252w5().m26274i0(String.valueOf(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$e */
    public static final class C6855e implements TextWatcher {
        public C6855e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CreateNewPasswordFreshFragment.this.m26252w5().m26273h0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public CreateNewPasswordFreshFragment() {
        super(AbstractC21888e.f65133d);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateNewPasswordFreshFragment.m26234B5(this.f21856a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(CreateNewPasswordFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<CreateNewPasswordFreshFragment, C22522d>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22522d invoke(@NotNull CreateNewPasswordFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22522d.m71843a(fragment.m9628u4());
            }
        });
        this.navigator = new C3423l(InterfaceC3415d.class);
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateNewPasswordFreshFragment.m26244s5(this.f21857a);
            }
        });
        UserCredentialsChangeAnalyticsImpl userCredentialsChangeAnalyticsImpl = new UserCredentialsChangeAnalyticsImpl();
        this.userCredentialsChangeAnalytics = userCredentialsChangeAnalyticsImpl;
        this.analytics = new C4777h(userCredentialsChangeAnalyticsImpl.getCom.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys.V2_PAGENAME java.lang.String());
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: A5 */
    public static final void m26233A5(CreateNewPasswordFreshFragment createNewPasswordFreshFragment, C22522d c22522d, View view) {
        createNewPasswordFreshFragment.m26252w5().m26275j0(c22522d.f66927h.getText().toString(), c22522d.f66928i.getText().toString());
        createNewPasswordFreshFragment.userCredentialsChangeAnalytics.m25992a("password");
    }

    /* renamed from: B5 */
    public static final C2169q0.b m26234B5(CreateNewPasswordFreshFragment createNewPasswordFreshFragment) {
        return createNewPasswordFreshFragment.m26251u5().getViewModelFactory();
    }

    /* renamed from: r5 */
    private final void m26243r5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new CreateNewPasswordFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: s5 */
    public static final CreateNewPasswordConfig m26244s5(CreateNewPasswordFreshFragment createNewPasswordFreshFragment) {
        Parcelable parcelable = createNewPasswordFreshFragment.m9616q4().getParcelable("config");
        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordConfig");
        return (CreateNewPasswordConfig) parcelable;
    }

    /* renamed from: v5 */
    private final InterfaceC3415d m26245v5() {
        return (InterfaceC3415d) this.navigator.getValue(this, f21733I0[1]);
    }

    /* renamed from: x5 */
    public static final Unit m26246x5(CreateNewPasswordFreshFragment createNewPasswordFreshFragment) {
        createNewPasswordFreshFragment.userCredentialsChangeAnalytics.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: y5 */
    public static final Unit m26247y5(CreateNewPasswordFreshFragment createNewPasswordFreshFragment) {
        createNewPasswordFreshFragment.userCredentialsChangeAnalytics.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: z5 */
    public static final boolean m26248z5(CreateNewPasswordFreshFragment createNewPasswordFreshFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        createNewPasswordFreshFragment.userCredentialsChangeAnalytics.m25995f("password");
        return false;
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
        m26252w5().m26272g0(m26251u5().getViewModelConfig());
        final C22522d c22522dM26250t5 = m26250t5();
        c22522dM26250t5.f66926g.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateNewPasswordFreshFragment.m26246x5(this.f21800a);
            }
        });
        c22522dM26250t5.f66926g.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateNewPasswordFreshFragment.m26247y5(this.f21801a);
            }
        });
        c22522dM26250t5.f66927h.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return CreateNewPasswordFreshFragment.m26248z5(this.f21802a, view2, motionEvent);
            }
        });
        c22522dM26250t5.f66927h.getEditText().addTextChangedListener(new C6854d());
        c22522dM26250t5.f66928i.getEditText().addTextChangedListener(new C6855e());
        c22522dM26250t5.f66921b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CreateNewPasswordFreshFragment.m26233A5(this.f21854a, c22522dM26250t5, view2);
            }
        });
        m26243r5();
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
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        m9613p4().mo1132N0().m1172i(this, new C6852c());
    }

    /* renamed from: q5 */
    public final void m26249q5(CreateNewPasswordUiState uiState) {
        C22522d c22522dM26250t5 = m26250t5();
        int i11 = C6851b.f21741a[uiState.m26281e().ordinal()];
        if (i11 == 1) {
            CircularProgressView loadingView = c22522dM26250t5.f66924e;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = c22522dM26250t5.f66922c;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ConstraintLayout mainContainer = c22522dM26250t5.f66925f;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            CircularProgressView loadingView2 = c22522dM26250t5.f66924e;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = c22522dM26250t5.f66922c;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ConstraintLayout mainContainer2 = c22522dM26250t5.f66925f;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CircularProgressView loadingView3 = c22522dM26250t5.f66924e;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = c22522dM26250t5.f66922c;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ConstraintLayout mainContainer3 = c22522dM26250t5.f66925f;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        }
        c22522dM26250t5.f66927h.setEnabled(!uiState.m26284h());
        c22522dM26250t5.f66928i.setEnabled(!uiState.m26284h());
        if (uiState.m26284h()) {
            c22522dM26250t5.f66921b.m22457l();
        } else {
            c22522dM26250t5.f66921b.m22456k();
        }
        if (uiState.m26285i()) {
            c22522dM26250t5.f66928i.m22583M(AbstractC21890g.f65188m);
        } else {
            c22522dM26250t5.f66928i.m22580G();
        }
        c22522dM26250t5.f66921b.setEnabled(uiState.m26283g());
        c22522dM26250t5.f66929j.setRules(uiState.m26280d());
        CreateNewPasswordUiState.AbstractC6857a abstractC6857aM26282f = uiState.m26282f();
        if (abstractC6857aM26282f != null) {
            if (!(abstractC6857aM26282f instanceof CreateNewPasswordUiState.AbstractC6857a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            String strM26286a = ((CreateNewPasswordUiState.AbstractC6857a.a) abstractC6857aM26282f).m26286a();
            if (strM26286a == null) {
                strM26286a = m9539N2(AbstractC20861f.f61763a);
                Intrinsics.checkNotNullExpressionValue(strM26286a, "getString(...)");
            }
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74134f(c23423c, contextM9619r4, strM26286a, false, 4, null);
            m26252w5().clean();
        }
        Function1 function1M26279c = uiState.m26279c();
        if (function1M26279c != null) {
            function1M26279c.invoke(m26245v5());
            m26252w5().clean();
        }
    }

    /* renamed from: t5 */
    public final C22522d m26250t5() {
        return (C22522d) this.binding.getValue(this, f21733I0[0]);
    }

    /* renamed from: u5 */
    public final CreateNewPasswordConfig m26251u5() {
        return (CreateNewPasswordConfig) this.config.getValue();
    }

    /* renamed from: w5 */
    public final CreateNewPasswordFreshViewModel m26252w5() {
        return (CreateNewPasswordFreshViewModel) this.viewModel.getValue();
    }
}
