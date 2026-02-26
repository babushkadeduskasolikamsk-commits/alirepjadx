package com.aliexpress.aer.core.redirect;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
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
import com.aliexpress.aer.core.navigation.NavigationFragment;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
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
import p483p3.AbstractC20042a;
import p647uh.C22245b;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/NetworkRedirectFragment2;", "Lcom/aliexpress/aer/core/navigation/NavigationFragment;", "<init>", "()V", "", "X4", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "W4", "b5", "Lcom/aliexpress/aer/kernel/design/errorviews/a;", "type", "Z4", "(Lcom/aliexpress/aer/kernel/design/errorviews/a;)V", "a5", "Luh/b;", "w0", "Lby/kirich1409/viewbindingdelegate/f;", "U4", "()Luh/b;", "binding", "Lcom/aliexpress/aer/core/redirect/NetworkRedirectViewModel;", "x0", "Lkotlin/Lazy;", "V4", "()Lcom/aliexpress/aer/core/redirect/NetworkRedirectViewModel;", "viewModel", "y0", "NetworkRedirectNotNavigatedException", "a", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNetworkRedirectFragment2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRedirectFragment2.kt\ncom/aliexpress/aer/core/redirect/NetworkRedirectFragment2\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,120:1\n68#2,3:121\n106#3,15:124\n262#4,2:139\n262#4,2:141\n262#4,2:143\n262#4,2:145\n*S KotlinDebug\n*F\n+ 1 NetworkRedirectFragment2.kt\ncom/aliexpress/aer/core/redirect/NetworkRedirectFragment2\n*L\n25#1:121,3\n26#1:124,15\n101#1:139,2\n102#1:141,2\n106#1:143,2\n107#1:145,2\n*E\n"})
/* loaded from: classes4.dex */
public final class NetworkRedirectFragment2 extends NavigationFragment {

    /* renamed from: w0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: x0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: z0 */
    public static final /* synthetic */ KProperty[] f18166z0 = {Reflection.property1(new PropertyReference1Impl(NetworkRedirectFragment2.class, "binding", "getBinding()Lcom/aliexpress/aer/core/redirect/databinding/NetworkRedirectFragmentBinding;", 0))};

    /* renamed from: y0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/NetworkRedirectFragment2$NetworkRedirectNotNavigatedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class NetworkRedirectNotNavigatedException extends Exception {
    }

    /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final NetworkRedirectFragment2 m21405a(Uri uri) {
            NetworkRedirectFragment2 networkRedirectFragment2 = new NetworkRedirectFragment2();
            networkRedirectFragment2.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("uri", uri)));
            return networkRedirectFragment2;
        }

        public Companion() {
        }
    }

    public NetworkRedirectFragment2() {
        super(AbstractC5261p.f18198b);
        this.binding = AbstractC3468e.m15365a(this, new Function1<NetworkRedirectFragment2, C22245b>() { // from class: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22245b invoke(@NotNull NetworkRedirectFragment2 fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22245b.m70886a(fragment.m9628u4());
            }
        });
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function0.invoke();
            }
        });
        final Function0 function02 = null;
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(NetworkRedirectViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function03 = function02;
                if (function03 != null && (abstractC20042a = (AbstractC20042a) function03.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, new Function0<C2169q0.b>() { // from class: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2169q0.b invoke() {
                C2169q0.b bVarMo1136b1;
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return (interfaceC2164o == null || (bVarMo1136b1 = interfaceC2164o.mo1136b1()) == null) ? this.mo1136b1() : bVarMo1136b1;
            }
        });
    }

    /* renamed from: X4 */
    private final void m21397X4() {
        m21399U4().f65965b.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.redirect.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkRedirectFragment2.m21398Y4(this.f18190a, view);
            }
        });
    }

    /* renamed from: Y4 */
    public static final void m21398Y4(NetworkRedirectFragment2 networkRedirectFragment2, View view) {
        networkRedirectFragment2.m21404b5();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m21397X4();
        m21401W4();
    }

    /* renamed from: U4 */
    public final C22245b m21399U4() {
        return (C22245b) this.binding.getValue(this, f18166z0[0]);
    }

    /* renamed from: V4 */
    public final NetworkRedirectViewModel m21400V4() {
        return (NetworkRedirectViewModel) this.viewModel.getValue();
    }

    /* renamed from: W4 */
    public final void m21401W4() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new NetworkRedirectFragment2$listenRedirectState$1(this, null), 3, null);
    }

    /* renamed from: Z4 */
    public final void m21402Z4(AbstractC5593a type) {
        m21399U4().f65965b.setErrorType(type);
        ErrorScreenView errorView = m21399U4().f65965b;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        errorView.setVisibility(0);
        CircularProgressView loader = m21399U4().f65966c;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(8);
    }

    /* renamed from: a5 */
    public final void m21403a5() {
        CircularProgressView loader = m21399U4().f65966c;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(0);
        ErrorScreenView errorView = m21399U4().f65965b;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        errorView.setVisibility(8);
    }

    /* renamed from: b5 */
    public final void m21404b5() {
        Bundle bundleM9588h2 = m9588h2();
        Uri uri = bundleM9588h2 != null ? (Uri) bundleM9588h2.getParcelable("uri") : null;
        if (uri == null) {
            m21402Z4(AbstractC5593a.i.f19131b);
            return;
        }
        NetworkRedirectViewModel networkRedirectViewModelM21400V4 = m21400V4();
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        networkRedirectViewModelM21400V4.m21432o0(string);
    }
}
