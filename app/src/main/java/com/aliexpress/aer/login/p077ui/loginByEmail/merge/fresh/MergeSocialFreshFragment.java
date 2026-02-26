package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.Credential;
import hk.AbstractC15151a;
import il.AbstractC15417a;
import il.AbstractC15419c;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3425n;
import p252h.AbstractC14982b;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20222t;
import p517qf.AbstractC20471a;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;

@Metadata(m57990d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001SB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u000208078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010Q\u001a\u00020<8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bN\u0010>\u001a\u0004\bO\u0010P¨\u0006T"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lbl/n;", "<init>", "()V", "", "w5", "Lcom/aliexpress/aer/login/ui/loginByEmail/LoginByEmailUiState;", "uiState", "v5", "(Lcom/aliexpress/aer/login/ui/loginByEmail/LoginByEmailUiState;)V", "", "s", "()Z", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "Lll/i;", "A0", "Lll/i;", "A5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshViewModel;", "B0", "Lkotlin/Lazy;", "z5", "()Lcom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshViewModel;", "viewModel", "Lpi/t;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "x5", "()Lpi/t;", "binding", "Lik/b;", "D0", "y5", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "E0", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "socialMethod", "", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel;", "F0", "[Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel;", "accounts", "", "G0", "Ljava/lang/String;", "flowSessionId", "H0", "accountId", "I0", "accountEmail", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel$Phone;", "J0", "Lcom/aliexpress/aer/login/ui/loginByEmail/merge/AccountUiModel$Phone;", "accountPhone", "Lcom/aliexpress/aer/core/analytics/h;", "K0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "L0", "U4", "()Ljava/lang/String;", "localTrackerPageName", "M0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMergeSocialFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeSocialFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,329:1\n106#2,15:330\n68#3,3:345\n*S KotlinDebug\n*F\n+ 1 MergeSocialFreshFragment.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshFragment\n*L\n47#1:330,15\n49#1:345,3\n*E\n"})
/* loaded from: classes4.dex */
public final class MergeSocialFreshFragment extends AbstractC4774e implements InterfaceC3425n {

    /* renamed from: A0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public LoginMethod.Social socialMethod;

    /* renamed from: F0, reason: from kotlin metadata */
    public AccountUiModel[] accounts;

    /* renamed from: G0, reason: from kotlin metadata */
    public String flowSessionId;

    /* renamed from: H0, reason: from kotlin metadata */
    public String accountId;

    /* renamed from: I0, reason: from kotlin metadata */
    public String accountEmail;

    /* renamed from: J0, reason: from kotlin metadata */
    public AccountUiModel.Phone accountPhone;

