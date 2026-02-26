package com.aliexpress.aer.inappupdate.dialog;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.AbstractC1586d;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.AbstractC2094x;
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
import com.google.android.material.bottomsheet.C10826b;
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
import p365kj.AbstractC17785i;
import p483p3.AbstractC20042a;
import p598s2.C21374c;
import pe.C20168e;
import pe.C20171h;
import rd0.AbstractC20765e;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)¨\u0006-"}, m57991d2 = {"Lcom/aliexpress/aer/inappupdate/dialog/AppUpdateDialogFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/view/View;", "view", "", "v5", "(Landroid/view/View;)V", "", "U4", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "u5", "x5", "Lcom/aliexpress/aer/inappupdate/dialog/j;", "redirect", "t5", "(Lcom/aliexpress/aer/inappupdate/dialog/j;)V", "Lcom/google/android/play/core/appupdate/b;", "K0", "Lkotlin/Lazy;", "r5", "()Lcom/google/android/play/core/appupdate/b;", "appUpdateManager", "Lcom/aliexpress/aer/inappupdate/dialog/AppUpdateDialogViewModel;", "L0", "s5", "()Lcom/aliexpress/aer/inappupdate/dialog/AppUpdateDialogViewModel;", "viewModel", "M0", "a", "module-inapp-update_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAppUpdateDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppUpdateDialogFragment.kt\ncom/aliexpress/aer/inappupdate/dialog/AppUpdateDialogFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,138:1\n106#2,15:139\n*S KotlinDebug\n*F\n+ 1 AppUpdateDialogFragment.kt\ncom/aliexpress/aer/inappupdate/dialog/AppUpdateDialogFragment\n*L\n31#1:139,15\n*E\n"})
/* loaded from: classes4.dex */
public final class AppUpdateDialogFragment extends C10826b {

    /* renamed from: N0 */
    public static final Map f18995N0 = MapsKt.mapOf(TuplesKt.m57998to("type", AgooConstants.MESSAGE_POPUP), TuplesKt.m57998to("typeView", AgooConstants.MESSAGE_POPUP), TuplesKt.m57998to("pageArea", "soft_update"));

    /* renamed from: K0, reason: from kotlin metadata */
    public final Lazy appUpdateManager = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.inappupdate.dialog.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppUpdateDialogFragment.m22387q5(this.f19015a);
        }
    });

    /* renamed from: L0, reason: from kotlin metadata */
    public final Lazy viewModel;

    public AppUpdateDialogFragment() {
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.inappupdate.dialog.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppUpdateDialogFragment.m22378A5(this.f19016a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(AppUpdateDialogViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment$special$$inlined$viewModels$default$4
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
    }

    /* renamed from: A5 */
    public static final C2169q0.b m22378A5(AppUpdateDialogFragment appUpdateDialogFragment) {
        Update update = Update.SOFT;
        Context contextM9619r4 = appUpdateDialogFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        return new AppUpdateDialogViewModel.C5558a(update, contextM9619r4, appUpdateDialogFragment.m22392r5());
    }

    /* renamed from: q5 */
    public static final InterfaceC11126b m22387q5(AppUpdateDialogFragment appUpdateDialogFragment) {
        return AbstractC11128c.m40393a(appUpdateDialogFragment.m9619r4());
    }

    /* renamed from: v5 */
    private final void m22388v5(View view) {
        ViewCompat.m7230R0(view, new InterfaceC1706u() { // from class: com.aliexpress.aer.inappupdate.dialog.i
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view2, WindowInsetsCompat windowInsetsCompat) {
                return AppUpdateDialogFragment.m22389w5(view2, windowInsetsCompat);
            }
        });
    }

    /* renamed from: w5 */
    public static final WindowInsetsCompat m22389w5(View v11, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v11, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        v11.setPadding(v11.getPaddingLeft(), v11.getPaddingTop(), v11.getPaddingRight(), c21374cM7460f.f63319d);
        return insets;
    }

    /* renamed from: y5 */
    public static final void m22390y5(AppUpdateDialogFragment appUpdateDialogFragment, View view) {
        AbstractC4737k.m19789b(new C20168e("click_update", (C20171h) null, (Map) null, f18995N0, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        appUpdateDialogFragment.m22393s5().m22403W();
    }

    /* renamed from: z5 */
    public static final void m22391z5(AppUpdateDialogFragment appUpdateDialogFragment, View view) {
        appUpdateDialogFragment.mo9955P4();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m22395u5();
        m22388v5(view);
        m22396x5();
        AbstractC2180w.m10425a(this).m10267d(new AppUpdateDialogFragment$onViewCreated$1(this, null));
        AbstractC4737k.m19789b(new C20168e("view_update", (C20171h) null, (Map) null, f18995N0, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: U4 */
    public int mo9960U4() {
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        return AbstractC20765e.m66496e(contextM9619r4) ? AbstractC17785i.f53012m : AbstractC17785i.f53013n;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AbstractC2094x.m10117b(this, "AppUpdateDialogFragmentResult", AbstractC1586d.m7067a());
        AbstractC4737k.m19789b(new C20168e("click_close_update", (C20171h) null, (Map) null, f18995N0, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        super.onDismiss(dialog);
    }

    /* renamed from: r5 */
    public final InterfaceC11126b m22392r5() {
        return (InterfaceC11126b) this.appUpdateManager.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(AbstractC5574g.f19028b, container, false);
    }

    /* renamed from: s5 */
    public final AppUpdateDialogViewModel m22393s5() {
        return (AppUpdateDialogViewModel) this.viewModel.getValue();
    }

    /* renamed from: t5 */
    public final void m22394t5(InterfaceC5570j redirect) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(redirect.mo22405b()));
            intent.setPackage(redirect.mo22404a());
            mo9525H4(intent);
        } catch (ActivityNotFoundException e11) {
            Log.e("Update", "Unable to open Play Store", e11);
        }
    }

    /* renamed from: u5 */
    public final void m22395u5() {
        View viewM9549S2 = m9549S2();
        if (viewM9549S2 != null) {
            Object parent = viewM9549S2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setBackgroundColor(0);
        }
    }

    /* renamed from: x5 */
    public final void m22396x5() {
        View viewFindViewById = m9628u4().findViewById(AbstractC5573f.f19026b);
        View viewFindViewById2 = m9628u4().findViewById(AbstractC5573f.f19025a);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.inappupdate.dialog.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppUpdateDialogFragment.m22390y5(this.f19013a, view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.inappupdate.dialog.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppUpdateDialogFragment.m22391z5(this.f19014a, view);
            }
        });
    }
}
