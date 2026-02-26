package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import cl.AbstractC3709c;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.p077ui.AbstractC5821i;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6289a;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6327m1;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeTextConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroup;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditText;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.C5777h;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.p125uc.webview.export.media.MessageID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import p252h.AbstractC14982b;
import p299ii.AbstractC15400b;
import p483p3.AbstractC20042a;
import p493pi.C20215m;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import p818zj.C23423c;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;
import ru.mail.libverify.controls.VerificationListener;
import summer.C21609c;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 §\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¨\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001dH\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001dH\u0016¢\u0006\u0004\b1\u00102J'\u00105\u001a\u00020\b2\u0006\u00103\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001dH\u0016¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010\u0005J\u0017\u00107\u001a\u00020\b2\u0006\u00103\u001a\u00020\u001dH\u0016¢\u0006\u0004\b7\u00102J\u0019\u0010:\u001a\u00020\b2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010B\u001a\u00020\b2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u001aH\u0016¢\u0006\u0004\bI\u0010#R\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010W\u001a\u00020R8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001f\u0010[\u001a\u00060\u001dj\u0002`X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010\u001fR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010T\u001a\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR+\u0010m\u001a\u00020e2\u0006\u0010f\u001a\u00020e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR+\u0010t\u001a\u00020n2\u0006\u0010f\u001a\u00020n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010h\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR+\u0010{\u001a\u00020u2\u0006\u0010f\u001a\u00020u8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bv\u0010h\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR:\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060|2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00060|8V@VX\u0096\u008e\u0002¢\u0006\u0014\n\u0004\b}\u0010h\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R0\u0010\u0087\u0001\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0016\n\u0005\b\u0083\u0001\u0010h\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0005\b\u0086\u0001\u0010\nR@\u0010\u0090\u0001\u001a#\u0012\u0018\u0012\u0016\u0018\u00010\u001d¢\u0006\u000f\b\u0089\u0001\u0012\n\b\u008a\u0001\u0012\u0005\b\b(\u008b\u0001\u0012\u0004\u0012\u00020\b0\u0088\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0091\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R&\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0091\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0093\u0001\u001a\u0006\b\u0098\u0001\u0010\u0095\u0001R3\u0010 \u0001\u001a\u00030\u009a\u00012\u0007\u0010f\u001a\u00030\u009a\u00018V@VX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\b\u009b\u0001\u0010h\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R,\u0010£\u0001\u001a\u000f\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\b0\u0088\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u008d\u0001\u001a\u0006\b¢\u0001\u0010\u008f\u0001R\u0017\u0010¦\u0001\u001a\u00020J8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001¨\u0006©\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFragment;", "Lcom/aliexpress/aer/login/ui/i;", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/q0;", "Lru/mail/libverify/controls/VerificationListener;", "<init>", "()V", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "state", "", "D5", "(Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;)V", "Lcom/aliexpress/aer/login/data/models/ConfirmCodeParams;", "params", "O5", "(Lcom/aliexpress/aer/login/data/models/ConfirmCodeParams;)V", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "v3", "", "needTrack", "()Z", "", "getPage", "()Ljava/lang/String;", "getSPM_B", "show", "onProgress", "(Z)V", "Lru/mail/libverify/api/VerificationApi$FailReason;", "failReason", MessageID.onError, "(Lru/mail/libverify/api/VerificationApi$FailReason;)V", "phone", "sessionId", "token", "onCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lru/mail/libverify/controls/VerificationController$State;", "onStateChanged", "(Lru/mail/libverify/controls/VerificationController$State;)V", "code", "onSmsCodeReceived", "(Ljava/lang/String;)V", "phoneNumber", "userId", "onCompletedWithUserId", "onIvrTimeoutUpdated", "onPhoneNumberSearchResult", "Lru/mail/libverify/api/VerificationApi$c;", "callUIDescriptor", "OnCallUIDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$c;)V", "Lru/mail/libverify/api/VerificationApi$b;", "callInDescriptor", "OnCallInDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$b;)V", "Lru/mail/libverify/api/VerificationApi$f;", "mobileIdDescriptor", "OnMobileIdDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$f;)V", "Lru/mail/libverify/api/VerificationApi$e;", "messengerDescriptor", "OnMessengerDescriptorChanged", "(Lru/mail/libverify/api/VerificationApi$e;)V", "changed", "OnIsLastRouteChanged", "Lpi/m;", "R0", "Lpi/m;", "_binding", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "S0", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "translations", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmViewModel;", "T0", "Lkotlin/Lazy;", "N5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmViewModel;", "viewModel", "Lcom/aliexpress/aer/login/tools/FormattedPhone;", "U0", "L5", "formattedPhone", "Lcom/aliexpress/aer/login/tools/h;", "V0", "M5", "()Lcom/aliexpress/aer/login/tools/h;", "libverifyController", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "W0", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "textConfig", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/a;", "<set-?>", "X0", "Lsummer/c;", "r", "()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/a;", "I1", "(Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/a;)V", "codeInputState", "", "Y0", "O", "()I", "n0", "(I)V", "codeLength", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/m1;", "Z0", "E", "()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/m1;", "P", "(Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/m1;)V", "requestCodeAgainState", "", "a1", "u0", "()Ljava/util/List;", "U", "(Ljava/util/List;)V", "resendChannels", "b1", "e", "()Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "L1", "channel", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "message", "c1", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "displayUndefinedError", "Lkotlin/Function0;", "d1", "Lkotlin/jvm/functions/Function0;", "y", "()Lkotlin/jvm/functions/Function0;", "clearCode", "e1", "D", "showKeyboard", "Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/q0$a;", "f1", "getScreenState", "()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/q0$a;", "N", "(Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/q0$a;)V", "screenState", "g1", "c", "applyTranslations", "K5", "()Lpi/m;", "binding", "h1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginByPhoneConfirmFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByPhoneConfirmFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n106#2,15:385\n262#3,2:400\n262#3,2:406\n262#3,2:408\n262#3,2:410\n1563#4:402\n1634#4,3:403\n*S KotlinDebug\n*F\n+ 1 LoginByPhoneConfirmFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFragment\n*L\n66#1:385,15\n304#1:400,2\n199#1:406,2\n200#1:408,2\n201#1:410,2\n130#1:402\n130#1:403,3\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmFragment extends AbstractC5821i implements InterfaceC6335q0, VerificationListener {

    /* renamed from: R0, reason: from kotlin metadata */
    public C20215m _binding;

    /* renamed from: S0, reason: from kotlin metadata */
    public TranslationProvider translations;

    /* renamed from: T0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: U0, reason: from kotlin metadata */
    public final Lazy formattedPhone;

    /* renamed from: V0, reason: from kotlin metadata */
    public final Lazy libverifyController;

    /* renamed from: W0, reason: from kotlin metadata */
    public final ConfirmCodeTextConfig textConfig;

    /* renamed from: X0, reason: from kotlin metadata */
    public final C21609c codeInputState;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final C21609c codeLength;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final C21609c requestCodeAgainState;

    /* renamed from: a1, reason: from kotlin metadata */
    public final C21609c resendChannels;

    /* renamed from: b1, reason: from kotlin metadata */
    public final C21609c channel;

    /* renamed from: c1, reason: from kotlin metadata */
    public final Function1 displayUndefinedError;

    /* renamed from: d1, reason: from kotlin metadata */
    public final Function0 clearCode;

    /* renamed from: e1, reason: from kotlin metadata */
    public final Function0 showKeyboard;

    /* renamed from: f1, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: g1, reason: from kotlin metadata */
    public final Function1 applyTranslations;

    /* renamed from: i1 */
    public static final /* synthetic */ KProperty[] f20746i1 = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmFragment.class, "codeInputState", "getCodeInputState()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/CodeInputState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmFragment.class, "codeLength", "getCodeLength()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmFragment.class, "requestCodeAgainState", "getRequestCodeAgainState()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/TimerState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmFragment.class, "resendChannels", "getResendChannels()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmFragment.class, "channel", "getChannel()Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmView$ScreenState;", 0))};

    /* renamed from: h1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LoginByPhoneConfirmFragment m24708a(ConfirmCodeParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            LoginByPhoneConfirmFragment loginByPhoneConfirmFragment = new LoginByPhoneConfirmFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("confirm_code_params_key", params);
            loginByPhoneConfirmFragment.m9642z4(bundle);
            return loginByPhoneConfirmFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFragment$b */
    public /* synthetic */ class C6272b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20763a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f20764b;

        static {
            int[] iArr = new int[LoginVerificationChannel.values().length];
            try {
                iArr[LoginVerificationChannel.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginVerificationChannel.CALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginVerificationChannel.SMS_SMART_DELIVERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoginVerificationChannel.CALL_SMART_DELIVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LoginVerificationChannel.LIBVERIFY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LoginVerificationChannel.TELEGRAM_VERIFY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f20763a = iArr;
            int[] iArr2 = new int[VerificationApi.FailReason.values().length];
            try {
                iArr2[VerificationApi.FailReason.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VerificationApi.FailReason.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VerificationApi.FailReason.NETWORK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VerificationApi.FailReason.RATELIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[VerificationApi.FailReason.INCORRECT_PHONE_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[VerificationApi.FailReason.UNSUPPORTED_NUMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[VerificationApi.FailReason.GENERAL_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[VerificationApi.FailReason.INCORRECT_SMS_CODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            f20764b = iArr2;
        }
    }

    public LoginByPhoneConfirmFragment() {
        super(AbstractC23181c.f69015p);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFragment.m24671a6(this.f20844a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(LoginByPhoneConfirmViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFragment$special$$inlined$viewModels$default$4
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
        this.formattedPhone = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFragment.m24657J5(this.f20886a);
            }
        });
        this.libverifyController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFragment.m24665U5();
            }
        });
        this.textConfig = new ConfirmCodeTextConfig();
        AbstractC5307e.a aVar = AbstractC5307e.f18371M0;
        this.codeInputState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24654G5(this.f20888a, (AbstractC6289a) obj);
            }
        });
        this.codeLength = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24655H5(this.f20889a, ((Integer) obj).intValue());
            }
        });
        this.requestCodeAgainState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24667W5(this.f20891a, (AbstractC6327m1) obj);
            }
        });
        this.resendChannels = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24668X5(this.f20893a, (List) obj);
            }
        });
        this.channel = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24652E5(this.f20845a, (LoginVerificationChannel) obj);
            }
        });
        this.displayUndefinedError = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24656I5(this.f20847a, (String) obj);
            }
        };
        this.clearCode = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFragment.m24653F5(this.f20848a);
            }
        };
        this.showKeyboard = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByPhoneConfirmFragment.m24670Z5(this.f20872a);
            }
        };
        this.screenState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24669Y5(this.f20874a, (InterfaceC6335q0.a) obj);
            }
        });
        this.applyTranslations = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24651C5(this.f20882a, (TranslationProvider) obj);
            }
        };
    }

    /* renamed from: C5 */
    public static final Unit m24651C5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, TranslationProvider t11) {
        Intrinsics.checkNotNullParameter(t11, "t");
        loginByPhoneConfirmFragment.translations = t11;
        loginByPhoneConfirmFragment.m24690D5(loginByPhoneConfirmFragment.mo24702e());
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final Unit m24652E5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, LoginVerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (loginByPhoneConfirmFragment.translations == null) {
            return Unit.INSTANCE;
        }
        loginByPhoneConfirmFragment.m24690D5(channel);
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    public static final Unit m24653F5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment) {
        loginByPhoneConfirmFragment.m24693K5().f59354b.setText("");
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final Unit m24654G5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, AbstractC6289a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, AbstractC6289a.a.f20834a)) {
            loginByPhoneConfirmFragment.m24693K5().f59354b.setEnabled(true);
            loginByPhoneConfirmFragment.m24693K5().f59354b.setClickable(true);
            loginByPhoneConfirmFragment.m24693K5().f59354b.m26786q();
            loginByPhoneConfirmFragment.m24693K5().f59355c.setVisibility(8);
            loginByPhoneConfirmFragment.m24693K5().f59354b.requestFocus();
        } else if (Intrinsics.areEqual(state, AbstractC6289a.b.f20835a)) {
            loginByPhoneConfirmFragment.m24693K5().f59354b.setEnabled(false);
            loginByPhoneConfirmFragment.m24693K5().f59354b.setClickable(false);
            loginByPhoneConfirmFragment.m24693K5().f59354b.m26786q();
            loginByPhoneConfirmFragment.m24693K5().f59355c.setVisibility(8);
        } else {
            if (!(state instanceof AbstractC6289a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            loginByPhoneConfirmFragment.m24693K5().f59354b.setEnabled(true);
            loginByPhoneConfirmFragment.m24693K5().f59354b.setClickable(true);
            loginByPhoneConfirmFragment.m24693K5().f59354b.m26780A();
            loginByPhoneConfirmFragment.m24693K5().f59355c.setVisibility(0);
            loginByPhoneConfirmFragment.m24693K5().f59354b.requestFocus();
            loginByPhoneConfirmFragment.m24693K5().f59355c.setText(((AbstractC6289a.c) state).m24891a());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final Unit m24655H5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, int i11) {
        loginByPhoneConfirmFragment.m24693K5().f59354b.setCellCount(i11);
        OneTimePassword.f19836a.m23322q(Integer.valueOf(i11));
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m24656I5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, String str) {
        if (str == null) {
            TranslationProvider translationProvider = loginByPhoneConfirmFragment.translations;
            if (translationProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider = null;
            }
            Context contextM9619r4 = loginByPhoneConfirmFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            str = translationProvider.m23377g(contextM9619r4, "bx_moduleLogin_errorNetwork");
        }
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r42 = loginByPhoneConfirmFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
        C23423c.m74134f(c23423c, contextM9619r42, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final String m24657J5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment) {
        Bundle bundleM9588h2 = loginByPhoneConfirmFragment.m9588h2();
        ConfirmCodeParams confirmCodeParams = bundleM9588h2 != null ? (ConfirmCodeParams) bundleM9588h2.getParcelable("confirm_code_params_key") : null;
        Intrinsics.checkNotNull(confirmCodeParams);
        return confirmCodeParams.getPhone().getFormattedPhone();
    }

    /* renamed from: L5 */
    private final String m24658L5() {
        return (String) this.formattedPhone.getValue();
    }

    /* renamed from: M5 */
    private final C5777h m24659M5() {
        return (C5777h) this.libverifyController.getValue();
    }

    /* renamed from: P5 */
    public static final Unit m24660P5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        loginByPhoneConfirmFragment.mo23788k5().m24849P0(text);
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final boolean m24661Q5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, ValidationCodeEditText codeInput, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(codeInput, "codeInput");
        loginByPhoneConfirmFragment.mo23788k5().m24849P0(codeInput.getText());
        return true;
    }

    /* renamed from: R5 */
    public static final Unit m24662R5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        loginByPhoneConfirmFragment.mo23788k5().m24849P0(text);
        return Unit.INSTANCE;
    }

    /* renamed from: S5 */
    public static final Unit m24663S5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, RequestCodeAgainGroup.C7013a channelConfig) {
        Intrinsics.checkNotNullParameter(channelConfig, "channelConfig");
        loginByPhoneConfirmFragment.mo23788k5().m24850Q0(channelConfig.m26744b(), channelConfig.m26743a());
        return Unit.INSTANCE;
    }

    /* renamed from: T5 */
    public static final Unit m24664T5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, List availableChannelConfigs) {
        Intrinsics.checkNotNullParameter(availableChannelConfigs, "availableChannelConfigs");
        loginByPhoneConfirmFragment.mo23788k5().m24851R0(availableChannelConfigs);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public static final C5777h m24665U5() {
        return C5753d.m23204h();
    }

    /* renamed from: V5 */
    public static final void m24666V5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, View view) {
        loginByPhoneConfirmFragment.mo23788k5().m24852S0();
    }

    /* renamed from: W5 */
    public static final Unit m24667W5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, AbstractC6327m1 state) {
        RequestCodeAgainView.AbstractC7018a cVar;
        Intrinsics.checkNotNullParameter(state, "state");
        RequestCodeAgainGroup requestCodeAgainGroup = loginByPhoneConfirmFragment.m24693K5().f59360h;
        if (state instanceof AbstractC6327m1.a) {
            cVar = RequestCodeAgainView.AbstractC7018a.a.f22113a;
        } else if (state instanceof AbstractC6327m1.b) {
            cVar = RequestCodeAgainView.AbstractC7018a.b.f22114a;
        } else {
            if (!(state instanceof AbstractC6327m1.c)) {
                throw new NoWhenBranchMatchedException();
            }
            cVar = new RequestCodeAgainView.AbstractC7018a.c(((AbstractC6327m1.c) state).m24913a());
        }
        requestCodeAgainGroup.setState(cVar);
        return Unit.INSTANCE;
    }

    /* renamed from: X5 */
    public static final Unit m24668X5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, List channels) {
        RequestCodeAgainGroup.C7013a c7013a;
        Intrinsics.checkNotNullParameter(channels, "channels");
        RequestCodeAgainGroup requestCodeAgainGroup = loginByPhoneConfirmFragment.m24693K5().f59360h;
        List list = channels;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            switch (C6272b.f20763a[((LoginVerificationChannel) it.next()).ordinal()]) {
                case 1:
                    VerificationChannel verificationChannel = VerificationChannel.SMS;
                    String strM9539N2 = loginByPhoneConfirmFragment.m9539N2(AbstractC21890g.f65169T);
                    Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
                    c7013a = new RequestCodeAgainGroup.C7013a(verificationChannel, strM9539N2);
                    break;
                case 2:
                    VerificationChannel verificationChannel2 = VerificationChannel.CALL;
                    String strM9539N22 = loginByPhoneConfirmFragment.m9539N2(AbstractC21890g.f65166Q);
                    Intrinsics.checkNotNullExpressionValue(strM9539N22, "getString(...)");
                    c7013a = new RequestCodeAgainGroup.C7013a(verificationChannel2, strM9539N22);
                    break;
                case 3:
                    VerificationChannel verificationChannel3 = VerificationChannel.SMS_SMART_DELIVERY;
                    String strM9539N23 = loginByPhoneConfirmFragment.m9539N2(AbstractC21890g.f65169T);
                    Intrinsics.checkNotNullExpressionValue(strM9539N23, "getString(...)");
                    c7013a = new RequestCodeAgainGroup.C7013a(verificationChannel3, strM9539N23);
                    break;
                case 4:
                    VerificationChannel verificationChannel4 = VerificationChannel.CALL_SMART_DELIVERY;
                    String strM9539N24 = loginByPhoneConfirmFragment.m9539N2(AbstractC21890g.f65166Q);
                    Intrinsics.checkNotNullExpressionValue(strM9539N24, "getString(...)");
                    c7013a = new RequestCodeAgainGroup.C7013a(verificationChannel4, strM9539N24);
                    break;
                case 5:
                    VerificationChannel verificationChannel5 = VerificationChannel.LIBVERIFY;
                    String strM9539N25 = loginByPhoneConfirmFragment.m9539N2(AbstractC21890g.f65168S);
                    Intrinsics.checkNotNullExpressionValue(strM9539N25, "getString(...)");
                    c7013a = new RequestCodeAgainGroup.C7013a(verificationChannel5, strM9539N25);
                    break;
                case 6:
                    VerificationChannel verificationChannel6 = VerificationChannel.TELEGRAM_VERIFY;
                    String strM9539N26 = loginByPhoneConfirmFragment.m9539N2(AbstractC21890g.f65170U);
                    Intrinsics.checkNotNullExpressionValue(strM9539N26, "getString(...)");
                    c7013a = new RequestCodeAgainGroup.C7013a(verificationChannel6, strM9539N26);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(c7013a);
        }
        requestCodeAgainGroup.setConfigs(arrayList);
        return Unit.INSTANCE;
    }

    /* renamed from: Y5 */
    public static final Unit m24669Y5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment, InterfaceC6335q0.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ProgressBar loginByPhoneConfirmProgressBar = loginByPhoneConfirmFragment.m24693K5().f59358f;
        Intrinsics.checkNotNullExpressionValue(loginByPhoneConfirmProgressBar, "loginByPhoneConfirmProgressBar");
        loginByPhoneConfirmProgressBar.setVisibility(Intrinsics.areEqual(state, InterfaceC6335q0.a.b.f20884a) ? 0 : 8);
        ErrorScreenView loginByPhoneConfirmErrorScreen = loginByPhoneConfirmFragment.m24693K5().f59357e;
        Intrinsics.checkNotNullExpressionValue(loginByPhoneConfirmErrorScreen, "loginByPhoneConfirmErrorScreen");
        loginByPhoneConfirmErrorScreen.setVisibility(Intrinsics.areEqual(state, InterfaceC6335q0.a.C23650a.f20883a) ? 0 : 8);
        ConstraintLayout loginByPhoneConfirmContent = loginByPhoneConfirmFragment.m24693K5().f59356d;
        Intrinsics.checkNotNullExpressionValue(loginByPhoneConfirmContent, "loginByPhoneConfirmContent");
        loginByPhoneConfirmContent.setVisibility(Intrinsics.areEqual(state, InterfaceC6335q0.a.c.f20885a) ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* renamed from: Z5 */
    public static final Unit m24670Z5(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment) {
        EditText firstEmptyCell = loginByPhoneConfirmFragment.m24693K5().f59354b.getFirstEmptyCell();
        if (firstEmptyCell != null) {
            AbstractC15400b.m53466b(firstEmptyCell);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: a6 */
    public static final C2169q0.b m24671a6(LoginByPhoneConfirmFragment loginByPhoneConfirmFragment) {
        FragmentActivity fragmentActivityM9613p4 = loginByPhoneConfirmFragment.m9613p4();
        Intrinsics.checkNotNull(fragmentActivityM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        return new LoginByPhoneConfirmViewModel.C6286b((LoginActivity) fragmentActivityM9613p4, new C6295c());
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: D, reason: from getter */
    public Function0 getShowKeyboard() {
        return this.showKeyboard;
    }

    /* renamed from: D5 */
    public final void m24690D5(LoginVerificationChannel state) {
        VerificationChannel verificationChannel = LoginVerificationChannelKt.toVerificationChannel(state);
        ConfirmCodeConfig.Texts textsMo26091S1 = this.textConfig.mo26091S1(verificationChannel);
        m24693K5().f59362j.setText((verificationChannel == VerificationChannel.CALL || verificationChannel == VerificationChannel.CALL_SMART_DELIVERY) ? m9520G2().getQuantityString(textsMo26091S1.getTitleText(), m24693K5().f59354b.getCellCount(), Integer.valueOf(m24693K5().f59354b.getCellCount())) : m9539N2(textsMo26091S1.getTitleText()));
        String strM9541O2 = m9541O2(textsMo26091S1.getSubTitleText(), m24658L5());
        Intrinsics.checkNotNullExpressionValue(strM9541O2, "getString(...)");
        m24693K5().f59359g.setText(strM9541O2);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: E */
    public AbstractC6327m1 mo24691E() {
        return (AbstractC6327m1) this.requestCodeAgainState.getValue(this, f20746i1[2]);
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
        m24659M5().m67805C0(null);
        m24659M5().m67809G0(AbstractC3709c.m16022l());
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: I1 */
    public void mo24692I1(AbstractC6289a abstractC6289a) {
        Intrinsics.checkNotNullParameter(abstractC6289a, "<set-?>");
        this.codeInputState.setValue(this, f20746i1[0], abstractC6289a);
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        mo24692I1(mo24705r());
        getShowKeyboard().invoke();
        m24659M5().m67805C0(this);
        m24659M5().m67808F0(AbstractC3709c.m16022l());
    }

    /* renamed from: K5 */
    public final C20215m m24693K5() {
        C20215m c20215m = this._binding;
        Intrinsics.checkNotNull(c20215m);
        return c20215m;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: L1 */
    public void mo24694L1(LoginVerificationChannel loginVerificationChannel) {
        Intrinsics.checkNotNullParameter(loginVerificationChannel, "<set-?>");
        this.channel.setValue(this, f20746i1[4], loginVerificationChannel);
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        this._binding = C20215m.m64728a(view);
        m24693K5().f59357e.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginByPhoneConfirmFragment.m24666V5(this.f20850a, view2);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: N */
    public void mo24695N(InterfaceC6335q0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f20746i1[5], aVar);
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e
    /* renamed from: N5, reason: merged with bridge method [inline-methods] */
    public LoginByPhoneConfirmViewModel mo23788k5() {
        return (LoginByPhoneConfirmViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: O */
    public int mo24697O() {
        return ((Number) this.codeLength.getValue(this, f20746i1[1])).intValue();
    }

    /* renamed from: O5 */
    public final void m24698O5(ConfirmCodeParams params) {
        m24693K5().f59354b.setOnTextChangeListener(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24660P5(this.f20852a, (CharSequence) obj);
            }
        });
        m24693K5().f59354b.setCellCount(params.getCodeLength());
        m24693K5().f59354b.setImeOptions(2);
        m24693K5().f59354b.m26793z(2, new Function2() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(LoginByPhoneConfirmFragment.m24661Q5(this.f20853a, (ValidationCodeEditText) obj, (KeyEvent) obj2));
            }
        });
        m24693K5().f59354b.setOnTextChangeListener(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24662R5(this.f20858a, (CharSequence) obj);
            }
        });
        RequestCodeAgainGroup requestCodeAgainGroup = m24693K5().f59360h;
        requestCodeAgainGroup.setOnChannelClickListener(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24663S5(this.f20866a, (RequestCodeAgainGroup.C7013a) obj);
            }
        });
        requestCodeAgainGroup.setOnChannelsShown(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFragment.m24664T5(this.f20870a, (List) obj);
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

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: P */
    public void mo24699P(AbstractC6327m1 abstractC6327m1) {
        Intrinsics.checkNotNullParameter(abstractC6327m1, "<set-?>");
        this.requestCodeAgainState.setValue(this, f20746i1[2], abstractC6327m1);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: U */
    public void mo24700U(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.resendChannels.setValue(this, f20746i1[3], list);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: c, reason: from getter */
    public Function1 getApplyTranslations() {
        return this.applyTranslations;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: e */
    public LoginVerificationChannel mo24702e() {
        return (LoginVerificationChannel) this.channel.getValue(this, f20746i1[4]);
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "VerificationByPhone";
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "verification_by_phone";
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    public InterfaceC6335q0.a getScreenState() {
        return (InterfaceC6335q0.a) this.screenState.getValue(this, f20746i1[5]);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        super.mo9592i3(savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        ConfirmCodeParams confirmCodeParams = bundleM9588h2 != null ? (ConfirmCodeParams) bundleM9588h2.getParcelable("confirm_code_params_key") : null;
        ConfirmCodeParams confirmCodeParams2 = AbstractC14982b.m52392a(confirmCodeParams) ? confirmCodeParams : null;
        if (confirmCodeParams2 == null) {
            return;
        }
        mo23788k5().m24847M0(confirmCodeParams2, this);
        m24698O5(confirmCodeParams2);
        OneTimePassword.f19836a.m23323r(this, new LoginByPhoneConfirmFragment$onActivityCreated$1(mo23788k5()), confirmCodeParams2.getCodeLength());
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: j, reason: from getter */
    public Function1 getDisplayUndefinedError() {
        return this.displayUndefinedError;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: n0 */
    public void mo24704n0(int i11) {
        this.codeLength.setValue(this, f20746i1[1], Integer.valueOf(i11));
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // ru.mail.libverify.controls.VerificationListener
    public void onCompleted(String phone, String sessionId, String token) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(token, "token");
        mo23788k5().m24861j(token, sessionId);
        m24659M5().m67833i0();
        m24659M5().m67831g0(VerificationApi.CancelReason.TOKEN_SWAP_GENERAL_ERROR);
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
        switch (failReason == null ? -1 : C6272b.f20764b[failReason.ordinal()]) {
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
                m24659M5().m67835k0();
                mo24692I1(new AbstractC6289a.c(m9539N2(AbstractC23182d.f69104s)));
                getShowKeyboard().invoke();
                break;
            default:
                mo23788k5().m24845L(VerificationChannel.SMS);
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
        ProgressBar loginByPhoneConfirmProgressBar = m24693K5().f59358f;
        Intrinsics.checkNotNullExpressionValue(loginByPhoneConfirmProgressBar, "loginByPhoneConfirmProgressBar");
        loginByPhoneConfirmProgressBar.setVisibility(show ? 0 : 8);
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

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: r */
    public AbstractC6289a mo24705r() {
        return (AbstractC6289a) this.codeInputState.getValue(this, f20746i1[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: u0 */
    public List mo24706u0() {
        return (List) this.resendChannels.getValue(this, f20746i1[3]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this._binding = null;
        m24659M5().m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: y, reason: from getter */
    public Function0 getClearCode() {
        return this.clearCode;
    }
}
