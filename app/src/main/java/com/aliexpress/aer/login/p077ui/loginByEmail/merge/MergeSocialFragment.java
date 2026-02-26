package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.style.TextAppearanceSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC0472t;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.OnBackPressedDispatcher;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.AbstractC3714h;
import cl.C3712f;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.p077ui.C6456o;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5956e;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.loginByEmail.C5881a;
import com.aliexpress.aer.login.p077ui.loginByEmail.PasswordValidationError;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0;
import com.aliexpress.aer.login.p077ui.social.AbstractC6768o;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.Credential;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3425n;
import p252h.AbstractC14982b;
import p365kj.AbstractC17785i;
import p483p3.AbstractC20042a;
import p493pi.C20221s;
import p517qf.AbstractC20471a;
import p563rq.AbstractC20861f;
import p649uj.AbstractC22252d;
import p777yc.AbstractC23181c;
import p818zj.C23423c;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0081\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0005R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010;\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R+\u0010H\u001a\u00020@2\u0006\u0010A\u001a\u00020@8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR@\u0010N\u001a(\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\n\u0012\b\u0012\u0004\u0012\u00020100\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR \u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR&\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR(\u0010]\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010W\u001a\u0004\b\\\u0010YR/\u0010d\u001a\u0004\u0018\u00010^2\b\u0010A\u001a\u0004\u0018\u00010^8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010C\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR/\u0010k\u001a\u0004\u0018\u00010e2\b\u0010A\u001a\u0004\u0018\u00010e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010C\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR6\u0010q\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060l8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR+\u0010v\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010C\u001a\u0004\bs\u0010\u000e\"\u0004\bt\u0010uR \u0010y\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010Q\u001a\u0004\bx\u0010SR \u0010|\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bz\u0010Q\u001a\u0004\b{\u0010SR \u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b}\u0010Q\u001a\u0004\b~\u0010S¨\u0006\u0082\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/merge/MergeSocialFragment;", "Lcom/aliexpress/aer/login/ui/loginByEmail/e;", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/c0;", "Lbl/n;", "<init>", "()V", "", "T5", "", "contact", "L5", "(Ljava/lang/String;)V", "", "s", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lpi/s;", "S0", "Lby/kirich1409/viewbindingdelegate/f;", "R5", "()Lpi/s;", "binding", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/MergeSocialViewModel;", "T0", "Lkotlin/Lazy;", "S5", "()Lcom/aliexpress/aer/login/ui/loginByEmail/merge/MergeSocialViewModel;", "viewModel", "Lcl/f;", "U0", "Lcl/f;", "onKeyboardListener", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "V0", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "translations", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "W0", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "socialMethod", "", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel;", "X0", "[Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel;", "accounts", "Y0", "Ljava/lang/String;", "flowSessionId", "Z0", "accountId", "a1", "accountEmail", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel$Phone;", "b1", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel$Phone;", "accountPhone", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/c0$a;", "<set-?>", "c1", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/loginByEmail/merge/c0$a;", "S1", "(Lcom/aliexpress/aer/login/ui/loginByEmail/merge/c0$a;)V", "screenState", "Lkotlin/Function4;", "d1", "Lkotlin/jvm/functions/Function4;", "c", "()Lkotlin/jvm/functions/Function4;", "applyTranslations", "Lkotlin/Function0;", "e1", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "onBack", "Lkotlin/Function1;", "f1", "Lkotlin/jvm/functions/Function1;", "B", "()Lkotlin/jvm/functions/Function1;", "displayPassword", "g1", "d", "showToastError", "Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", "h1", "J", "()Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", "B1", "(Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;)V", "passwordError", "Lcom/aliexpress/aer/login/ui/loginByEmail/a;", "i1", "Y", "()Lcom/aliexpress/aer/login/ui/loginByEmail/a;", "s0", "(Lcom/aliexpress/aer/login/ui/loginByEmail/a;)V", "accountBusinessError", "Lkotlin/Function3;", "j1", "Lkotlin/jvm/functions/Function3;", "K0", "()Lkotlin/jvm/functions/Function3;", "executeLoginBySocial", "k1", "p", "setLoading", "(Z)V", "isLoading", "l1", "j", "displayUndefinedError", "m1", "F", "displayAccountBlocked", "n1", "o", "displayNoNetworkError", "o1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMergeSocialFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeSocialFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/MergeSocialFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,357:1\n68#2,3:358\n106#3,15:361\n262#4,2:376\n262#4,2:378\n260#4:380\n262#4,2:381\n262#4,2:383\n*S KotlinDebug\n*F\n+ 1 MergeSocialFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/MergeSocialFragment\n*L\n41#1:358,3\n43#1:361,15\n278#1:376,2\n279#1:378,2\n288#1:380\n289#1:381,2\n290#1:383,2\n*E\n"})
/* loaded from: classes4.dex */
public final class MergeSocialFragment extends AbstractC5956e implements InterfaceC5996c0, InterfaceC3425n {

