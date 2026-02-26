package com.aliexpress.aer.core.navigation.presenter.impl;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC0472t;
import androidx.view.DialogC0446j;
import androidx.view.OnBackPressedDispatcher;
import com.aliexpress.aer.core.navigation.AbstractC5127b;
import com.aliexpress.aer.core.navigation.AbstractC5128c;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.google.android.material.bottomsheet.C10826b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p364kf.C17759a;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/core/navigation/presenter/impl/h;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/aliexpress/aer/core/navigation/presenter/j;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "V4", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "K0", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetDialogNavigationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetDialogNavigationFragment.kt\ncom/aliexpress/aer/core/navigation/presenter/impl/BottomSheetDialogNavigationFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n*L\n1#1,38:1\n18#2,8:39\n*S KotlinDebug\n*F\n+ 1 BottomSheetDialogNavigationFragment.kt\ncom/aliexpress/aer/core/navigation/presenter/impl/BottomSheetDialogNavigationFragment\n*L\n16#1:39,8\n*E\n"})
/* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.h */
/* loaded from: classes.dex */
public class C5163h extends C10826b implements InterfaceC5175j {

    /* renamed from: K0, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.h$a */
    /* loaded from: classes4.dex */
    public static final class a extends AbstractC0472t {
        public a() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            C5163h.this.mo20627C0().mo20995d();
        }
    }

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.h$b */
    /* loaded from: classes4.dex */
    public static final class b implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f17965a;

        /* renamed from: b */
        public final /* synthetic */ int f17966b;

        /* renamed from: c */
        public final /* synthetic */ C5163h f17967c;

        public b(Fragment fragment, int i11, C5163h c5163h) {
            this.f17965a = fragment;
            this.f17966b = i11;
            this.f17967c = c5163h;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            InterfaceC5141d.a aVar = InterfaceC5141d.f17912a;
            Fragment fragment = this.f17965a;
            FragmentManager fragmentManagerM9591i2 = this.f17967c.m9591i2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
            return PresenterExtensionsKt.m20978d(aVar, fragment, fragmentManagerM9591i2, this.f17966b);
        }
    }

    public C5163h() {
        super(AbstractC5128c.f17902b);
        this.presenter = LazyKt.lazy(new b(this, AbstractC5127b.f17900b, this));
    }

    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    @Override // com.google.android.material.bottomsheet.C10826b, androidx.appcompat.app.C0527n, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle savedInstanceState) {
        Object objM74317constructorimpl;
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0;
        Dialog dialogMo74V4 = super.mo74V4(savedInstanceState);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(Boolean.valueOf(C17759a.m57808F0()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = bool;
        }
        if (((Boolean) objM74317constructorimpl).booleanValue()) {
            DialogC0446j dialogC0446j = dialogMo74V4 instanceof DialogC0446j ? (DialogC0446j) dialogMo74V4 : null;
            if (dialogC0446j != null && (onBackPressedDispatcherMo1132N0 = dialogC0446j.mo1132N0()) != null) {
                onBackPressedDispatcherMo1132N0.m1171h(new a());
            }
        }
        Intrinsics.checkNotNullExpressionValue(dialogMo74V4, "also(...)");
        return dialogMo74V4;
    }
}
