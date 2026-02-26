package com.aliexpress.aer.delivery.address.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.aer.delivery.address.domain.model.MoscowLocation;
import com.aliexpress.aer.delivery.address.presentation.model.ConvertersKt;
import com.aliexpress.aer.delivery.address.presentation.model.Notification;
import com.aliexpress.aer.delivery.address.presentation.model.NotificationStyle;
import com.aliexpress.aer.delivery.address.presentation.model.NotificationType;
import com.aliexpress.aer.delivery.address.presentation.model.NotificationVo;
import com.aliexpress.aer.delivery.address.presentation.p075vm.C5443a;
import com.aliexpress.aer.delivery.address.presentation.p075vm.C5452j;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel;
import com.aliexpress.aer.delivery.address.util.AbstractC5483d;
import com.aliexpress.aer.delivery.address.util.AbstractC5486g;
import com.aliexpress.aer.delivery.address.util.RetryWithDelay;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.flowcontrol.FlowControl;
import com.yandex.mapkit.MapKitFactory;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.layers.ObjectEvent;
import com.yandex.mapkit.logo.Alignment;
import com.yandex.mapkit.logo.HorizontalAlignment;
import com.yandex.mapkit.logo.VerticalAlignment;
import com.yandex.mapkit.map.CameraListener;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.map.CameraUpdateReason;
import com.yandex.mapkit.map.Map;
import com.yandex.mapkit.mapview.MapView;
import com.yandex.mapkit.user_location.UserLocationLayer;
import com.yandex.mapkit.user_location.UserLocationObjectListener;
import com.yandex.mapkit.user_location.UserLocationView;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p017aj.C0246g;
import p350k0.C17623f;
import p404m0.AbstractC19008a;
import p483p3.AbstractC20042a;
import p624ti.AbstractC21874a;
import p624ti.AbstractC21875b;
import p624ti.AbstractC21876c;
import p624ti.AbstractC21878e;
import p624ti.AbstractC21879f;
import p818zj.C23423c;
import vi.C22511a;

