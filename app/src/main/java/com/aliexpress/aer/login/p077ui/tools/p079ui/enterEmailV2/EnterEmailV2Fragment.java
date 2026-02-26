package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.paging.AbstractC2394o;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.AbstractC3707a;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.C6963h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.InterfaceC6962g;
import com.taobao.accs.common.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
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
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p678vk.C22529k;
import p748xk.C23013d;
import p818zj.C23423c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 52\u00020\u0001:\u000267B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00068"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2Fragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "q5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "z5", "x5", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/g$a;", "state", "w5", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/g$a;)V", "Lvk/k;", "A0", "Lby/kirich1409/viewbindingdelegate/f;", "s5", "()Lvk/k;", "binding", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2Fragment$Config;", "B0", "Lkotlin/Lazy;", "t5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2Fragment$Config;", "config", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2ViewModel;", "C0", "u5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2ViewModel;", "viewModel", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/h$a;", "D0", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/h$a;", "v5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/h$a;", "setViewModelFactory$module_login_ui_tools_release", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/h$a;)V", "viewModelFactory", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "F0", org.android.agoo.common.Config.TAG, "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nEnterEmailV2Fragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterEmailV2Fragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2Fragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 ViewModelProvider.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n+ 5 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,167:1\n68#2,3:168\n106#3,15:171\n374#4:186\n58#5,23:187\n93#5,3:210\n*S KotlinDebug\n*F\n+ 1 EnterEmailV2Fragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2Fragment\n*L\n33#1:168,3\n39#1:171,15\n53#1:186\n73#1:187,23\n73#1:210,3\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterEmailV2Fragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: C0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: D0, reason: from kotlin metadata */
    public C6963h.a viewModelFactory;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: G0 */
    public static final /* synthetic */ KProperty[] f21936G0 = {Reflection.property1(new PropertyReference1Impl(EnterEmailV2Fragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/FragmentEnterEmailV2Binding;", 0))};

    /* renamed from: F0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnterEmailV2Fragment m26550a(Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            EnterEmailV2Fragment enterEmailV2Fragment = new EnterEmailV2Fragment();
            enterEmailV2Fragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("configKey", config)));
            return enterEmailV2Fragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$b */
    public static final class C6953b extends C4777h {

        /* renamed from: l */
        public boolean f21948l;

        public C6953b() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f21948l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f21948l;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$c */
    public static final class C6954c implements TextWatcher {
        public C6954c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EnterEmailV2Fragment.this.m26537u5().m26565c0(String.valueOf(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public EnterEmailV2Fragment() {
        super(AbstractC21888e.f65141l);
        this.binding = AbstractC3468e.m15365a(this, new Function1<EnterEmailV2Fragment, C22529k>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22529k invoke(@NotNull EnterEmailV2Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22529k.m71858a(fragment.m9628u4());
            }
        });
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterEmailV2Fragment.m26533r5(this.f21959a);
            }
        });
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterEmailV2Fragment.m26523C5(this.f21960a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(EnterEmailV2ViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$special$$inlined$viewModels$default$4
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
        this.analytics = new C6953b();
    }

    /* renamed from: A5 */
    public static final void m26521A5(EnterEmailV2Fragment enterEmailV2Fragment, View view) {
        enterEmailV2Fragment.m26537u5().m26569g0();
    }

    /* renamed from: B5 */
    public static final void m26522B5(EnterEmailV2Fragment enterEmailV2Fragment, View view) {
        enterEmailV2Fragment.m26537u5().m26568f0();
    }

    /* renamed from: C5 */
    public static final C2169q0.b m26523C5(EnterEmailV2Fragment enterEmailV2Fragment) {
        return enterEmailV2Fragment.m26538v5().mo26574a(enterEmailV2Fragment.m26536t5().getFlowSessionId());
    }

    /* renamed from: q5 */
    private final void m26532q5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new EnterEmailV2Fragment$collectState$1(this, null), 3, null);
    }

    /* renamed from: r5 */
    public static final Config m26533r5(EnterEmailV2Fragment enterEmailV2Fragment) {
        Bundle bundleM9588h2 = enterEmailV2Fragment.m9588h2();
        Config config = bundleM9588h2 != null ? (Config) bundleM9588h2.getParcelable("configKey") : null;
        Intrinsics.checkNotNull(config);
        return config;
    }

    /* renamed from: y5 */
    public static final Unit m26534y5(EnterEmailV2Fragment enterEmailV2Fragment) {
        enterEmailV2Fragment.m26537u5().m26567e0();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m26540x5();
        m26541z5();
        m26532q5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        ((C23013d) new C2169q0(this).m10405a(C23013d.class)).m72900R().mo72894a(this);
    }

    /* renamed from: s5 */
    public final C22529k m26535s5() {
        return (C22529k) this.binding.getValue(this, f21936G0[0]);
    }

    /* renamed from: t5 */
    public final Config m26536t5() {
        return (Config) this.config.getValue();
    }

    /* renamed from: u5 */
    public final EnterEmailV2ViewModel m26537u5() {
        return (EnterEmailV2ViewModel) this.viewModel.getValue();
    }

    /* renamed from: v5 */
    public final C6963h.a m26538v5() {
        C6963h.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* renamed from: w5 */
    public final void m26539w5(InterfaceC6962g.a state) {
        boolean z11 = state instanceof InterfaceC6962g.a.C23656a;
        m26535s5().f66983b.setEnabled(z11);
        m26535s5().f66992k.setEnabled(z11);
        AerButton aerButton = m26535s5().f66990i;
        if (z11) {
            aerButton.m22456k();
        } else {
            aerButton.m22457l();
        }
        aerButton.setEnabled(!StringsKt.isBlank(m26535s5().f66983b.getText()));
        if (z11) {
            InterfaceC6962g.a.C23656a c23656a = (InterfaceC6962g.a.C23656a) state;
            if (c23656a.m26572b() != null) {
                C23423c c23423c = C23423c.f69808a;
                FragmentActivity fragmentActivityM9613p4 = m9613p4();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
                String strM26573a = c23656a.m26572b().m26573a();
                if (strM26573a == null) {
                    strM26573a = m9539N2(AbstractC20861f.f61763a);
                    Intrinsics.checkNotNullExpressionValue(strM26573a, "getString(...)");
                }
                c23423c.m74140d(fragmentActivityM9613p4, strM26573a, false);
                m26537u5().m26566d0();
            }
            AbstractC3707a abstractC3707aM26571a = c23656a.m26571a();
            if (Intrinsics.areEqual(abstractC3707aM26571a, AbstractC3707a.a.f12635a)) {
                m26535s5().f66983b.m22583M(AbstractC21890g.f65189n);
                return;
            }
            if (abstractC3707aM26571a instanceof AbstractC3707a.b) {
                FreshInput freshInput = m26535s5().f66983b;
                String strM16009a = ((AbstractC3707a.b) c23656a.m26571a()).m16009a();
                if (strM16009a == null) {
                    strM16009a = m9539N2(AbstractC20861f.f61763a);
                    Intrinsics.checkNotNullExpressionValue(strM16009a, "getString(...)");
                }
                freshInput.m22584N(strM16009a);
                return;
            }
            if (Intrinsics.areEqual(abstractC3707aM26571a, AbstractC3707a.c.f12637a)) {
                m26535s5().f66983b.m22583M(AbstractC21890g.f65196u);
            } else {
                if (abstractC3707aM26571a != null) {
                    throw new NoWhenBranchMatchedException();
                }
                m26535s5().f66983b.m22580G();
            }
        }
    }

    /* renamed from: x5 */
    public final void m26540x5() {
        m26535s5().f66987f.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterEmailV2Fragment.m26534y5(this.f21963a);
            }
        });
        m26535s5().f66987f.setRightButtonBehavior(m26536t5().getIsNavRightButtonVisible() ? AerTopNavigationBar.ButtonBehavior.ALWAYS_VISIBLE : AerTopNavigationBar.ButtonBehavior.ALWAYS_HIDDEN);
    }

    /* renamed from: z5 */
    public final void m26541z5() {
        C22529k c22529kM26535s5 = m26535s5();
        c22529kM26535s5.f66994m.setText(m9539N2(m26536t5().getTitleRes()));
        if (m26536t5().getSubtitleRes() != null) {
            TextView textView = c22529kM26535s5.f66991j;
            Integer subtitleRes = m26536t5().getSubtitleRes();
            Intrinsics.checkNotNull(subtitleRes);
            textView.setText(m9539N2(subtitleRes.intValue()));
            c22529kM26535s5.f66991j.setVisibility(0);
        }
        FreshInput freshInput = c22529kM26535s5.f66983b;
        freshInput.setHint(m26536t5().getInputHintRes());
        freshInput.getEditText().addTextChangedListener(new C6954c());
        if (m26536t5().getPresetEmail() != null) {
            freshInput.setText(m26536t5().getPresetEmail());
        }
        freshInput.requestFocus();
        c22529kM26535s5.f66992k.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterEmailV2Fragment.m26521A5(this.f21961a, view);
            }
        });
        c22529kM26535s5.f66990i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterEmailV2Fragment.m26522B5(this.f21962a, view);
            }
        });
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b!\u0010\u0016¨\u0006("}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterEmailV2/EnterEmailV2Fragment$Config;", "Landroid/os/Parcelable;", "", "flowSessionId", "", "titleRes", "subtitleRes", "inputHintRes", "", "isNavRightButtonVisible", "presetEmail", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;IZLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "e", "c", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Z", "f", "()Z", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Config implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Config> CREATOR = new C6951a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String flowSessionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int titleRes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer subtitleRes;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int inputHintRes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isNavRightButtonVisible;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String presetEmail;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.EnterEmailV2Fragment$Config$a */
        public static final class C6951a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Config createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Config(parcel.readString(), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt(), parcel.readInt() != 0, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Config[] newArray(int i11) {
                return new Config[i11];
            }
        }

        public Config(String str, int i11, Integer num, int i12, boolean z11, String str2) {
            this.flowSessionId = str;
            this.titleRes = i11;
            this.subtitleRes = num;
            this.inputHintRes = i12;
            this.isNavRightButtonVisible = z11;
            this.presetEmail = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getFlowSessionId() {
            return this.flowSessionId;
        }

        /* renamed from: b, reason: from getter */
        public final int getInputHintRes() {
            return this.inputHintRes;
        }

        /* renamed from: c, reason: from getter */
        public final String getPresetEmail() {
            return this.presetEmail;
        }

        /* renamed from: d, reason: from getter */
        public final Integer getSubtitleRes() {
            return this.subtitleRes;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* renamed from: e, reason: from getter */
        public final int getTitleRes() {
            return this.titleRes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.flowSessionId, config.flowSessionId) && this.titleRes == config.titleRes && Intrinsics.areEqual(this.subtitleRes, config.subtitleRes) && this.inputHintRes == config.inputHintRes && this.isNavRightButtonVisible == config.isNavRightButtonVisible && Intrinsics.areEqual(this.presetEmail, config.presetEmail);
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsNavRightButtonVisible() {
            return this.isNavRightButtonVisible;
        }

        public int hashCode() {
            String str = this.flowSessionId;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.titleRes) * 31;
            Integer num = this.subtitleRes;
            int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.inputHintRes) * 31) + AbstractC2394o.m11299a(this.isNavRightButtonVisible)) * 31;
            String str2 = this.presetEmail;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Config(flowSessionId=" + this.flowSessionId + ", titleRes=" + this.titleRes + ", subtitleRes=" + this.subtitleRes + ", inputHintRes=" + this.inputHintRes + ", isNavRightButtonVisible=" + this.isNavRightButtonVisible + ", presetEmail=" + this.presetEmail + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.flowSessionId);
            dest.writeInt(this.titleRes);
            Integer num = this.subtitleRes;
            if (num == null) {
                iIntValue = 0;
            } else {
                dest.writeInt(1);
                iIntValue = num.intValue();
            }
            dest.writeInt(iIntValue);
            dest.writeInt(this.inputHintRes);
            dest.writeInt(this.isNavRightButtonVisible ? 1 : 0);
            dest.writeString(this.presetEmail);
        }

        public /* synthetic */ Config(String str, int i11, Integer num, int i12, boolean z11, String str2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? null : str, i11, (i13 & 4) != 0 ? null : num, i12, z11, (i13 & 32) != 0 ? null : str2);
        }
    }
}
