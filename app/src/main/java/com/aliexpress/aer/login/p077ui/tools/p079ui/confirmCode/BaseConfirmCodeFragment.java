package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.AbstractC3709c;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6803f0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroup;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainView;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.C5777h;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.p125uc.webview.export.media.MessageID;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p299ii.AbstractC15400b;
import p563rq.AbstractC20861f;
import p678vk.C22519a;
import p818zj.C23423c;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;
import ru.mail.libverify.controls.VerificationListener;
import summer.C21609c;
import summer.DidSetNotNull;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bH\u0016¢\u0006\u0004\b*\u0010 J\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010,\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010'J\u0019\u0010/\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u0013H\u0016¢\u0006\u0004\b>\u0010\u0016R\u001b\u0010D\u001a\u00020?8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010G\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010\bR\u001b\u0010M\u001a\u00020H8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010A\u001a\u0004\bP\u0010QR+\u0010[\u001a\u00020S2\u0006\u0010T\u001a\u00020S8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR/\u0010c\u001a\u0004\u0018\u00010\\2\b\u0010T\u001a\u0004\u0018\u00010\\8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR+\u0010j\u001a\u00020d2\u0006\u0010T\u001a\u00020d8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\be\u0010V\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR(\u0010p\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\r0k8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR \u0010v\u001a\b\u0012\u0004\u0012\u00020\r0q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR \u0010y\u001a\b\u0012\u0004\u0012\u00020\r0q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010s\u001a\u0004\bx\u0010uR\u0018\u0010}\u001a\u0006\u0012\u0002\b\u00030z8&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006~"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/n;", "Lru/mail/libverify/controls/VerificationListener;", "<init>", "()V", "Lcom/aliexpress/aer/core/analytics/h;", "H5", "()Lcom/aliexpress/aer/core/analytics/h;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "v3", "", "show", "onProgress", "(Z)V", "Lru/mail/libverify/api/VerificationApi$FailReason;", "failReason", MessageID.onError, "(Lru/mail/libverify/api/VerificationApi$FailReason;)V", "", "phone", "sessionId", "token", "onCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lru/mail/libverify/controls/VerificationController$State;", "state", "onStateChanged", "(Lru/mail/libverify/controls/VerificationController$State;)V", "code", "onSmsCodeReceived", "(Ljava/lang/String;)V", "phoneNumber", "userId", "onCompletedWithUserId", "onIvrTimeoutUpdated", "onPhoneNumberSearchResult", "Lru/mail/libverify/api/VerificationApi$c;", "callUIDescriptor", "OnCallUIDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$c;)V", "Lru/mail/libverify/api/VerificationApi$b;", "callInDescriptor", "OnCallInDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$b;)V", "Lru/mail/libverify/api/VerificationApi$f;", "mobileIdDescriptor", "OnMobileIdDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$f;)V", "Lru/mail/libverify/api/VerificationApi$e;", "messengerDescriptor", "OnMessengerDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$e;)V", "changed", "OnIsLastRouteChanged", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig;", "E0", "Lkotlin/Lazy;", "E5", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig;", "confirmCodeConfig", "F0", "R4", "analytics", "Lvk/a;", "G0", "Lby/kirich1409/viewbindingdelegate/f;", "D5", "()Lvk/a;", "binding", "Lcom/aliexpress/aer/login/tools/h;", "H0", "F5", "()Lcom/aliexpress/aer/login/tools/h;", "libverifyController", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/u;", "<set-?>", "I0", "Lsummer/c;", "r", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/u;", "t0", "(Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/u;)V", "codeInputState", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/g0;", "J0", "Lsummer/DidSetNotNull;", "h0", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/g0;", "S", "(Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/g0;)V", "viewConfig", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/f0;", "K0", "E", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/f0;", "y1", "(Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/f0;)V", "requestCodeAgainState", "Lkotlin/Function1;", "L0", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "displayToastError", "Lkotlin/Function0;", "M0", "Lkotlin/jvm/functions/Function0;", "y", "()Lkotlin/jvm/functions/Function0;", "clearCode", "N0", "D", "showKeyboard", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeViewModel;", "G5", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeViewModel;", "viewModel", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBaseConfirmCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseConfirmCodeFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n68#2,3:270\n262#3,2:273\n1563#4:275\n1634#4,3:276\n*S KotlinDebug\n*F\n+ 1 BaseConfirmCodeFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeFragment\n*L\n56#1:270,3\n201#1:273,2\n94#1:275\n94#1:276,3\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseConfirmCodeFragment extends AbstractC4830u implements InterfaceC6812n, VerificationListener {

    /* renamed from: O0 */
    public static final /* synthetic */ KProperty[] f21584O0 = {Reflection.property1(new PropertyReference1Impl(BaseConfirmCodeFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/ConfirmCodeFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseConfirmCodeFragment.class, "codeInputState", "getCodeInputState()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/CodeInputState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseConfirmCodeFragment.class, "viewConfig", "getViewConfig()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ViewConfig;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseConfirmCodeFragment.class, "requestCodeAgainState", "getRequestCodeAgainState()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/TimerState;", 0))};

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy confirmCodeConfig;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy analytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: H0, reason: from kotlin metadata */
    public final Lazy libverifyController;

    /* renamed from: I0, reason: from kotlin metadata */
    public final C21609c codeInputState;

    /* renamed from: J0, reason: from kotlin metadata */
    public final DidSetNotNull viewConfig;

    /* renamed from: K0, reason: from kotlin metadata */
    public final C21609c requestCodeAgainState;

    /* renamed from: L0, reason: from kotlin metadata */
    public final Function1 displayToastError;

    /* renamed from: M0, reason: from kotlin metadata */
    public final Function0 clearCode;

    /* renamed from: N0, reason: from kotlin metadata */
    public final Function0 showKeyboard;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeFragment$a */
    public /* synthetic */ class C6776a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21595a;

        static {
            int[] iArr = new int[VerificationApi.FailReason.values().length];
            try {
                iArr[VerificationApi.FailReason.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerificationApi.FailReason.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerificationApi.FailReason.NETWORK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VerificationApi.FailReason.RATELIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VerificationApi.FailReason.INCORRECT_PHONE_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VerificationApi.FailReason.UNSUPPORTED_NUMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VerificationApi.FailReason.GENERAL_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VerificationApi.FailReason.INCORRECT_SMS_CODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f21595a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeFragment$b */
    public static final class C6777b extends C4777h {

        /* renamed from: l */
        public boolean f21596l;

        public C6777b() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f21596l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f21596l;
        }
    }

    public BaseConfirmCodeFragment() {
        super(AbstractC21888e.f65130a);
        this.confirmCodeConfig = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseConfirmCodeFragment.m26002B5(this.f21648a);
            }
        });
        this.analytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseConfirmCodeFragment.m26025y5(this.f21655a);
            }
        });
        this.binding = AbstractC3468e.m15365a(this, new Function1<BaseConfirmCodeFragment, C22519a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22519a invoke(@NotNull BaseConfirmCodeFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22519a.m71837a(fragment.m9628u4());
            }
        });
        this.libverifyController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseConfirmCodeFragment.m26004I5();
            }
        });
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.codeInputState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeFragment.m26001A5(this.f21659a, (AbstractC6819u) obj);
            }
        });
        this.viewConfig = aVar.m20176b(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeFragment.m26011P5(this.f21664a, (C6805g0) obj);
            }
        });
        this.requestCodeAgainState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeFragment.m26009N5(this.f21665a, (AbstractC6803f0) obj);
            }
        });
        this.displayToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeFragment.m26003C5(this.f21666a, (String) obj);
            }
        };
        this.clearCode = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseConfirmCodeFragment.m26026z5(this.f21667a);
            }
        };
        this.showKeyboard = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseConfirmCodeFragment.m26010O5(this.f21668a);
            }
        };
    }

    /* renamed from: A5 */
    public static final Unit m26001A5(BaseConfirmCodeFragment baseConfirmCodeFragment, AbstractC6819u state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof AbstractC6819u.a) {
            baseConfirmCodeFragment.m26028D5().f66892b.setEnabled(true);
            baseConfirmCodeFragment.m26028D5().f66892b.setClickable(true);
            baseConfirmCodeFragment.m26028D5().f66892b.m26786q();
            baseConfirmCodeFragment.m26028D5().f66893c.setVisibility(8);
            baseConfirmCodeFragment.m26028D5().f66892b.requestFocus();
        } else if (state instanceof AbstractC6819u.b) {
            baseConfirmCodeFragment.m26028D5().f66892b.setEnabled(false);
            baseConfirmCodeFragment.m26028D5().f66892b.setClickable(false);
            baseConfirmCodeFragment.m26028D5().f66892b.m26786q();
            baseConfirmCodeFragment.m26028D5().f66893c.setVisibility(8);
        } else {
            if (!(state instanceof AbstractC6819u.c)) {
                throw new NoWhenBranchMatchedException();
            }
            baseConfirmCodeFragment.m26028D5().f66892b.setEnabled(true);
            baseConfirmCodeFragment.m26028D5().f66892b.setClickable(true);
            baseConfirmCodeFragment.m26028D5().f66892b.m26780A();
            baseConfirmCodeFragment.m26028D5().f66893c.setVisibility(0);
            baseConfirmCodeFragment.m26028D5().f66892b.requestFocus();
            baseConfirmCodeFragment.m26028D5().f66893c.setText(((AbstractC6819u.c) state).m26138a());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: B5 */
    public static final ConfirmCodeConfig m26002B5(BaseConfirmCodeFragment baseConfirmCodeFragment) {
        Bundle bundleM9588h2 = baseConfirmCodeFragment.m9588h2();
        ConfirmCodeConfig confirmCodeConfig = bundleM9588h2 != null ? (ConfirmCodeConfig) bundleM9588h2.getParcelable("confirm_code_config") : null;
        Intrinsics.checkNotNull(confirmCodeConfig);
        return confirmCodeConfig;
    }

    /* renamed from: C5 */
    public static final Unit m26003C5(BaseConfirmCodeFragment baseConfirmCodeFragment, String str) {
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = baseConfirmCodeFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        if (str == null) {
            str = baseConfirmCodeFragment.m9539N2(AbstractC20861f.f61763a);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final C5777h m26004I5() {
        return C5753d.m23204h();
    }

    /* renamed from: J5 */
    public static final Unit m26005J5(ConfirmCodeAnalytics confirmCodeAnalytics) {
        confirmCodeAnalytics.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final Unit m26006K5(ConfirmCodeAnalytics confirmCodeAnalytics) {
        confirmCodeAnalytics.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final Unit m26007L5(BaseConfirmCodeFragment baseConfirmCodeFragment, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        baseConfirmCodeFragment.mo19403j5().m26069p0(text.toString());
        return Unit.INSTANCE;
    }

    /* renamed from: M5 */
    public static final Unit m26008M5(BaseConfirmCodeFragment baseConfirmCodeFragment, RequestCodeAgainGroup.C7013a channelConfig) {
        Intrinsics.checkNotNullParameter(channelConfig, "channelConfig");
        baseConfirmCodeFragment.mo19403j5().m26070q0(channelConfig.m26744b());
        return Unit.INSTANCE;
    }

    /* renamed from: N5 */
    public static final Unit m26009N5(BaseConfirmCodeFragment baseConfirmCodeFragment, AbstractC6803f0 state) {
        RequestCodeAgainView.AbstractC7018a cVar;
        Intrinsics.checkNotNullParameter(state, "state");
        RequestCodeAgainGroup requestCodeAgainGroup = baseConfirmCodeFragment.m26028D5().f66895e;
        if (Intrinsics.areEqual(state, AbstractC6803f0.a.f21656a)) {
            cVar = RequestCodeAgainView.AbstractC7018a.a.f22113a;
        } else if (Intrinsics.areEqual(state, AbstractC6803f0.b.f21657a)) {
            cVar = RequestCodeAgainView.AbstractC7018a.b.f22114a;
        } else {
            if (!(state instanceof AbstractC6803f0.c)) {
                throw new NoWhenBranchMatchedException();
            }
            cVar = new RequestCodeAgainView.AbstractC7018a.c(((AbstractC6803f0.c) state).m26133a());
        }
        requestCodeAgainGroup.setState(cVar);
        return Unit.INSTANCE;
    }

    /* renamed from: O5 */
    public static final Unit m26010O5(BaseConfirmCodeFragment baseConfirmCodeFragment) {
        ConstraintLayout root = baseConfirmCodeFragment.m26028D5().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        AbstractC15400b.m53466b(root);
        return Unit.INSTANCE;
    }

    /* renamed from: P5 */
    public static final Unit m26011P5(BaseConfirmCodeFragment baseConfirmCodeFragment, C6805g0 viewConfig) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        baseConfirmCodeFragment.m26028D5().f66892b.setCellCount(viewConfig.m26135b());
        OneTimePassword.f19836a.m23322q(Integer.valueOf(viewConfig.m26135b()));
        RequestCodeAgainGroup requestCodeAgainGroup = baseConfirmCodeFragment.m26028D5().f66895e;
        List listM26137d = viewConfig.m26137d();
        if (listM26137d != null) {
            List<VerificationChannel> list = listM26137d;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (VerificationChannel verificationChannel : list) {
                String strM9539N2 = baseConfirmCodeFragment.m9539N2(baseConfirmCodeFragment.m26030E5().getTextConfig().mo26090S(verificationChannel));
                Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
                arrayList.add(new RequestCodeAgainGroup.C7013a(verificationChannel, strM9539N2));
            }
        } else {
            arrayList = null;
        }
        requestCodeAgainGroup.setConfigs(arrayList);
        ConfirmCodeConfig.Texts textsMo26091S1 = baseConfirmCodeFragment.m26030E5().getTextConfig().mo26091S1(viewConfig.m26134a());
        baseConfirmCodeFragment.m26028D5().f66897g.setText((viewConfig.m26134a() == VerificationChannel.CALL || viewConfig.m26134a() == VerificationChannel.CALL_SMART_DELIVERY) ? baseConfirmCodeFragment.m9520G2().getQuantityString(textsMo26091S1.getTitleText(), baseConfirmCodeFragment.m26030E5().getViewModelConfig().getCodeLength(), Integer.valueOf(baseConfirmCodeFragment.m26030E5().getViewModelConfig().getCodeLength())) : baseConfirmCodeFragment.m9539N2(textsMo26091S1.getTitleText()));
        baseConfirmCodeFragment.m26028D5().f66896f.setText(baseConfirmCodeFragment.m9541O2(textsMo26091S1.getSubTitleText(), viewConfig.m26136c()));
        return Unit.INSTANCE;
    }

    /* renamed from: y5 */
    public static final C4777h m26025y5(BaseConfirmCodeFragment baseConfirmCodeFragment) {
        return baseConfirmCodeFragment.m26032H5();
    }

    /* renamed from: z5 */
    public static final Unit m26026z5(BaseConfirmCodeFragment baseConfirmCodeFragment) {
        baseConfirmCodeFragment.m26028D5().f66892b.setText("");
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: D, reason: from getter */
    public Function0 getShowKeyboard() {
        return this.showKeyboard;
    }

    /* renamed from: D5 */
    public final C22519a m26028D5() {
        return (C22519a) this.binding.getValue(this, f21584O0[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: E */
    public AbstractC6803f0 mo26029E() {
        return (AbstractC6803f0) this.requestCodeAgainState.getValue(this, f21584O0[3]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        m26031F5().m67805C0(null);
        m26031F5().m67809G0(AbstractC3709c.m16022l());
    }

    /* renamed from: E5 */
    public final ConfirmCodeConfig m26030E5() {
        return (ConfirmCodeConfig) this.confirmCodeConfig.getValue();
    }

    /* renamed from: F5 */
    public final C5777h m26031F5() {
        return (C5777h) this.libverifyController.getValue();
    }

    /* renamed from: G5 */
    public abstract BaseConfirmCodeViewModel mo19403j5();

    /* renamed from: H5 */
    public final C4777h m26032H5() {
        if (m26030E5().getAnalytics() == null) {
            return new C6777b();
        }
        ConfirmCodeAnalytics analytics = m26030E5().getAnalytics();
        Intrinsics.checkNotNull(analytics);
        return new C4777h(analytics.getCom.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys.V2_PAGENAME java.lang.String());
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        m26031F5().m67805C0(this);
        m26031F5().m67808F0(AbstractC3709c.m16022l());
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        final ConfirmCodeAnalytics analytics = m26030E5().getAnalytics();
        if (analytics != null) {
            AerTopNavigationBar aerTopNavigationBar = m26028D5().f66898h;
            aerTopNavigationBar.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BaseConfirmCodeFragment.m26005J5(analytics);
                }
            });
            aerTopNavigationBar.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BaseConfirmCodeFragment.m26006K5(analytics);
                }
            });
        }
        OneTimePassword.f19836a.m23323r(this, new BaseConfirmCodeFragment$onViewCreated$2(mo19403j5()), m26030E5().getViewModelConfig().getCodeLength());
        mo19403j5().m26068o0(m26030E5().getRequestKey(), m26030E5().getViewModelConfig());
        m26028D5().f66892b.setOnTextChangeListener(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeFragment.m26007L5(this.f21651a, (CharSequence) obj);
            }
        });
        m26028D5().f66892b.setCellCount(m26030E5().getViewModelConfig().getCodeLength());
        m26028D5().f66895e.setOnChannelClickListener(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseConfirmCodeFragment.m26008M5(this.f21653a, (RequestCodeAgainGroup.C7013a) obj);
            }
        });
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
    /* renamed from: R4 */
    public C4777h getAnalytics() {
        return (C4777h) this.analytics.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: S */
    public void mo26033S(C6805g0 c6805g0) {
        this.viewConfig.setValue(this, f21584O0[2], c6805g0);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: b, reason: from getter */
    public Function1 getDisplayToastError() {
        return this.displayToastError;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: h0 */
    public C6805g0 mo26035h0() {
        return (C6805g0) this.viewConfig.getValue(this, f21584O0[2]);
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onCompleted(String phone, String sessionId, String token) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(token, "token");
        mo19403j5().m26064j(token, sessionId);
        m26031F5().m67833i0();
        m26031F5().m67831g0(VerificationApi.CancelReason.TOKEN_SWAP_GENERAL_ERROR);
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
        switch (failReason == null ? -1 : C6776a.f21595a[failReason.ordinal()]) {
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
                m26031F5().m67835k0();
                mo26037t0(new AbstractC6819u.c(m9539N2(AbstractC21890g.f65176a)));
                getShowKeyboard().invoke();
                break;
            default:
                mo19403j5().m26070q0(VerificationChannel.SMS);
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
        ProgressBar progressBar = m26028D5().f66894d;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(show ? 0 : 8);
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

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: r */
    public AbstractC6819u mo26036r() {
        return (AbstractC6819u) this.codeInputState.getValue(this, f21584O0[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: t0 */
    public void mo26037t0(AbstractC6819u abstractC6819u) {
        Intrinsics.checkNotNullParameter(abstractC6819u, "<set-?>");
        this.codeInputState.setValue(this, f21584O0[1], abstractC6819u);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        m26031F5().m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: y, reason: from getter */
    public Function0 getClearCode() {
        return this.clearCode;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6812n
    /* renamed from: y1 */
    public void mo26039y1(AbstractC6803f0 abstractC6803f0) {
        Intrinsics.checkNotNullParameter(abstractC6803f0, "<set-?>");
        this.requestCodeAgainState.setValue(this, f21584O0[3], abstractC6803f0);
    }
}
