package com.aliexpress.aer.login.p077ui.loginUnified;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import androidx.fragment.app.AbstractC2094x;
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
import cl.AbstractC3707a;
import cl.C3712f;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView;
import com.aliexpress.aer.login.p077ui.snsList.SnsListHorizontalView;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.AbstractC18949g;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20225w;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import p802z2.AbstractC23300b;
import p818zj.C23423c;
import pk.AbstractC20244o;
import pk.AbstractC20248s;
import pk.C20247r;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0085\u00012\u00020\u00012\u00020\u0002:\u0002\u0083\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010*\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00070F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR&\u0010R\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\u00070L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR \u0010V\u001a\b\u0012\u0004\u0012\u00020\u00070F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010H\u001a\u0004\bT\u0010UR(\u0010Z\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010W\u0012\u0004\u0012\u00020\u00070L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010O\u001a\u0004\bY\u0010QR+\u0010c\u001a\u00020[2\u0006\u0010\\\u001a\u00020[8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR+\u0010j\u001a\u00020d2\u0006\u0010\\\u001a\u00020d8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\be\u0010^\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR7\u0010r\u001a\b\u0012\u0004\u0012\u00020l0k2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020l0k8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bm\u0010^\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR,\u0010v\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0k\u0012\u0004\u0012\u00020\u00070L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010O\u001a\u0004\bu\u0010QRA\u0010}\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020\u00070L¢\u0006\f\bx\u0012\b\by\u0012\u0004\b\b(z\u0012\u0004\u0012\u00020\u00070L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b{\u0010O\u001a\u0004\b|\u0010QR.\u0010\u0081\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020~0k\u0012\u0004\u0012\u00020\u00070L8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\u007f\u0010O\u001a\u0005\b\u0080\u0001\u0010QR)\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00070L8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010O\u001a\u0005\b\u0083\u0001\u0010Q¨\u0006\u0086\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedView;", "<init>", "()V", "Landroid/content/Context;", "context", "", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lll/i;", "E0", "Lll/i;", "W5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedViewModel;", "F0", "Lkotlin/Lazy;", "V5", "()Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedViewModel;", "viewModel", "Lcom/aliexpress/aer/login/ui/loginUnified/a;", "G0", "Lcom/aliexpress/aer/login/ui/loginUnified/a;", "loginUnifiedAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "H0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lpi/w;", "I0", "Lby/kirich1409/viewbindingdelegate/f;", "T5", "()Lpi/w;", "binding", "Lik/b;", "J0", "U5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar;", "K0", "Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar;", "navBar", "Lcom/aliexpress/aer/login/data/repositories/c0;", "L0", "Lcom/aliexpress/aer/login/data/repositories/c0;", "layout", "Lcl/f;", "M0", "Lcl/f;", "onKeyboardListener", "Lgl/d;", "N0", "Lgl/d;", "emailDomainSuggestionsAdapter", "Lkotlin/Function0;", "O0", "Lkotlin/jvm/functions/Function0;", "backButtonClickEvent", "P0", "closeButtonClickEvent", "Lkotlin/Function1;", "Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedView$a;", "Q0", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "showToastError", "R0", "A", "()Lkotlin/jvm/functions/Function0;", "showNoNetwork", "Lcl/a;", "S0", "i", "setInputError", "Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedView$ScreenContentState;", "<set-?>", "T0", "Lsummer/c;", "h", "()Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedView$ScreenContentState;", "d0", "(Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedView$ScreenContentState;)V", "screenContentState", "", "U0", "t", "()Z", "z", "(Z)V", "isLoadingWithVisibleContent", "", "", "V0", MtopJSBridge.MtopJSParam.f38572V, "()Ljava/util/List;", "n", "(Ljava/util/List;)V", "emailDomainSuggestions", "Lcom/aliexpress/aer/login/tools/mask/PhoneMask;", "W0", "x", "applyPhoneMasks", "Lik/a;", "Lkotlin/ParameterName;", "name", "command", "X0", "getExecuteNavigation", "executeNavigation", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "Y0", "l", "applySnsList", "Z0", "a", "applyLayout", "a1", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginUnifiedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginUnifiedFragment.kt\ncom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,258:1\n106#2,15:259\n68#3,3:274\n58#4,23:277\n93#4,3:300\n262#5,2:303\n*S KotlinDebug\n*F\n+ 1 LoginUnifiedFragment.kt\ncom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedFragment\n*L\n51#1:259,15\n57#1:274,3\n208#1:277,23\n208#1:300,3\n66#1:303,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginUnifiedFragment extends AbstractC4830u implements LoginUnifiedView {

    /* renamed from: E0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: G0, reason: from kotlin metadata */
    public final C6368a loginUnifiedAnalytics;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: I0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: K0, reason: from kotlin metadata */
    public AerTopNavigationBar navBar;

    /* renamed from: L0, reason: from kotlin metadata */
    public C5674c0 layout;

    /* renamed from: M0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: N0, reason: from kotlin metadata */
    public final C14921d emailDomainSuggestionsAdapter;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Function0 backButtonClickEvent;

    /* renamed from: P0, reason: from kotlin metadata */
    public final Function0 closeButtonClickEvent;

    /* renamed from: Q0, reason: from kotlin metadata */
    public final Function1 showToastError;

    /* renamed from: R0, reason: from kotlin metadata */
    public final Function0 showNoNetwork;

    /* renamed from: S0, reason: from kotlin metadata */
    public final Function1 setInputError;

    /* renamed from: T0, reason: from kotlin metadata */
    public final C21609c screenContentState;

    /* renamed from: U0, reason: from kotlin metadata */
    public final C21609c isLoadingWithVisibleContent;

    /* renamed from: V0, reason: from kotlin metadata */
    public final C21609c emailDomainSuggestions;

    /* renamed from: W0, reason: from kotlin metadata */
    public final Function1 applyPhoneMasks;

    /* renamed from: X0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final Function1 applySnsList;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final Function1 applyLayout;

    /* renamed from: b1 */
    public static final /* synthetic */ KProperty[] f20908b1 = {Reflection.property1(new PropertyReference1Impl(LoginUnifiedFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginUnifiedFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginUnifiedFragment.class, "screenContentState", "getScreenContentState()Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedView$ScreenContentState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginUnifiedFragment.class, "isLoadingWithVisibleContent", "isLoadingWithVisibleContent()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginUnifiedFragment.class, "emailDomainSuggestions", "getEmailDomainSuggestions()Ljava/util/List;", 0))};

    /* renamed from: a1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginUnifiedFragment m24992a() {
            return new LoginUnifiedFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$b */
    public /* synthetic */ class C6362b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20931a;

        static {
            int[] iArr = new int[LoginUnifiedView.ScreenContentState.values().length];
            try {
                iArr[LoginUnifiedView.ScreenContentState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginUnifiedView.ScreenContentState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginUnifiedView.ScreenContentState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20931a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$c */
    public static final class C6363c implements C20247r.a {
        public C6363c() {
        }

        @Override // pk.C20247r.a
        /* renamed from: a */
        public void mo24993a(AbstractC20244o credential) {
            Intrinsics.checkNotNullParameter(credential, "credential");
            LoginUnifiedFragment.this.mo19403j5().m25044T0(credential);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$d */
    public static final class C6364d implements TextWatcher {
        public C6364d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginUnifiedFragment.this.mo19403j5().m25048c1(String.valueOf(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public LoginUnifiedFragment() {
        super(AbstractC23181c.f68987A);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFragment.m24963m6(this.f21070a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginUnifiedViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$special$$inlined$viewModels$default$4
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
        C6368a c6368a = new C6368a();
        this.loginUnifiedAnalytics = c6368a;
        this.analytics = new C4777h(c6368a.m25082c());
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginUnifiedFragment, C20225w>() { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20225w invoke(@NotNull LoginUnifiedFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20225w.m64748a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFragment.m24947Y5(this.f21045a);
            }
        });
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24949a6(this.f21046a, ((Boolean) obj).booleanValue());
            }
        });
        this.emailDomainSuggestionsAdapter = new C14921d(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24941P5(this.f21047a, (String) obj);
            }
        });
        this.backButtonClickEvent = new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFragment.m24939N5(this.f21048a);
            }
        };
        this.closeButtonClickEvent = new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFragment.m24940O5(this.f21049a);
            }
        };
        this.showToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24961l6(this.f21053a, (LoginUnifiedView.AbstractC6365a) obj);
            }
        };
        this.showNoNetwork = new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFragment.m24959k6(this.f21054a);
            }
        };
        this.setInputError = new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24958j6(this.f21055a, (AbstractC3707a) obj);
            }
        };
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.screenContentState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24957i6(this.f21056a, (LoginUnifiedView.ScreenContentState) obj);
            }
        });
        this.isLoadingWithVisibleContent = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24946X5(this.f20962a, ((Boolean) obj).booleanValue());
            }
        });
        this.emailDomainSuggestions = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24942Q5(this.f20966a, (List) obj);
            }
        });
        this.applyPhoneMasks = new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24937L5(this.f20967a, (List) obj);
            }
        };
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24944S5(this.f20968a, (Function1) obj);
            }
        };
        this.applySnsList = new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24938M5(this.f21040a, (List) obj);
            }
        };
        this.applyLayout = new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFragment.m24936K5(this.f21044a, (C5674c0) obj);
            }
        };
    }

    /* renamed from: K5 */
    public static final Unit m24936K5(LoginUnifiedFragment loginUnifiedFragment, C5674c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginUnifiedFragment.layout = it;
        C20225w c20225wM24978T5 = loginUnifiedFragment.m24978T5();
        c20225wM24978T5.f59477o.setText(it.m22904o());
        c20225wM24978T5.f59467e.setHint(it.m22897h());
        c20225wM24978T5.f59465c.setText(it.m22892c());
        c20225wM24978T5.f59475m.setText(it.m22900k());
        c20225wM24978T5.f59466d.setText(it.m22898i());
        c20225wM24978T5.f59472j.setText(it.m22895f());
        c20225wM24978T5.f59464b.setText(AbstractC23300b.m73718a(it.m22902m(), 63));
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final Unit m24937L5(LoginUnifiedFragment loginUnifiedFragment, List masks) {
        Intrinsics.checkNotNullParameter(masks, "masks");
        SlidingHintAerInput credentialInput = loginUnifiedFragment.m24978T5().f59467e;
        Intrinsics.checkNotNullExpressionValue(credentialInput, "credentialInput");
        AbstractC20248s.m64806a(credentialInput, masks, loginUnifiedFragment.new C6363c());
        return Unit.INSTANCE;
    }

    /* renamed from: M5 */
    public static final Unit m24938M5(LoginUnifiedFragment loginUnifiedFragment, List snsList) {
        Intrinsics.checkNotNullParameter(snsList, "snsList");
        SnsListHorizontalView snsListHorizontalView = loginUnifiedFragment.m24978T5().f59476n;
        Context contextM9619r4 = loginUnifiedFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        snsListHorizontalView.m25762G(AbstractC18949g.m60857b(contextM9619r4, snsList), loginUnifiedFragment.mo19403j5());
        return Unit.INSTANCE;
    }

    /* renamed from: N5 */
    public static final Unit m24939N5(LoginUnifiedFragment loginUnifiedFragment) {
        loginUnifiedFragment.mo19403j5().m25040N0();
        return Unit.INSTANCE;
    }

    /* renamed from: O5 */
    public static final Unit m24940O5(LoginUnifiedFragment loginUnifiedFragment) {
        loginUnifiedFragment.mo19403j5().m25041O0();
        return Unit.INSTANCE;
    }

    /* renamed from: P5 */
    public static final Unit m24941P5(LoginUnifiedFragment loginUnifiedFragment, String suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        SlidingHintAerInput slidingHintAerInput = loginUnifiedFragment.m24978T5().f59467e;
        String str = StringsKt.substringBefore(slidingHintAerInput.getEditText().getText().toString(), '@', "") + "@" + suggestion;
        slidingHintAerInput.setText(str);
        slidingHintAerInput.getEditText().setSelection(str.length());
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final Unit m24942Q5(final LoginUnifiedFragment loginUnifiedFragment, List suggestions) {
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        loginUnifiedFragment.emailDomainSuggestionsAdapter.m12439N(suggestions, new Runnable() { // from class: com.aliexpress.aer.login.ui.loginUnified.s
            @Override // java.lang.Runnable
            public final void run() {
                LoginUnifiedFragment.m24943R5(this.f21057a);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: R5 */
    public static final void m24943R5(LoginUnifiedFragment loginUnifiedFragment) {
        loginUnifiedFragment.m24978T5().f59469g.m11860t1(0);
    }

    /* renamed from: S5 */
    public static final Unit m24944S5(LoginUnifiedFragment loginUnifiedFragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(loginUnifiedFragment.m24945U5());
        return Unit.INSTANCE;
    }

    /* renamed from: U5 */
    private final C15407b m24945U5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: X5 */
    public static final Unit m24946X5(LoginUnifiedFragment loginUnifiedFragment, boolean z11) {
        loginUnifiedFragment.m24978T5().f59467e.setEnabled(!z11);
        if (z11) {
            loginUnifiedFragment.m24978T5().f59465c.m22457l();
        } else {
            loginUnifiedFragment.m24978T5().f59465c.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Y5 */
    public static final FragmentActivity m24947Y5(LoginUnifiedFragment loginUnifiedFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginUnifiedFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: Z5 */
    public static final Unit m24948Z5(LoginUnifiedFragment loginUnifiedFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("EMAIL_FROM_PASSWORD_RECOVERY");
        if (string == null) {
            string = "";
        }
        if (!StringsKt.isBlank(string)) {
            loginUnifiedFragment.m24978T5().f59467e.setText(string);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: a6 */
    public static final Unit m24949a6(LoginUnifiedFragment loginUnifiedFragment, boolean z11) {
        RecyclerView emailDomainSuggestionsRecycler = loginUnifiedFragment.m24978T5().f59469g;
        Intrinsics.checkNotNullExpressionValue(emailDomainSuggestionsRecycler, "emailDomainSuggestionsRecycler");
        emailDomainSuggestionsRecycler.setVisibility(z11 && loginUnifiedFragment.emailDomainSuggestionsAdapter.mo11122g() > 0 && loginUnifiedFragment.m24978T5().f59467e.getEditText().isFocused() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* renamed from: b6 */
    public static final void m24950b6(LoginUnifiedFragment loginUnifiedFragment, View view) {
        loginUnifiedFragment.mo19403j5().m25042P0();
    }

    /* renamed from: c6 */
    public static final void m24951c6(LoginUnifiedFragment loginUnifiedFragment, View view) {
        loginUnifiedFragment.mo19403j5().m25049d1();
    }

    /* renamed from: d6 */
    public static final void m24952d6(LoginUnifiedFragment loginUnifiedFragment, View view) {
        loginUnifiedFragment.mo19403j5().m25043R0();
    }

    /* renamed from: e6 */
    public static final void m24953e6(LoginUnifiedFragment loginUnifiedFragment, View view) {
        loginUnifiedFragment.mo19403j5().m25047X0();
    }

    /* renamed from: f6 */
    public static final Unit m24954f6(LoginUnifiedFragment loginUnifiedFragment) {
        loginUnifiedFragment.mo19403j5().m25050e1();
        return Unit.INSTANCE;
    }

    /* renamed from: g6 */
    public static final Unit m24955g6(LoginUnifiedFragment loginUnifiedFragment) {
        loginUnifiedFragment.mo19403j5().m25046V0();
        return Unit.INSTANCE;
    }

    /* renamed from: h6 */
    public static final boolean m24956h6(LoginUnifiedFragment loginUnifiedFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        loginUnifiedFragment.mo19403j5().m25045U0();
        return false;
    }

    /* renamed from: i6 */
    public static final Unit m24957i6(LoginUnifiedFragment loginUnifiedFragment, LoginUnifiedView.ScreenContentState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        int i11 = C6362b.f20931a[screenState.ordinal()];
        if (i11 == 1) {
            ProgressBar loadingView = loginUnifiedFragment.m24978T5().f59473k;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = loginUnifiedFragment.m24978T5().f59470h;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ScrollView mainContainer = loginUnifiedFragment.m24978T5().f59474l;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            ProgressBar loadingView2 = loginUnifiedFragment.m24978T5().f59473k;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = loginUnifiedFragment.m24978T5().f59470h;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ScrollView mainContainer2 = loginUnifiedFragment.m24978T5().f59474l;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ProgressBar loadingView3 = loginUnifiedFragment.m24978T5().f59473k;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = loginUnifiedFragment.m24978T5().f59470h;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ScrollView mainContainer3 = loginUnifiedFragment.m24978T5().f59474l;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: j6 */
    public static final Unit m24958j6(LoginUnifiedFragment loginUnifiedFragment, AbstractC3707a abstractC3707a) {
        String strM16009a;
        if (abstractC3707a == null) {
            loginUnifiedFragment.m24978T5().f59467e.m22608g();
        } else {
            C5674c0 c5674c0 = null;
            if (abstractC3707a instanceof AbstractC3707a.a) {
                C5674c0 c5674c02 = loginUnifiedFragment.layout;
                if (c5674c02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layout");
                } else {
                    c5674c0 = c5674c02;
                }
                strM16009a = c5674c0.m22893d();
            } else if (abstractC3707a instanceof AbstractC3707a.c) {
                C5674c0 c5674c03 = loginUnifiedFragment.layout;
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
            loginUnifiedFragment.m24978T5().f59467e.setError(strM16009a);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: k6 */
    public static final Unit m24959k6(LoginUnifiedFragment loginUnifiedFragment) {
        AbstractC6074r.m24171b(loginUnifiedFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: l6 */
    public static final Unit m24961l6(LoginUnifiedFragment loginUnifiedFragment, LoginUnifiedView.AbstractC6365a error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (!(error instanceof LoginUnifiedView.AbstractC6365a.a)) {
            throw new NoWhenBranchMatchedException();
        }
        String strM24994a = ((LoginUnifiedView.AbstractC6365a.a) error).m24994a();
        if (strM24994a == null) {
            strM24994a = loginUnifiedFragment.m9539N2(AbstractC23182d.f69060S);
            Intrinsics.checkNotNullExpressionValue(strM24994a, "getString(...)");
        }
        String str = strM24994a;
        Intrinsics.checkNotNull(str);
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = loginUnifiedFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: m6 */
    public static final C2169q0.b m24963m6(LoginUnifiedFragment loginUnifiedFragment) {
        return loginUnifiedFragment.m24980W5();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: A, reason: from getter */
    public Function0 getShowNoNetwork() {
        return this.showNoNetwork;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        this.onKeyboardListener.m16026b(this);
        if (Build.VERSION.SDK_INT >= 26) {
            EditText editText = m24978T5().f59467e.getEditText();
            editText.setImportantForAutofill(1);
            editText.setAutofillHints(new String[]{"emailAddress", "phone"});
            EditText editText2 = m24978T5().f59471i;
            editText2.setImportantForAutofill(1);
            editText2.setAutofillHints(new String[]{"password"});
            Intrinsics.checkNotNull(editText2);
            editText2.addTextChangedListener(new C6364d());
        }
        m24978T5().f59469g.setAdapter(this.emailDomainSuggestionsAdapter);
        m24978T5().f59465c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFragment.m24950b6(this.f21052a, view2);
            }
        });
        m24978T5().f59470h.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFragment.m24951c6(this.f21058a, view2);
            }
        });
        m24978T5().f59466d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFragment.m24952d6(this.f21059a, view2);
            }
        });
        m24978T5().f59472j.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginUnifiedFragment.m24953e6(this.f21060a, view2);
            }
        });
        m24978T5().f59464b.setMovementMethod(LinkMovementMethod.getInstance());
        m24978T5().f59464b.setOnUserAgreementClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFragment.m24954f6(this.f21061a);
            }
        });
        m24978T5().f59464b.setOnDetailClickListener(new Function0() { // from class: com.aliexpress.aer.login.ui.loginUnified.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginUnifiedFragment.m24955g6(this.f21068a);
            }
        });
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        Intrinsics.checkNotNull(fragmentActivityM9576d2, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        AerTopNavigationBar aerTopNavigationBarM23452z2 = ((LoginActivity) fragmentActivityM9576d2).m23452z2();
        aerTopNavigationBarM23452z2.m22444g(this.backButtonClickEvent);
        aerTopNavigationBarM23452z2.m22445h(this.closeButtonClickEvent);
        this.navBar = aerTopNavigationBarM23452z2;
        m24978T5().f59467e.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.loginUnified.y
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return LoginUnifiedFragment.m24956h6(this.f21069a, view2, motionEvent);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    /* renamed from: T5 */
    public final C20225w m24978T5() {
        return (C20225w) this.binding.getValue(this, f20908b1[0]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: V5, reason: merged with bridge method [inline-methods] */
    public LoginUnifiedViewModel mo19403j5() {
        return (LoginUnifiedViewModel) this.viewModel.getValue();
    }

    /* renamed from: W5 */
    public final C18951i m24980W5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: a, reason: from getter */
    public Function1 getApplyLayout() {
        return this.applyLayout;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: d, reason: from getter */
    public Function1 getShowToastError() {
        return this.showToastError;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: d0 */
    public void mo24983d0(LoginUnifiedView.ScreenContentState screenContentState) {
        Intrinsics.checkNotNullParameter(screenContentState, "<set-?>");
        this.screenContentState.setValue(this, f20908b1[1], screenContentState);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: h */
    public LoginUnifiedView.ScreenContentState mo24984h() {
        return (LoginUnifiedView.ScreenContentState) this.screenContentState.getValue(this, f20908b1[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: i, reason: from getter */
    public Function1 getSetInputError() {
        return this.setInputError;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: l, reason: from getter */
    public Function1 getApplySnsList() {
        return this.applySnsList;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52926s(this);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: n */
    public void mo24987n(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.emailDomainSuggestions.setValue(this, f20908b1[3], list);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        AbstractC2094x.m10118c(this, "PASSWORD_RECOVERY_REQUEST", new Function2() { // from class: com.aliexpress.aer.login.ui.loginUnified.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LoginUnifiedFragment.m24948Z5(this.f20964a, (String) obj, (Bundle) obj2);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: t */
    public boolean mo24988t() {
        return ((Boolean) this.isLoadingWithVisibleContent.getValue(this, f20908b1[2])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: v */
    public List mo24989v() {
        return (List) this.emailDomainSuggestions.getValue(this, f20908b1[3]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
        AerTopNavigationBar aerTopNavigationBar = this.navBar;
        if (aerTopNavigationBar != null) {
            if (aerTopNavigationBar != null) {
                aerTopNavigationBar.m22451r(this.backButtonClickEvent);
            }
            AerTopNavigationBar aerTopNavigationBar2 = this.navBar;
            if (aerTopNavigationBar2 != null) {
                aerTopNavigationBar2.m22452s(this.closeButtonClickEvent);
            }
            this.navBar = null;
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: x, reason: from getter */
    public Function1 getApplyPhoneMasks() {
        return this.applyPhoneMasks;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: z */
    public void mo24991z(boolean z11) {
        this.isLoadingWithVisibleContent.setValue(this, f20908b1[2], Boolean.valueOf(z11));
    }
}
