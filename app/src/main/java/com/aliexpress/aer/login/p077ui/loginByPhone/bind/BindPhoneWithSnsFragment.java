package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.utils.summer.AbstractC5307e;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.p077ui.AbstractC5821i;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2;
import com.aliexpress.aer.login.p077ui.social.AbstractC6768o;
import com.aliexpress.aer.login.tools.LoginMethod;
import hk.AbstractC15151a;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3426o;
import p394ll.C18951i;
import p483p3.AbstractC20042a;
import p493pi.C20213k;
import p777yc.AbstractC23181c;
import p818zj.C23423c;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R+\u00107\u001a\u0002002\u0006\u00101\u001a\u0002008V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b\u0019\u00106R.\u0010>\u001a\u0016\u0012\u0004\u0012\u00020,\u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0004\u0012\u00020\u0006088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R+\u0010C\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00103\u001a\u0004\b@\u0010\u0017\"\u0004\bA\u0010BR5\u0010L\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00060D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR \u0010R\u001a\b\u0012\u0004\u0012\u00020\u00060M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR \u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010O\u001a\u0004\bT\u0010QR7\u0010Z\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010V¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(W\u0012\u0004\u0012\u00020\u00060D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010KR6\u0010`\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0006\u0012\u0004\u0018\u00010V\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_¨\u0006c"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFragment;", "Lcom/aliexpress/aer/login/ui/i;", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/c2;", "Lbl/o;", "<init>", "()V", "", "D5", "K5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "i3", "(Landroid/os/Bundle;)V", "", "s", "()Z", "Lll/i;", "R0", "Lll/i;", "C5", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsViewModel;", "S0", "Lkotlin/Lazy;", "B5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsViewModel;", "viewModel", "Lpi/k;", "T0", "Lby/kirich1409/viewbindingdelegate/f;", "A5", "()Lpi/k;", "binding", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "U0", "Lcom/aliexpress/aer/login/ui/TranslationProvider;", "translations", "Lcom/aliexpress/aer/login/ui/loginByPhone/bind/c2$a;", "<set-?>", "V0", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/c2$a;", "(Lcom/aliexpress/aer/login/ui/loginByPhone/bind/c2$a;)V", "screenState", "Lkotlin/Function2;", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "W0", "Lkotlin/jvm/functions/Function2;", "c", "()Lkotlin/jvm/functions/Function2;", "applyTranslations", "X0", "p", "setLoading", "(Z)V", "isLoading", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "method", "Y0", "Lkotlin/jvm/functions/Function1;", "e1", "()Lkotlin/jvm/functions/Function1;", "setupView", "Lkotlin/Function0;", "Z0", "Lkotlin/jvm/functions/Function0;", "j", "()Lkotlin/jvm/functions/Function0;", "displayUndefinedError", "a1", "o", "displayNoNetworkError", "", "message", "b1", "E0", "displayErrorMessage", "Lkotlin/Function3;", "c1", "Lkotlin/jvm/functions/Function3;", "K0", "()Lkotlin/jvm/functions/Function3;", "executeLoginBySocial", "d1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBindPhoneWithSnsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneWithSnsFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,183:1\n106#2,15:184\n68#3,3:199\n262#4,2:202\n*S KotlinDebug\n*F\n+ 1 BindPhoneWithSnsFragment.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFragment\n*L\n34#1:184,15\n36#1:199,3\n148#1:202,2\n*E\n"})
/* loaded from: classes4.dex */
public final class BindPhoneWithSnsFragment extends AbstractC5821i implements InterfaceC6184c2, InterfaceC3426o {

    /* renamed from: R0, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: S0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: T0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: U0, reason: from kotlin metadata */
    public TranslationProvider translations;

    /* renamed from: V0, reason: from kotlin metadata */
    public final C21609c screenState;

    /* renamed from: W0, reason: from kotlin metadata */
    public final Function2 applyTranslations;

    /* renamed from: X0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final Function1 setupView;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final Function0 displayUndefinedError;

    /* renamed from: a1, reason: from kotlin metadata */
    public final Function0 displayNoNetworkError;

    /* renamed from: b1, reason: from kotlin metadata */
    public final Function1 displayErrorMessage;

    /* renamed from: c1, reason: from kotlin metadata */
    public final Function3 executeLoginBySocial;

