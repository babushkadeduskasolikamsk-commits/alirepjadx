package com.aliexpress.aer.reviews.delivery.p082ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.RatingBar;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.mixer.experimental.view.modules.C5086b;
import com.aliexpress.aer.core.mixer.notifications.AerMixerNotificationManager;
import com.aliexpress.aer.core.mixer.notifications.MixerNotification;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.reviews.delivery.data.pojo.CreateDeliveryReviewStaticText;
import com.aliexpress.aer.reviews.delivery.data.pojo.DeliveryPropertySection;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.C7192c;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7194e;
import com.aliexpress.aer.reviews.product.p084ui.AbstractC7294b;
import com.aliexpress.aer.reviews.product.p084ui.C7315i0;
import com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.InterfaceC18512v1;
import kw.InterfaceC18801k;
import org.jetbrains.annotations.NotNull;
import p222fn.AbstractC14515d;
import p222fn.AbstractC14518g;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p651um.AbstractC22267e;
import p680vm.C22545a;
import p818zj.C23423c;

@Metadata(m57990d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0000\u0018\u0000 Z2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0018*\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J%\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J!\u0010*\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u0003R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00106\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010U\u001a\u00020\u00198\u0014X\u0094\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001c\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010V8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006\\"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewCreateFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "Z5", "b6", "Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/e$c;", "event", "S5", "(Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/e$c;)V", "Lkotlinx/coroutines/v1;", "a6", "()Lkotlinx/coroutines/v1;", "Lcom/aliexpress/aer/reviews/delivery/data/pojo/CreateDeliveryReviewStaticText;", "strings", "T5", "(Lcom/aliexpress/aer/reviews/delivery/data/pojo/CreateDeliveryReviewStaticText;)V", "Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "B5", "()Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "D5", "A5", "C5", "", "", "P5", "(Lcom/aliexpress/aer/reviews/delivery/data/pojo/CreateDeliveryReviewStaticText;)Ljava/util/List;", "Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySection;", "O5", "W5", "Lcom/aliexpress/aer/reviews/product/ui/h;", "broadcastEvent", "Lkotlin/Function1;", "Lkw/k;", "G5", "(Lcom/aliexpress/aer/reviews/product/ui/h;)Lkotlin/jvm/functions/Function1;", "z5", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lcom/aliexpress/aer/reviews/product/ui/i0;", "A0", "Lcom/aliexpress/aer/reviews/product/ui/i0;", "navigator", "", "B0", "Lkotlin/Lazy;", "N5", "()Ljava/lang/Long;", "orderId", "Lvm/a;", "C0", "Lby/kirich1409/viewbindingdelegate/f;", "Q5", "()Lvm/a;", "viewBinding", "Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/DeliveryReviewCreateViewModel;", "D0", "R5", "()Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/DeliveryReviewCreateViewModel;", "viewModel", "Lcom/aliexpress/aer/core/mixer/experimental/view/modules/b;", "E0", "Lcom/aliexpress/aer/core/mixer/experimental/view/modules/b;", "broadcastCenter", "F0", "Ljava/util/List;", "broadcastEventNames", "Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/c;", "G0", "Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/c;", "F5", "()Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/c;", "setAnalytics", "(Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/c;)V", "analytics", "H0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "", "M5", "()[Ljava/lang/String;", "mixerIds", "I0", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDeliveryReviewCreateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeliveryReviewCreateFragment.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewCreateFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,279:1\n68#2,3:280\n106#3,15:283\n1869#4,2:298\n13472#5,2:300\n*S KotlinDebug\n*F\n+ 1 DeliveryReviewCreateFragment.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewCreateFragment\n*L\n57#1:280,3\n58#1:283,15\n102#1:298,2\n246#1:300,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DeliveryReviewCreateFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final C7315i0 navigator;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy orderId;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC3469f viewBinding;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C5086b broadcastCenter;

    /* renamed from: F0, reason: from kotlin metadata */
    public final List broadcastEventNames;

    /* renamed from: G0, reason: from kotlin metadata */
    public C7192c analytics;

    /* renamed from: H0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: J0 */
    public static final /* synthetic */ KProperty[] f22636J0 = {Reflection.property1(new PropertyReference1Impl(DeliveryReviewCreateFragment.class, "viewBinding", "getViewBinding()Lcom/aliexpress/aer/reviews/databinding/DeliveryReviewCreateFragmentBinding;", 0))};

    /* renamed from: I0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Fragment m27484a(String str, String str2, String[] strArr) {
            DeliveryReviewCreateFragment deliveryReviewCreateFragment = new DeliveryReviewCreateFragment();
            deliveryReviewCreateFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("rating", str2), TuplesKt.m57998to("order_id", str), TuplesKt.m57998to("mixerId", strArr)));
            return deliveryReviewCreateFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$b */
    public static final class C7201b extends AbstractC7294b {
        public C7201b(DeliveryReviewCreateViewModel deliveryReviewCreateViewModel) {
            super(deliveryReviewCreateViewModel);
        }
    }

    public DeliveryReviewCreateFragment() {
        super(AbstractC22267e.f66089d);
        this.navigator = new C7315i0(this);
        this.orderId = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewCreateFragment.m27446Y5(this.f22683a);
            }
        });
        this.viewBinding = AbstractC3468e.m15365a(this, new Function1<DeliveryReviewCreateFragment, C22545a>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22545a invoke(@NotNull DeliveryReviewCreateFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22545a.m71889a(fragment.m9628u4());
            }
        });
        final Function0 function0 = new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewCreateFragment.m27447c6(this.f22685a);
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$special$$inlined$viewModels$default$1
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(DeliveryReviewCreateViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<C2169q0.b>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$special$$inlined$viewModels$default$4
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
        this.broadcastCenter = new C5086b(null, 1, null);
        this.broadcastEventNames = InterfaceC7312h.f22851a.m27831a();
        this.analytics = new C7192c(null, 1, null);
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: E5 */
    public static final void m27437E5(DeliveryReviewCreateFragment deliveryReviewCreateFragment, View view) {
        Long lM27473N5 = deliveryReviewCreateFragment.m27473N5();
        if (lM27473N5 != null) {
            long jLongValue = lM27473N5.longValue();
            deliveryReviewCreateFragment.getAnalytics().m27429R(deliveryReviewCreateFragment.m27477R5().m27416c0().size());
            deliveryReviewCreateFragment.m27477R5().m27419f0(jLongValue);
        }
    }

    /* renamed from: H5 */
    public static final Unit m27438H5(InterfaceC18801k interfaceC18801k) {
        return Unit.INSTANCE;
    }

    /* renamed from: I5 */
    public static final Unit m27439I5(DeliveryReviewCreateFragment deliveryReviewCreateFragment, InterfaceC18801k interfaceC18801k) {
        deliveryReviewCreateFragment.m27465z5();
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final Unit m27440J5(InterfaceC18801k interfaceC18801k) {
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final Unit m27441K5(InterfaceC18801k interfaceC18801k) {
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final Unit m27442L5(InterfaceC18801k interfaceC18801k) {
        return Unit.INSTANCE;
    }

    /* renamed from: U5 */
    public static final void m27443U5(C22545a c22545a, List list, List list2, DeliveryReviewCreateFragment deliveryReviewCreateFragment, RatingBar ratingBar, float f11, boolean z11) {
        int iM51086a = AbstractC14518g.m51086a(f11);
        if (iM51086a == -1) {
            return;
        }
        c22545a.f67026f.setText((CharSequence) list.get(iM51086a));
        c22545a.f67027g.setText(((DeliveryPropertySection) list2.get(iM51086a)).getTitle());
        c22545a.f67025e.m27527n(((DeliveryPropertySection) list2.get(iM51086a)).getItems());
        deliveryReviewCreateFragment.m27477R5().m27420g0(ratingBar.getRating());
        deliveryReviewCreateFragment.m27477R5().m27421h0(new ArrayList());
    }

    /* renamed from: V5 */
    public static final Unit m27444V5(DeliveryReviewCreateFragment deliveryReviewCreateFragment) {
        deliveryReviewCreateFragment.getAnalytics().m27430h();
        return Unit.INSTANCE;
    }

    /* renamed from: X5 */
    public static final void m27445X5(DeliveryReviewCreateFragment deliveryReviewCreateFragment, View view) {
        deliveryReviewCreateFragment.m27477R5().m27411X();
    }

    /* renamed from: Y5 */
    public static final Long m27446Y5(DeliveryReviewCreateFragment deliveryReviewCreateFragment) {
        String string;
        Bundle bundleM9588h2 = deliveryReviewCreateFragment.m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("order_id")) == null) {
            return null;
        }
        return StringsKt.toLongOrNull(string);
    }

    /* renamed from: c6 */
    public static final InterfaceC2179v0 m27447c6(DeliveryReviewCreateFragment deliveryReviewCreateFragment) {
        Fragment fragmentM9625t4 = deliveryReviewCreateFragment.m9625t4();
        Intrinsics.checkNotNullExpressionValue(fragmentM9625t4, "requireParentFragment(...)");
        return fragmentM9625t4;
    }

    /* renamed from: z5 */
    private final void m27465z5() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null) {
            fragmentActivityM9576d2.onBackPressed();
        }
    }

    /* renamed from: A5 */
    public final void m27466A5() {
        C22545a c22545aM27476Q5 = m27476Q5();
        c22545aM27476Q5.f67025e.m27524h();
        c22545aM27476Q5.f67023c.m27551q();
        c22545aM27476Q5.f67024d.setIsIndicator(true);
    }

    /* renamed from: B5 */
    public final AerButton m27467B5() {
        AerButton aerButton = m27476Q5().f67029i;
        aerButton.setOnClickListener(null);
        aerButton.setActivated(false);
        Intrinsics.checkNotNullExpressionValue(aerButton, "apply(...)");
        return aerButton;
    }

    /* renamed from: C5 */
    public final void m27468C5() {
        C22545a c22545aM27476Q5 = m27476Q5();
        c22545aM27476Q5.f67025e.m27525j();
        c22545aM27476Q5.f67023c.m27552r();
        c22545aM27476Q5.f67024d.setIsIndicator(false);
    }

    /* renamed from: D5 */
    public final void m27469D5() {
        AerButton aerButton = m27476Q5().f67029i;
        aerButton.setActivated(true);
        aerButton.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeliveryReviewCreateFragment.m27437E5(this.f22681a, view);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: F5, reason: from getter */
    public C7192c getAnalytics() {
        return this.analytics;
    }

    /* renamed from: G5 */
    public final Function1 m27471G5(InterfaceC7312h broadcastEvent) {
        if (broadcastEvent instanceof InterfaceC7312h.f) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.delivery.ui.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeliveryReviewCreateFragment.m27438H5((InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.c) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.delivery.ui.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeliveryReviewCreateFragment.m27439I5(this.f22688a, (InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.b) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.delivery.ui.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeliveryReviewCreateFragment.m27440J5((InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.e) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.delivery.ui.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeliveryReviewCreateFragment.m27441K5((InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.d) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.delivery.ui.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeliveryReviewCreateFragment.m27442L5((InterfaceC18801k) obj);
                }
            };
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m27481Z5();
        C22545a c22545aM27476Q5 = m27476Q5();
        ConstraintLayout appBarContainer = c22545aM27476Q5.f67022b.f67057b;
        Intrinsics.checkNotNullExpressionValue(appBarContainer, "appBarContainer");
        AbstractC14515d.m51074b(appBarContainer);
        ScrollView reviewScrollview = c22545aM27476Q5.f67028h;
        Intrinsics.checkNotNullExpressionValue(reviewScrollview, "reviewScrollview");
        AbstractC14515d.m51074b(reviewScrollview);
        c22545aM27476Q5.f67022b.f67060e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeliveryReviewCreateFragment.m27445X5(this.f22679a, view2);
            }
        });
        c22545aM27476Q5.f67023c.setTextChangedListener(new C7201b(m27477R5()));
        m27468C5();
        m27469D5();
        c22545aM27476Q5.f67025e.setCheckboxActionListener(m27477R5());
        m27482a6();
        m27483b6();
    }

    /* renamed from: M5 */
    public final String[] m27472M5() {
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getStringArray("mixerId");
        }
        return null;
    }

    /* renamed from: N5 */
    public final Long m27473N5() {
        return (Long) this.orderId.getValue();
    }

    /* renamed from: O5 */
    public final List m27474O5(CreateDeliveryReviewStaticText createDeliveryReviewStaticText) {
        return CollectionsKt.listOf((Object[]) new DeliveryPropertySection[]{createDeliveryReviewStaticText.getOneStarSection(), createDeliveryReviewStaticText.getTwoStarSection(), createDeliveryReviewStaticText.getThreeStarSection(), createDeliveryReviewStaticText.getFourStarSection(), createDeliveryReviewStaticText.getFiveStarSection()});
    }

    /* renamed from: P5 */
    public final List m27475P5(CreateDeliveryReviewStaticText createDeliveryReviewStaticText) {
        return CollectionsKt.listOf((Object[]) new String[]{createDeliveryReviewStaticText.getOneStarDescription(), createDeliveryReviewStaticText.getTwoStarsDescription(), createDeliveryReviewStaticText.getThreeStarsDescription(), createDeliveryReviewStaticText.getFourStarsDescription(), createDeliveryReviewStaticText.getFiveStarsDescription()});
    }

    /* renamed from: Q5 */
    public final C22545a m27476Q5() {
        return (C22545a) this.viewBinding.getValue(this, f22636J0[0]);
    }

    /* renamed from: R5 */
    public final DeliveryReviewCreateViewModel m27477R5() {
        return (DeliveryReviewCreateViewModel) this.viewModel.getValue();
    }

    /* renamed from: S5 */
    public final void m27478S5(InterfaceC7194e.c event) {
        if (Intrinsics.areEqual(event, InterfaceC7194e.c.b.f22625a)) {
            m27466A5();
            m27476Q5().f67029i.m22457l();
            return;
        }
        if (!(event instanceof InterfaceC7194e.c.a)) {
            if (!(event instanceof InterfaceC7194e.c.C23663c)) {
                throw new NoWhenBranchMatchedException();
            }
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            C23423c.m74136k(c23423c, contextM9619r4, ((InterfaceC7194e.c.C23663c) event).m27436a(), 0, false, 12, null);
            m27480W5();
            m9613p4().finish();
            return;
        }
        String strM27435a = ((InterfaceC7194e.c.a) event).m27435a();
        if (strM27435a == null) {
            strM27435a = m9539N2(AbstractC20861f.f61764b);
            Intrinsics.checkNotNullExpressionValue(strM27435a, "getString(...)");
        }
        C23423c c23423c2 = C23423c.f69808a;
        Context contextM9619r42 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
        C23423c.m74134f(c23423c2, contextM9619r42, strM27435a, false, 4, null);
        m27468C5();
        m27476Q5().f67029i.m22456k();
    }

    /* renamed from: T5 */
    public final void m27479T5(CreateDeliveryReviewStaticText strings) {
        final C22545a c22545aM27476Q5 = m27476Q5();
        c22545aM27476Q5.f67022b.f67059d.setText(strings.getScreenTitle());
        final List listM27475P5 = m27475P5(strings);
        final List listM27474O5 = m27474O5(strings);
        c22545aM27476Q5.f67023c.setHint(strings.getTextInputPlaceholder());
        c22545aM27476Q5.f67029i.setText(strings.getButtonTitlePublish());
        c22545aM27476Q5.f67024d.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.b
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public final void onRatingChanged(RatingBar ratingBar, float f11, boolean z11) {
                DeliveryReviewCreateFragment.m27443U5(c22545aM27476Q5, listM27475P5, listM27474O5, this, ratingBar, f11, z11);
            }
        });
        AppCompatRatingBar deliveryRating = c22545aM27476Q5.f67024d;
        Intrinsics.checkNotNullExpressionValue(deliveryRating, "deliveryRating");
        AbstractC14518g.m51088c(this, deliveryRating);
        c22545aM27476Q5.f67023c.m27554x();
        c22545aM27476Q5.f67023c.setTextAreaOnTouchListener(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewCreateFragment.m27444V5(this.f22677a);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4, reason: from getter */
    public String getLocalTrackerPageName() {
        return this.localTrackerPageName;
    }

    /* renamed from: W5 */
    public final void m27480W5() {
        String[] strArrM27472M5 = m27472M5();
        if (strArrM27472M5 != null) {
            for (String str : strArrM27472M5) {
                AerMixerNotificationManager.f17877a.m20950b(new MixerNotification.ReloadTemplateNotification(str));
            }
        }
    }

    /* renamed from: Z5 */
    public final void m27481Z5() {
        for (InterfaceC7312h interfaceC7312h : this.broadcastEventNames) {
            this.broadcastCenter.m20912b(interfaceC7312h.mo27830a(), m27471G5(interfaceC7312h));
        }
    }

    /* renamed from: a6 */
    public final InterfaceC18512v1 m27482a6() {
        return AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1(this, m27476Q5(), null), 3, null);
    }

    /* renamed from: b6 */
    public final void m27483b6() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new DeliveryReviewCreateFragment$subscribeForUIEvents$1(this, null), 3, null);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.broadcastCenter.m20913d();
    }
}
