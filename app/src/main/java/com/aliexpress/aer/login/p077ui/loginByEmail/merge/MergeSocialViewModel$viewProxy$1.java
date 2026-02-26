package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.C5881a;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j;
import com.aliexpress.aer.login.p077ui.loginByEmail.PasswordValidationError;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0;
import com.aliexpress.aer.login.p077ui.social.AbstractC6766m;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6764k;
import ji0.C17523b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class MergeSocialViewModel$viewProxy$1 implements InterfaceC5996c0, InterfaceC5971j, InterfaceC6764k {

    /* renamed from: h */
    public static final /* synthetic */ KProperty[] f20278h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MergeSocialViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByEmail/merge/MergeSocialView$ScreenState;", 0))};

    /* renamed from: a */
    public final /* synthetic */ BaseLoginByEmailViewModel.BaseViewProxy f20279a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC6764k f20280b;

    /* renamed from: c */
    public final StateProxy f20281c;

    /* renamed from: d */
    public final Function4 f20282d;

    /* renamed from: e */
    public final Function1 f20283e;

    /* renamed from: f */
    public final Function1 f20284f;

    /* renamed from: g */
    public final Function0 f20285g;

    public MergeSocialViewModel$viewProxy$1(MergeSocialViewModel mergeSocialViewModel) {
        this.f20279a = new BaseLoginByEmailViewModel.BaseViewProxy();
        this.f20280b = AbstractC6766m.m25964a(mergeSocialViewModel);
        this.f20281c = LoadingViewKt.m21586d(mergeSocialViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel$viewProxy$1.m24063z((InterfaceC5996c0) obj);
            }
        }, InterfaceC5996c0.a.b.f20301a, null, 4, null).provideDelegate(this, f20278h[0]);
        this.f20282d = (Function4) mergeSocialViewModel.mo69294C(mergeSocialViewModel.m69327Y(mergeSocialViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel$viewProxy$1.m24060v((InterfaceC5996c0) obj);
            }
        })), new C17523b());
        this.f20283e = (Function1) mergeSocialViewModel.m69321S(mergeSocialViewModel.m69324V(mergeSocialViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel$viewProxy$1.m24061w((InterfaceC5996c0) obj);
            }
        })));
        this.f20284f = (Function1) mergeSocialViewModel.m69321S(mergeSocialViewModel.m69324V(mergeSocialViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel$viewProxy$1.m24054A((InterfaceC5996c0) obj);
            }
        })));
        this.f20285g = (Function0) mergeSocialViewModel.m69322T(mergeSocialViewModel.m69323U(mergeSocialViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel$viewProxy$1.m24062x((InterfaceC5996c0) obj);
            }
        })));
    }

    /* renamed from: A */
    public static final Function1 m24054A(InterfaceC5996c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getShowToastError();
    }

    /* renamed from: v */
    public static final Function4 m24060v(InterfaceC5996c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyTranslations();
    }

    /* renamed from: w */
    public static final Function1 m24061w(InterfaceC5996c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayPassword();
    }

    /* renamed from: x */
    public static final Function0 m24062x(InterfaceC5996c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOnBack();
    }

    /* renamed from: z */
    public static final KMutableProperty0 m24063z(final InterfaceC5996c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC5996c0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC5996c0) this.receiver).mo23995S1((InterfaceC5996c0.a) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: B */
    public Function1 getDisplayPassword() {
        return this.f20283e;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: B1 */
    public void mo23560B1(PasswordValidationError passwordValidationError) {
        this.f20279a.mo23560B1(passwordValidationError);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: F */
    public Function0 getDisplayAccountBlocked() {
        return this.f20279a.getDisplayAccountBlocked();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: J */
    public PasswordValidationError mo23562J() {
        return this.f20279a.mo23562J();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6764k
    /* renamed from: K0 */
    public Function3 getExecuteLoginBySocial() {
        return this.f20280b.getExecuteLoginBySocial();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: S1 */
    public void mo23995S1(InterfaceC5996c0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f20281c.setValue(this, f20278h[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: Y */
    public C5881a mo23563Y() {
        return this.f20279a.mo23563Y();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: c */
    public Function4 getApplyTranslations() {
        return this.f20282d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: d */
    public Function1 getShowToastError() {
        return this.f20284f;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    /* renamed from: g */
    public Function0 getOnBack() {
        return this.f20285g;
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f20279a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0
    public InterfaceC5996c0.a getScreenState() {
        return (InterfaceC5996c0.a) this.f20281c.getValue(this, f20278h[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: j */
    public Function0 getDisplayUndefinedError() {
        return this.f20279a.getDisplayUndefinedError();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: k0 */
    public Function2 mo23565k0() {
        return this.f20279a.mo23565k0();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: o */
    public Function0 getDisplayNoNetworkError() {
        return this.f20279a.getDisplayNoNetworkError();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f20279a.mo19547p();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: s0 */
    public void mo23567s0(C5881a c5881a) {
        this.f20279a.mo23567s0(c5881a);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f20279a.setLoading(z11);
    }
}
