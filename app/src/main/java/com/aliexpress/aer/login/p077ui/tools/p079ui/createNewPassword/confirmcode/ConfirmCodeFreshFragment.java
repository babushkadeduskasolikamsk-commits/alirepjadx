package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC0472t;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.OnBackPressedDispatcher;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.AbstractC3709c;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeTextConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.C5777h;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.p125uc.webview.export.extension.UCExtension;
import com.p125uc.webview.export.media.MessageID;
import il.AbstractC15417a;
import java.util.Arrays;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p040bl.C3423l;
import p040bl.C3424m;
import p040bl.InterfaceC3414c;
import p040bl.InterfaceC3425n;
import p299ii.AbstractC15400b;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22255g;
import p678vk.C22521c;
import p818zj.C23423c;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;
import ru.mail.libverify.controls.VerificationListener;
import tk.AbstractC21886c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ~2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u007fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J%\u0010\u0012\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010;J'\u0010>\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0016¢\u0006\u0004\b>\u00105J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0018H\u0016¢\u0006\u0004\b@\u0010;J\u0019\u0010C\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ\u0019\u0010G\u001a\u00020\u00062\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u00020\u00062\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u00020\u00062\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u001eH\u0016¢\u0006\u0004\bR\u0010,R\u001b\u0010X\u001a\u00020S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010^\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001b\u0010d\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010j\u001a\u00020e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010o\u001a\u00020\u00188\u0014X\u0094\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010U\u001a\u0004\br\u0010sR\u001b\u0010y\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010U\u001a\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006\u0080\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lbl/n;", "Lru/mail/libverify/controls/VerificationListener;", "<init>", "()V", "", "r5", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshUiState;", "uiState", "q5", "(Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshUiState;)V", "D5", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "requestCodeAgainVerificationChannels", "", "resendCodeDelayInMillis", "F5", "(Ljava/util/List;J)V", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/u;", "state", "E5", "(Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/u;)V", "", "subtitle", "credential", "Landroid/text/SpannableString;", "x5", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "", "s", "()Z", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "v3", "show", "onProgress", "(Z)V", "Lru/mail/libverify/api/VerificationApi$FailReason;", "failReason", MessageID.onError, "(Lru/mail/libverify/api/VerificationApi$FailReason;)V", "phone", "sessionId", "token", "onCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lru/mail/libverify/controls/VerificationController$State;", "onStateChanged", "(Lru/mail/libverify/controls/VerificationController$State;)V", "code", "onSmsCodeReceived", "(Ljava/lang/String;)V", "phoneNumber", "userId", "onCompletedWithUserId", "onIvrTimeoutUpdated", "onPhoneNumberSearchResult", "Lru/mail/libverify/api/VerificationApi$c;", "callUIDescriptor", "OnCallUIDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$c;)V", "Lru/mail/libverify/api/VerificationApi$b;", "callInDescriptor", "OnCallInDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$b;)V", "Lru/mail/libverify/api/VerificationApi$f;", "mobileIdDescriptor", "OnMobileIdDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$f;)V", "Lru/mail/libverify/api/VerificationApi$e;", "messengerDescriptor", "OnMessengerDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$e;)V", "changed", "OnIsLastRouteChanged", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModel;", "A0", "Lkotlin/Lazy;", "y5", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModel;", "viewModel", "Lvk/c;", "B0", "Lby/kirich1409/viewbindingdelegate/f;", "t5", "()Lvk/c;", "binding", "Lbl/c;", "C0", "Lkotlin/properties/ReadOnlyProperty;", "w5", "()Lbl/c;", "navigator", "Lcom/aliexpress/aer/core/analytics/h;", "D0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "E0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshConfig;", "F0", "u5", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshConfig;", "config", "Lcom/aliexpress/aer/login/tools/h;", "G0", "v5", "()Lcom/aliexpress/aer/login/tools/h;", "libverifyController", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "H0", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "textConfig", "I0", "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nConfirmCodeFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmCodeFreshFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 NavigatorRegistry.kt\ncom/aliexpress/aer/login/ui/tools/navigation/NavigatorRegistryKt\n*L\n1#1,414:1\n106#2,15:415\n68#3,3:430\n50#4:433\n*S KotlinDebug\n*F\n+ 1 ConfirmCodeFreshFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshFragment\n*L\n67#1:415,15\n69#1:430,3\n71#1:433\n*E\n"})
/* loaded from: classes4.dex */
public final class ConfirmCodeFreshFragment extends AbstractC4774e implements InterfaceC3425n, VerificationListener {