    /* renamed from: S0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: T0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: U0, reason: from kotlin metadata */
    public final C3712f onKeyboardListener;

    /* renamed from: V0, reason: from kotlin metadata */
    public TranslationProvider translations;

    /* renamed from: W0, reason: from kotlin metadata */
    public LoginMethod.Social socialMethod;

    /* renamed from: X0, reason: from kotlin metadata */
    public AccountUiModel[] accounts;

    /* renamed from: Y0, reason: from kotlin metadata */
    public String flowSessionId;

    /* renamed from: Z0, reason: from kotlin metadata */
    public String accountId;

    /* renamed from: a1, reason: from kotlin metadata */
    public String accountEmail;

    /* renamed from: b1, reason: from kotlin metadata */
    public AccountUiModel.Phone accountPhone;

    /* renamed from: c1, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: d1, reason: from kotlin metadata */
    public final Function4 applyTranslations;

    /* renamed from: e1, reason: from kotlin metadata */
    public final Function0 onBack;

    /* renamed from: f1, reason: from kotlin metadata */
    public final Function1 displayPassword;

    /* renamed from: g1, reason: from kotlin metadata */
    public final Function1 showToastError;

    /* renamed from: h1, reason: from kotlin metadata */
    public final C21609c passwordError;

    /* renamed from: i1, reason: from kotlin metadata */
    public final C21609c accountBusinessError;

    /* renamed from: j1, reason: from kotlin metadata */
    public final Function3 executeLoginBySocial;

    /* renamed from: k1, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: l1, reason: from kotlin metadata */
    public final Function0 displayUndefinedError;

    /* renamed from: m1, reason: from kotlin metadata */
    public final Function0 displayAccountBlocked;

    /* renamed from: n1, reason: from kotlin metadata */
    public final Function0 displayNoNetworkError;

