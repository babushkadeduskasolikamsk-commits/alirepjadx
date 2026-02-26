package com.aliexpress.aer.inappupdate.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.inappupdate.AbstractC5573f;
import com.aliexpress.aer.inappupdate.AbstractC5574g;
import com.aliexpress.aer.inappupdate.data.Update;
import com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel;
import com.google.android.play.core.appupdate.AbstractC11128c;
import com.google.android.play.core.appupdate.InterfaceC11126b;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20859d;
import pe.C20168e;
import pe.C20171h;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010!\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/inappupdate/dialog/AppForceUpdateFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "X4", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "t3", "Lcom/google/android/play/core/appupdate/b;", "t0", "Lkotlin/Lazy;", "U4", "()Lcom/google/android/play/core/appupdate/b;", "appUpdateManager", "Lcom/aliexpress/aer/inappupdate/dialog/AppUpdateDialogViewModel;", "u0", "W4", "()Lcom/aliexpress/aer/inappupdate/dialog/AppUpdateDialogViewModel;", "viewModel", "v0", "V4", "()Landroid/view/View;", "forceUpdateContainer", "w0", "a", "module-inapp-update_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAppForceUpdateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppForceUpdateFragment.kt\ncom/aliexpress/aer/inappupdate/dialog/AppForceUpdateFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,85:1\n106#2,15:86\n*S KotlinDebug\n*F\n+ 1 AppForceUpdateFragment.kt\ncom/aliexpress/aer/inappupdate/dialog/AppForceUpdateFragment\n*L\n20#1:86,15\n*E\n"})
/* loaded from: classes4.dex */
public final class AppForceUpdateFragment extends Fragment {

    /* renamed from: x0 */
    public static final Map f18989x0 = MapsKt.mapOf(TuplesKt.m57998to("type", AgooConstants.MESSAGE_POPUP), TuplesKt.m57998to("typeView", "fullscreen"), TuplesKt.m57998to("pageArea", "hard_update"));

    /* renamed from: t0, reason: from kotlin metadata */
    public final Lazy appUpdateManager = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.inappupdate.dialog.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppForceUpdateFragment.m22369S4(this.f19009a);
        }
    });

    /* renamed from: u0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: v0, reason: from kotlin metadata */
    public final Lazy forceUpdateContainer;

    public AppForceUpdateFragment() {
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.inappupdate.dialog.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppForceUpdateFragment.m22375Z4(this.f19010a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(AppUpdateDialogViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment$special$$inlined$viewModels$default$4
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
        this.forceUpdateContainer = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.inappupdate.dialog.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppForceUpdateFragment.m22370T4(this.f19011a);
            }
        });
    }

    /* renamed from: S4 */
    public static final InterfaceC11126b m22369S4(AppForceUpdateFragment appForceUpdateFragment) {
        return AbstractC11128c.m40393a(appForceUpdateFragment.m9619r4());
    }

    /* renamed from: T4 */
    public static final View m22370T4(AppForceUpdateFragment appForceUpdateFragment) {
        View rootView;
        View viewM9549S2 = appForceUpdateFragment.m9549S2();
        if (viewM9549S2 == null || (rootView = viewM9549S2.getRootView()) == null) {
            return null;
        }
        return rootView.findViewById(AbstractC20859d.f61748d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U4 */
    public final InterfaceC11126b m22371U4() {
        return (InterfaceC11126b) this.appUpdateManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W4 */
    public final AppUpdateDialogViewModel m22372W4() {
        return (AppUpdateDialogViewModel) this.viewModel.getValue();
    }

    /* renamed from: X4 */
    private final void m22373X4() {
        m9628u4().findViewById(AbstractC5573f.f19026b).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.inappupdate.dialog.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppForceUpdateFragment.m22374Y4(this.f19012a, view);
            }
        });
    }

    /* renamed from: Y4 */
    public static final void m22374Y4(AppForceUpdateFragment appForceUpdateFragment, View view) {
        AbstractC4737k.m19789b(new C20168e("click_update", (C20171h) null, (Map) null, f18989x0, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        appForceUpdateFragment.m22372W4().m22403W();
    }

    /* renamed from: Z4 */
    public static final C2169q0.b m22375Z4(AppForceUpdateFragment appForceUpdateFragment) {
        Update update = Update.FORCE;
        Context contextM9619r4 = appForceUpdateFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        return new AppUpdateDialogViewModel.C5558a(update, contextM9619r4, appForceUpdateFragment.m22371U4());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        View viewM22376V4 = m22376V4();
        if (viewM22376V4 != null) {
            viewM22376V4.setVisibility(0);
        }
        m22373X4();
        AbstractC2180w.m10425a(this).m10267d(new AppForceUpdateFragment$onViewCreated$1(this, null));
        AbstractC4737k.m19789b(new C20168e("view_update", (C20171h) null, (Map) null, f18989x0, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: V4 */
    public final View m22376V4() {
        return (View) this.forceUpdateContainer.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(AbstractC5574g.f19027a, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        View viewM22376V4 = m22376V4();
        if (viewM22376V4 != null) {
            viewM22376V4.setVisibility(8);
        }
        AbstractC4737k.m19789b(new C20168e("click_close_update", (C20171h) null, (Map) null, f18989x0, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        super.mo9624t3();
    }
}
