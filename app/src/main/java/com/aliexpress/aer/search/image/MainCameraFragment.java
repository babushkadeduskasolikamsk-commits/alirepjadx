package com.aliexpress.aer.search.image;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.camera.core.AbstractC0986h1;
import androidx.camera.core.C0983g1;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2178v;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.search.image.gallery.GalleryFragment;
import com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.load.resource.bitmap.C8408k;
import com.bumptech.glide.load.resource.bitmap.C8410m;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.File;
import java.util.List;
import java.util.Map;
import kn.C17803c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import mn.AbstractC19198a;
import org.jetbrains.annotations.NotNull;
import p197ev.C14299c;
import p350k0.C17621d;
import p350k0.C17623f;
import p364kf.C17759a;
import p396ln.InterfaceC18960a;
import p525qn.AbstractC20506j;
import p525qn.C20501e;
import p525qn.C20503g;
import p525qn.C20505i;
import p649uj.AbstractC22253e;
import pn.C20252a;
import pn.C20254c;
import pn.C20255d;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;

@Metadata(m57990d1 = {"\u0000\u00ad\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001a\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001pB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J#\u0010!\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0003¢\u0006\u0004\b$\u0010\u0004J\u001f\u0010(\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0012H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0004R\u001a\u00100\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00105\u001a\u00020\u00128\u0014X\u0094\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b7\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010>\u001a\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR.\u0010X\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0012 U*\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010T0T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010[\u001a\u0010\u0012\f\u0012\n U*\u0004\u0018\u00010Y0Y0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010WR&\u0010`\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\u001a0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R!\u0010f\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\bb\u0010>\u0012\u0004\be\u0010\u0004\u001a\u0004\bc\u0010dR\u001a\u0010j\u001a\b\u0012\u0002\b\u0003\u0018\u00010g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0016\u0010n\u001a\u0004\u0018\u00010k8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006q"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/MainCameraFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lln/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "E3", "Q1", "u1", "", "path", "g1", "(Ljava/lang/String;)V", "R1", "v3", "t3", "h6", "", "isVisible", "i6", "(Z)V", "R5", "Q5", "isCameraPermission", "l6", "(ZZ)V", "P5", "j6", "Landroid/net/Uri;", "uri", "searchTrigger", "Z5", "(Landroid/net/Uri;Ljava/lang/String;)V", "n6", "Lcom/aliexpress/aer/core/analytics/h;", "A0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "B0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lkn/c;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "J5", "()Lkn/c;", "binding", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "D0", "Lkotlin/Lazy;", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/e;", "E0", "O5", "()Lsg/e;", "navigator", "Lpn/d;", "F0", "Lpn/d;", "qrResultHandler", "Lqn/e;", "G0", "M5", "()Lqn/e;", "cameraController", "Lqn/i;", "H0", "Lqn/i;", "permissionsUtils", "Landroidx/activity/result/d;", "", "kotlin.jvm.PlatformType", "I0", "Landroidx/activity/result/d;", "permissionRequestResultLauncher", "Landroidx/activity/result/f;", "J0", "pickMediaResultLauncher", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "K0", "Lkotlin/jvm/functions/Function2;", "onTouchListener", "com/aliexpress/aer/search/image/MainCameraFragment$c", "L0", "L5", "()Lcom/aliexpress/aer/search/image/MainCameraFragment$c;", "getBottomSheetCallback$annotations", "bottomSheetCallback", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "K5", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Lcom/aliexpress/aer/search/image/gallery/GalleryFragment;", "N5", "()Lcom/aliexpress/aer/search/image/gallery/GalleryFragment;", "galleryFragment", "M0", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMainCameraFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainCameraFragment.kt\ncom/aliexpress/aer/search/image/MainCameraFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 6 Uri.kt\nandroidx/core/net/UriKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,386:1\n68#2,3:387\n15#3,11:390\n260#4:401\n262#4,2:402\n262#4,2:404\n262#4,2:406\n262#4,2:420\n262#4,2:424\n262#4,2:426\n28#5,12:408\n29#6:422\n29#6,8:428\n1#7:423\n*S KotlinDebug\n*F\n+ 1 MainCameraFragment.kt\ncom/aliexpress/aer/search/image/MainCameraFragment\n*L\n63#1:387,3\n65#1:390,11\n185#1:401\n207#1:402,2\n208#1:404,2\n209#1:406,2\n269#1:420,2\n320#1:424,2\n348#1:426,2\n262#1:408,12\n279#1:422\n352#1:428,8\n*E\n"})
/* loaded from: classes4.dex */
public final class MainCameraFragment extends AbstractC4774e implements InterfaceC18960a {

    /* renamed from: A0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: B0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: F0, reason: from kotlin metadata */
    public final C20255d qrResultHandler;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy cameraController;

    /* renamed from: H0, reason: from kotlin metadata */
    public C20505i permissionsUtils;

    /* renamed from: I0, reason: from kotlin metadata */
    public final AbstractC0467d permissionRequestResultLauncher;

    /* renamed from: J0, reason: from kotlin metadata */
    public final AbstractC0467d pickMediaResultLauncher;

    /* renamed from: K0, reason: from kotlin metadata */
    public final Function2 onTouchListener;

    /* renamed from: L0, reason: from kotlin metadata */
    public final Lazy bottomSheetCallback;

    /* renamed from: N0 */
    public static final /* synthetic */ KProperty[] f23051N0 = {Reflection.property1(new PropertyReference1Impl(MainCameraFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/search/image/databinding/MainCameraFragmentBinding;", 0))};

    /* renamed from: M0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.search.image.MainCameraFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MainCameraFragment m28195a() {
            return new MainCameraFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.MainCameraFragment$b */
    public static final class C7395b extends C4777h {
        public C7395b() {
            super("SearchCamera");
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.MainCameraFragment$c */
    public static final class C7396c extends AbstractC19198a {
        public C7396c() {
        }

        @Override // mn.AbstractC19198a, com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View bottomSheet, int i11) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            super.mo28196c(bottomSheet, i11);
            C20503g c20503g = C20503g.f60286a;
            Context contextM9619r4 = MainCameraFragment.this.m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            if (C20503g.m65525c(c20503g, contextM9619r4, 0, 2, null).size() > 3) {
                if (i11 == 3) {
                    GalleryFragment galleryFragmentM28181N5 = MainCameraFragment.this.m28181N5();
                    if (galleryFragmentM28181N5 != null) {
                        galleryFragmentM28181N5.m28243t5();
                        return;
                    }
                    return;
                }
                GalleryFragment galleryFragmentM28181N52 = MainCameraFragment.this.m28181N5();
                if (galleryFragmentM28181N52 != null) {
                    galleryFragmentM28181N52.m28242s5();
                }
            }
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.MainCameraFragment$d */
    public static final class C7397d implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f23065a;

        /* renamed from: b */
        public final /* synthetic */ int f23066b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f23067c;

        public C7397d(Fragment fragment, int i11, Fragment fragment2) {
            this.f23065a = fragment;
            this.f23066b = i11;
            this.f23067c = fragment2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20978d(InterfaceC5141d.f17912a, this.f23065a, this.f23067c.m9502A2(), this.f23066b);
        }
    }

    public MainCameraFragment() {
        super(AbstractC7414f0.f23135e);
        this.analytics = new C7395b();
        this.localTrackerPageName = getAnalytics().m19967x();
        this.binding = AbstractC3468e.m15365a(this, new Function1<MainCameraFragment, C17803c>() { // from class: com.aliexpress.aer.search.image.MainCameraFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C17803c invoke(@NotNull MainCameraFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C17803c.m57978a(fragment.m9628u4());
            }
        });
        this.presenter = LazyKt.lazy(new C7397d(this, 0, this));
        this.navigator = AbstractC21542i.m69149b(new Function0() { // from class: com.aliexpress.aer.search.image.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainCameraFragment.m28151a6(this.f23215a);
            }
        });
        this.qrResultHandler = new C20255d();
        this.cameraController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainCameraFragment.m28141I5(this.f23077a);
            }
        });
        AbstractC0467d abstractC0467dMo1131M0 = mo1131M0(new C17623f(), new InterfaceC0464a() { // from class: com.aliexpress.aer.search.image.b0
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                MainCameraFragment.m28153c6(this.f23079a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.permissionRequestResultLauncher = abstractC0467dMo1131M0;
        AbstractC0467d abstractC0467dMo1131M02 = mo1131M0(new C17621d(0, 1, null), new InterfaceC0464a() { // from class: com.aliexpress.aer.search.image.c0
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                MainCameraFragment.m28157g6(this.f23080a, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M02, "registerForActivityResult(...)");
        this.pickMediaResultLauncher = abstractC0467dMo1131M02;
        this.onTouchListener = new Function2() { // from class: com.aliexpress.aer.search.image.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(MainCameraFragment.m28152b6(this.f23158a, (View) obj, (MotionEvent) obj2));
            }
        };
        this.bottomSheetCallback = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainCameraFragment.m28140H5(this.f23159a);
            }
        });
    }

    /* renamed from: C0 */
    private final InterfaceC5141d m28134C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* renamed from: H5 */
    public static final C7396c m28140H5(MainCameraFragment mainCameraFragment) {
        return mainCameraFragment.new C7396c();
    }

    /* renamed from: I5 */
    public static final C20501e m28141I5(MainCameraFragment mainCameraFragment) {
        Context contextM9619r4 = mainCameraFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        return new C20501e(contextM9619r4, mainCameraFragment.qrResultHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public final BottomSheetBehavior m28142K5() {
        ViewGroup.LayoutParams layoutParams = m28178J5().f53135d.getLayoutParams();
        CoordinatorLayout.C1502e c1502e = layoutParams instanceof CoordinatorLayout.C1502e ? (CoordinatorLayout.C1502e) layoutParams : null;
        if (c1502e == null) {
            return null;
        }
        CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = c1502e.m6560f();
        if (abstractC1500cM6560f instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC1500cM6560f;
        }
        return null;
    }

    /* renamed from: O5 */
    private final InterfaceC21538e m28143O5() {
        return (InterfaceC21538e) this.navigator.getValue();
    }

    /* renamed from: S5 */
    public static final void m28144S5(MainCameraFragment mainCameraFragment, View view) {
        mainCameraFragment.m9613p4().mo1132N0().m1175l();
    }

    /* renamed from: T5 */
    public static final void m28145T5(MainCameraFragment mainCameraFragment, View view) {
        mainCameraFragment.m9613p4().mo1132N0().m1175l();
    }

    /* renamed from: U5 */
    public static final void m28146U5(MainCameraFragment mainCameraFragment, View view) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", mainCameraFragment.m9619r4().getPackageName(), null));
        mainCameraFragment.mo9525H4(intent);
    }

    /* renamed from: V5 */
    public static final void m28147V5(MainCameraFragment mainCameraFragment, View view) {
        mainCameraFragment.getAnalytics().mo19494G(false);
        InterfaceC2178v interfaceC2178vM9551T2 = mainCameraFragment.m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new MainCameraFragment$initListener$1$4$1(mainCameraFragment, null), 3, null);
    }

    /* renamed from: W5 */
    public static final void m28148W5(final MainCameraFragment mainCameraFragment, View view) {
        mainCameraFragment.m28180M5().m65521l(new Function1() { // from class: com.aliexpress.aer.search.image.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainCameraFragment.m28149X5(this.f23208a, (Uri) obj);
            }
        });
    }

    /* renamed from: X5 */
    public static final Unit m28149X5(MainCameraFragment mainCameraFragment, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        mainCameraFragment.m28187Z5(uri, "cameraScreen-image");
        return Unit.INSTANCE;
    }

    /* renamed from: Y5 */
    public static final void m28150Y5(MainCameraFragment mainCameraFragment, View view) {
        if (mainCameraFragment.m28180M5().m65515e()) {
            mainCameraFragment.m28180M5().m65517g(true);
        } else {
            mainCameraFragment.m28180M5().m65518h(true);
        }
        mainCameraFragment.m28193n6();
    }

    /* renamed from: a6 */
    public static final InterfaceC5141d m28151a6(MainCameraFragment mainCameraFragment) {
        return mainCameraFragment.m28134C0();
    }

    /* renamed from: b6 */
    public static final boolean m28152b6(MainCameraFragment mainCameraFragment, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            AbstractC0986h1 meteringPointFactory = mainCameraFragment.m28178J5().f53136e.getMeteringPointFactory();
            Intrinsics.checkNotNullExpressionValue(meteringPointFactory, "getMeteringPointFactory(...)");
            C0983g1 c0983g1M3864b = meteringPointFactory.m3864b(motionEvent.getX(), motionEvent.getY());
            Intrinsics.checkNotNullExpressionValue(c0983g1M3864b, "createPoint(...)");
            FocusMeteringAction focusMeteringActionM3530b = new FocusMeteringAction.C0931a(c0983g1M3864b).m3530b();
            Intrinsics.checkNotNullExpressionValue(focusMeteringActionM3530b, "build(...)");
            mainCameraFragment.m28180M5().m65520k(focusMeteringActionM3530b);
        }
        return true;
    }

    /* renamed from: c6 */
    public static final void m28153c6(final MainCameraFragment mainCameraFragment, Map map) {
        Intrinsics.checkNotNull(map);
        if (map.isEmpty()) {
            return;
        }
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.search.image.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainCameraFragment.m28154d6(this.f23161a);
            }
        };
        Function0 function02 = new Function0() { // from class: com.aliexpress.aer.search.image.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainCameraFragment.m28155e6(this.f23162a);
            }
        };
        Function2 function2 = new Function2() { // from class: com.aliexpress.aer.search.image.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MainCameraFragment.m28156f6(this.f23207a, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
        };
        C20505i c20505i = mainCameraFragment.permissionsUtils;
        if (c20505i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i = null;
        }
        c20505i.m65536d(map, function0, function02, function2);
    }

    /* renamed from: d6 */
    public static final Unit m28154d6(MainCameraFragment mainCameraFragment) {
        mainCameraFragment.m28191j6();
        return Unit.INSTANCE;
    }

    /* renamed from: e6 */
    public static final Unit m28155e6(MainCameraFragment mainCameraFragment) {
        mainCameraFragment.m28182P5();
        mainCameraFragment.m28184Q5();
        return Unit.INSTANCE;
    }

    /* renamed from: f6 */
    public static final Unit m28156f6(MainCameraFragment mainCameraFragment, boolean z11, boolean z12) {
        mainCameraFragment.m28192l6(true, z11);
        return Unit.INSTANCE;
    }

    /* renamed from: g6 */
    public static final void m28157g6(MainCameraFragment mainCameraFragment, List list) {
        GalleryFragment galleryFragmentM28181N5;
        List list2 = list;
        if (list2 == null || list2.isEmpty() || (galleryFragmentM28181N5 = mainCameraFragment.m28181N5()) == null) {
            return;
        }
        galleryFragmentM28181N5.m28237C5();
    }

    /* renamed from: k6 */
    public static final boolean m28161k6(Function2 function2, View view, MotionEvent motionEvent) {
        return ((Boolean) function2.invoke(view, motionEvent)).booleanValue();
    }

    /* renamed from: m6 */
    public static /* synthetic */ void m28164m6(MainCameraFragment mainCameraFragment, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        mainCameraFragment.m28192l6(z11, z12);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        m28180M5().m65522m();
        super.mo9515E3();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        getAnalytics().mo19494G(true);
        super.mo9527I3();
        C20505i c20505i = this.permissionsUtils;
        if (c20505i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i = null;
        }
        if (c20505i.m65543k()) {
            return;
        }
        ConstraintLayout root = m28178J5().f53139h.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (root.getVisibility() == 0) {
            return;
        }
        C20505i c20505i2 = this.permissionsUtils;
        if (c20505i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i2 = null;
        }
        if (c20505i2.m65544l()) {
            m28164m6(this, false, false, 2, null);
            m28191j6();
            m28184Q5();
            return;
        }
        C20505i c20505i3 = this.permissionsUtils;
        if (c20505i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i3 = null;
        }
        if (c20505i3.m65539g()) {
            m28164m6(this, false, false, 2, null);
            m28191j6();
            return;
        }
        C20505i c20505i4 = this.permissionsUtils;
        if (c20505i4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i4 = null;
        }
        if (c20505i4.m65538f()) {
            m28192l6(true, true);
            return;
        }
        C20505i c20505i5 = this.permissionsUtils;
        if (c20505i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i5 = null;
        }
        C20505i.m65534n(c20505i5, new String[]{"android.permission.CAMERA"}, null, 2, null);
    }

    /* renamed from: J5 */
    public final C17803c m28178J5() {
        return (C17803c) this.binding.getValue(this, f23051N0[0]);
    }

    /* renamed from: L5 */
    public final C7396c m28179L5() {
        return (C7396c) this.bottomSheetCallback.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m28186R5();
        BottomSheetBehavior bottomSheetBehaviorM28142K5 = m28142K5();
        if (bottomSheetBehaviorM28142K5 != null) {
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            bottomSheetBehaviorM28142K5.m38173S0(AbstractC20506j.m65549a(contextM9619r4) - AbstractC22253e.m70898d(24));
        }
        BottomSheetBehavior bottomSheetBehaviorM28142K52 = m28142K5();
        if (bottomSheetBehaviorM28142K52 != null) {
            bottomSheetBehaviorM28142K52.m38184c0(m28179L5());
        }
        C20505i c20505i = this.permissionsUtils;
        if (c20505i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i = null;
        }
        if (c20505i.m65544l()) {
            m28182P5();
            m28184Q5();
        }
    }

    /* renamed from: M5 */
    public final C20501e m28180M5() {
        return (C20501e) this.cameraController.getValue();
    }

    /* renamed from: N5 */
    public final GalleryFragment m28181N5() {
        Fragment fragmentM9792q0 = m9591i2().m9792q0("gallery");
        if (fragmentM9792q0 instanceof GalleryFragment) {
            return (GalleryFragment) fragmentM9792q0;
        }
        return null;
    }

    /* renamed from: P5 */
    public final void m28182P5() {
        Uri uri;
        C20503g c20503g = C20503g.f60286a;
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        String str = (String) CollectionsKt.firstOrNull(c20503g.m65527b(contextM9619r4, 1));
        if (str == null || (uri = Uri.parse(str)) == null) {
            return;
        }
        ComponentCallbacks2C8308j componentCallbacks2C8308jM31211w = ComponentCallbacks2C8299c.m31211w(m9619r4());
        String path = uri.getPath();
        ((C8307i) componentCallbacks2C8308jM31211w.mo31326u(path != null ? new File(path) : null).mo31895u0(new C14299c(new C8408k(), new C8410m()))).m31290N0(m28178J5().f53140i);
    }

    @Override // p396ln.InterfaceC18960a
    /* renamed from: Q1 */
    public void mo28183Q1() {
        View viewUnderImagesGrid = m28178J5().f53142k;
        Intrinsics.checkNotNullExpressionValue(viewUnderImagesGrid, "viewUnderImagesGrid");
        viewUnderImagesGrid.setVisibility(0);
        m28182P5();
        m28193n6();
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new MainCameraFragment$onGalleryLoaded$1(this, null), 3, null);
    }

    /* renamed from: Q5 */
    public final void m28184Q5() {
        if (m28181N5() == null) {
            C20503g c20503g = C20503g.f60286a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            if (c20503g.m65530f(contextM9619r4)) {
                FragmentManager fragmentManagerM9591i2 = m9591i2();
                Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
                AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9591i2.m9794r();
                abstractC2075o0M9794r.m10028u(true);
                abstractC2075o0M9794r.m10025q(AbstractC7412e0.f23106c, GalleryFragment.INSTANCE.m28245a(), "gallery");
                abstractC2075o0M9794r.mo9919h();
            }
        }
    }

    @Override // p396ln.InterfaceC18960a
    /* renamed from: R1 */
    public void mo28185R1() {
        BottomSheetBehavior bottomSheetBehaviorM28142K5 = m28142K5();
        if (bottomSheetBehaviorM28142K5 != null) {
            bottomSheetBehaviorM28142K5.m38180Z0(4);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    /* renamed from: R5 */
    public final void m28186R5() {
        C17803c c17803cM28178J5 = m28178J5();
        c17803cM28178J5.f53134c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainCameraFragment.m28144S5(this.f23153a, view);
            }
        });
        c17803cM28178J5.f53139h.f53145c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainCameraFragment.m28145T5(this.f23209a, view);
            }
        });
        c17803cM28178J5.f53139h.f53146d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainCameraFragment.m28146U5(this.f23210a, view);
            }
        });
        c17803cM28178J5.f53140i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainCameraFragment.m28147V5(this.f23211a, view);
            }
        });
        c17803cM28178J5.f53137f.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainCameraFragment.m28148W5(this.f23213a, view);
            }
        });
        c17803cM28178J5.f53141j.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainCameraFragment.m28150Y5(this.f23214a, view);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4, reason: from getter */
    public String getLocalTrackerPageName() {
        return this.localTrackerPageName;
    }

    /* renamed from: Z5 */
    public final void m28187Z5(Uri uri, String searchTrigger) {
        Context contextM9594j2 = m9594j2();
        if (contextM9594j2 != null) {
            getAnalytics().mo19494G(true);
            if (C17759a.m57808F0()) {
                InterfaceC21538e.b.m69139c(m28143O5(), "https://m.aliexpress.com/aer/search/imageResult.html", MapsKt.mapOf(TuplesKt.m57998to("imageurl", uri), TuplesKt.m57998to("searchTrigger", searchTrigger)), null, 4, null);
            } else {
                mo9525H4(SearchByPhotoResultsActivity.INSTANCE.m28293a(contextM9594j2, uri, searchTrigger));
            }
        }
    }

    @Override // p396ln.InterfaceC18960a
    /* renamed from: g1 */
    public void mo28188g1(String path) {
        Uri uriFromFile;
        Intrinsics.checkNotNullParameter(path, "path");
        String path2 = Uri.parse(path).getPath();
        if (path2 == null || (uriFromFile = Uri.fromFile(new File(path2))) == null) {
            return;
        }
        m28187Z5(uriFromFile, "cameraScreen-imageGallery");
    }

    /* renamed from: h6 */
    public final void m28189h6() {
        C20503g c20503g = C20503g.f60286a;
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        if (c20503g.m65530f(contextM9619r4)) {
            Intrinsics.checkNotNullExpressionValue(m9619r4(), "requireContext(...)");
            float f11 = -((AbstractC20506j.m65550b(r0) / 3) + 100);
            C17803c c17803cM28178J5 = m28178J5();
            c17803cM28178J5.f53137f.setTranslationY(f11);
            c17803cM28178J5.f53140i.setTranslationY(f11);
            c17803cM28178J5.f53141j.setTranslationY(f11);
        }
    }

    /* renamed from: i6 */
    public final void m28190i6(boolean isVisible) {
        C17803c c17803cM28178J5 = m28178J5();
        ImageView photosearchGotoAlbum = c17803cM28178J5.f53140i;
        Intrinsics.checkNotNullExpressionValue(photosearchGotoAlbum, "photosearchGotoAlbum");
        photosearchGotoAlbum.setVisibility(isVisible ? 0 : 8);
        ImageView captureButton = c17803cM28178J5.f53137f;
        Intrinsics.checkNotNullExpressionValue(captureButton, "captureButton");
        captureButton.setVisibility(isVisible ? 0 : 8);
        ImageView photosearchSwitchFlashMode = c17803cM28178J5.f53141j;
        Intrinsics.checkNotNullExpressionValue(photosearchSwitchFlashMode, "photosearchSwitchFlashMode");
        photosearchSwitchFlashMode.setVisibility(isVisible ? 0 : 8);
    }

    /* renamed from: j6 */
    public final void m28191j6() {
        getAnalytics().mo19494G(true);
        m28190i6(true);
        PreviewView previewView = m28178J5().f53136e;
        final Function2 function2 = this.onTouchListener;
        previewView.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.search.image.p
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MainCameraFragment.m28161k6(function2, view, motionEvent);
            }
        });
        C20501e c20501eM28180M5 = m28180M5();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        c20501eM28180M5.m65519i(interfaceC2178vM9551T2);
        m28193n6();
        m28178J5().f53136e.setController(m28180M5().m65514d());
    }

    /* renamed from: l6 */
    public final void m28192l6(boolean isVisible, boolean isCameraPermission) {
        ConstraintLayout root = m28178J5().f53139h.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(isVisible ? 0 : 8);
        m28178J5().f53139h.f53148f.setText(isCameraPermission ? m9539N2(AbstractC7416g0.f23140a) : m9539N2(AbstractC7416g0.f23141b));
    }

    /* renamed from: n6 */
    public final void m28193n6() {
        GalleryFragment galleryFragmentM28181N5 = m28181N5();
        if (galleryFragmentM28181N5 != null ? Intrinsics.areEqual(galleryFragmentM28181N5.m28241q5(), Boolean.TRUE) : false) {
            if (m28180M5().m65515e()) {
                m28178J5().f53141j.setImageResource(AbstractC7410d0.f23097d);
                return;
            } else {
                m28178J5().f53141j.setImageResource(AbstractC7410d0.f23095b);
                return;
            }
        }
        if (m28180M5().m65515e()) {
            m28178J5().f53141j.setImageResource(AbstractC7410d0.f23096c);
        } else {
            m28178J5().f53141j.setImageResource(AbstractC7410d0.f23094a);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        this.qrResultHandler.m64819a(new C20252a());
        this.qrResultHandler.m64819a(new C20254c());
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        this.permissionsUtils = new C20505i(contextM9619r4, getAnalytics(), this.permissionRequestResultLauncher);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        super.mo9624t3();
        this.qrResultHandler.m64820b();
    }

    @Override // p396ln.InterfaceC18960a
    /* renamed from: u1 */
    public void mo28194u1() {
        FragmentContainerView bottomSheetView = m28178J5().f53135d;
        Intrinsics.checkNotNullExpressionValue(bottomSheetView, "bottomSheetView");
        bottomSheetView.setVisibility(8);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        m28180M5().m65516f();
        m28178J5().f53136e.setOnTouchListener(null);
        BottomSheetBehavior bottomSheetBehaviorM28142K5 = m28142K5();
        if (bottomSheetBehaviorM28142K5 != null) {
            bottomSheetBehaviorM28142K5.m38161F0(m28179L5());
        }
        super.mo792v3();
    }
}