@Metadata(m57990d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001K\b\u0000\u0018\u0000 h2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u001d\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003R\u001b\u0010*\u001a\u00020%8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R.\u0010D\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020+ A*\n\u0012\u0004\u0012\u00020+\u0018\u00010@0@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020+0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010J\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010'\u001a\u0004\bI\u0010\u0019R\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u001c\u0010c\u001a\b\u0012\u0004\u0012\u00020`0_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010f¨\u0006j"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/view/MapDeliveryAddressFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "b6", "U5", "a6", "k6", "Lkotlin/Function0;", "action", "q6", "(Lkotlin/jvm/functions/Function0;)V", "y6", "x6", "w6", "N5", "g6", "Lcom/aliexpress/aer/delivery/address/presentation/model/Notification;", "notification", "v6", "(Lcom/aliexpress/aer/delivery/address/presentation/model/Notification;)V", "n6", "Lcom/yandex/mapkit/user_location/UserLocationLayer;", "Q5", "()Lcom/yandex/mapkit/user_location/UserLocationLayer;", "t6", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "K3", "L3", "Lcom/aliexpress/aer/core/analytics/h;", "A0", "Lkotlin/Lazy;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "B0", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lcom/aliexpress/aer/delivery/address/presentation/vm/MapDeliveryAddressAnalytics;", "C0", "Lcom/aliexpress/aer/delivery/address/presentation/vm/MapDeliveryAddressAnalytics;", "mapDeliveryAddressAnalytics", "Lcom/aliexpress/aer/delivery/address/presentation/vm/MapDeliveryAddressViewModel;", "D0", "T5", "()Lcom/aliexpress/aer/delivery/address/presentation/vm/MapDeliveryAddressViewModel;", "viewModel", "Lvi/a;", "E0", "Lby/kirich1409/viewbindingdelegate/f;", "R5", "()Lvi/a;", "binding", "Landroidx/activity/result/d;", "", "kotlin.jvm.PlatformType", "F0", "Landroidx/activity/result/d;", "locationPermissionsRequest", "G0", "[Ljava/lang/String;", "locationPermissions", "H0", "S5", "userLocationLayer", "com/aliexpress/aer/delivery/address/presentation/view/MapDeliveryAddressFragment$e", "I0", "Lcom/aliexpress/aer/delivery/address/presentation/view/MapDeliveryAddressFragment$e;", "userLocationObjectListener", "Lcom/yandex/mapkit/map/CameraListener;", "J0", "Lcom/yandex/mapkit/map/CameraListener;", "cameraListener", "Landroid/os/Handler;", "K0", "Landroid/os/Handler;", "mainHandler", "", "L0", "Z", "isFirstRendering", "Lcom/yandex/mapkit/map/Map;", "M0", "Lcom/yandex/mapkit/map/Map;", "map", "Lcom/aliexpress/aer/delivery/address/util/RetryWithDelay;", "Lcom/yandex/mapkit/map/CameraPosition;", "N0", "Lcom/aliexpress/aer/delivery/address/util/RetryWithDelay;", "locationRetryHandler", "Lcom/aliexpress/aer/delivery/address/presentation/view/i0;", "O0", "Lcom/aliexpress/aer/delivery/address/presentation/view/i0;", "stateRenderer", "P0", "a", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMapDeliveryAddressFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapDeliveryAddressFragment.kt\ncom/aliexpress/aer/delivery/address/presentation/view/MapDeliveryAddressFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,446:1\n106#2,15:447\n68#3,3:462\n13472#4,2:465\n1740#5,3:467\n*S KotlinDebug\n*F\n+ 1 MapDeliveryAddressFragment.kt\ncom/aliexpress/aer/delivery/address/presentation/view/MapDeliveryAddressFragment\n*L\n70#1:447,15\n78#1:462,3\n243#1:465,2\n83#1:467,3\n*E\n"})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final Lazy analytics;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy localTrackerPageName;

    /* renamed from: C0, reason: from kotlin metadata */
    public final MapDeliveryAddressAnalytics mapDeliveryAddressAnalytics;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: E0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: F0, reason: from kotlin metadata */
    public final AbstractC0467d locationPermissionsRequest;

    /* renamed from: G0, reason: from kotlin metadata */
    public final String[] locationPermissions;

    /* renamed from: H0, reason: from kotlin metadata */
    public final Lazy userLocationLayer;

    /* renamed from: I0, reason: from kotlin metadata */
    public final C5398e userLocationObjectListener;

    /* renamed from: J0, reason: from kotlin metadata */
    public final CameraListener cameraListener;

    /* renamed from: K0, reason: from kotlin metadata */
    public final Handler mainHandler;

    /* renamed from: L0, reason: from kotlin metadata */
    public boolean isFirstRendering;

    /* renamed from: M0, reason: from kotlin metadata */
    public Map map;

    /* renamed from: N0, reason: from kotlin metadata */
    public RetryWithDelay locationRetryHandler;

    /* renamed from: O0, reason: from kotlin metadata */
    public C5420i0 stateRenderer;

    /* renamed from: Q0 */
    public static final /* synthetic */ KProperty[] f18592Q0 = {Reflection.property1(new PropertyReference1Impl(MapDeliveryAddressFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/delivery/address/databinding/FragmentDeliveryAddressMapBinding;", 0))};

    /* renamed from: P0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MapDeliveryAddressFragment m21890a(Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            MapDeliveryAddressFragment mapDeliveryAddressFragment = new MapDeliveryAddressFragment();
            mapDeliveryAddressFragment.m9642z4(args);
            return mapDeliveryAddressFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$b */
    public /* synthetic */ class C5395b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18608a;

        static {
            int[] iArr = new int[NotificationStyle.values().length];
            try {
                iArr[NotificationStyle.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationStyle.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18608a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$c */
    public static final class C5396c implements InterfaceC5403a {
        public C5396c() {
        }

        @Override // com.aliexpress.aer.delivery.address.presentation.view.InterfaceC5403a
        /* renamed from: a */
        public void mo21891a() {
            MapDeliveryAddressFragment.this.m21877T5().m21977J0();
        }

        @Override // com.aliexpress.aer.delivery.address.presentation.view.InterfaceC5403a
        /* renamed from: b */
        public void mo21892b() {
            MapDeliveryAddressFragment.this.m21877T5().m21983P0();
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$d */
    public static final class ViewTreeObserverOnPreDrawListenerC5397d implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: b */
        public final /* synthetic */ Function0 f18611b;

        public ViewTreeObserverOnPreDrawListenerC5397d(Function0 function0) {
            this.f18611b = function0;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            MapDeliveryAddressFragment.this.m21875R5().f66860w.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f18611b.invoke();
            return true;
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$e */
    public static final class C5398e implements UserLocationObjectListener {
        @Override // com.yandex.mapkit.user_location.UserLocationObjectListener
        public void onObjectAdded(UserLocationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.getArrow().useCompositeIcon().removeAll();
            view.getPin().useCompositeIcon().removeAll();
            view.getAccuracyCircle().setFillColor(0);
        }

        @Override // com.yandex.mapkit.user_location.UserLocationObjectListener
        public void onObjectRemoved(UserLocationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // com.yandex.mapkit.user_location.UserLocationObjectListener
        public void onObjectUpdated(UserLocationView view, ObjectEvent event) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(event, "event");
        }
    }

    public MapDeliveryAddressFragment() {
        super(AbstractC21878e.f65016b);
        this.analytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21833O5(this.f18617a);
            }
        });
        this.localTrackerPageName = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21851l6(this.f18649a);
            }
        });
        this.mapDeliveryAddressAnalytics = new C5443a();
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21820A6(this.f18653a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(MapDeliveryAddressViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$special$$inlined$viewModels$default$4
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
        this.binding = AbstractC3468e.m15365a(this, new Function1<MapDeliveryAddressFragment, C22511a>() { // from class: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22511a invoke(@NotNull MapDeliveryAddressFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22511a.m71825a(fragment.m9628u4());
            }
        });
        AbstractC0467d abstractC0467dMo1131M0 = mo1131M0(new C17623f(), new InterfaceC0464a() { // from class: com.aliexpress.aer.delivery.address.presentation.view.r
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                MapDeliveryAddressFragment.m21853m6(this.f18654a, (java.util.Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.locationPermissionsRequest = abstractC0467dMo1131M0;
        this.locationPermissions = new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
        this.userLocationLayer = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21872z6(this.f18655a);
            }
        });
        this.userLocationObjectListener = new C5398e();
        this.cameraListener = new CameraListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.t
            @Override // com.yandex.mapkit.map.CameraListener
            public final void onCameraPositionChanged(Map map, CameraPosition cameraPosition, CameraUpdateReason cameraUpdateReason, boolean z11) {
                MapDeliveryAddressFragment.m21834P5(this.f18656a, map, cameraPosition, cameraUpdateReason, z11);
            }
        };
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.isFirstRendering = true;
    }

    /* renamed from: A6 */
    public static final C2169q0.b m21820A6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        Bundle bundleM9616q4 = mapDeliveryAddressFragment.m9616q4();
        Intrinsics.checkNotNullExpressionValue(bundleM9616q4, "requireArguments(...)");
        return new C5452j(AddressConverterKt.toAddress(bundleM9616q4, new MoscowLocation()), mapDeliveryAddressFragment.mapDeliveryAddressAnalytics, mapDeliveryAddressFragment.m9616q4().getString("screenSource"));
    }

    /* renamed from: O5 */
    public static final C4777h m21833O5(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        return new C4777h(mapDeliveryAddressFragment.mapDeliveryAddressAnalytics.getPageName());
    }

    /* renamed from: P5 */
    public static final void m21834P5(MapDeliveryAddressFragment mapDeliveryAddressFragment, Map map, CameraPosition cameraPosition, CameraUpdateReason reason, boolean z11) {
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Point target = cameraPosition.getTarget();
        mapDeliveryAddressFragment.m21877T5().m21972E0(target.getLatitude(), target.getLongitude(), cameraPosition.getZoom(), ConvertersKt.toLocationChangeReason(reason), z11);
    }

    /* renamed from: V5 */
    public static final void m21835V5(MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m21976I0();
    }

    /* renamed from: W5 */
    public static final void m21836W5(MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m21984Q0();
    }

    /* renamed from: X5 */
    public static final void m21837X5(MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m22013y0();
    }

    /* renamed from: Y5 */
    public static final void m21838Y5(MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m21978K0();
    }

    /* renamed from: Z5 */
    public static final void m21839Z5(MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m21971C0();
    }

    /* renamed from: c6 */
    public static final void m21840c6(final MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m21991Z0();
        Context contextM9619r4 = mapDeliveryAddressFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        AbstractC5483d.m22104c(contextM9619r4, mapDeliveryAddressFragment.locationPermissions, mapDeliveryAddressFragment.locationPermissionsRequest, new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21841d6(this.f18652a);
            }
        });
    }

    /* renamed from: d6 */
    public static final Unit m21841d6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        mapDeliveryAddressFragment.m21883n6();
        return Unit.INSTANCE;
    }

    /* renamed from: e6 */
    public static final void m21842e6(MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m21985R0();
    }

    /* renamed from: f6 */
    public static final void m21843f6(MapDeliveryAddressFragment mapDeliveryAddressFragment, View view) {
        mapDeliveryAddressFragment.m21877T5().m21986S0();
    }

    /* renamed from: h6 */
    public static final Unit m21844h6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        mapDeliveryAddressFragment.m21877T5().m22009u0();
        return Unit.INSTANCE;
    }

    /* renamed from: i6 */
    public static final Unit m21846i6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        mapDeliveryAddressFragment.m21877T5().m21979L0();
        return Unit.INSTANCE;
    }

    /* renamed from: j6 */
    public static final Unit m21848j6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        mapDeliveryAddressFragment.m21877T5().m22014z0();
        return Unit.INSTANCE;
    }

    /* renamed from: l6 */
    public static final String m21851l6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        return mapDeliveryAddressFragment.mapDeliveryAddressAnalytics.getPageName();
    }

    /* renamed from: m6 */
    public static final void m21853m6(MapDeliveryAddressFragment mapDeliveryAddressFragment, java.util.Map map) {
        Collection collectionValues = map.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    mapDeliveryAddressFragment.m21885t6();
                    return;
                }
            }
        }
        mapDeliveryAddressFragment.m21883n6();
    }

    /* renamed from: o6 */
    public static final Unit m21856o6(MapDeliveryAddressFragment mapDeliveryAddressFragment, CameraPosition cameraPosition) {
        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
        mapDeliveryAddressFragment.m21877T5().m21973F0(cameraPosition.getTarget().getLatitude(), cameraPosition.getTarget().getLongitude());
        return Unit.INSTANCE;
    }

    /* renamed from: p6 */
    public static final Unit m21858p6(MapDeliveryAddressFragment mapDeliveryAddressFragment, int i11) {
        mapDeliveryAddressFragment.m21877T5().m21974G0();
        AbstractC8190i.m30865c("MapDeliveryAddressFragment", "Location wasn't detected after " + i11 + " retries", new Object[0]);
        return Unit.INSTANCE;
    }

    /* renamed from: r6 */
    public static final Unit m21861r6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        mapDeliveryAddressFragment.m21877T5().m22001o();
        return Unit.INSTANCE;
    }

    /* renamed from: s6 */
    public static final Unit m21863s6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        mapDeliveryAddressFragment.m21873N5();
        return Unit.INSTANCE;
    }

    /* renamed from: u6 */
    public static final Unit m21866u6(MapDeliveryAddressFragment mapDeliveryAddressFragment, C0246g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo9955P4();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", mapDeliveryAddressFragment.m9619r4().getPackageName(), null));
        mapDeliveryAddressFragment.mo9525H4(intent);
        return Unit.INSTANCE;
    }

    /* renamed from: z6 */
    public static final UserLocationLayer m21872z6(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
        return mapDeliveryAddressFragment.m21874Q5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        MapKitFactory.getInstance().onStart();
        m21875R5().f66855r.onStart();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        m21875R5().f66855r.onStop();
        MapKitFactory.getInstance().onStop();
        super.mo9535L3();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m21875R5().f66856s.m22444g(new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21861r6(this.f18657a);
            }
        });
        m21880b6();
        m21878U5();
        m21879a6();
        m21882k6();
        m21884q6(new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21863s6(this.f18658a);
            }
        });
        m21889y6();
        m21888x6();
        m21887w6();
        m21881g6();
    }

    /* renamed from: N5 */
    public final void m21873N5() {
        Guideline bottomMapGuideline = m21875R5().f66844g;
        Intrinsics.checkNotNullExpressionValue(bottomMapGuideline, "bottomMapGuideline");
        Space topFormSpace = m21875R5().f66862y;
        Intrinsics.checkNotNullExpressionValue(topFormSpace, "topFormSpace");
        ViewGroup.LayoutParams layoutParams = bottomMapGuideline.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) layoutParams;
        c1493b.f5719a = topFormSpace.getTop();
        bottomMapGuideline.setLayoutParams(c1493b);
    }

    /* renamed from: Q5 */
    public final UserLocationLayer m21874Q5() {
        UserLocationLayer userLocationLayerCreateUserLocationLayer = MapKitFactory.getInstance().createUserLocationLayer(m21875R5().f66855r.getMapWindow());
        Intrinsics.checkNotNullExpressionValue(userLocationLayerCreateUserLocationLayer, "createUserLocationLayer(...)");
        userLocationLayerCreateUserLocationLayer.setVisible(true);
        userLocationLayerCreateUserLocationLayer.setObjectListener(this.userLocationObjectListener);
        return userLocationLayerCreateUserLocationLayer;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4 */
    public C4777h getAnalytics() {
        return (C4777h) this.analytics.getValue();
    }

    /* renamed from: R5 */
    public final C22511a m21875R5() {
        return (C22511a) this.binding.getValue(this, f18592Q0[0]);
    }

    /* renamed from: S5 */
    public final UserLocationLayer m21876S5() {
        return (UserLocationLayer) this.userLocationLayer.getValue();
    }

    /* renamed from: T5 */
    public final MapDeliveryAddressViewModel m21877T5() {
        return (MapDeliveryAddressViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4 */
    public String getLocalTrackerPageName() {
        return (String) this.localTrackerPageName.getValue();
    }

    /* renamed from: U5 */
    public final void m21878U5() {
        m21875R5().f66845h.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21835V5(this.f18646a, view);
            }
        });
        m21875R5().f66847j.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21836W5(this.f18647a, view);
            }
        });
        m21875R5().f66846i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21837X5(this.f18648a, view);
            }
        });
        m21875R5().f66859v.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21838Y5(this.f18650a, view);
            }
        });
        m21875R5().f66861x.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21839Z5(this.f18651a, view);
            }
        });
    }

    /* renamed from: a6 */
    public final void m21879a6() {
        C22511a c22511aM21875R5 = m21875R5();
        View[] viewArr = {c22511aM21875R5.f66842e, c22511aM21875R5.f66837B, c22511aM21875R5.f66843f};
        for (int i11 = 0; i11 < 3; i11++) {
            viewArr[i11].setBackground(AbstractC19008a.m60966b(m9619r4(), AbstractC21876c.f64975g));
        }
    }

    /* renamed from: b6 */
    public final void m21880b6() {
        Map map = m21875R5().f66855r.getMapWindow().getMap();
        this.map = map;
        Map map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
            map = null;
        }
        map.getLogo().setAlignment(new Alignment(HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM));
        Map map3 = this.map;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map2 = map3;
        }
        map2.addCameraListener(this.cameraListener);
        MapView map4 = m21875R5().f66855r;
        Intrinsics.checkNotNullExpressionValue(map4, "map");
        AbstractC5486g.m22111a(map4, m9520G2().getDimension(AbstractC21875b.f64968a));
        this.locationRetryHandler = new RetryWithDelay(10, 1500L, AbstractC2180w.m10425a(this));
        m21875R5().f66848k.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21840c6(this.f18628a, view);
            }
        });
        m21875R5().f66849l.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21842e6(this.f18630a, view);
            }
        });
        m21875R5().f66850m.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.delivery.address.presentation.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDeliveryAddressFragment.m21843f6(this.f18632a, view);
            }
        });
    }

    /* renamed from: g6 */
    public final void m21881g6() {
        this.stateRenderer = new C5420i0(this, m21875R5(), this.mapDeliveryAddressAnalytics, new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21844h6(this.f18619a);
            }
        }, new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21846i6(this.f18621a);
            }
        }, new Function0() { // from class: com.aliexpress.aer.delivery.address.presentation.view.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapDeliveryAddressFragment.m21848j6(this.f18623a);
            }
        }, new MapDeliveryAddressFragment$initStateRenderer$4(m21877T5()), new MapDeliveryAddressFragment$initStateRenderer$5(m21877T5()), new MapDeliveryAddressFragment$initStateRenderer$6(m21877T5()));
    }

    /* renamed from: k6 */
    public final void m21882k6() {
        String strM9539N2 = m9539N2(AbstractC21879f.f65022d);
        Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        m21875R5().f66863z.setText(UserAgreementKt.m21899a(contextM9619r4, new C5396c(), strM9539N2, ContextCompat.m6900d(m9619r4(), AbstractC21874a.f64967b), ContextCompat.m6900d(m9619r4(), AbstractC21874a.f64966a)));
        m21875R5().f66863z.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: n6 */
    public final void m21883n6() {
        RetryWithDelay retryWithDelay = this.locationRetryHandler;
        if (retryWithDelay == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationRetryHandler");
            retryWithDelay = null;
        }
        retryWithDelay.m22097c(new MapDeliveryAddressFragment$moveToUserLocation$1(this, null), new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapDeliveryAddressFragment.m21856o6(this.f18659a, (CameraPosition) obj);
            }
        }, new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapDeliveryAddressFragment.m21858p6(this.f18660a, ((Integer) obj).intValue());
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        MapKitFactory.initialize(m9594j2());
    }

    /* renamed from: q6 */
    public final void m21884q6(Function0 action) {
        m21875R5().f66860w.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC5397d(action));
    }

    /* renamed from: t6 */
    public final void m21885t6() {
        m21877T5().m21974G0();
        if (m9502A2().m9792q0("DialogLocationPermissionDenied") == null) {
            C0246g.Companion companion = C0246g.INSTANCE;
            String strM9539N2 = m9539N2(AbstractC21879f.f65028j);
            Intrinsics.checkNotNullExpressionValue(strM9539N2, "getString(...)");
            String strM9539N22 = m9539N2(AbstractC21879f.f65027i);
            String strM9539N23 = m9539N2(AbstractC21879f.f65026h);
            String strM9539N24 = m9539N2(AbstractC21879f.f65040v);
            Intrinsics.checkNotNullExpressionValue(strM9539N24, "getString(...)");
            C0246g.Companion.m793b(companion, strM9539N2, strM9539N22, null, strM9539N23, strM9539N24, 0, new Function1() { // from class: com.aliexpress.aer.delivery.address.presentation.view.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MapDeliveryAddressFragment.m21866u6(this.f18625a, (C0246g) obj);
                }
            }, null, null, FlowControl.STATUS_FLOW_CTRL_ALL, null).mo75d5(m9502A2(), "DialogLocationPermissionDenied");
        }
    }

    /* renamed from: v6 */
    public final void m21886v6(Notification notification) throws Resources.NotFoundException {
        String message;
        NotificationType type = notification.getType();
        Resources resourcesM9520G2 = m9520G2();
        Intrinsics.checkNotNullExpressionValue(resourcesM9520G2, "getResources(...)");
        NotificationVo vo2 = ConvertersKt.toVo(type, resourcesM9520G2);
        if (vo2.getTitle() != null) {
            message = vo2.getTitle() + "\n" + vo2.getMessage();
        } else {
            message = vo2.getMessage();
        }
        String str = message;
        int i11 = C5395b.f18608a[notification.getStyle().ordinal()];
        if (i11 == 1) {
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74136k(c23423c, contextM9619r4, str, 0, false, 12, null);
            return;
        }
        if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        C23423c c23423c2 = C23423c.f69808a;
        Context contextM9619r42 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
        C23423c.m74134f(c23423c2, contextM9619r42, str, false, 4, null);
    }

    /* renamed from: w6 */
    public final void m21887w6() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new MapDeliveryAddressFragment$subscribeToNavigationEvents$1(this, null), 3, null);
    }

    /* renamed from: x6 */
    public final void m21888x6() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new MapDeliveryAddressFragment$subscribeToNotifications$1(this, null), 3, null);
    }

    /* renamed from: y6 */
    public final void m21889y6() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new MapDeliveryAddressFragment$subscribeToUiStateChanges$1(this, null), 3, null);
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new MapDeliveryAddressFragment$subscribeToUiStateChanges$2(this, null), 3, null);
    }
}
