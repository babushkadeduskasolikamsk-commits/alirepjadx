package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import cl.C3712f;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.p077ui.C6456o;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5956e;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.loginByEmail.C5881a;
import com.aliexpress.aer.login.p077ui.loginByEmail.PasswordValidationError;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0;
import java.io.Serializable;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3426o;
import p252h.AbstractC14982b;
import p483p3.AbstractC20042a;
import p493pi.C20211i;
import p517qf.AbstractC20471a;
import p649uj.AbstractC22252d;
import p777yc.AbstractC23181c;
import p818zj.C23423c;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001gB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R+\u0010,\u001a\u00020$2\u0006\u0010%\u001a\u00020$8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u00102\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00060-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00104R+\u0010:\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00138V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010'\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u00109R/\u0010A\u001a\u0004\u0018\u00010;2\b\u0010%\u001a\u0004\u0018\u00010;8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010'\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R/\u0010H\u001a\u0004\u0018\u00010B2\b\u0010%\u001a\u0004\u0018\u00010B8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR \u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR7\u0010U\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010O¢\u0006\f\bP\u0012\b\bQ\u0012\u0004\b\b(R\u0012\u0004\u0012\u00020\u00060-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010/\u001a\u0004\bT\u00101R \u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010K\u001a\u0004\bW\u0010MR \u0010[\u001a\b\u0012\u0004\u0012\u00020\u00060I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010K\u001a\u0004\bZ\u0010MR5\u0010^\u001a\u001d\u0012\u0013\u0012\u00110O¢\u0006\f\bP\u0012\b\bQ\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020\u00060-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010/\u001a\u0004\b\u001d\u00101RJ\u0010e\u001a2\u0012\u0013\u0012\u00110O¢\u0006\f\bP\u0012\b\bQ\u0012\u0004\b\b(\\\u0012\u0013\u0012\u00110O¢\u0006\f\bP\u0012\b\bQ\u0012\u0004\b\b(`\u0012\u0004\u0012\u00020\u00060_8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d¨\u0006h"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFragment;", "Lcom/aliexpress/aer/login/ui/loginByEmail/e;", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/m0;", "Lbl/o;", "<init>", "()V", "", "O5", "Z5", "a6", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "", "s", "()Z", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailViewModel;", "S0", "Lkotlin/Lazy;", "N5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailViewModel;", "viewModel", "Lpi/i;", "T0", "Lpi/i;", "binding", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "U0", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "translations", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/m0$a;", "<set-?>", "V0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/m0$a;", "X0", "(Lcom/aliexpress/aer/login/ui/loginByPhone/bind/m0$a;)V", "screenState", "Lkotlin/Function1;", "W0", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "applyTranslations", "Lcl/f;", "Lcl/f;", "onKeyboardListener", "Y0", "p", "setLoading", "(Z)V", "isLoading", "Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", "Z0", "J", "()Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", "B1", "(Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;)V", "passwordError", "Lcom/aliexpress/aer/login/ui/loginByEmail/a;", "a1", "Y", "()Lcom/aliexpress/aer/login/ui/loginByEmail/a;", "s0", "(Lcom/aliexpress/aer/login/ui/loginByEmail/a;)V", "accountBusinessError", "Lkotlin/Function0;", "b1", "Lkotlin/jvm/functions/Function0;", "j", "()Lkotlin/jvm/functions/Function0;", "displayUndefinedError", "", "Lkotlin/ParameterName;", "name", "message", "c1", "E0", "displayErrorMessage", "d1", "F", "displayAccountBlocked", "e1", "o", "displayNoNetworkError", "email", "f1", "displayEmail", "Lkotlin/Function2;", "password", "g1", "Lkotlin/jvm/functions/Function2;", "C1", "()Lkotlin/jvm/functions/Function2;", "displayCredentials", "h1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBindPhoneWithEmailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneWithEmailFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,238:1\n106#2,15:239\n262#3,2:254\n*S KotlinDebug\n*F\n+ 1 BindPhoneWithEmailFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFragment\n*L\n32#1:239,15\n208#1:254,2\n*E\n"})
/* loaded from: classes4.dex */
public final class BindPhoneWithEmailFragment extends AbstractC5956e implements InterfaceC6222m0, InterfaceC3426o {

    /* renamed from: S0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: T0, reason: from kotlin metadata */
    public C20211i binding;

    /* renamed from: U0, reason: from kotlin metadata */
    public TranslationProvider translations;

    /* renamed from: V0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: W0, reason: from kotlin metadata */
    public final Function1 applyTranslations;

    /* renamed from: X0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final C21609c passwordError;

    /* renamed from: a1, reason: from kotlin metadata */
    public final C21609c accountBusinessError;

    /* renamed from: b1, reason: from kotlin metadata */
    public final Function0 displayUndefinedError;

    /* renamed from: c1, reason: from kotlin metadata */
    public final Function1 displayErrorMessage;

    /* renamed from: d1, reason: from kotlin metadata */
    public final Function0 displayAccountBlocked;

    /* renamed from: e1, reason: from kotlin metadata */
    public final Function0 displayNoNetworkError;

    /* renamed from: f1, reason: from kotlin metadata */
    public final Function1 displayEmail;

    /* renamed from: g1, reason: from kotlin metadata */
    public final Function2 displayCredentials;

    /* renamed from: i1 */
    public static final /* synthetic */ KProperty[] f20531i1 = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithEmailFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithEmailFragment.class, "isLoading", "isLoading()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithEmailFragment.class, "passwordError", "getPasswordError()Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithEmailFragment.class, "accountBusinessError", "getAccountBusinessError()Lcom/aliexpress/aer/login/ui/loginByEmail/AccountBusinessError;", 0))};

    /* renamed from: h1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final BindPhoneWithEmailFragment m24396a(String str, SuggestedAccount account, RegistrationParams registrationSuggestionParams) {
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(registrationSuggestionParams, "registrationSuggestionParams");
            BindPhoneWithEmailFragment bindPhoneWithEmailFragment = new BindPhoneWithEmailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("flow_session_id", str);
            bundle.putSerializable("suggested_account", account);
            bundle.putParcelable("registration_suggestion_params", registrationSuggestionParams);
            bindPhoneWithEmailFragment.m9642z4(bundle);
            return bindPhoneWithEmailFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFragment$b */
    public /* synthetic */ class C6145b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20547a;

        static {
            int[] iArr = new int[PasswordValidationError.values().length];
            try {
                iArr[PasswordValidationError.Empty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PasswordValidationError.Wrong.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20547a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFragment$c */
    public static final class C6146c extends AbstractC20471a {
        public C6146c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            BindPhoneWithEmailFragment.this.mo23788k5().m24460L0(string);
        }
    }

    public BindPhoneWithEmailFragment() {
        super(AbstractC23181c.f69011l);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailFragment.m24373b6(this.f20735a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(BindPhoneWithEmailViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFragment$special$$inlined$viewModels$default$4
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
        AbstractC5307e.a aVar = AbstractC5307e.f18371M0;
        this.screenState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24372Y5(this.f20691a, (InterfaceC6222m0.a) obj);
            }
        });
        this.applyTranslations = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24355G5(this.f20694a, (TranslationProvider) obj);
            }
        };
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24369V5(this.f20696a, ((Boolean) obj).booleanValue());
            }
        });
        this.isLoading = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24368U5(this.f20699a, ((Boolean) obj).booleanValue());
            }
        });
        this.passwordError = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24371X5(this.f20702a, (PasswordValidationError) obj);
            }
        });
        this.accountBusinessError = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24354F5(this.f20704a, (C5881a) obj);
            }
        });
        this.displayUndefinedError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailFragment.m24361M5(this.f20711a);
            }
        };
        this.displayErrorMessage = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24359K5(this.f20716a, (String) obj);
            }
        };
        this.displayAccountBlocked = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailFragment.m24356H5(this.f20723a);
            }
        };
        this.displayNoNetworkError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailFragment.m24360L5(this.f20737a);
            }
        };
        this.displayEmail = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailFragment.m24358J5(this.f20738a, (String) obj);
            }
        };
        this.displayCredentials = new Function2() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.x
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BindPhoneWithEmailFragment.m24357I5(this.f20739a, (String) obj, (String) obj2);
            }
        };
    }

    /* renamed from: F5 */
    public static final Unit m24354F5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, C5881a c5881a) {
        SlidingHintAerInput slidingHintAerInput;
        SlidingHintAerInput slidingHintAerInput2;
        if (bindPhoneWithEmailFragment.mo23563Y() != null) {
            C20211i c20211i = bindPhoneWithEmailFragment.binding;
            if (c20211i != null && (slidingHintAerInput2 = c20211i.f59315k) != null) {
                slidingHintAerInput2.setError(c5881a != null ? c5881a.m23740a() : null);
            }
        } else {
            C20211i c20211i2 = bindPhoneWithEmailFragment.binding;
            if (c20211i2 != null && (slidingHintAerInput = c20211i2.f59315k) != null) {
                slidingHintAerInput.m22608g();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final Unit m24355G5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, TranslationProvider t11) {
        Intrinsics.checkNotNullParameter(t11, "t");
        bindPhoneWithEmailFragment.translations = t11;
        C20211i c20211i = bindPhoneWithEmailFragment.binding;
        if (c20211i != null) {
            TextView textView = c20211i.f59311g;
            TranslationProvider translationProvider = null;
            if (t11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                t11 = null;
            }
            Context contextM9619r4 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            textView.setText(t11.m23377g(contextM9619r4, "bx_moduleLogin_byEmailBindPhone_title"));
            TextView textView2 = c20211i.f59310f;
            TranslationProvider translationProvider2 = bindPhoneWithEmailFragment.translations;
            if (translationProvider2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider2 = null;
            }
            Context contextM9619r42 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
            textView2.setText(translationProvider2.m23377g(contextM9619r42, "bx_moduleLogin_byEmailBindPhone_subTitle"));
            SlidingHintAerInput slidingHintAerInput = c20211i.f59307c;
            TranslationProvider translationProvider3 = bindPhoneWithEmailFragment.translations;
            if (translationProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider3 = null;
            }
            Context contextM9619r43 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r43, "requireContext(...)");
            slidingHintAerInput.setHint(translationProvider3.m23377g(contextM9619r43, "bx_moduleLogin_byEmailBindPhone_emailHint"));
            SlidingHintAerInput slidingHintAerInput2 = c20211i.f59315k;
            TranslationProvider translationProvider4 = bindPhoneWithEmailFragment.translations;
            if (translationProvider4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider4 = null;
            }
            Context contextM9619r44 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r44, "requireContext(...)");
            slidingHintAerInput2.setHint(translationProvider4.m23377g(contextM9619r44, "bx_moduleLogin_byEmail_passwordHint"));
            AerButton aerButton = c20211i.f59306b;
            TranslationProvider translationProvider5 = bindPhoneWithEmailFragment.translations;
            if (translationProvider5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider5 = null;
            }
            Context contextM9619r45 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r45, "requireContext(...)");
            aerButton.setText(translationProvider5.m23377g(contextM9619r45, "bx_moduleLogin_byEmailBindPhone_bindButton"));
            AerLinkButton aerLinkButton = c20211i.f59308d;
            TranslationProvider translationProvider6 = bindPhoneWithEmailFragment.translations;
            if (translationProvider6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider6 = null;
            }
            Context contextM9619r46 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r46, "requireContext(...)");
            aerLinkButton.setText(translationProvider6.m23377g(contextM9619r46, "bx_moduleLogin_byEmail_forgotPassword"));
            AerButton aerButton2 = c20211i.f59317m;
            TranslationProvider translationProvider7 = bindPhoneWithEmailFragment.translations;
            if (translationProvider7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
            } else {
                translationProvider = translationProvider7;
            }
            Context contextM9619r47 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r47, "requireContext(...)");
            aerButton2.setText(translationProvider.m23377g(contextM9619r47, "bx_moduleLogin_byEmailBindPhone_skipButton"));
        }
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final Unit m24356H5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment) {
        AbstractC6074r.m24170a(bindPhoneWithEmailFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m24357I5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, String email, String password) {
        SlidingHintAerInput slidingHintAerInput;
        SlidingHintAerInput slidingHintAerInput2;
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        C20211i c20211i = bindPhoneWithEmailFragment.binding;
        if (c20211i != null && (slidingHintAerInput2 = c20211i.f59307c) != null) {
            slidingHintAerInput2.setText(email);
        }
        C20211i c20211i2 = bindPhoneWithEmailFragment.binding;
        if (c20211i2 != null && (slidingHintAerInput = c20211i2.f59315k) != null) {
            slidingHintAerInput.setText(password);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final Unit m24358J5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, String it) {
        SlidingHintAerInput slidingHintAerInput;
        Intrinsics.checkNotNullParameter(it, "it");
        C20211i c20211i = bindPhoneWithEmailFragment.binding;
        if (c20211i != null && (slidingHintAerInput = c20211i.f59307c) != null) {
            slidingHintAerInput.setText(it);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final Unit m24359K5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, String str) {
        if (str == null) {
            TranslationProvider translationProvider = bindPhoneWithEmailFragment.translations;
            if (translationProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider = null;
            }
            Context contextM9619r4 = bindPhoneWithEmailFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            str = translationProvider.m23377g(contextM9619r4, "bx_moduleLogin_errorNetwork");
        }
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r42 = bindPhoneWithEmailFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
        C23423c.m74134f(c23423c, contextM9619r42, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final Unit m24360L5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment) {
        AbstractC6074r.m24171b(bindPhoneWithEmailFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: M5 */
    public static final Unit m24361M5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment) {
        AbstractC6074r.m24172c(bindPhoneWithEmailFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: O5 */
    private final void m24362O5() {
        AerButton aerButton;
        AerLinkButton aerLinkButton;
        AerButton aerButton2;
        SlidingHintAerInput slidingHintAerInput;
        SlidingHintAerInput slidingHintAerInput2;
        SlidingHintAerInput slidingHintAerInput3;
        EditText editText;
        this.onKeyboardListener.m16026b(this);
        m24393Z5();
        C20211i c20211i = this.binding;
        if (c20211i != null && (slidingHintAerInput3 = c20211i.f59315k) != null && (editText = slidingHintAerInput3.getEditText()) != null) {
            editText.addTextChangedListener(new C6146c());
        }
        C20211i c20211i2 = this.binding;
        if (c20211i2 != null && (slidingHintAerInput2 = c20211i2.f59315k) != null) {
            AbstractC22252d.m70893b(slidingHintAerInput2, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BindPhoneWithEmailFragment.m24363P5(this.f20726a, (KeyEvent) obj);
                }
            });
        }
        C20211i c20211i3 = this.binding;
        if (c20211i3 != null && (slidingHintAerInput = c20211i3.f59315k) != null) {
            slidingHintAerInput.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindPhoneWithEmailFragment.m24364Q5(this.f20727a, view);
                }
            });
        }
        C20211i c20211i4 = this.binding;
        if (c20211i4 != null && (aerButton2 = c20211i4.f59306b) != null) {
            aerButton2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindPhoneWithEmailFragment.m24365R5(this.f20729a, view);
                }
            });
        }
        C20211i c20211i5 = this.binding;
        if (c20211i5 != null && (aerLinkButton = c20211i5.f59308d) != null) {
            aerLinkButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindPhoneWithEmailFragment.m24366S5(this.f20731a, view);
                }
            });
        }
        C20211i c20211i6 = this.binding;
        if (c20211i6 == null || (aerButton = c20211i6.f59317m) == null) {
            return;
        }
        aerButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindPhoneWithEmailFragment.m24367T5(this.f20733a, view);
            }
        });
    }

    /* renamed from: P5 */
    public static final Unit m24363P5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, KeyEvent keyEvent) {
        bindPhoneWithEmailFragment.mo23788k5().m24458J0();
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final void m24364Q5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, View view) {
        bindPhoneWithEmailFragment.mo23788k5().m24461M0();
    }

    /* renamed from: R5 */
    public static final void m24365R5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, View view) {
        bindPhoneWithEmailFragment.mo23788k5().m24458J0();
    }

    /* renamed from: S5 */
    public static final void m24366S5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, View view) {
        bindPhoneWithEmailFragment.mo23788k5().m24459K0();
    }

    /* renamed from: T5 */
    public static final void m24367T5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, View view) {
        bindPhoneWithEmailFragment.mo23788k5().m24463O0();
    }

    /* renamed from: U5 */
    public static final Unit m24368U5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, boolean z11) {
        AerButton aerButton;
        AerButton aerButton2;
        AerLinkButton aerLinkButton;
        SlidingHintAerInput slidingHintAerInput;
        C20211i c20211i = bindPhoneWithEmailFragment.binding;
        if (c20211i != null && (slidingHintAerInput = c20211i.f59315k) != null) {
            slidingHintAerInput.setEnabled(!bindPhoneWithEmailFragment.mo19547p());
        }
        C20211i c20211i2 = bindPhoneWithEmailFragment.binding;
        if (c20211i2 != null && (aerLinkButton = c20211i2.f59308d) != null) {
            aerLinkButton.setEnabled(!bindPhoneWithEmailFragment.mo19547p());
        }
        if (bindPhoneWithEmailFragment.mo19547p()) {
            C20211i c20211i3 = bindPhoneWithEmailFragment.binding;
            if (c20211i3 != null && (aerButton2 = c20211i3.f59306b) != null) {
                aerButton2.m22457l();
            }
        } else {
            C20211i c20211i4 = bindPhoneWithEmailFragment.binding;
            if (c20211i4 != null && (aerButton = c20211i4.f59306b) != null) {
                aerButton.m22456k();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: V5 */
    public static final Unit m24369V5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, boolean z11) {
        AerButton aerButton;
        C20211i c20211i = bindPhoneWithEmailFragment.binding;
        if (c20211i != null && (aerButton = c20211i.f59317m) != null) {
            aerButton.setVisibility(z11 ? 8 : 0);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: W5 */
    public static final void m24370W5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, View view) {
        bindPhoneWithEmailFragment.mo23788k5().m24462N0();
    }

    /* renamed from: X5 */
    public static final Unit m24371X5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, PasswordValidationError passwordValidationError) {
        SlidingHintAerInput slidingHintAerInput;
        SlidingHintAerInput slidingHintAerInput2;
        SlidingHintAerInput slidingHintAerInput3;
        int i11 = passwordValidationError == null ? -1 : C6145b.f20547a[passwordValidationError.ordinal()];
        if (i11 != -1) {
            TranslationProvider translationProvider = null;
            if (i11 == 1) {
                C20211i c20211i = bindPhoneWithEmailFragment.binding;
                if (c20211i != null && (slidingHintAerInput2 = c20211i.f59315k) != null) {
                    TranslationProvider translationProvider2 = bindPhoneWithEmailFragment.translations;
                    if (translationProvider2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("translations");
                    } else {
                        translationProvider = translationProvider2;
                    }
                    Context contextM9619r4 = bindPhoneWithEmailFragment.m9619r4();
                    Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
                    slidingHintAerInput2.setError(translationProvider.m23377g(contextM9619r4, "bx_moduleLogin_byEmail_errorPasswordIsBlank"));
                }
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                C20211i c20211i2 = bindPhoneWithEmailFragment.binding;
                if (c20211i2 != null && (slidingHintAerInput3 = c20211i2.f59315k) != null) {
                    TranslationProvider translationProvider3 = bindPhoneWithEmailFragment.translations;
                    if (translationProvider3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("translations");
                    } else {
                        translationProvider = translationProvider3;
                    }
                    Context contextM9619r42 = bindPhoneWithEmailFragment.m9619r4();
                    Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
                    slidingHintAerInput3.setError(translationProvider.m23377g(contextM9619r42, "bx_moduleLogin_byEmail_errorPasswordIsWrong"));
                }
            }
        } else {
            C20211i c20211i3 = bindPhoneWithEmailFragment.binding;
            if (c20211i3 != null && (slidingHintAerInput = c20211i3.f59315k) != null) {
                slidingHintAerInput.m22608g();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Y5 */
    public static final Unit m24372Y5(BindPhoneWithEmailFragment bindPhoneWithEmailFragment, InterfaceC6222m0.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C20211i c20211i = bindPhoneWithEmailFragment.binding;
        if (c20211i == null) {
            return Unit.INSTANCE;
        }
        if (state instanceof InterfaceC6222m0.a.c) {
            c20211i.f59314j.setVisibility(8);
            c20211i.f59313i.setVisibility(8);
            c20211i.f59312h.setVisibility(0);
        } else if (state instanceof InterfaceC6222m0.a.b) {
            c20211i.f59314j.setVisibility(0);
            c20211i.f59313i.setVisibility(8);
            c20211i.f59312h.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC6222m0.a.C23649a)) {
                throw new NoWhenBranchMatchedException();
            }
            c20211i.f59314j.setVisibility(8);
            c20211i.f59313i.setVisibility(0);
            c20211i.f59312h.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: b6 */
    public static final C2169q0.b m24373b6(BindPhoneWithEmailFragment bindPhoneWithEmailFragment) {
        FragmentActivity fragmentActivityM9613p4 = bindPhoneWithEmailFragment.m9613p4();
        Intrinsics.checkNotNull(fragmentActivityM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        return new C6456o((LoginActivity) fragmentActivityM9613p4);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: B1 */
    public void mo23560B1(PasswordValidationError passwordValidationError) {
        this.passwordError.setValue(this, f20531i1[2], passwordValidationError);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: C1, reason: from getter */
    public Function2 getDisplayCredentials() {
        return this.displayCredentials;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0
    /* renamed from: E0, reason: from getter */
    public Function1 getDisplayErrorMessage() {
        return this.displayErrorMessage;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: F, reason: from getter */
    public Function0 getDisplayAccountBlocked() {
        return this.displayAccountBlocked;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: J */
    public PasswordValidationError mo23562J() {
        return (PasswordValidationError) this.passwordError.getValue(this, f20531i1[2]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        ErrorScreenView errorScreenView;
        AerButton primaryActionButton;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        C20211i c20211iM64720a = C20211i.m64720a(view);
        this.binding = c20211iM64720a;
        if (c20211iM64720a == null || (errorScreenView = c20211iM64720a.f59313i) == null || (primaryActionButton = errorScreenView.getPrimaryActionButton()) == null) {
            return;
        }
        primaryActionButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithEmailFragment.m24370W5(this.f20687a, view2);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5956e
    /* renamed from: N5, reason: merged with bridge method [inline-methods] */
    public BindPhoneWithEmailViewModel mo23788k5() {
        return (BindPhoneWithEmailViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: T0, reason: from getter */
    public Function1 getDisplayEmail() {
        return this.displayEmail;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: X0 */
    public void mo24392X0(InterfaceC6222m0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f20531i1[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: Y */
    public C5881a mo23563Y() {
        return (C5881a) this.accountBusinessError.getValue(this, f20531i1[3]);
    }

    /* renamed from: Z5 */
    public final void m24393Z5() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        Intrinsics.checkNotNull(fragmentActivityM9576d2, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        ((LoginActivity) fragmentActivityM9576d2).m23452z2().setVisibility(0);
    }

    /* renamed from: a6 */
    public final void m24394a6() {
        BindPhoneWithEmailViewModel bindPhoneWithEmailViewModelMo23788k5 = mo23788k5();
        Bundle bundleM9588h2 = m9588h2();
        Serializable serializable = bundleM9588h2 != null ? bundleM9588h2.getSerializable("flow_session_id") : null;
        String str = serializable instanceof String ? (String) serializable : null;
        Bundle bundleM9588h22 = m9588h2();
        Serializable serializable2 = bundleM9588h22 != null ? bundleM9588h22.getSerializable("suggested_account") : null;
        SuggestedAccount suggestedAccount = serializable2 instanceof SuggestedAccount ? (SuggestedAccount) serializable2 : null;
        Bundle bundleM9588h23 = m9588h2();
        RegistrationParams registrationParams = bundleM9588h23 != null ? (RegistrationParams) bundleM9588h23.getParcelable("registration_suggestion_params") : null;
        bindPhoneWithEmailViewModelMo23788k5.m24456F0(str, suggestedAccount, AbstractC14982b.m52392a(registrationParams) ? registrationParams : null);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: c, reason: from getter */
    public Function1 getApplyTranslations() {
        return this.applyTranslations;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    public InterfaceC6222m0.a getScreenState() {
        return (InterfaceC6222m0.a) this.screenState.getValue(this, f20531i1[0]);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        super.mo9592i3(savedInstanceState);
        m24362O5();
        m24394a6();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: j, reason: from getter */
    public Function0 getDisplayUndefinedError() {
        return this.displayUndefinedError;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: o, reason: from getter */
    public Function0 getDisplayNoNetworkError() {
        return this.displayNoNetworkError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f20531i1[1])).booleanValue();
    }

    @Override // p040bl.InterfaceC3426o
    /* renamed from: s */
    public boolean mo15285s() {
        return false;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: s0 */
    public void mo23567s0(C5881a c5881a) {
        this.accountBusinessError.setValue(this, f20531i1[3], c5881a);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f20531i1[1], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
        this.binding = null;
    }
}