    /* renamed from: p1 */
    public static final /* synthetic */ KProperty[] f20230p1 = {Reflection.property1(new PropertyReference1Impl(MergeSocialFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginMergeSocialFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(MergeSocialFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByEmail/merge/MergeSocialView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(MergeSocialFragment.class, "passwordError", "getPasswordError()Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(MergeSocialFragment.class, "accountBusinessError", "getAccountBusinessError()Lcom/aliexpress/aer/login/ui/loginByEmail/AccountBusinessError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(MergeSocialFragment.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: o1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MergeSocialFragment m24000a(Credential.Phone phone, String str, LoginMethod.Social social, String str2, String str3, AccountUiModel[] accountUiModelArr) {
            MergeSocialFragment mergeSocialFragment = new MergeSocialFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("phone_key", phone);
            bundle.putString("flow_session_id_key", str);
            bundle.putString("sns_type_key", social != null ? AbstractC5773e.m23273d(social) : null);
            bundle.putString("sns_token_key", str2);
            bundle.putString("sns_token_secret_key", str3);
            bundle.putParcelableArray("accounts_key", accountUiModelArr);
            mergeSocialFragment.m9642z4(bundle);
            return mergeSocialFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$b */
    public /* synthetic */ class C5988b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20253a;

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
            f20253a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$c */
    public static final class C5989c extends AbstractC20471a {
        public C5989c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            MergeSocialFragment.this.mo23788k5().m24045m1(string);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$d */
    public static final class C5990d extends AbstractC0472t {
        public C5990d() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            ConstraintLayout loginEnterPasswordContent = MergeSocialFragment.this.m23994R5().f59421i;
            Intrinsics.checkNotNullExpressionValue(loginEnterPasswordContent, "loginEnterPasswordContent");
            if (loginEnterPasswordContent.getVisibility() != 0) {
                MergeSocialFragment.this.mo23788k5().m24048o();
                return;
            }
            ScrollView scrollView = MergeSocialFragment.this.m23994R5().f59425m;
            Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
            scrollView.setVisibility(0);
            ConstraintLayout loginEnterPasswordContent2 = MergeSocialFragment.this.m23994R5().f59421i;
            Intrinsics.checkNotNullExpressionValue(loginEnterPasswordContent2, "loginEnterPasswordContent");
            loginEnterPasswordContent2.setVisibility(8);
        }
    }

    public MergeSocialFragment() {
        super(AbstractC23181c.f69022w);
        this.binding = AbstractC3468e.m15365a(this, new Function1<MergeSocialFragment, C20221s>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20221s invoke(@NotNull MergeSocialFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20221s.m64740a(fragment.m9628u4());
            }
        });
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFragment.m23976i6(this.f20385a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(MergeSocialViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialFragment$special$$inlined$viewModels$default$4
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
        this.onKeyboardListener = new C3712f(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23971d6(this.f20405a, ((Boolean) obj).booleanValue());
            }
        });
        this.accounts = new AccountUiModel[0];
        this.flowSessionId = "";
        this.accountId = "";
        AbstractC5307e.a aVar = AbstractC5307e.f18371M0;
        this.screenState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23974g6(this.f20406a, (InterfaceC5996c0.a) obj);
            }
        });
        this.applyTranslations = new Function4() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.z
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MergeSocialFragment.m23955K5(this.f20407a, (TranslationProvider) obj, (LoginMethod.Social) obj2, (AccountUiModel[]) obj3, (String) obj4);
            }
        };
        this.onBack = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFragment.m23970c6(this.f20288a);
            }
        };
        this.displayPassword = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23958O5(this.f20297a, (String) obj);
            }
        };
        this.showToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23975h6(this.f20387a, (String) obj);
            }
        };
        this.passwordError = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23973f6(this.f20389a, (PasswordValidationError) obj);
            }
        });
        this.accountBusinessError = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23954J5(this.f20390a, (C5881a) obj);
            }
        });
        this.executeLoginBySocial = new Function3() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.k
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MergeSocialFragment.m23960Q5(this.f20392a, (LoginMethod.Social) obj, (String) obj2, ((Boolean) obj3).booleanValue());
            }
        };
        this.isLoading = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23969b6(this.f20399a, ((Boolean) obj).booleanValue());
            }
        });
        this.displayUndefinedError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFragment.m23959P5(this.f20402a);
            }
        };
        this.displayAccountBlocked = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFragment.m23956M5(this.f20403a);
            }
        };
        this.displayNoNetworkError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFragment.m23957N5(this.f20404a);
            }
        };
    }

    /* renamed from: J5 */
    public static final Unit m23954J5(MergeSocialFragment mergeSocialFragment, C5881a c5881a) {
        if (mergeSocialFragment.mo23563Y() != null) {
            mergeSocialFragment.m23994R5().f59424l.setError(c5881a != null ? c5881a.m23740a() : null);
        } else {
            mergeSocialFragment.m23994R5().f59424l.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final Unit m23955K5(MergeSocialFragment mergeSocialFragment, TranslationProvider translations, LoginMethod.Social social, AccountUiModel[] accounts, String email) {
        Intrinsics.checkNotNullParameter(translations, "translations");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(email, "email");
        mergeSocialFragment.translations = translations;
        C20221s c20221sM23994R5 = mergeSocialFragment.m23994R5();
        c20221sM23994R5.f59424l.setHint(translations.m23378h("bx_moduleLogin_mergeSocial_passwordHint"));
        c20221sM23994R5.f59419g.setText(translations.m23378h("bx_moduleLogin_mergeSocial_forgotPassword"));
        c20221sM23994R5.f59416d.setText(translations.m23378h("bx_moduleLogin_mergeSocial_createNewAccount"));
        String strM23378h = translations.m23378h(Intrinsics.areEqual(social, LoginMethod.Social.Facebook.f19756a) ? "bx_moduleLogin_mergeSocial_facebook" : Intrinsics.areEqual(social, LoginMethod.Social.Google.f19757a) ? "bx_moduleLogin_mergeSocial_google" : Intrinsics.areEqual(social, LoginMethod.Social.MailRu.f19758a) ? "bx_moduleLogin_mergeSocial_mailRu" : Intrinsics.areEqual(social, LoginMethod.Social.C5746Ok.f19759a) ? "bx_moduleLogin_mergeSocial_ok" : Intrinsics.areEqual(social, LoginMethod.Social.TikTok.f19760a) ? "bx_moduleLogin_mergeSocial_tikTok" : Intrinsics.areEqual(social, LoginMethod.Social.C5748Vk.f19761a) ? "bx_moduleLogin_mergeSocial_vk" : Intrinsics.areEqual(social, LoginMethod.Social.Yandex.f19762a) ? "bx_moduleLogin_mergeSocial_yandex" : "");
        AerButton aerButton = mergeSocialFragment.m23994R5().f59415c;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(translations.m23378h("bx_moduleLogin_mergeSocial_loginButtonFormat"), Arrays.copyOf(new Object[]{strM23378h}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        aerButton.setText(str);
        TextView textView = mergeSocialFragment.m23994R5().f59427o;
        String str2 = "bx_moduleLogin_snsBinding_multiAccountTitle";
        if (accounts.length == 1) {
            if (accounts[0].getEmail() != null) {
                str2 = "bx_moduleLogin_snsBinding_emailTitle";
            } else if (accounts[0].getPhone() != null) {
                str2 = "bx_moduleLogin_snsBinding_phoneTitle";
            }
        }
        String str3 = String.format(translations.m23378h(str2), Arrays.copyOf(new Object[]{strM23378h}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView.setText(str3);
        TextView textView2 = mergeSocialFragment.m23994R5().f59418f;
        String str4 = String.format(translations.m23378h("bx_moduleLogin_snsBinding_description_Android"), Arrays.copyOf(new Object[]{strM23378h}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        textView2.setText(str4);
        c20221sM23994R5.f59426n.setText(translations.m23378h("bx_moduleLogin_byEmail_passwordInputScreenTitle"));
        c20221sM23994R5.f59415c.setText(translations.m23378h("bx_moduleLogin_byEmail_loginButton"));
        mergeSocialFragment.m23993L5(email);
        return Unit.INSTANCE;
    }

    /* renamed from: M5 */
    public static final Unit m23956M5(MergeSocialFragment mergeSocialFragment) {
        AbstractC6074r.m24170a(mergeSocialFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: N5 */
    public static final Unit m23957N5(MergeSocialFragment mergeSocialFragment) {
        AbstractC6074r.m24171b(mergeSocialFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: O5 */
    public static final Unit m23958O5(MergeSocialFragment mergeSocialFragment, String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        mergeSocialFragment.m23994R5().f59424l.setText(password);
        return Unit.INSTANCE;
    }

    /* renamed from: P5 */
    public static final Unit m23959P5(MergeSocialFragment mergeSocialFragment) {
        AbstractC6074r.m24172c(mergeSocialFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final Unit m23960Q5(MergeSocialFragment mergeSocialFragment, LoginMethod.Social social, String str, boolean z11) {
        if (social == null) {
            social = LoginMethod.Social.C5748Vk.f19761a;
        }
        MergeSocialViewModel mergeSocialViewModelMo23788k5 = mergeSocialFragment.mo23788k5();
        FragmentActivity fragmentActivityM9613p4 = mergeSocialFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        AbstractC6768o.m25968b(null, social, str, z11, mergeSocialViewModelMo23788k5, fragmentActivityM9613p4, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: T5 */
    private final void m23961T5() {
        this.onKeyboardListener.m16026b(this);
        m23994R5().f59424l.getEditText().addTextChangedListener(new C5989c());
        SlidingHintAerInput passwordInput = m23994R5().f59424l;
        Intrinsics.checkNotNullExpressionValue(passwordInput, "passwordInput");
        AbstractC22252d.m70893b(passwordInput, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFragment.m23962U5(this.f20393a, (KeyEvent) obj);
            }
        });
        m23994R5().f59424l.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MergeSocialFragment.m23963V5(this.f20394a, view);
            }
        });
        m23994R5().f59415c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MergeSocialFragment.m23964W5(this.f20395a, view);
            }
        });
        m23994R5().f59419g.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MergeSocialFragment.m23965X5(this.f20396a, view);
            }
        });
        m23994R5().f59416d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MergeSocialFragment.m23966Y5(this.f20397a, view);
            }
        });
        RecyclerView recyclerView = m23994R5().f59414b;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(new C5993b(this.accounts, new Function3() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.q
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MergeSocialFragment.m23967Z5(this.f20398a, (String) obj, (String) obj2, (AccountUiModel.Phone) obj3);
            }
        }));
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        Intrinsics.checkNotNull(fragmentActivityM9576d2, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        ((LoginActivity) fragmentActivityM9576d2).m23452z2().setLeftButtonOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MergeSocialFragment.m23968a6(this.f20400a, view);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = m9613p4().mo1132N0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178vM9551T2, new C5990d());
    }

    /* renamed from: U5 */
    public static final Unit m23962U5(MergeSocialFragment mergeSocialFragment, KeyEvent keyEvent) {
        mergeSocialFragment.mo23788k5().m24044k1(mergeSocialFragment.accountId, mergeSocialFragment.accountEmail, mergeSocialFragment.accountPhone);
        return Unit.INSTANCE;
    }

    /* renamed from: V5 */
    public static final void m23963V5(MergeSocialFragment mergeSocialFragment, View view) {
        mergeSocialFragment.mo23788k5().m24047n1();
    }

    /* renamed from: W5 */
    public static final void m23964W5(MergeSocialFragment mergeSocialFragment, View view) {
        mergeSocialFragment.mo23788k5().m24044k1(mergeSocialFragment.accountId, mergeSocialFragment.accountEmail, mergeSocialFragment.accountPhone);
    }

    /* renamed from: X5 */
    public static final void m23965X5(MergeSocialFragment mergeSocialFragment, View view) {
        mergeSocialFragment.mo23788k5().m24043i1();
    }

    /* renamed from: Y5 */
    public static final void m23966Y5(MergeSocialFragment mergeSocialFragment, View view) {
        mergeSocialFragment.mo23788k5().m24042h1();
    }

    /* renamed from: Z5 */
    public static final Unit m23967Z5(MergeSocialFragment mergeSocialFragment, String id2, String str, AccountUiModel.Phone phone) {
        Intrinsics.checkNotNullParameter(id2, "id");
        mergeSocialFragment.accountId = id2;
        mergeSocialFragment.accountEmail = str;
        mergeSocialFragment.accountPhone = phone;
        if (str == null || str.length() <= 0 || mergeSocialFragment.flowSessionId.length() <= 0) {
            mergeSocialFragment.mo23788k5().m24044k1(mergeSocialFragment.accountId, mergeSocialFragment.accountEmail, mergeSocialFragment.accountPhone);
        } else {
            mergeSocialFragment.m23993L5(str);
            ScrollView scrollView = mergeSocialFragment.m23994R5().f59425m;
            Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
            scrollView.setVisibility(8);
            ConstraintLayout loginEnterPasswordContent = mergeSocialFragment.m23994R5().f59421i;
            Intrinsics.checkNotNullExpressionValue(loginEnterPasswordContent, "loginEnterPasswordContent");
            loginEnterPasswordContent.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: a6 */
    public static final void m23968a6(MergeSocialFragment mergeSocialFragment, View view) {
        ConstraintLayout loginEnterPasswordContent = mergeSocialFragment.m23994R5().f59421i;
        Intrinsics.checkNotNullExpressionValue(loginEnterPasswordContent, "loginEnterPasswordContent");
        if (loginEnterPasswordContent.getVisibility() != 0) {
            mergeSocialFragment.mo23788k5().m24048o();
            return;
        }
        ScrollView scrollView = mergeSocialFragment.m23994R5().f59425m;
        Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
        scrollView.setVisibility(0);
        ConstraintLayout loginEnterPasswordContent2 = mergeSocialFragment.m23994R5().f59421i;
        Intrinsics.checkNotNullExpressionValue(loginEnterPasswordContent2, "loginEnterPasswordContent");
        loginEnterPasswordContent2.setVisibility(8);
    }

    /* renamed from: b6 */
    public static final Unit m23969b6(MergeSocialFragment mergeSocialFragment, boolean z11) {
        mergeSocialFragment.m23994R5().f59424l.setEnabled(!mergeSocialFragment.mo19547p());
        mergeSocialFragment.m23994R5().f59419g.setEnabled(!mergeSocialFragment.mo19547p());
        if (mergeSocialFragment.mo19547p()) {
            mergeSocialFragment.m23994R5().f59415c.m22457l();
            mergeSocialFragment.m23994R5().f59416d.m22463f();
        } else {
            mergeSocialFragment.m23994R5().f59415c.m22456k();
            mergeSocialFragment.m23994R5().f59416d.m22461c();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: c6 */
    public static final Unit m23970c6(MergeSocialFragment mergeSocialFragment) {
        FragmentManager fragmentManagerM9661l1;
        FragmentActivity fragmentActivityM9576d2 = mergeSocialFragment.m9576d2();
        if (fragmentActivityM9576d2 != null && (fragmentManagerM9661l1 = fragmentActivityM9576d2.m9661l1()) != null) {
            if (fragmentManagerM9661l1.m9817z0() > 1) {
                fragmentManagerM9661l1.m9772i1();
            } else {
                FragmentActivity fragmentActivityM9576d22 = mergeSocialFragment.m9576d2();
                if (fragmentActivityM9576d22 != null) {
                    fragmentActivityM9576d22.finish();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: d6 */
    public static final Unit m23971d6(MergeSocialFragment mergeSocialFragment, boolean z11) {
        mergeSocialFragment.m23994R5().f59416d.setVisibility(z11 ? 8 : 0);
        return Unit.INSTANCE;
    }

    /* renamed from: e6 */
    public static final void m23972e6(MergeSocialFragment mergeSocialFragment, View view) {
        mergeSocialFragment.mo23788k5().m24049o1();
    }

    /* renamed from: f6 */
    public static final Unit m23973f6(MergeSocialFragment mergeSocialFragment, PasswordValidationError passwordValidationError) {
        PasswordValidationError passwordValidationErrorMo23562J = mergeSocialFragment.mo23562J();
        int i11 = passwordValidationErrorMo23562J == null ? -1 : C5988b.f20253a[passwordValidationErrorMo23562J.ordinal()];
        if (i11 != -1) {
            TranslationProvider translationProvider = null;
            if (i11 == 1) {
                SlidingHintAerInput slidingHintAerInput = mergeSocialFragment.m23994R5().f59424l;
                TranslationProvider translationProvider2 = mergeSocialFragment.translations;
                if (translationProvider2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("translations");
                } else {
                    translationProvider = translationProvider2;
                }
                slidingHintAerInput.setError(translationProvider.m23378h("bx_moduleLogin_byEmail_errorPasswordIsBlank"));
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                SlidingHintAerInput slidingHintAerInput2 = mergeSocialFragment.m23994R5().f59424l;
                TranslationProvider translationProvider3 = mergeSocialFragment.translations;
                if (translationProvider3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("translations");
                } else {
                    translationProvider = translationProvider3;
                }
                slidingHintAerInput2.setError(translationProvider.m23378h("bx_moduleLogin_byEmail_errorPasswordIsWrong"));
            }
        } else {
            mergeSocialFragment.m23994R5().f59424l.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: g6 */
    public static final Unit m23974g6(MergeSocialFragment mergeSocialFragment, InterfaceC5996c0.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC5996c0.a.c) {
            mergeSocialFragment.m23994R5().f59423k.setVisibility(8);
            mergeSocialFragment.m23994R5().f59422j.setVisibility(8);
            mergeSocialFragment.m23994R5().f59425m.setVisibility(0);
        } else if (state instanceof InterfaceC5996c0.a.b) {
            mergeSocialFragment.m23994R5().f59423k.setVisibility(0);
            mergeSocialFragment.m23994R5().f59422j.setVisibility(8);
            mergeSocialFragment.m23994R5().f59425m.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC5996c0.a.C23646a)) {
                throw new NoWhenBranchMatchedException();
            }
            mergeSocialFragment.m23994R5().f59423k.setVisibility(8);
            mergeSocialFragment.m23994R5().f59422j.setVisibility(0);
            mergeSocialFragment.m23994R5().f59425m.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: h6 */
    public static final Unit m23975h6(MergeSocialFragment mergeSocialFragment, String str) {
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = mergeSocialFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        if (str == null) {
            str = mergeSocialFragment.m9539N2(AbstractC20861f.f61763a);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: i6 */
    public static final C2169q0.b m23976i6(MergeSocialFragment mergeSocialFragment) {
        FragmentActivity fragmentActivityM9613p4 = mergeSocialFragment.m9613p4();
        Intrinsics.checkNotNull(fragmentActivityM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        return new C6456o((LoginActivity) fragmentActivityM9613p4);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: B, reason: from getter */
    public Function1 getDisplayPassword() {
        return this.displayPassword;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: B1 */
    public void mo23560B1(PasswordValidationError passwordValidationError) {
        this.passwordError.setValue(this, f20230p1[2], passwordValidationError);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: F, reason: from getter */
    public Function0 getDisplayAccountBlocked() {
        return this.displayAccountBlocked;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: J */
    public PasswordValidationError mo23562J() {
        return (PasswordValidationError) this.passwordError.getValue(this, f20230p1[2]);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6764k
    /* renamed from: K0, reason: from getter */
    public Function3 getExecuteLoginBySocial() {
        return this.executeLoginBySocial;
    }

    /* renamed from: L5 */
    public final void m23993L5(String contact) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        TranslationProvider translationProvider = this.translations;
        if (translationProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("translations");
            translationProvider = null;
        }
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        String str = String.format(translationProvider.m23377g(contextM9619r4, "bx_moduleLogin_byEmail_passwordInputScreenSubtitle"), Arrays.copyOf(new Object[]{contact}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (contact == null) {
            contact = "";
        }
        m23994R5().f59417e.setText(AbstractC3714h.m16033b(str, contact, new TextAppearanceSpan(m9619r4(), AbstractC17785i.f53001b)));
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m23994R5().f59422j.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFragment.m23972e6(this.f20401a, view2);
            }
        });
    }

    /* renamed from: R5 */
    public final C20221s m23994R5() {
        return (C20221s) this.binding.getValue(this, f20230p1[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: S1 */
    public void mo23995S1(InterfaceC5996c0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f20230p1[1], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5956e
    /* renamed from: S5, reason: merged with bridge method [inline-methods] */
    public MergeSocialViewModel mo23788k5() {
        return (MergeSocialViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: Y */
    public C5881a mo23563Y() {
        return (C5881a) this.accountBusinessError.getValue(this, f20230p1[3]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: c, reason: from getter */
    public Function4 getApplyTranslations() {
        return this.applyTranslations;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: d, reason: from getter */
    public Function1 getShowToastError() {
        return this.showToastError;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: g, reason: from getter */
    public Function0 getOnBack() {
        return this.onBack;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    public InterfaceC5996c0.a getScreenState() {
        return (InterfaceC5996c0.a) this.screenState.getValue(this, f20230p1[1]);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        String string;
        super.mo9592i3(savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        Credential.Phone phone = bundleM9588h2 != null ? (Credential.Phone) bundleM9588h2.getParcelable("phone_key") : null;
        Credential.Phone phone2 = AbstractC14982b.m52392a(phone) ? phone : null;
        Bundle bundleM9588h22 = m9588h2();
        String string2 = bundleM9588h22 != null ? bundleM9588h22.getString("sns_type_key") : null;
        Bundle bundleM9588h23 = m9588h2();
        if (bundleM9588h23 == null || (string = bundleM9588h23.getString("flow_session_id_key")) == null) {
            string = "";
        }
        this.flowSessionId = string;
        this.socialMethod = AbstractC5773e.m23272c(string2);
        Bundle bundleM9588h24 = m9588h2();
        Parcelable[] parcelableArray = bundleM9588h24 != null ? bundleM9588h24.getParcelableArray("accounts_key") : null;
        Intrinsics.checkNotNull(parcelableArray, "null cannot be cast to non-null type kotlin.Array<com.aliexpress.aer.login.ui.loginByEmail.merge.AccountUiModel>");
        this.accounts = (AccountUiModel[]) parcelableArray;
        Bundle bundleM9588h25 = m9588h2();
        String string3 = bundleM9588h25 != null ? bundleM9588h25.getString("sns_token_key") : null;
        Bundle bundleM9588h26 = m9588h2();
        mo23788k5().m24040e1(phone2, this.socialMethod, this.accounts, string3, bundleM9588h26 != null ? bundleM9588h26.getString("sns_token_secret_key") : null, this.flowSessionId);
        m23961T5();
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
        return ((Boolean) this.isLoading.getValue(this, f20230p1[4])).booleanValue();
    }

    @Override // p040bl.InterfaceC3425n
    /* renamed from: s */
    public boolean mo15284s() {
        return true;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: s0 */
    public void mo23567s0(C5881a c5881a) {
        this.accountBusinessError.setValue(this, f20230p1[3], c5881a);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f20230p1[4], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.onKeyboardListener.m16027c();
    }
}