    /* renamed from: A0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: B0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: C0, reason: from kotlin metadata */
    public final ReadOnlyProperty navigator;

    /* renamed from: D0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: E0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy libverifyController;

    /* renamed from: H0, reason: from kotlin metadata */
    public final ConfirmCodeTextConfig textConfig;

    /* renamed from: J0 */
    public static final /* synthetic */ KProperty[] f21806J0 = {Reflection.property1(new PropertyReference1Impl(ConfirmCodeFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/ConfirmCodeFreshFragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(ConfirmCodeFreshFragment.class, "navigator", "getNavigator()Lcom/aliexpress/aer/login/ui/tools/navigation/ConfirmCodeNavigator;", 0))};

    /* renamed from: I0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ConfirmCodeFreshFragment m26382a(ConfirmCodeFreshConfig config, InterfaceC3414c navigator) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            ConfirmCodeFreshFragment confirmCodeFreshFragment = new ConfirmCodeFreshFragment();
            C3424m.f11988a.m15283d(navigator);
            Bundle bundle = new Bundle();
            bundle.putParcelable("config", config);
            confirmCodeFreshFragment.m9642z4(bundle);
            return confirmCodeFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$b */
    public /* synthetic */ class C6873b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21815a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f21816b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f21817c;

        static {
            int[] iArr = new int[VerificationChannel.values().length];
            try {
                iArr[VerificationChannel.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f21815a = iArr;
            int[] iArr2 = new int[ConfirmCodeFreshUiState.ScreenState.values().length];
            try {
                iArr2[ConfirmCodeFreshUiState.ScreenState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[ConfirmCodeFreshUiState.ScreenState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ConfirmCodeFreshUiState.ScreenState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f21816b = iArr2;
            int[] iArr3 = new int[VerificationApi.FailReason.values().length];
            try {
                iArr3[VerificationApi.FailReason.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[VerificationApi.FailReason.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[VerificationApi.FailReason.NETWORK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[VerificationApi.FailReason.RATELIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[VerificationApi.FailReason.INCORRECT_PHONE_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[VerificationApi.FailReason.UNSUPPORTED_NUMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[VerificationApi.FailReason.GENERAL_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[VerificationApi.FailReason.INCORRECT_SMS_CODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            f21817c = iArr3;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$c */
    public static final class C6874c extends AbstractC0472t {
        public C6874c() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            ConfirmCodeFreshFragment.this.m26381y5().mo23914o();
        }
    }

    public ConfirmCodeFreshFragment() {
        super(AbstractC21888e.f65132c);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26362H5(this.f21846a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(Object.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<ConfirmCodeFreshFragment, C22521c>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22521c invoke(@NotNull ConfirmCodeFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22521c.m71841a(fragment.m9628u4());
            }
        });
        this.navigator = new C3423l(InterfaceC3414c.class);
        this.analytics = new C4777h("AccountAccess");
        this.localTrackerPageName = getAnalytics().m19967x();
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26372s5(this.f21847a);
            }
        });
        this.libverifyController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26376z5();
            }
        });
        this.textConfig = new ConfirmCodeTextConfig();
    }

    /* renamed from: A5 */
    public static final void m26356A5(ConfirmCodeFreshFragment confirmCodeFreshFragment, String code, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        confirmCodeFreshFragment.m26381y5().mo23909I(code, z11);
    }

    /* renamed from: B5 */
    public static final void m26357B5(ConfirmCodeFreshFragment confirmCodeFreshFragment, View view) {
        confirmCodeFreshFragment.m26381y5().mo23914o();
    }

    /* renamed from: C5 */
    public static final Unit m26358C5(ConfirmCodeFreshFragment confirmCodeFreshFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        confirmCodeFreshFragment.m26381y5().mo23909I(it, true);
        return Unit.INSTANCE;
    }

    /* renamed from: D5 */
    private final void m26359D5() {
        ValidationCodeEditTextFresh codeInput = m26379t5().f66909b;
        Intrinsics.checkNotNullExpressionValue(codeInput, "codeInput");
        AbstractC15400b.m53466b(codeInput);
    }

    /* renamed from: F5 */
    private final void m26360F5(List requestCodeAgainVerificationChannels, long resendCodeDelayInMillis) {
        RequestCodeAgainGroupFresh requestCodeAgainGroupFresh = m26379t5().f66915h;
        requestCodeAgainGroupFresh.setRequestCodeChannels(requestCodeAgainVerificationChannels);
        if (m26381y5().mo23911i() > 0) {
            requestCodeAgainGroupFresh.m26753i(resendCodeDelayInMillis);
        }
        requestCodeAgainGroupFresh.setOnChannelClickListener(new RequestCodeAgainGroupFresh.InterfaceC7015b() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.d
            @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh.InterfaceC7015b
            /* renamed from: a */
            public final void mo24918a(VerificationChannel verificationChannel) {
                ConfirmCodeFreshFragment.m26361G5(this.f21848a, verificationChannel);
            }
        });
    }

    /* renamed from: G5 */
    public static final void m26361G5(ConfirmCodeFreshFragment confirmCodeFreshFragment, VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        confirmCodeFreshFragment.m26381y5().mo23910L(channel);
    }

    /* renamed from: H5 */
    public static final C2169q0.b m26362H5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        return confirmCodeFreshFragment.m26380u5().getViewModelFactory();
    }

    /* renamed from: r5 */
    private final void m26371r5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new ConfirmCodeFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: s5 */
    public static final ConfirmCodeFreshConfig m26372s5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        Parcelable parcelable = confirmCodeFreshFragment.m9616q4().getParcelable("config");
        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshConfig");
        return (ConfirmCodeFreshConfig) parcelable;
    }

    /* renamed from: v5 */
    private final C5777h m26373v5() {
        return (C5777h) this.libverifyController.getValue();
    }

    /* renamed from: w5 */
    private final InterfaceC3414c m26374w5() {
        return (InterfaceC3414c) this.navigator.getValue(this, f21806J0[1]);
    }

    /* renamed from: x5 */
    private final SpannableString m26375x5(String subtitle, String credential) {
        SpannableString spannableString = new SpannableString(subtitle);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) subtitle, credential, 0, false, 6, (Object) null);
        spannableString.setSpan(new ForegroundColorSpan(UCExtension.EXTEND_INPUT_TYPE_MASK), iIndexOf$default, credential.length() + iIndexOf$default, 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public static final C5777h m26376z5() {
        return C5753d.m23204h();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        AbstractC15417a.m53525a(this);
        m26373v5().m67805C0(null);
        m26373v5().m67809G0(AbstractC3709c.m16022l());
    }

    /* renamed from: E5 */
    public final void m26377E5(AbstractC6819u state) {
        if (Intrinsics.areEqual(state, AbstractC6819u.a.f21670a)) {
            m26379t5().f66909b.setEnabled(true);
            m26379t5().f66909b.setClickable(true);
            m26379t5().f66909b.m26819T();
            m26379t5().f66909b.requestFocus();
            m26359D5();
            return;
        }
        if (Intrinsics.areEqual(state, AbstractC6819u.b.f21671a)) {
            m26379t5().f66909b.setEnabled(false);
            m26379t5().f66909b.setClickable(false);
            m26379t5().f66909b.m26819T();
        } else {
            if (!(state instanceof AbstractC6819u.c)) {
                throw new NoWhenBranchMatchedException();
            }
            m26379t5().f66909b.setEnabled(true);
            m26379t5().f66909b.setClickable(true);
            ValidationCodeEditTextFresh validationCodeEditTextFresh = m26379t5().f66909b;
            String strM26138a = ((AbstractC6819u.c) state).m26138a();
            if (strM26138a == null) {
                strM26138a = m9539N2(AbstractC21890g.f65181f);
                Intrinsics.checkNotNullExpressionValue(strM26138a, "getString(...)");
            }
            validationCodeEditTextFresh.m26824a0(strM26138a);
            m26379t5().f66909b.requestFocus();
            m26359D5();
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        AbstractC15417a.m53526b(this);
        m26373v5().m67805C0(this);
        m26373v5().m67808F0(AbstractC3709c.m16022l());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m26381y5().mo23913m(m26380u5().getViewModelConfig());
        C22521c c22521cM26379t5 = m26379t5();
        ValidationCodeEditTextFresh validationCodeEditTextFresh = c22521cM26379t5.f66909b;
        validationCodeEditTextFresh.setCellCount(m26380u5().getViewModelConfig().getCodeLength());
        validationCodeEditTextFresh.setOnTextChangeListener(new ValidationCodeEditTextFresh.InterfaceC7027b() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.e
            @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh.InterfaceC7027b
            /* renamed from: a */
            public final void mo24919a(String str, boolean z11) {
                ConfirmCodeFreshFragment.m26356A5(this.f21849a, str, z11);
            }
        });
        validationCodeEditTextFresh.requestFocus();
        c22521cM26379t5.f66918k.setImageResource(C6873b.f21815a[m26380u5().getViewModelConfig().getChannel().ordinal()] == 1 ? AbstractC21886c.f65068a : AbstractC21886c.f65069b);
        c22521cM26379t5.f66914g.setLeftButtonOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConfirmCodeFreshFragment.m26357B5(this.f21850a, view2);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = m9613p4().mo1132N0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178vM9551T2, new C6874c());
        OneTimePassword.f19836a.m23323r(this, new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConfirmCodeFreshFragment.m26358C5(this.f21851a, (String) obj);
            }
        }, m26380u5().getViewModelConfig().getCodeLength());
        m26371r5();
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

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onCompleted(String phone, String sessionId, String token) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(token, "token");
        m26381y5().mo23912j(token, sessionId);
        m26373v5().m67833i0();
        m26373v5().m67831g0(VerificationApi.CancelReason.TOKEN_SWAP_GENERAL_ERROR);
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
        switch (failReason == null ? -1 : C6873b.f21817c[failReason.ordinal()]) {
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
                m26373v5().m67835k0();
                m26377E5(new AbstractC6819u.c(m9539N2(AbstractC21890g.f65176a)));
                m26359D5();
                break;
            default:
                m26381y5().mo23910L(VerificationChannel.SMS);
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
        C22521c c22521cM26379t5 = m26379t5();
        c22521cM26379t5.f66909b.setEnabled(!show);
        c22521cM26379t5.f66915h.setProgress(show);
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

    /* renamed from: q5 */
    public final void m26378q5(ConfirmCodeFreshUiState uiState) {
        FragmentActivity fragmentActivityM9576d2;
        FragmentManager fragmentManagerM9661l1;
        C22521c c22521cM26379t5 = m26379t5();
        int i11 = C6873b.f21816b[uiState.m26393j().ordinal()];
        if (i11 == 1) {
            CircularProgressView loadingView = c22521cM26379t5.f66912e;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
            AbstractC22255g.m70901a(loadingView);
            ErrorScreenView errorView = c22521cM26379t5.f66910c;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            ConstraintLayout mainContainer = c22521cM26379t5.f66913f;
            Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
            AbstractC22255g.m70904d(mainContainer);
        } else if (i11 == 2) {
            CircularProgressView loadingView2 = c22521cM26379t5.f66912e;
            Intrinsics.checkNotNullExpressionValue(loadingView2, "loadingView");
            AbstractC22255g.m70904d(loadingView2);
            ErrorScreenView errorView2 = c22521cM26379t5.f66910c;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70901a(errorView2);
            ConstraintLayout mainContainer2 = c22521cM26379t5.f66913f;
            Intrinsics.checkNotNullExpressionValue(mainContainer2, "mainContainer");
            AbstractC22255g.m70901a(mainContainer2);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CircularProgressView loadingView3 = c22521cM26379t5.f66912e;
            Intrinsics.checkNotNullExpressionValue(loadingView3, "loadingView");
            AbstractC22255g.m70901a(loadingView3);
            ErrorScreenView errorView3 = c22521cM26379t5.f66910c;
            Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
            AbstractC22255g.m70904d(errorView3);
            ConstraintLayout mainContainer3 = c22521cM26379t5.f66913f;
            Intrinsics.checkNotNullExpressionValue(mainContainer3, "mainContainer");
            AbstractC22255g.m70901a(mainContainer3);
        }
        c22521cM26379t5.f66909b.setEnabled(!uiState.m26395l());
        c22521cM26379t5.f66915h.setProgress(uiState.m26395l());
        if (uiState.m26395l()) {
            c22521cM26379t5.f66909b.setText("");
            c22521cM26379t5.f66909b.m26819T();
        }
        if (uiState.m26390g() && (fragmentActivityM9576d2 = m9576d2()) != null && (fragmentManagerM9661l1 = fragmentActivityM9576d2.m9661l1()) != null) {
            if (fragmentManagerM9661l1.m9817z0() > 1) {
                fragmentManagerM9661l1.m9772i1();
            } else {
                FragmentActivity fragmentActivityM9576d22 = m9576d2();
                if (fragmentActivityM9576d22 != null) {
                    fragmentActivityM9576d22.finish();
                }
            }
        }
        c22521cM26379t5.f66909b.setCellCount(uiState.m26387d());
        OneTimePassword.f19836a.m23322q(Integer.valueOf(uiState.m26387d()));
        m26377E5(uiState.m26386c());
        m26360F5(uiState.m26391h(), uiState.m26392i());
        ConfirmCodeConfig.Texts textsMo26091S1 = this.textConfig.mo26091S1(uiState.m26389f());
        c22521cM26379t5.f66919l.setText((m26380u5().getViewModelConfig().getChannel() == VerificationChannel.CALL || m26380u5().getViewModelConfig().getChannel() == VerificationChannel.CALL_SMART_DELIVERY) ? m9520G2().getQuantityString(textsMo26091S1.getTitleText(), uiState.m26387d(), Integer.valueOf(uiState.m26387d())) : m9539N2(textsMo26091S1.getTitleText()));
        TextView textView = c22521cM26379t5.f66917j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strM9541O2 = m9541O2(textsMo26091S1.getSubTitleText(), m26380u5().getViewModelConfig().getCredential());
        Intrinsics.checkNotNullExpressionValue(strM9541O2, "getString(...)");
        String str = String.format(strM9541O2, Arrays.copyOf(new Object[]{m26380u5().getViewModelConfig().getCredential()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(m26375x5(str, m26380u5().getViewModelConfig().getCredential()));
        ConfirmCodeFreshUiState.AbstractC6876a abstractC6876aM26394k = uiState.m26394k();
        if (abstractC6876aM26394k != null) {
            if (!(abstractC6876aM26394k instanceof ConfirmCodeFreshUiState.AbstractC6876a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            String strM26396a = ((ConfirmCodeFreshUiState.AbstractC6876a.a) abstractC6876aM26394k).m26396a();
            if (strM26396a == null) {
                strM26396a = m9539N2(AbstractC20861f.f61763a);
                Intrinsics.checkNotNullExpressionValue(strM26396a, "getString(...)");
            }
            String str2 = strM26396a;
            Intrinsics.checkNotNull(str2);
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74134f(c23423c, contextM9619r4, str2, false, 4, null);
            m26381y5().clean();
        }
        Function1 function1M26388e = uiState.m26388e();
        if (function1M26388e != null) {
            function1M26388e.invoke(m26374w5());
            m26381y5().clean();
        }
    }

    @Override // p040bl.InterfaceC3425n
    /* renamed from: s */
    public boolean mo15284s() {
        return true;
    }

    /* renamed from: t5 */
    public final C22521c m26379t5() {
        return (C22521c) this.binding.getValue(this, f21806J0[0]);
    }

    /* renamed from: u5 */
    public final ConfirmCodeFreshConfig m26380u5() {
        return (ConfirmCodeFreshConfig) this.config.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        m26373v5().m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
    }

    /* renamed from: y5 */
    public final ConfirmCodeFreshViewModel m26381y5() {
        return (ConfirmCodeFreshViewModel) this.viewModel.getValue();
    }
}
