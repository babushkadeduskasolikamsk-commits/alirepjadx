package com.aliexpress.aer.change.p068ui.chooseVerificationMethod;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import de.InterfaceC14018f;
import de.InterfaceC14019g;
import java.io.Serializable;
import java.util.Iterator;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p649uj.AbstractC22255g;
import p741xd.AbstractC22971a;
import p741xd.AbstractC22972b;
import p741xd.AbstractC22973c;
import p812zd.C23392a;
import summer.C21609c;
import summer.DidSetNotNull;

@Metadata(m57990d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0002STB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R;\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001012\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001018V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R/\u0010@\u001a\u0004\u0018\u00010\u00182\b\u00102\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?RA\u0010J\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u000f0A¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020\u000f0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR+\u0010Q\u001a\u00020K2\u0006\u00102\u001a\u00020K8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010;\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006U"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/l;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Flow;", "flow", "Landroid/view/View;", "w5", "(Landroid/view/ViewGroup;Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Flow;)Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodFragment$Strings;", "strings", "v5", "(Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodFragment$Strings;)V", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "type", "", "C5", "(Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;)Ljava/lang/String;", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodViewModel;", "E0", "Lkotlin/Lazy;", "D5", "()Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodViewModel;", "viewModel", "Lcom/aliexpress/aer/core/analytics/h;", "F0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lzd/a;", "G0", "Lby/kirich1409/viewbindingdelegate/f;", "B5", "()Lzd/a;", "binding", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/a;", "H0", "Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/a;", "chooseVerificationMethodAnalytics", "", "<set-?>", "I0", "Lsummer/DidSetNotNull;", "q1", "()Ljava/util/List;", "U0", "(Ljava/util/List;)V", "verificationFlows", "J0", "Lsummer/c;", "u", "()Ljava/lang/String;", "T", "(Ljava/lang/String;)V", "error", "Lkotlin/Function1;", "Lde/f;", "Lkotlin/ParameterName;", "name", "command", "K0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "", "L0", "p", "()Z", "setLoading", "(Z)V", "isLoading", "M0", "a", "Strings", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nChooseVerificationMethodFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseVerificationMethodFragment.kt\ncom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n106#2,15:151\n68#3,3:166\n1869#4,2:169\n1#5:171\n*S KotlinDebug\n*F\n+ 1 ChooseVerificationMethodFragment.kt\ncom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodFragment\n*L\n27#1:151,15\n31#1:166,3\n37#1:169,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodFragment extends AbstractC4830u implements InterfaceC4670l {

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: F0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C4659a chooseVerificationMethodAnalytics;

    /* renamed from: I0, reason: from kotlin metadata */
    public final DidSetNotNull verificationFlows;

    /* renamed from: J0, reason: from kotlin metadata */
    public final C21609c error;

    /* renamed from: K0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: L0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: N0 */
    public static final /* synthetic */ KProperty[] f16899N0 = {Reflection.property1(new PropertyReference1Impl(ChooseVerificationMethodFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/change/databinding/FragmentChooseVerificationMethodBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ChooseVerificationMethodFragment.class, "verificationFlows", "getVerificationFlows()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ChooseVerificationMethodFragment.class, "error", "getError()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ChooseVerificationMethodFragment.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: M0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/chooseVerificationMethod/ChooseVerificationMethodFragment$Strings;", "Ljava/io/Serializable;", "chooseVerificationTitle", "", "getChooseVerificationTitle", "()I", "chooseVerificationDescription", "getChooseVerificationDescription", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public interface Strings extends Serializable {
        int getChooseVerificationDescription();

        int getChooseVerificationTitle();
    }

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ChooseVerificationMethodFragment m19551a(Strings strings, ChooseVerificationMethodViewModelFactory factory) {
            Intrinsics.checkNotNullParameter(strings, "strings");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Bundle bundle = new Bundle();
            bundle.putSerializable("strings", strings);
            bundle.putSerializable("view_model_factory", factory);
            ChooseVerificationMethodFragment chooseVerificationMethodFragment = new ChooseVerificationMethodFragment();
            chooseVerificationMethodFragment.m9642z4(bundle);
            return chooseVerificationMethodFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodFragment$b */
    public /* synthetic */ class C4655b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16908a;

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
            f16908a = iArr;
        }
    }

    public ChooseVerificationMethodFragment() {
        super(AbstractC22972b.f68192f);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChooseVerificationMethodFragment.m19526J5(this.f16919a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(ChooseVerificationMethodViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodFragment$special$$inlined$viewModels$default$4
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
        this.analytics = new C4777h("ChangeEmailChooseVerification");
        this.binding = AbstractC3468e.m15365a(this, new Function1<ChooseVerificationMethodFragment, C23392a>() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C23392a invoke(@NotNull ChooseVerificationMethodFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C23392a.m74038a(fragment.m9628u4());
            }
        });
        this.chooseVerificationMethodAnalytics = new C4659a();
        this.verificationFlows = new DidSetNotNull(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChooseVerificationMethodFragment.m19525I5(this.f16920a, (List) obj);
            }
        });
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.error = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChooseVerificationMethodFragment.m19540z5(this.f16921a, (String) obj);
            }
        });
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChooseVerificationMethodFragment.m19520A5(this.f16922a, (Function1) obj);
            }
        };
        this.isLoading = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChooseVerificationMethodFragment.m19521E5(this.f16923a, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* renamed from: A5 */
    public static final Unit m19520A5(ChooseVerificationMethodFragment chooseVerificationMethodFragment, Function1 command) {
        InterfaceC14018f interfaceC14018fMo19491U0;
        Intrinsics.checkNotNullParameter(command, "command");
        LayoutInflater.Factory factoryM9576d2 = chooseVerificationMethodFragment.m9576d2();
        InterfaceC14019g interfaceC14019g = factoryM9576d2 instanceof InterfaceC14019g ? (InterfaceC14019g) factoryM9576d2 : null;
        if (interfaceC14019g != null && (interfaceC14018fMo19491U0 = interfaceC14019g.mo19491U0()) != null) {
            command.invoke(interfaceC14018fMo19491U0);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final Unit m19521E5(ChooseVerificationMethodFragment chooseVerificationMethodFragment, boolean z11) {
        if (z11) {
            FrameLayout progress = chooseVerificationMethodFragment.m19541B5().f69701e;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            AbstractC22255g.m70904d(progress);
        } else {
            FrameLayout progress2 = chooseVerificationMethodFragment.m19541B5().f69701e;
            Intrinsics.checkNotNullExpressionValue(progress2, "progress");
            AbstractC22255g.m70901a(progress2);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    public static final void m19522F5(ChooseVerificationMethodFragment chooseVerificationMethodFragment, View view) {
        chooseVerificationMethodFragment.mo19403j5().m19567o0();
    }

    /* renamed from: G5 */
    public static final Unit m19523G5(ChooseVerificationMethodFragment chooseVerificationMethodFragment) {
        chooseVerificationMethodFragment.chooseVerificationMethodAnalytics.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final Unit m19524H5(ChooseVerificationMethodFragment chooseVerificationMethodFragment) {
        chooseVerificationMethodFragment.chooseVerificationMethodAnalytics.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m19525I5(ChooseVerificationMethodFragment chooseVerificationMethodFragment, List verificationFlows) {
        Intrinsics.checkNotNullParameter(verificationFlows, "verificationFlows");
        chooseVerificationMethodFragment.m19541B5().f69700d.removeAllViews();
        Iterator it = verificationFlows.iterator();
        while (it.hasNext()) {
            InitVerifyConfigResponse.Flow flow = (InitVerifyConfigResponse.Flow) it.next();
            LinearLayout flowsContainer = chooseVerificationMethodFragment.m19541B5().f69700d;
            Intrinsics.checkNotNullExpressionValue(flowsContainer, "flowsContainer");
            View viewM19537w5 = chooseVerificationMethodFragment.m19537w5(flowsContainer, flow);
            if (viewM19537w5 != null) {
                chooseVerificationMethodFragment.m19541B5().f69700d.addView(viewM19537w5);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final C2169q0.b m19526J5(ChooseVerificationMethodFragment chooseVerificationMethodFragment) {
        Bundle bundleM9588h2 = chooseVerificationMethodFragment.m9588h2();
        Serializable serializable = bundleM9588h2 != null ? bundleM9588h2.getSerializable("view_model_factory") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModelFactory");
        return (ChooseVerificationMethodViewModelFactory) serializable;
    }

    /* renamed from: w5 */
    private final View m19537w5(ViewGroup parent, final InitVerifyConfigResponse.Flow flow) {
        if (flow.getType() == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(AbstractC22972b.f68195i, parent, false);
        ((TextView) viewInflate.findViewById(AbstractC22971a.f68170e)).setText(m19542C5(flow.getType()));
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChooseVerificationMethodFragment.m19538x5(flow, this, view);
            }
        });
        return viewInflate;
    }

    /* renamed from: x5 */
    public static final void m19538x5(final InitVerifyConfigResponse.Flow flow, final ChooseVerificationMethodFragment chooseVerificationMethodFragment, View view) {
        if (flow.getType() == InitVerifyConfigResponse.FlowType.PHONE) {
            OneTimePassword.f19836a.m23319j(chooseVerificationMethodFragment, new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChooseVerificationMethodFragment.m19539y5(this.f16929a, flow);
                }
            });
        } else {
            chooseVerificationMethodFragment.mo19403j5().m19565l0(flow);
        }
    }

    /* renamed from: y5 */
    public static final Unit m19539y5(ChooseVerificationMethodFragment chooseVerificationMethodFragment, InitVerifyConfigResponse.Flow flow) {
        chooseVerificationMethodFragment.mo19403j5().m19565l0(flow);
        return Unit.INSTANCE;
    }

    /* renamed from: z5 */
    public static final Unit m19540z5(ChooseVerificationMethodFragment chooseVerificationMethodFragment, String str) {
        if (chooseVerificationMethodFragment.mo19549u() == null) {
            ErrorScreenView errorView = chooseVerificationMethodFragment.m19541B5().f69699c;
            Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
            AbstractC22255g.m70901a(errorView);
        } else {
            ErrorScreenView errorView2 = chooseVerificationMethodFragment.m19541B5().f69699c;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            AbstractC22255g.m70904d(errorView2);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: B5 */
    public final C23392a m19541B5() {
        return (C23392a) this.binding.getValue(this, f16899N0[0]);
    }

    /* renamed from: C5 */
    public final String m19542C5(InitVerifyConfigResponse.FlowType type) {
        int i11;
        int i12 = type == null ? -1 : C4655b.f16908a[type.ordinal()];
        if (i12 == -1) {
            return "";
        }
        if (i12 == 1) {
            i11 = AbstractC22973c.f68206j;
        } else if (i12 == 2) {
            i11 = AbstractC22973c.f68209m;
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = AbstractC22973c.f68210n;
        }
        String strM9539N2 = m9539N2(i11);
        Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
        return strM9539N2;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: D5, reason: merged with bridge method [inline-methods] */
    public ChooseVerificationMethodViewModel mo19403j5() {
        return (ChooseVerificationMethodViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        OneTimePassword.f19836a.m23318h(this);
        m19541B5().f69699c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChooseVerificationMethodFragment.m19522F5(this.f16924a, view2);
            }
        });
        Bundle bundleM9588h2 = m9588h2();
        Serializable serializable = bundleM9588h2 != null ? bundleM9588h2.getSerializable("strings") : null;
        m19550v5(serializable instanceof Strings ? (Strings) serializable : null);
        m19541B5().f69703g.m22444g(new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChooseVerificationMethodFragment.m19523G5(this.f16925a);
            }
        });
        m19541B5().f69703g.m22445h(new Function0() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChooseVerificationMethodFragment.m19524H5(this.f16926a);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: T */
    public void mo19545T(String str) {
        this.error.setValue(this, f16899N0[2], str);
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: U0 */
    public void mo19546U0(List list) {
        this.verificationFlows.setValue(this, f16899N0[1], list);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f16899N0[3])).booleanValue();
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: q1 */
    public List mo19548q1() {
        return (List) this.verificationFlows.getValue(this, f16899N0[1]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f16899N0[3], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: u */
    public String mo19549u() {
        return (String) this.error.getValue(this, f16899N0[2]);
    }

    /* renamed from: v5 */
    public final void m19550v5(Strings strings) {
        if (strings == null) {
            return;
        }
        m19541B5().f69702f.setText(strings.getChooseVerificationTitle());
        m19541B5().f69698b.setText(strings.getChooseVerificationDescription());
    }
}
