package com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import f90.InterfaceC14459a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p678vk.C22527i;
import p712wk.C22776d;
import tk.AbstractC21888e;

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010+\u001a\u0004\u0018\u00010'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u001a\u00101\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00064"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/CredentialsSuccessChangeFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "r5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "t5", "v5", "Lvk/i;", "A0", "Lby/kirich1409/viewbindingdelegate/f;", "n5", "()Lvk/i;", "binding", "Lf90/a;", "Lcom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/f$a;", "B0", "Lf90/a;", "p5", "()Lf90/a;", "setCredentialsSuccessChangeViewModelFactory$module_login_ui_tools_release", "(Lf90/a;)V", "credentialsSuccessChangeViewModelFactory", "Lcom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/f;", "C0", "Lkotlin/Lazy;", "q5", "()Lcom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/f;", "viewModel", "Lcom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/CredentialsSuccessChangeConfig;", "D0", "o5", "()Lcom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/CredentialsSuccessChangeConfig;", "credentialsSuccessChangeConfig", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "F0", "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nCredentialsSuccessChangeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CredentialsSuccessChangeFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/CredentialsSuccessChangeFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 ViewModelProvider.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n*L\n1#1,88:1\n68#2,3:89\n106#3,15:92\n374#4:107\n*S KotlinDebug\n*F\n+ 1 CredentialsSuccessChangeFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/CredentialsSuccessChangeFragment\n*L\n28#1:89,3\n33#1:92,15\n51#1:107\n*E\n"})
/* loaded from: classes4.dex */
public final class CredentialsSuccessChangeFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: B0, reason: from kotlin metadata */
    public InterfaceC14459a credentialsSuccessChangeViewModelFactory;

    /* renamed from: C0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy credentialsSuccessChangeConfig;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: G0 */
    public static final /* synthetic */ KProperty[] f21875G0 = {Reflection.property1(new PropertyReference1Impl(CredentialsSuccessChangeFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/FragmentCredentialsSuccessChangeBinding;", 0))};

    /* renamed from: F0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final CredentialsSuccessChangeFragment m26453a(CredentialsSuccessChangeConfig credentialsSuccessChangeConfig) {
            Intrinsics.checkNotNullParameter(credentialsSuccessChangeConfig, "credentialsSuccessChangeConfig");
            CredentialsSuccessChangeFragment credentialsSuccessChangeFragment = new CredentialsSuccessChangeFragment();
            credentialsSuccessChangeFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("successScreenModelKey", credentialsSuccessChangeConfig)));
            return credentialsSuccessChangeFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeFragment$b */
    public static final class C6918b extends C4777h {

        /* renamed from: l */
        public boolean f21881l;

        public C6918b() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f21881l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f21881l;
        }
    }

    public CredentialsSuccessChangeFragment() {
        super(AbstractC21888e.f65139j);
        this.binding = AbstractC3468e.m15365a(this, new Function1<CredentialsSuccessChangeFragment, C22527i>() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22527i invoke(@NotNull CredentialsSuccessChangeFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22527i.m71854a(fragment.m9628u4());
            }
        });
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialsSuccessChangeFragment.m26446w5(this.f21883a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(C6924f.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeFragment$special$$inlined$viewModels$default$4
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
        this.credentialsSuccessChangeConfig = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialsSuccessChangeFragment.m26442m5(this.f21884a);
            }
        });
        this.analytics = new C6918b();
    }

    /* renamed from: m5 */
    public static final CredentialsSuccessChangeConfig m26442m5(CredentialsSuccessChangeFragment credentialsSuccessChangeFragment) {
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle bundleM9588h2 = credentialsSuccessChangeFragment.m9588h2();
            if (bundleM9588h2 != null) {
                return (CredentialsSuccessChangeConfig) bundleM9588h2.getParcelable("successScreenModelKey", CredentialsSuccessChangeConfig.class);
            }
            return null;
        }
        Bundle bundleM9588h22 = credentialsSuccessChangeFragment.m9588h2();
        if (bundleM9588h22 != null) {
            return (CredentialsSuccessChangeConfig) bundleM9588h22.getParcelable("successScreenModelKey");
        }
        return null;
    }

    /* renamed from: r5 */
    private final void m26443r5() {
        m26451t5();
        m26452v5();
        m26447n5().f66968c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CredentialsSuccessChangeFragment.m26444s5(this.f21882a, view);
            }
        });
    }

    /* renamed from: s5 */
    public static final void m26444s5(CredentialsSuccessChangeFragment credentialsSuccessChangeFragment, View view) {
        credentialsSuccessChangeFragment.m26450q5().m26455R();
    }

    /* renamed from: u5 */
    public static final Unit m26445u5(CredentialsSuccessChangeFragment credentialsSuccessChangeFragment) {
        credentialsSuccessChangeFragment.m26450q5().m26456S();
        return Unit.INSTANCE;
    }

    /* renamed from: w5 */
    public static final C2169q0.b m26446w5(CredentialsSuccessChangeFragment credentialsSuccessChangeFragment) {
        Object obj = credentialsSuccessChangeFragment.m26449p5().get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (C2169q0.b) obj;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m26443r5();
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
        ((C22776d) new C2169q0(this).m10405a(C22776d.class)).m72431R().mo72424a(this);
    }

    /* renamed from: n5 */
    public final C22527i m26447n5() {
        return (C22527i) this.binding.getValue(this, f21875G0[0]);
    }

    /* renamed from: o5 */
    public final CredentialsSuccessChangeConfig m26448o5() {
        return (CredentialsSuccessChangeConfig) this.credentialsSuccessChangeConfig.getValue();
    }

    /* renamed from: p5 */
    public final InterfaceC14459a m26449p5() {
        InterfaceC14459a interfaceC14459a = this.credentialsSuccessChangeViewModelFactory;
        if (interfaceC14459a != null) {
            return interfaceC14459a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("credentialsSuccessChangeViewModelFactory");
        return null;
    }

    /* renamed from: q5 */
    public final C6924f m26450q5() {
        return (C6924f) this.viewModel.getValue();
    }

    /* renamed from: t5 */
    public final void m26451t5() {
        m26447n5().f66969d.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialsSuccessChangeFragment.m26445u5(this.f21885a);
            }
        });
    }

    /* renamed from: v5 */
    public final void m26452v5() {
        String credentialsSuccessChangeSubtitle;
        TextView textView = m26447n5().f66973h;
        CredentialsSuccessChangeConfig credentialsSuccessChangeConfigM26448o5 = m26448o5();
        textView.setText(credentialsSuccessChangeConfigM26448o5 != null ? credentialsSuccessChangeConfigM26448o5.getCredentialsSuccessChangeTitle() : null);
        TextView textView2 = m26447n5().f66971f;
        CredentialsSuccessChangeConfig credentialsSuccessChangeConfigM26448o52 = m26448o5();
        if (credentialsSuccessChangeConfigM26448o52 == null || (credentialsSuccessChangeSubtitle = credentialsSuccessChangeConfigM26448o52.getCredentialsSuccessChangeSubtitle()) == null) {
            credentialsSuccessChangeSubtitle = "";
        }
        textView2.setText(credentialsSuccessChangeSubtitle);
        CredentialsSuccessChangeConfig credentialsSuccessChangeConfigM26448o53 = m26448o5();
        String credentialsSuccessChangeSubtitle2 = credentialsSuccessChangeConfigM26448o53 != null ? credentialsSuccessChangeConfigM26448o53.getCredentialsSuccessChangeSubtitle() : null;
        if (credentialsSuccessChangeSubtitle2 == null || credentialsSuccessChangeSubtitle2.length() == 0) {
            textView2.setVisibility(8);
        }
    }
}
