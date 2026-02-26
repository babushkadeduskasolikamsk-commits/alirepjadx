package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import cl.AbstractC3709c;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6289a;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeTextConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.p125uc.webview.export.extension.UCExtension;
import com.p125uc.webview.export.media.MessageID;
import hk.AbstractC15151a;
import il.AbstractC15417a;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p252h.AbstractC14982b;
import p273hl.AbstractC15170g;
import p299ii.AbstractC15400b;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20216n;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import p818zj.C23423c;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;
import ru.mail.libverify.controls.VerificationListener;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u008b\u00012\u00020\u00012\u00020\u0002:\u0002\u008c\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J%\u0010\u0011\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010(\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00052\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J'\u00108\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010?J'\u0010B\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\u001aH\u0016¢\u0006\u0004\bB\u00109J\u000f\u0010C\u001a\u00020\u0005H\u0016¢\u0006\u0004\bC\u0010\u0004J\u0017\u0010D\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u001aH\u0016¢\u0006\u0004\bD\u0010?J\u0019\u0010G\u001a\u00020\u00052\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u00020\u00052\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u00020\u00052\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ\u0019\u0010S\u001a\u00020\u00052\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00052\u0006\u0010U\u001a\u00020-H\u0016¢\u0006\u0004\bV\u00100R\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001b\u0010d\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010j\u001a\u00020e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010o\u001a\u00020\u001a8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001b\u0010u\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010a\u001a\u0004\bx\u0010yR\u001f\u0010~\u001a\u00060\u001aj\u0002`{8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010a\u001a\u0004\b}\u0010nR)\u0010\u0086\u0001\u001a\u00020\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u008d\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lru/mail/libverify/controls/VerificationListener;", "<init>", "()V", "", "s5", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmUiState;", "uiState", "r5", "(Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmUiState;)V", "F5", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "requestCodeAgainVerificationChannels", "", "resendCodeDelayInMillis", "H5", "(Ljava/util/List;J)V", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/a;", "state", "G5", "(Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/a;)V", "channel", "J5", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)V", "", "subtitle", "credential", "Landroid/text/SpannableString;", "y5", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "v3", "", "show", "onProgress", "(Z)V", "Lru/mail/libverify/api/VerificationApi$FailReason;", "failReason", MessageID.onError, "(Lru/mail/libverify/api/VerificationApi$FailReason;)V", "phone", "sessionId", "token", "onCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lru/mail/libverify/controls/VerificationController$State;", "onStateChanged", "(Lru/mail/libverify/controls/VerificationController$State;)V", "code", "onSmsCodeReceived", "(Ljava/lang/String;)V", "phoneNumber", "userId", "onCompletedWithUserId", "onIvrTimeoutUpdated", "onPhoneNumberSearchResult", "Lru/mail/libverify/api/VerificationApi$c;", "callUIDescriptor", "OnCallUIDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$c;)V", "Lru/mail/libverify/api/VerificationApi$b;", "callInDescriptor", "OnCallInDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$b;)V", "Lru/mail/libverify/api/VerificationApi$f;", "mobileIdDescriptor", "OnMobileIdDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$f;)V", "Lru/mail/libverify/api/VerificationApi$e;", "messengerDescriptor", "OnMessengerDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$e;)V", "changed", "OnIsLastRouteChanged", "Lll/i;", "A0", "Lll/i;", "A5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshViewModel;", "B0", "Lkotlin/Lazy;", "z5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshViewModel;", "viewModel", "Lcom/aliexpress/aer/core/analytics/h;", "C0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "D0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lpi/n;", "E0", "Lby/kirich1409/viewbindingdelegate/f;", "u5", "()Lpi/n;", "binding", "Lik/b;", "F0", "x5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/tools/FormattedPhone;", "G0", "v5", "formattedPhone", "Lru/mail/libverify/controls/VerificationController;", "H0", "Lru/mail/libverify/controls/VerificationController;", "w5", "()Lru/mail/libverify/controls/VerificationController;", "setLibverifyController", "(Lru/mail/libverify/controls/VerificationController;)V", "libverifyController", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "I0", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "textConfig", "J0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginByPhoneConfirmFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByPhoneConfirmFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,402:1\n106#2,15:403\n68#3,3:418\n*S KotlinDebug\n*F\n+ 1 LoginByPhoneConfirmFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshFragment\n*L\n71#1:403,15\n76#1:418,3\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmFreshFragment extends AbstractC4774e implements VerificationListener {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: D0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: E0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy formattedPhone;

    /* renamed from: H0, reason: from kotlin metadata */
    public VerificationController libverifyController;

    /* renamed from: I0, reason: from kotlin metadata */
    public final ConfirmCodeTextConfig textConfig;

    /* renamed from: K0 */
    public static final /* synthetic */ KProperty[] f20766K0 = {Reflection.property1(new PropertyReference1Impl(LoginByPhoneConfirmFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginByPhoneConfirmFreshFragmentBinding;", 0))};

    /* renamed from: J0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginByPhoneConfirmFreshFragment m24738a(ConfirmCodeParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment = new LoginByPhoneConfirmFreshFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("confirm_code_params_key", params);
            loginByPhoneConfirmFreshFragment.m9642z4(bundle);
            return loginByPhoneConfirmFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment$b */
    public /* synthetic */ class C6280b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20776a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f20777b;

        static {
            int[] iArr = new int[LoginByPhoneConfirmUiState.ScreenState.values().length];
            try {
                iArr[LoginByPhoneConfirmUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginByPhoneConfirmUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginByPhoneConfirmUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoginByPhoneConfirmUiState.ScreenState.IN_PROCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20776a = iArr;
            int[] iArr2 = new int[VerificationApi.FailReason.values().length];
            try {
                iArr2[VerificationApi.FailReason.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[VerificationApi.FailReason.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[VerificationApi.FailReason.NETWORK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VerificationApi.FailReason.RATELIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VerificationApi.FailReason.INCORRECT_PHONE_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VerificationApi.FailReason.UNSUPPORTED_NUMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[VerificationApi.FailReason.GENERAL_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[VerificationApi.FailReason.INCORRECT_SMS_CODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            f20777b = iArr2;
        }
    }

    public LoginByPhoneConfirmFreshFragment() {
        super(AbstractC23181c.f69016q);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFreshFragment.m24715K5(this.f20838a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginByPhoneConfirmFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment$special$$inlined$viewModels$default$4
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
        this.analytics = new C4777h("VerificationByPhone");
        this.localTrackerPageName = getAnalytics().m19967x();
        this.binding = AbstractC3468e.m15365a(this, new Function1<LoginByPhoneConfirmFreshFragment, C20216n>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20216n invoke(@NotNull LoginByPhoneConfirmFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20216n.m64730a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFreshFragment.m24709B5(this.f20841a);
            }
        });
        this.formattedPhone = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFreshFragment.m24726t5(this.f20843a);
            }
        });
        this.textConfig = new ConfirmCodeTextConfig();
    }

    /* renamed from: B5 */
    public static final FragmentActivity m24709B5(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginByPhoneConfirmFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: C5 */
    public static final void m24710C5(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment, View view) {
        loginByPhoneConfirmFreshFragment.m24737z5().m24793K0();
    }

    /* renamed from: D5 */
    public static final void m24711D5(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment, String code, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        loginByPhoneConfirmFreshFragment.m24737z5().m24791I0(code, z11);
    }

    /* renamed from: E5 */
    public static final Unit m24712E5(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginByPhoneConfirmFreshFragment.m24737z5().m24791I0(it, true);
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    private final void m24713F5() {
        ValidationCodeEditTextFresh codeInput = m24733u5().f59364b;
        Intrinsics.checkNotNullExpressionValue(codeInput, "codeInput");
        AbstractC15400b.m53466b(codeInput);
    }

    /* renamed from: I5 */
    public static final void m24714I5(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment, VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModelM24737z5 = loginByPhoneConfirmFreshFragment.m24737z5();
        String strM9539N2 = loginByPhoneConfirmFreshFragment.m9539N2(AbstractC15170g.m52968a(channel));
        Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
        loginByPhoneConfirmFreshViewModelM24737z5.m24792J0(channel, strM9539N2);
    }

    /* renamed from: K5 */
    public static final C2169q0.b m24715K5(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment) {
        return loginByPhoneConfirmFreshFragment.m24728A5();
    }

    /* renamed from: s5 */
    private final void m24725s5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new LoginByPhoneConfirmFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: t5 */
    public static final String m24726t5(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment) {
        Credential.Phone phone;
        String formattedPhone;
        ConfirmCodeParams confirmCodeParams = (ConfirmCodeParams) loginByPhoneConfirmFreshFragment.m9616q4().getParcelable("confirm_code_params_key");
        return (confirmCodeParams == null || (phone = confirmCodeParams.getPhone()) == null || (formattedPhone = phone.getFormattedPhone()) == null) ? "" : formattedPhone;
    }

    /* renamed from: x5 */
    private final C15407b m24727x5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: A5 */
    public final C18951i m24728A5() {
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
        m24735w5().m67805C0(null);
        m24735w5().m67809G0(AbstractC3709c.m16022l());
    }

    /* renamed from: G5 */
    public final void m24729G5(AbstractC6289a state) {
        if (Intrinsics.areEqual(state, AbstractC6289a.a.f20834a)) {
            m24733u5().f59364b.setEnabled(true);
            m24733u5().f59364b.setClickable(true);
            m24733u5().f59364b.m26819T();
            m24733u5().f59364b.requestFocus();
            m24713F5();
            return;
        }
        if (Intrinsics.areEqual(state, AbstractC6289a.b.f20835a)) {
            m24733u5().f59364b.setEnabled(false);
            m24733u5().f59364b.setClickable(false);
            m24733u5().f59364b.m26819T();
        } else {
            if (!(state instanceof AbstractC6289a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            m24733u5().f59364b.setEnabled(true);
            m24733u5().f59364b.setClickable(true);
            ValidationCodeEditTextFresh validationCodeEditTextFresh = m24733u5().f59364b;
            String strM24891a = ((AbstractC6289a.c) state).m24891a();
            if (strM24891a == null) {
                strM24891a = m9539N2(AbstractC21890g.f65181f);
                Intrinsics.checkNotNullExpressionValue(strM24891a, "getString(...)");
            }
            validationCodeEditTextFresh.m26824a0(strM24891a);
            m24733u5().f59364b.requestFocus();
            m24713F5();
        }
    }

    /* renamed from: H5 */
    public final void m24730H5(List requestCodeAgainVerificationChannels, long resendCodeDelayInMillis) {
        RequestCodeAgainGroupFresh requestCodeAgainGroupFresh = m24733u5().f59370h;
        requestCodeAgainGroupFresh.setRequestCodeChannels(requestCodeAgainVerificationChannels);
        if (m24737z5().m24796i() > 0) {
            requestCodeAgainGroupFresh.m26753i(resendCodeDelayInMillis);
        }
        requestCodeAgainGroupFresh.setOnChannelClickListener(new RequestCodeAgainGroupFresh.InterfaceC7015b() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.x
            @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh.InterfaceC7015b
            /* renamed from: a */
            public final void mo24918a(VerificationChannel verificationChannel) {
                LoginByPhoneConfirmFreshFragment.m24714I5(this.f20897a, verificationChannel);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        AbstractC15417a.m53526b(this);
        m24735w5().m67805C0(this);
        m24735w5().m67808F0(AbstractC3709c.m16022l());
    }

    /* renamed from: J5 */
    public final void m24731J5(VerificationChannel channel) {
        C20216n c20216nM24733u5 = m24733u5();
        ConfirmCodeConfig.Texts textsMo26091S1 = this.textConfig.mo26091S1(channel);
        c20216nM24733u5.f59374l.setText((channel == VerificationChannel.CALL || channel == VerificationChannel.CALL_SMART_DELIVERY) ? m9520G2().getQuantityString(textsMo26091S1.getTitleText(), m24733u5().f59364b.getCellCount(), Integer.valueOf(m24733u5().f59364b.getCellCount())) : m9539N2(textsMo26091S1.getTitleText()));
        String strM24734v5 = m24734v5();
        String strM9541O2 = m9541O2(textsMo26091S1.getSubTitleText(), strM24734v5);
        Intrinsics.checkNotNullExpressionValue(strM9541O2, "getString(...)");
        m24733u5().f59372j.setText(m24736y5(strM9541O2, strM24734v5));
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        ConfirmCodeParams confirmCodeParams = bundleM9588h2 != null ? (ConfirmCodeParams) bundleM9588h2.getParcelable("confirm_code_params_key") : null;
        ConfirmCodeParams confirmCodeParams2 = AbstractC14982b.m52392a(confirmCodeParams) ? confirmCodeParams : null;
        if (confirmCodeParams2 == null) {
            return;
        }
        m24737z5().m24790F0(confirmCodeParams2, this);
        C20216n c20216nM24733u5 = m24733u5();
        c20216nM24733u5.f59365c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByPhoneConfirmFreshFragment.m24710C5(this.f20901a, view2);
            }
        });
        ValidationCodeEditTextFresh validationCodeEditTextFresh = c20216nM24733u5.f59364b;
        validationCodeEditTextFresh.setCellCount(confirmCodeParams2.getCodeLength());
        validationCodeEditTextFresh.setOnTextChangeListener(new ValidationCodeEditTextFresh.InterfaceC7027b() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.z
            @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh.InterfaceC7027b
            /* renamed from: a */
            public final void mo24919a(String str, boolean z11) {
                LoginByPhoneConfirmFreshFragment.m24711D5(this.f20902a, str, z11);
            }
        });
        validationCodeEditTextFresh.requestFocus();
        OneTimePassword.f19836a.m23323r(this, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFreshFragment.m24712E5(this.f20837a, (String) obj);
            }
        }, confirmCodeParams2.getCodeLength());
        m24725s5();
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void OnCallInDescriptorChanged(VerificationApi.C21030b callInDescriptor) {
        AbstractC3709c.m16012b(this, callInDescriptor);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void OnCallUIDescriptorChanged(VerificationApi.C21031c callUIDescriptor) {
        AbstractC3709c.m16013c(this, callUIDescriptor);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void OnIsLastRouteChanged(boolean changed) {
        AbstractC3709c.m16015e(this, changed);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void OnMessengerDescriptorChanged(VerificationApi.C21033e messengerDescriptor) {
        AbstractC3709c.m16017g(this, messengerDescriptor);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void OnMobileIdDescriptorChanged(VerificationApi.C21034f mobileIdDescriptor) {
        AbstractC3709c.m16018h(this, mobileIdDescriptor);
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
        AbstractC15151a.m52886a().mo52887a().mo52924q(this);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onCompleted(String phone, String sessionId, String token) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(token, "token");
        m24737z5().m24797j(token, sessionId);
        m24735w5().m67833i0();
        m24735w5().m67831g0(VerificationApi.CancelReason.TOKEN_SWAP_GENERAL_ERROR);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onCompletedWithUserId(String phoneNumber, String sessionId, String userId) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        AbstractC3709c.m16014d(this, phoneNumber, sessionId, userId);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onError(VerificationApi.FailReason failReason) {
        switch (failReason == null ? -1 : C6280b.f20777b[failReason.ordinal()]) {
            case 1:
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                C23423c c23423c = C23423c.f69808a;
                Context contextM9619r4 = m9619r4();
                Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
                String description = failReason.getDescription();
                Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
                C23423c.m74134f(c23423c, contextM9619r4, description, false, 4, null);
                break;
            case 8:
                m24735w5().m67835k0();
                m24729G5(new AbstractC6289a.c(m9539N2(AbstractC23182d.f69104s)));
                m24713F5();
                break;
            default:
                m24737z5().m24794L(VerificationChannel.SMS);
                break;
        }
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onIvrTimeoutUpdated() {
        AbstractC3709c.m16016f(this);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onPhoneNumberSearchResult(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        AbstractC3709c.m16019i(this, phoneNumber);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onProgress(boolean show) {
        C20216n c20216nM24733u5 = m24733u5();
        c20216nM24733u5.f59364b.setEnabled(!show);
        c20216nM24733u5.f59370h.setProgress(show);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onSmsCodeReceived(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        AbstractC3709c.m16020j(this, code);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onStateChanged(VerificationController.State state) {
        AbstractC3709c.m16021k(this, state);
    }

    /* renamed from: r5 */
    public final void m24732r5(LoginByPhoneConfirmUiState uiState) {
        C20216n c20216nM24733u5 = m24733u5();
        int i11 = C6280b.f20776a[uiState.m24809i().ordinal()];
        if (i11 == 1) {
            CircularProgressView loadingView = c20216nM24733u5.f59367e;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = c20216nM24733u5.f59365c;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ConstraintLayout mainContainer = c20216nM24733u5.f59368f;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            CircularProgressView loadingView2 = c20216nM24733u5.f59367e;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = c20216nM24733u5.f59365c;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ConstraintLayout mainContainer2 = c20216nM24733u5.f59368f;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else if (i11 == 3) {
            CircularProgressView loadingView3 = c20216nM24733u5.f59367e;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = c20216nM24733u5.f59365c;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ConstraintLayout mainContainer3 = c20216nM24733u5.f59368f;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            CircularProgressView loadingView4 = c20216nM24733u5.f59367e;
            Intrinsics.checkNotNullExpressionValue(loadingView4, "loadingView");
            AbstractC22255g.m70904d(loadingView4);
            ErrorScreenView errorView4 = c20216nM24733u5.f59365c;
            Intrinsics.checkNotNullExpressionValue(errorView4, "errorView");
            AbstractC22255g.m70901a(errorView4);
            ConstraintLayout mainContainer4 = c20216nM24733u5.f59368f;
            Intrinsics.checkNotNullExpressionValue(mainContainer4, "mainContainer");
            AbstractC22255g.m70904d(mainContainer4);
        }
        c20216nM24733u5.f59364b.setEnabled(!uiState.m24811k());
        c20216nM24733u5.f59370h.setProgress(uiState.m24811k());
        if (uiState.m24811k()) {
            c20216nM24733u5.f59364b.setText("");
            c20216nM24733u5.f59364b.m26819T();
        }
        c20216nM24733u5.f59364b.setCellCount(uiState.m24804d());
        OneTimePassword.f19836a.m23322q(Integer.valueOf(uiState.m24804d()));
        m24729G5(uiState.m24803c());
        m24730H5(uiState.m24807g(), uiState.m24808h());
        m24731J5(uiState.m24806f());
        LoginByPhoneConfirmUiState.AbstractC6284a abstractC6284aM24810j = uiState.m24810j();
        if (abstractC6284aM24810j != null) {
            if (!(abstractC6284aM24810j instanceof LoginByPhoneConfirmUiState.AbstractC6284a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            String strM24812a = ((LoginByPhoneConfirmUiState.AbstractC6284a.a) abstractC6284aM24810j).m24812a();
            if (strM24812a == null) {
                strM24812a = m9539N2(AbstractC20861f.f61763a);
                Intrinsics.checkNotNullExpressionValue(strM24812a, "getString(...)");
            }
            String str = strM24812a;
            Intrinsics.checkNotNull(str);
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
            m24737z5().clean();
        }
        Function1 function1M24805e = uiState.m24805e();
        if (function1M24805e != null) {
            function1M24805e.invoke(m24727x5());
            m24737z5().clean();
        }
    }

    /* renamed from: u5 */
    public final C20216n m24733u5() {
        return (C20216n) this.binding.getValue(this, f20766K0[0]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        m24735w5().m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
    }

    /* renamed from: v5 */
    public final String m24734v5() {
        return (String) this.formattedPhone.getValue();
    }

    /* renamed from: w5 */
    public final VerificationController m24735w5() {
        VerificationController verificationController = this.libverifyController;
        if (verificationController != null) {
            return verificationController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("libverifyController");
        return null;
    }

    /* renamed from: y5 */
    public final SpannableString m24736y5(String subtitle, String credential) {
        SpannableString spannableString = new SpannableString(subtitle);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) subtitle, credential, 0, false, 6, (Object) null);
        spannableString.setSpan(new ForegroundColorSpan(UCExtension.EXTEND_INPUT_TYPE_MASK), iIndexOf$default, credential.length() + iIndexOf$default, 33);
        return spannableString;
    }

    /* renamed from: z5 */
    public final LoginByPhoneConfirmFreshViewModel m24737z5() {
        return (LoginByPhoneConfirmFreshViewModel) this.viewModel.getValue();
    }
}
