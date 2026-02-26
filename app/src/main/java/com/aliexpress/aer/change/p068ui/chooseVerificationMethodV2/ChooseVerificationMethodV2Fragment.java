package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4696j;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import f90.InterfaceC14459a;
import java.util.Iterator;
import java.util.List;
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
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p057ce.C3667b;
import p483p3.AbstractC20042a;
import p649uj.AbstractC22255g;
import p741xd.AbstractC22971a;
import p741xd.AbstractC22972b;
import p741xd.AbstractC22973c;
import p812zd.C23393b;

@Metadata(m57990d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00062\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&R\u001d\u0010,\u001a\u0004\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R(\u00105\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\b8\u00109R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010F\u001a\u00020A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010K\u001a\u00020\u00048\u0014X\u0094D¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006N"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2Fragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "message", "", "F5", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "C5", "q5", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/j;", "state", "B5", "(Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/j;)V", "", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Flow;", "flows", "v5", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "flow", "s5", "(Landroid/view/ViewGroup;Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Flow;)Landroid/view/View;", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "type", "y5", "(Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;)Ljava/lang/String;", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2Config;", "A0", "Lkotlin/Lazy;", "x5", "()Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2Config;", "config", "Lf90/a;", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/k;", "B0", "Lf90/a;", "A5", "()Lf90/a;", "setViewModelFactory", "(Lf90/a;)V", "viewModelFactory", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2ViewModel;", "C0", "z5", "()Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2ViewModel;", "viewModel", "Lzd/b;", "D0", "Lby/kirich1409/viewbindingdelegate/f;", "w5", "()Lzd/b;", "binding", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "F0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "G0", "a", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nChooseVerificationMethodV2Fragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseVerificationMethodV2Fragment.kt\ncom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2Fragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 ViewModelProvider.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n106#2,15:173\n68#3,3:188\n374#4:191\n1869#5,2:192\n*S KotlinDebug\n*F\n+ 1 ChooseVerificationMethodV2Fragment.kt\ncom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2Fragment\n*L\n42#1:173,15\n46#1:188,3\n54#1:191\n105#1:192,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodV2Fragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: B0, reason: from kotlin metadata */
    public InterfaceC14459a viewModelFactory;

    /* renamed from: C0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: D0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: F0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: H0 */
    public static final /* synthetic */ KProperty[] f16938H0 = {Reflection.property1(new PropertyReference1Impl(ChooseVerificationMethodV2Fragment.class, "binding", "getBinding()Lcom/aliexpress/aer/change/databinding/FragmentChooseVerificationMethodV2Binding;", 0))};

    /* renamed from: G0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ChooseVerificationMethodV2Fragment m19611a(ChooseVerificationMethodV2Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment = new ChooseVerificationMethodV2Fragment();
            chooseVerificationMethodV2Fragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("ChooseVerificationMethodV2ConfigKey", config)));
            return chooseVerificationMethodV2Fragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$b */
    public /* synthetic */ class C4685b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16945a;

        static {
            int[] iArr = new int[InitVerifyConfigResponse.FlowType.values().length];
            try {
                iArr[InitVerifyConfigResponse.FlowType.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitVerifyConfigResponse.FlowType.PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitVerifyConfigResponse.FlowType.SUPPORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16945a = iArr;
        }
    }

    public ChooseVerificationMethodV2Fragment() {
        super(AbstractC22972b.f68193g);
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChooseVerificationMethodV2Fragment.m19597r5(this.f16956a);
            }
        });
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChooseVerificationMethodV2Fragment.m19588G5(this.f16957a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(ChooseVerificationMethodV2ViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<ChooseVerificationMethodV2Fragment, C23393b>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C23393b invoke(@NotNull ChooseVerificationMethodV2Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C23393b.m74040a(fragment.m9628u4());
            }
        });
        this.analytics = new C4777h("ChangeEmailChooseVerification");
        this.localTrackerPageName = "ChangeEmailChooseVerification";
    }

    /* renamed from: D5 */
    public static final void m19585D5(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment, View view) {
        chooseVerificationMethodV2Fragment.m19610z5().m19627b0();
    }

    /* renamed from: E5 */
    public static final Unit m19586E5(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment) {
        chooseVerificationMethodV2Fragment.m19610z5().m19626a0();
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    private final void m19587F5(String message) {
        m19607w5().f69706c.setErrorTitle(message);
        FrameLayout progress = m19607w5().f69709f;
        Intrinsics.checkNotNullExpressionValue(progress, "progress");
        AbstractC22255g.m70901a(progress);
        ErrorScreenView errorView = m19607w5().f69706c;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        AbstractC22255g.m70904d(errorView);
    }

    /* renamed from: G5 */
    public static final C2169q0.b m19588G5(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment) {
        Object obj = chooseVerificationMethodV2Fragment.m19600A5().get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (C2169q0.b) obj;
    }

    /* renamed from: r5 */
    public static final ChooseVerificationMethodV2Config m19597r5(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment) {
        Bundle bundleM9588h2 = chooseVerificationMethodV2Fragment.m9588h2();
        if (bundleM9588h2 != null) {
            return (ChooseVerificationMethodV2Config) bundleM9588h2.getParcelable("ChooseVerificationMethodV2ConfigKey");
        }
        return null;
    }

    /* renamed from: t5 */
    public static final void m19598t5(final InitVerifyConfigResponse.Flow flow, final ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment, View view) {
        if (flow.getType() == InitVerifyConfigResponse.FlowType.PHONE) {
            OneTimePassword.f19836a.m23319j(chooseVerificationMethodV2Fragment, new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChooseVerificationMethodV2Fragment.m19599u5(this.f16962a, flow);
                }
            });
        } else {
            chooseVerificationMethodV2Fragment.m19610z5().m19625Y(flow);
        }
    }

    /* renamed from: u5 */
    public static final Unit m19599u5(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment, InitVerifyConfigResponse.Flow flow) {
        chooseVerificationMethodV2Fragment.m19610z5().m19625Y(flow);
        return Unit.INSTANCE;
    }

    /* renamed from: A5 */
    public final InterfaceC14459a m19600A5() {
        InterfaceC14459a interfaceC14459a = this.viewModelFactory;
        if (interfaceC14459a != null) {
            return interfaceC14459a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* renamed from: B5 */
    public final void m19601B5(InterfaceC4696j state) {
        if (state instanceof InterfaceC4696j.b) {
            String strM19632a = ((InterfaceC4696j.b) state).m19632a();
            if (strM19632a == null) {
                strM19632a = m9539N2(AbstractC22973c.f68204h);
                Intrinsics.checkNotNullExpressionValue(strM19632a, "getString(...)");
            }
            m19587F5(strM19632a);
            return;
        }
        if (Intrinsics.areEqual(state, InterfaceC4696j.c.f16966a)) {
            FrameLayout progress = m19607w5().f69709f;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            AbstractC22255g.m70904d(progress);
        } else {
            if (!(state instanceof InterfaceC4696j.a)) {
                throw new NoWhenBranchMatchedException();
            }
            FrameLayout progress2 = m19607w5().f69709f;
            Intrinsics.checkNotNullExpressionValue(progress2, "progress");
            AbstractC22255g.m70901a(progress2);
            ErrorScreenView errorView = m19607w5().f69706c;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
            m19606v5(((InterfaceC4696j.a) state).m19631a());
        }
    }

    /* renamed from: C5 */
    public final void m19602C5() {
        TextView textView = m19607w5().f69711h;
        ChooseVerificationMethodV2Config chooseVerificationMethodV2ConfigM19608x5 = m19608x5();
        textView.setText(chooseVerificationMethodV2ConfigM19608x5 != null ? chooseVerificationMethodV2ConfigM19608x5.getSubtitle() : null);
        m19607w5().f69706c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChooseVerificationMethodV2Fragment.m19585D5(this.f16960a, view);
            }
        });
        m19607w5().f69708e.m22444g(new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChooseVerificationMethodV2Fragment.m19586E5(this.f16961a);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        OneTimePassword.f19836a.m23318h(this);
        m19602C5();
        m19604q5();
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
        ((C3667b) new C2169q0(this).m10405a(C3667b.class)).m15880R().mo15878a(this);
    }

    /* renamed from: q5 */
    public final void m19604q5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new ChooseVerificationMethodV2Fragment$collectState$1(this, null), 3, null);
    }

    /* renamed from: s5 */
    public final View m19605s5(ViewGroup parent, final InitVerifyConfigResponse.Flow flow) {
        if (flow.getType() == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(AbstractC22972b.f68196j, parent, false);
        TextView textView = (TextView) viewInflate.findViewById(AbstractC22971a.f68171f);
        textView.setText(m19609y5(flow.getType()));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChooseVerificationMethodV2Fragment.m19598t5(flow, this, view);
            }
        });
        return viewInflate;
    }

    /* renamed from: v5 */
    public final void m19606v5(List flows) {
        m19607w5().f69707d.removeAllViews();
        if (flows != null) {
            Iterator it = flows.iterator();
            while (it.hasNext()) {
                InitVerifyConfigResponse.Flow flow = (InitVerifyConfigResponse.Flow) it.next();
                LinearLayout flowsContainer = m19607w5().f69707d;
                Intrinsics.checkNotNullExpressionValue(flowsContainer, "flowsContainer");
                View viewM19605s5 = m19605s5(flowsContainer, flow);
                if (viewM19605s5 != null) {
                    m19607w5().f69707d.addView(viewM19605s5);
                }
            }
        }
    }

    /* renamed from: w5 */
    public final C23393b m19607w5() {
        return (C23393b) this.binding.getValue(this, f16938H0[0]);
    }

    /* renamed from: x5 */
    public final ChooseVerificationMethodV2Config m19608x5() {
        return (ChooseVerificationMethodV2Config) this.config.getValue();
    }

    /* renamed from: y5 */
    public final String m19609y5(InitVerifyConfigResponse.FlowType type) {
        int i11;
        int i12 = C4685b.f16945a[type.ordinal()];
        if (i12 == 1) {
            i11 = AbstractC22973c.f68200d;
        } else if (i12 == 2) {
            i11 = AbstractC22973c.f68202f;
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = AbstractC22973c.f68203g;
        }
        String strM9539N2 = m9539N2(i11);
        Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
        return strM9539N2;
    }

    /* renamed from: z5 */
    public final ChooseVerificationMethodV2ViewModel m19610z5() {
        return (ChooseVerificationMethodV2ViewModel) this.viewModel.getValue();
    }
}