    /* renamed from: e1 */
    public static final /* synthetic */ KProperty[] f20596e1 = {Reflection.property1(new PropertyReference1Impl(BindPhoneWithSnsFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginByPhoneBindSnsFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithSnsFragment.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithSnsFragment.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: d1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final BindPhoneWithSnsFragment m24525a(SnsProfile snsProfile, String str, RegistrationParams registrationSuggestionParams) {
            Intrinsics.checkNotNullParameter(registrationSuggestionParams, "registrationSuggestionParams");
            BindPhoneWithSnsFragment bindPhoneWithSnsFragment = new BindPhoneWithSnsFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("sns_profile_key", snsProfile);
            bundle.putString("flow_session_id", str);
            bundle.putParcelable("registration_suggestion_params", registrationSuggestionParams);
            bindPhoneWithSnsFragment.m9642z4(bundle);
            return bindPhoneWithSnsFragment;
        }

        public Companion() {
        }
    }

    public BindPhoneWithSnsFragment() {
        super(AbstractC23181c.f69013n);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.h1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithSnsFragment.m24501L5(this.f20695a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(BindPhoneWithSnsViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<BindPhoneWithSnsFragment, C20213k>() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20213k invoke(@NotNull BindPhoneWithSnsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20213k.m64724a(fragment.m9628u4());
            }
        });
        AbstractC5307e.a aVar = AbstractC5307e.f18371M0;
        this.screenState = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsFragment.m24498I5(this.f20698a, (InterfaceC6184c2.a) obj);
            }
        });
        this.applyTranslations = new Function2() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.j1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BindPhoneWithSnsFragment.m24514v5(this.f20701a, (TranslationProvider) obj, (LoginMethod.Social) obj2);
            }
        };
        this.isLoading = aVar.m21601a(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.k1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsFragment.m24496G5(this.f20703a, ((Boolean) obj).booleanValue());
            }
        });
        this.setupView = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.l1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsFragment.m24499J5(this.f20710a, (LoginMethod.Social) obj);
            }
        };
        this.displayUndefinedError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.m1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithSnsFragment.m24517y5(this.f20715a);
            }
        };
        this.displayNoNetworkError = new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.n1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithSnsFragment.m24516x5(this.f20718a);
            }
        };
        this.displayErrorMessage = new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsFragment.m24515w5(this.f20725a, (String) obj);
            }
        };
        this.executeLoginBySocial = new Function3() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.e1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BindPhoneWithSnsFragment.m24518z5(this.f20686a, (LoginMethod.Social) obj, (String) obj2, ((Boolean) obj3).booleanValue());
            }
        };
    }

    /* renamed from: D5 */
    private final void m24493D5() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        Intrinsics.checkNotNull(fragmentActivityM9576d2, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        ((LoginActivity) fragmentActivityM9576d2).m23452z2().setVisibility(0);
        m24519A5().f59338f.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindPhoneWithSnsFragment.m24494E5(this.f20682a, view);
            }
        });
        m24519A5().f59337e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindPhoneWithSnsFragment.m24495F5(this.f20693a, view);
            }
        });
    }

    /* renamed from: E5 */
    public static final void m24494E5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, View view) {
        bindPhoneWithSnsFragment.mo21600c5().m24593n0();
    }

    /* renamed from: F5 */
    public static final void m24495F5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, View view) {
        bindPhoneWithSnsFragment.mo21600c5().m24595q0();
    }

    /* renamed from: G5 */
    public static final Unit m24496G5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, boolean z11) {
        bindPhoneWithSnsFragment.m24519A5().f59338f.setEnabled(!bindPhoneWithSnsFragment.mo19547p());
        bindPhoneWithSnsFragment.m24519A5().f59337e.setEnabled(!bindPhoneWithSnsFragment.mo19547p());
        if (bindPhoneWithSnsFragment.mo19547p()) {
            bindPhoneWithSnsFragment.m24519A5().f59338f.m22457l();
        } else {
            bindPhoneWithSnsFragment.m24519A5().f59338f.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final void m24497H5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, View view) {
        bindPhoneWithSnsFragment.mo21600c5().m24594p0();
    }

    /* renamed from: I5 */
    public static final Unit m24498I5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, InterfaceC6184c2.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof InterfaceC6184c2.a.c) {
            bindPhoneWithSnsFragment.m24519A5().f59336d.setVisibility(8);
            bindPhoneWithSnsFragment.m24519A5().f59335c.setVisibility(8);
            bindPhoneWithSnsFragment.m24519A5().f59334b.setVisibility(0);
        } else if (state instanceof InterfaceC6184c2.a.b) {
            bindPhoneWithSnsFragment.m24519A5().f59336d.setVisibility(0);
            bindPhoneWithSnsFragment.m24519A5().f59335c.setVisibility(8);
            bindPhoneWithSnsFragment.m24519A5().f59334b.setVisibility(8);
        } else {
            if (!(state instanceof InterfaceC6184c2.a.C23648a)) {
                throw new NoWhenBranchMatchedException();
            }
            bindPhoneWithSnsFragment.m24519A5().f59336d.setVisibility(8);
            bindPhoneWithSnsFragment.m24519A5().f59335c.setVisibility(0);
            bindPhoneWithSnsFragment.m24519A5().f59334b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final Unit m24499J5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (bindPhoneWithSnsFragment.translations != null) {
            C6180b2 c6180b2 = C6180b2.f20672a;
            Context contextM9619r4 = bindPhoneWithSnsFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            String strM24631b = c6180b2.m24631b(contextM9619r4, method);
            bindPhoneWithSnsFragment.m24519A5().f59338f.setIconRes(Integer.valueOf(c6180b2.m24630a(method)));
            AerButton aerButton = bindPhoneWithSnsFragment.m24519A5().f59338f;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            TranslationProvider translationProvider = bindPhoneWithSnsFragment.translations;
            TranslationProvider translationProvider2 = null;
            if (translationProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider = null;
            }
            Context contextM9619r42 = bindPhoneWithSnsFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
            String str = String.format(translationProvider.m23377g(contextM9619r42, "bx_moduleLogin_bySnsBindPhone_loginButton"), Arrays.copyOf(new Object[]{strM24631b}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            aerButton.setText(str);
            TextView textView = bindPhoneWithSnsFragment.m24519A5().f59339g;
            if (textView != null) {
                TranslationProvider translationProvider3 = bindPhoneWithSnsFragment.translations;
                if (translationProvider3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("translations");
                } else {
                    translationProvider2 = translationProvider3;
                }
                Context contextM9619r43 = bindPhoneWithSnsFragment.m9619r4();
                Intrinsics.checkNotNullExpressionValue(contextM9619r43, "requireContext(...)");
                String str2 = String.format(translationProvider2.m23377g(contextM9619r43, "bx_moduleLogin_bySnsBindPhone_subTitle"), Arrays.copyOf(new Object[]{strM24631b}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView.setText(str2);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    private final void m24500K5() {
        BindPhoneWithSnsViewModel bindPhoneWithSnsViewModelMo21600c5 = mo21600c5();
        Bundle bundleM9588h2 = m9588h2();
        Serializable serializable = bundleM9588h2 != null ? bundleM9588h2.getSerializable("sns_profile_key") : null;
        SnsProfile snsProfile = serializable instanceof SnsProfile ? (SnsProfile) serializable : null;
        Bundle bundleM9588h22 = m9588h2();
        String string = bundleM9588h22 != null ? bundleM9588h22.getString("flow_session_id") : null;
        Bundle bundleM9588h23 = m9588h2();
        bindPhoneWithSnsViewModelMo21600c5.m24592i0(snsProfile, string, bundleM9588h23 != null ? (RegistrationParams) bundleM9588h23.getParcelable("registration_suggestion_params") : null);
    }

    /* renamed from: L5 */
    public static final C2169q0.b m24501L5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment) {
        return bindPhoneWithSnsFragment.m24521C5();
    }

    /* renamed from: v5 */
    public static final Unit m24514v5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, TranslationProvider t11, LoginMethod.Social social) {
        Intrinsics.checkNotNullParameter(t11, "t");
        bindPhoneWithSnsFragment.translations = t11;
        C20213k c20213kM24519A5 = bindPhoneWithSnsFragment.m24519A5();
        TextView textView = c20213kM24519A5.f59340h;
        TranslationProvider translationProvider = bindPhoneWithSnsFragment.translations;
        TranslationProvider translationProvider2 = null;
        if (translationProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("translations");
            translationProvider = null;
        }
        Context contextM9619r4 = bindPhoneWithSnsFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        textView.setText(translationProvider.m23377g(contextM9619r4, "bx_moduleLogin_byEmailBindPhone_title"));
        TextView textView2 = c20213kM24519A5.f59339g;
        TranslationProvider translationProvider3 = bindPhoneWithSnsFragment.translations;
        if (translationProvider3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("translations");
            translationProvider3 = null;
        }
        Context contextM9619r42 = bindPhoneWithSnsFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
        textView2.setText(translationProvider3.m23377g(contextM9619r42, "bx_moduleLogin_bySnsBindPhone_subTitle"));
        AerButton aerButton = c20213kM24519A5.f59338f;
        TranslationProvider translationProvider4 = bindPhoneWithSnsFragment.translations;
        if (translationProvider4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("translations");
            translationProvider4 = null;
        }
        Context contextM9619r43 = bindPhoneWithSnsFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r43, "requireContext(...)");
        aerButton.setText(translationProvider4.m23377g(contextM9619r43, "bx_moduleLogin_bySnsBindPhone_loginButton"));
        AerButton aerButton2 = c20213kM24519A5.f59337e;
        TranslationProvider translationProvider5 = bindPhoneWithSnsFragment.translations;
        if (translationProvider5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("translations");
        } else {
            translationProvider2 = translationProvider5;
        }
        Context contextM9619r44 = bindPhoneWithSnsFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r44, "requireContext(...)");
        aerButton2.setText(translationProvider2.m23377g(contextM9619r44, "bx_moduleLogin_byEmailBindPhone_skipButton"));
        Function1 setupView = bindPhoneWithSnsFragment.getSetupView();
        if (social != null) {
            setupView.invoke(social);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: w5 */
    public static final Unit m24515w5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, String str) {
        if (str == null) {
            TranslationProvider translationProvider = bindPhoneWithSnsFragment.translations;
            if (translationProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("translations");
                translationProvider = null;
            }
            Context contextM9619r4 = bindPhoneWithSnsFragment.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            str = translationProvider.m23377g(contextM9619r4, "bx_moduleLogin_errorNetwork");
        }
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r42 = bindPhoneWithSnsFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
        C23423c.m74134f(c23423c, contextM9619r42, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: x5 */
    public static final Unit m24516x5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment) {
        AbstractC6074r.m24171b(bindPhoneWithSnsFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: y5 */
    public static final Unit m24517y5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment) {
        AbstractC6074r.m24172c(bindPhoneWithSnsFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: z5 */
    public static final Unit m24518z5(BindPhoneWithSnsFragment bindPhoneWithSnsFragment, LoginMethod.Social social, String str, boolean z11) {
        if (social == null) {
            social = LoginMethod.Social.C5748Vk.f19761a;
        }
        BindPhoneWithSnsViewModel bindPhoneWithSnsViewModelMo21600c5 = bindPhoneWithSnsFragment.mo21600c5();
        FragmentActivity fragmentActivityM9613p4 = bindPhoneWithSnsFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        AbstractC6768o.m25968b(null, social, str, z11, bindPhoneWithSnsViewModelMo21600c5, fragmentActivityM9613p4, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: A5 */
    public final C20213k m24519A5() {
        return (C20213k) this.binding.getValue(this, f20596e1[0]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e
    /* renamed from: B5, reason: merged with bridge method [inline-methods] */
    public BindPhoneWithSnsViewModel mo21600c5() {
        return (BindPhoneWithSnsViewModel) this.viewModel.getValue();
    }

    /* renamed from: C5 */
    public final C18951i m24521C5() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0
    /* renamed from: E0, reason: from getter */
    public Function1 getDisplayErrorMessage() {
        return this.displayErrorMessage;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6764k
    /* renamed from: K0, reason: from getter */
    public Function3 getExecuteLoginBySocial() {
        return this.executeLoginBySocial;
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5307e, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m24519A5().f59335c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BindPhoneWithSnsFragment.m24497H5(this.f20689a, view2);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    /* renamed from: R0 */
    public void mo24522R0(InterfaceC6184c2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenState.setValue(this, f20596e1[1], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    /* renamed from: c, reason: from getter */
    public Function2 getApplyTranslations() {
        return this.applyTranslations;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    /* renamed from: e1, reason: from getter */
    public Function1 getSetupView() {
        return this.setupView;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    public InterfaceC6184c2.a getScreenState() {
        return (InterfaceC6184c2.a) this.screenState.getValue(this, f20596e1[1]);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        super.mo9592i3(savedInstanceState);
        m24500K5();
        m24493D5();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: j, reason: from getter */
    public Function0 getDisplayUndefinedError() {
        return this.displayUndefinedError;
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        AbstractC15151a.m52886a().mo52887a().mo52918k(this);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: o, reason: from getter */
    public Function0 getDisplayNoNetworkError() {
        return this.displayNoNetworkError;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f20596e1[2])).booleanValue();
    }

    @Override // p040bl.InterfaceC3426o
    /* renamed from: s */
    public boolean mo15285s() {
        return false;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f20596e1[2], Boolean.valueOf(z11));
    }
}