    /* renamed from: K0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: L0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: N0 */
    public static final /* synthetic */ KProperty[] f20307N0 = {Reflection.property1(new PropertyReference1Impl(MergeSocialFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginMergeSocialFreshFragmentBinding;", 0))};

    /* renamed from: M0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MergeSocialFreshFragment m24112a(Credential.Phone phone, String str, LoginMethod.Social social, String str2, String str3, AccountUiModel[] accountUiModelArr) {
            MergeSocialFreshFragment mergeSocialFreshFragment = new MergeSocialFreshFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("phone_key", phone);
            bundle.putString("flow_session_id_key", str);
            bundle.putString("sns_type_key", social != null ? AbstractC5773e.m23273d(social) : null);
            bundle.putString("sns_token_key", str2);
            bundle.putString("sns_token_secret_key", str3);
            bundle.putParcelableArray("accounts_key", accountUiModelArr);
            mergeSocialFreshFragment.m9642z4(bundle);
            return mergeSocialFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$b */
    public /* synthetic */ class C6005b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20320a;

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
            f20320a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$c */
    public static final class C6006c extends AbstractC20471a {
        public C6006c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            MergeSocialFreshFragment.this.m24111z5().m24148T0(string);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$d */
    public static final class C6008d extends AbstractC0472t {
        public C6008d() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            MergeSocialFreshFragment.this.m24111z5().m24153o();
        }
    }

    public MergeSocialFreshFragment() {
        super(AbstractC23181c.f69023x);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFreshFragment.m24092L5(this.f20356a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(MergeSocialFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<MergeSocialFreshFragment, C20222t>() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20222t invoke(@NotNull MergeSocialFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20222t.m64742a(fragment.m9628u4());
            }
        });
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFreshFragment.m24082B5(this.f20358a);
            }
        });
        this.accounts = new AccountUiModel[0];
        this.flowSessionId = "";
        this.accountId = "";
        this.analytics = new C4777h("AccountAccess");
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: B5 */
    public static final FragmentActivity m24082B5(MergeSocialFreshFragment mergeSocialFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = mergeSocialFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: C5 */
    public static final void m24083C5(C20222t c20222t, View view) {
        ConstraintLayout containerMergeSocial = c20222t.f59431d;
        Intrinsics.checkNotNullExpressionValue(containerMergeSocial, "containerMergeSocial");
        AbstractC22255g.m70904d(containerMergeSocial);
        ConstraintLayout containerEnterPassword = c20222t.f59430c;
        Intrinsics.checkNotNullExpressionValue(containerEnterPassword, "containerEnterPassword");
        AbstractC22255g.m70901a(containerEnterPassword);
    }

    /* renamed from: D5 */
    public static final void m24084D5(MergeSocialFreshFragment mergeSocialFreshFragment, View view) {
        mergeSocialFreshFragment.m24111z5().m24150V0();
    }

    /* renamed from: E5 */
    public static final void m24085E5(MergeSocialFreshFragment mergeSocialFreshFragment, View view) {
        mergeSocialFreshFragment.m24111z5().m24153o();
    }

    /* renamed from: F5 */
    public static final Unit m24086F5(MergeSocialFreshFragment mergeSocialFreshFragment, KeyEvent keyEvent) {
        mergeSocialFreshFragment.m24111z5().m24147R0(mergeSocialFreshFragment.accountId, mergeSocialFreshFragment.accountEmail, mergeSocialFreshFragment.accountPhone);
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final void m24087G5(MergeSocialFreshFragment mergeSocialFreshFragment, View view) {
        mergeSocialFreshFragment.m24111z5().m24149U0();
    }

    /* renamed from: H5 */
    public static final void m24088H5(MergeSocialFreshFragment mergeSocialFreshFragment, View view) {
        mergeSocialFreshFragment.m24111z5().m24147R0(mergeSocialFreshFragment.accountId, mergeSocialFreshFragment.accountEmail, mergeSocialFreshFragment.accountPhone);
    }

    /* renamed from: I5 */
    public static final void m24089I5(MergeSocialFreshFragment mergeSocialFreshFragment, View view) {
        mergeSocialFreshFragment.m24111z5().m24146P0();
    }

    /* renamed from: J5 */
    public static final void m24090J5(MergeSocialFreshFragment mergeSocialFreshFragment, View view) {
        mergeSocialFreshFragment.m24111z5().m24145O0();
    }

    /* renamed from: K5 */
    public static final Unit m24091K5(MergeSocialFreshFragment mergeSocialFreshFragment, C20222t c20222t, String id2, String str, AccountUiModel.Phone phone) {
        Intrinsics.checkNotNullParameter(id2, "id");
        mergeSocialFreshFragment.accountId = id2;
        mergeSocialFreshFragment.accountEmail = str;
        mergeSocialFreshFragment.accountPhone = phone;
        if (str == null || str.length() <= 0 || mergeSocialFreshFragment.flowSessionId.length() <= 0) {
            mergeSocialFreshFragment.m24111z5().m24147R0(mergeSocialFreshFragment.accountId, mergeSocialFreshFragment.accountEmail, mergeSocialFreshFragment.accountPhone);
        } else {
            mergeSocialFreshFragment.m24111z5().m24144M0(str);
            ConstraintLayout containerMergeSocial = c20222t.f59431d;
            Intrinsics.checkNotNullExpressionValue(containerMergeSocial, "containerMergeSocial");
            AbstractC22255g.m70901a(containerMergeSocial);
            ConstraintLayout containerEnterPassword = c20222t.f59430c;
            Intrinsics.checkNotNullExpressionValue(containerEnterPassword, "containerEnterPassword");
            AbstractC22255g.m70904d(containerEnterPassword);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final C2169q0.b m24092L5(MergeSocialFreshFragment mergeSocialFreshFragment) {
        return mergeSocialFreshFragment.m24109A5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0173  */
    /* renamed from: v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m24106v5(com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState r15) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshFragment.m24106v5(com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState):void");
    }

    /* renamed from: w5 */
    private final void m24107w5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new MergeSocialFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: y5 */
    private final C15407b m24108y5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: A5 */
    public final C18951i m24109A5() {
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
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        Credential.Phone phone = bundleM9588h2 != null ? (Credential.Phone) bundleM9588h2.getParcelable("phone_key") : null;
        Credential.Phone phone2 = AbstractC14982b.m52392a(phone) ? phone : null;
        Bundle bundleM9588h22 = m9588h2();
        String string2 = bundleM9588h22 != null ? bundleM9588h22.getString("sns_type_key") : null;
        Bundle bundleM9588h23 = m9588h2();
        String strM9539N2 = "";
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
        m24111z5().m24143L0(phone2, this.socialMethod, this.accounts, string3, bundleM9588h26 != null ? bundleM9588h26.getString("sns_token_secret_key") : null, this.flowSessionId);
        final C20222t c20222tM24110x5 = m24110x5();
        LoginMethod.Social social = this.socialMethod;
        if (Intrinsics.areEqual(social, LoginMethod.Social.Facebook.f19756a)) {
            strM9539N2 = m9539N2(AbstractC23182d.f69063V);
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.Google.f19757a)) {
            strM9539N2 = m9539N2(AbstractC23182d.f69065X);
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.MailRu.f19758a)) {
            strM9539N2 = m9539N2(AbstractC23182d.f69067Z);
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.C5746Ok.f19759a)) {
            strM9539N2 = m9539N2(AbstractC23182d.f69069a0);
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.TikTok.f19760a)) {
            strM9539N2 = m9539N2(AbstractC23182d.f69073c0);
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.C5748Vk.f19761a)) {
            strM9539N2 = m9539N2(AbstractC23182d.f69075d0);
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.Yandex.f19762a)) {
            strM9539N2 = m9539N2(AbstractC23182d.f69077e0);
        }
        Intrinsics.checkNotNull(strM9539N2);
        TextView textView = c20222tM24110x5.f59449v;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        AccountUiModel[] accountUiModelArr = this.accounts;
        String strM9539N22 = accountUiModelArr.length == 1 ? accountUiModelArr[0].getEmail() != null ? m9539N2(AbstractC23182d.f69029B0) : this.accounts[0].getPhone() != null ? m9539N2(AbstractC23182d.f69033D0) : m9539N2(AbstractC23182d.f69031C0) : m9539N2(AbstractC23182d.f69031C0);
        Intrinsics.checkNotNull(strM9539N22);
        String str = String.format(strM9539N22, Arrays.copyOf(new Object[]{strM9539N2}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        TextView textView2 = c20222tM24110x5.f59445r;
        String strM9539N23 = m9539N2(AbstractC23182d.f69027A0);
        Intrinsics.checkNotNullExpressionValue(strM9539N23, "getString(...)");
        String str2 = String.format(strM9539N23, Arrays.copyOf(new Object[]{strM9539N2}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        FreshInput freshInput = c20222tM24110x5.f59440m;
        freshInput.getEditText().addTextChangedListener(new C6006c());
        Intrinsics.checkNotNull(freshInput);
        AbstractC15419c.m53528b(freshInput, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFreshFragment.m24086F5(this.f20359a, (KeyEvent) obj);
            }
        });
        freshInput.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFreshFragment.m24087G5(this.f20360a, view2);
            }
        });
        c20222tM24110x5.f59432e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFreshFragment.m24088H5(this.f20361a, view2);
            }
        });
        c20222tM24110x5.f59444q.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFreshFragment.m24089I5(this.f20362a, view2);
            }
        });
        c20222tM24110x5.f59443p.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFreshFragment.m24090J5(this.f20363a, view2);
            }
        });
        RecyclerView recyclerView = c20222tM24110x5.f59429b;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(new C6010b(this.accounts, new Function3() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.k
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MergeSocialFreshFragment.m24091K5(this.f20364a, c20222tM24110x5, (String) obj, (String) obj2, (AccountUiModel.Phone) obj3);
            }
        }));
        c20222tM24110x5.f59439l.setLeftButtonOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFreshFragment.m24083C5(c20222tM24110x5, view2);
            }
        });
        c20222tM24110x5.f59433f.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFreshFragment.m24084D5(this.f20367a, view2);
            }
        });
        c20222tM24110x5.f59438k.setLeftButtonOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MergeSocialFreshFragment.m24085E5(this.f20357a, view2);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = m9613p4().mo1132N0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178vM9551T2, new C6008d());
        m24107w5();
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
        AbstractC15151a.m52886a().mo52887a().mo52909b(this);
    }

    @Override // p040bl.InterfaceC3425n
    /* renamed from: s */
    public boolean mo15284s() {
        return true;
    }

    /* renamed from: x5 */
    public final C20222t m24110x5() {
        return (C20222t) this.binding.getValue(this, f20307N0[0]);
    }

    /* renamed from: z5 */
    public final MergeSocialFreshViewModel m24111z5() {
        return (MergeSocialFreshViewModel) this.viewModel.getValue();
    }
}
