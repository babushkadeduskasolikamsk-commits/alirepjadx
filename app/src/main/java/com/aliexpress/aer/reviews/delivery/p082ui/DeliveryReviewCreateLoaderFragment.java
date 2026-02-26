package com.aliexpress.aer.reviews.delivery.p082ui;

import android.os.Bundle;
import android.view.View;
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
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.C7193d;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p651um.AbstractC22267e;
import p680vm.C22546b;

@Metadata(m57990d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010 \u001a\u0004\u0018\u00010\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00068"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewCreateLoaderFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lkotlinx/coroutines/v1;", "i5", "()Lkotlinx/coroutines/v1;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "j5", "()Lkotlin/Unit;", "e5", "Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/DeliveryReviewCreateViewModel;", "t0", "Lkotlin/Lazy;", "d5", "()Lcom/aliexpress/aer/reviews/delivery/presentation/viewmodel/DeliveryReviewCreateViewModel;", "viewModel", "", "u0", "b5", "()Ljava/lang/Long;", "orderId", "", "v0", "c5", "()Ljava/lang/String;", "rating", "Lvm/b;", "w0", "Lby/kirich1409/viewbindingdelegate/f;", "X4", "()Lvm/b;", "binding", "x0", "Lkotlinx/coroutines/v1;", "configEventSubscription", "", "a5", "()[Ljava/lang/String;", "mixerIds", "Lcom/aliexpress/aer/kernel/design/errorviews/ErrorScreenView;", "Z4", "()Lcom/aliexpress/aer/kernel/design/errorviews/ErrorScreenView;", "errorMessageContainer", "Lcom/aliexpress/aer/kernel/design/progress/CircularProgressView;", "Y4", "()Lcom/aliexpress/aer/kernel/design/progress/CircularProgressView;", "deliveryProgressBar", "y0", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDeliveryReviewCreateLoaderFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeliveryReviewCreateLoaderFragment.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewCreateLoaderFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,115:1\n106#2,15:116\n68#3,3:131\n*S KotlinDebug\n*F\n+ 1 DeliveryReviewCreateLoaderFragment.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewCreateLoaderFragment\n*L\n26#1:116,15\n38#1:131,3\n*E\n"})
/* loaded from: classes4.dex */
public final class DeliveryReviewCreateLoaderFragment extends Fragment {

    /* renamed from: t0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: u0, reason: from kotlin metadata */
    public final Lazy orderId;

    /* renamed from: v0, reason: from kotlin metadata */
    public final Lazy rating;

    /* renamed from: w0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: x0, reason: from kotlin metadata */
    public InterfaceC18512v1 configEventSubscription;

    /* renamed from: z0 */
    public static final /* synthetic */ KProperty[] f22649z0 = {Reflection.property1(new PropertyReference1Impl(DeliveryReviewCreateLoaderFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/reviews/databinding/DeliveryReviewCreateLoaderFragmentBinding;", 0))};

    /* renamed from: y0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Fragment m27512a(String str, String str2, String[] strArr) {
            DeliveryReviewCreateLoaderFragment deliveryReviewCreateLoaderFragment = new DeliveryReviewCreateLoaderFragment();
            deliveryReviewCreateLoaderFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("rating", str2), TuplesKt.m57998to("order_id", str), TuplesKt.m57998to("mixerId", strArr)));
            return deliveryReviewCreateLoaderFragment;
        }

        public Companion() {
        }
    }

    public DeliveryReviewCreateLoaderFragment() {
        super(AbstractC22267e.f66090e);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewCreateLoaderFragment.m27505k5();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(DeliveryReviewCreateViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$special$$inlined$viewModels$default$4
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
        this.orderId = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewCreateLoaderFragment.m27502g5(this.f22690a);
            }
        });
        this.rating = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewCreateLoaderFragment.m27503h5(this.f22691a);
            }
        });
        this.binding = AbstractC3468e.m15365a(this, new Function1<DeliveryReviewCreateLoaderFragment, C22546b>() { // from class: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22546b invoke(@NotNull DeliveryReviewCreateLoaderFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22546b.m71891a(fragment.m9628u4());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a5 */
    public final String[] m27498a5() {
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getStringArray("mixerId");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b5 */
    public final Long m27499b5() {
        return (Long) this.orderId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d5 */
    public final DeliveryReviewCreateViewModel m27500d5() {
        return (DeliveryReviewCreateViewModel) this.viewModel.getValue();
    }

    /* renamed from: f5 */
    public static final void m27501f5(DeliveryReviewCreateLoaderFragment deliveryReviewCreateLoaderFragment, View view) {
        deliveryReviewCreateLoaderFragment.m27500d5().m27418e0(deliveryReviewCreateLoaderFragment.m27499b5());
    }

    /* renamed from: g5 */
    public static final Long m27502g5(DeliveryReviewCreateLoaderFragment deliveryReviewCreateLoaderFragment) {
        String string;
        Bundle bundleM9588h2 = deliveryReviewCreateLoaderFragment.m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("order_id")) == null) {
            return null;
        }
        return StringsKt.toLongOrNull(string);
    }

    /* renamed from: h5 */
    public static final String m27503h5(DeliveryReviewCreateLoaderFragment deliveryReviewCreateLoaderFragment) {
        Bundle bundleM9588h2 = deliveryReviewCreateLoaderFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getString("rating");
        }
        return null;
    }

    /* renamed from: i5 */
    private final InterfaceC18512v1 m27504i5() {
        return AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k5 */
    public static final C2169q0.b m27505k5() {
        return new C7193d();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.configEventSubscription = m27504i5();
        m27508Z4().getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeliveryReviewCreateLoaderFragment.m27501f5(this.f22689a, view2);
            }
        });
        m27510e5();
        m27500d5().m27418e0(m27499b5());
    }

    /* renamed from: X4 */
    public final C22546b m27506X4() {
        return (C22546b) this.binding.getValue(this, f22649z0[0]);
    }

    /* renamed from: Y4 */
    public final CircularProgressView m27507Y4() {
        CircularProgressView deliveryProgressBar = m27506X4().f67034d;
        Intrinsics.checkNotNullExpressionValue(deliveryProgressBar, "deliveryProgressBar");
        return deliveryProgressBar;
    }

    /* renamed from: Z4 */
    public final ErrorScreenView m27508Z4() {
        ErrorScreenView errorMessageContainer = m27506X4().f67035e;
        Intrinsics.checkNotNullExpressionValue(errorMessageContainer, "errorMessageContainer");
        return errorMessageContainer;
    }

    /* renamed from: c5 */
    public final String m27509c5() {
        return (String) this.rating.getValue();
    }

    /* renamed from: e5 */
    public final void m27510e5() {
        FragmentActivity fragmentActivityM9576d2;
        if (m27499b5() != null || (fragmentActivityM9576d2 = m9576d2()) == null) {
            return;
        }
        fragmentActivityM9576d2.onBackPressed();
    }

    /* renamed from: j5 */
    public final Unit m27511j5() {
        InterfaceC18512v1 interfaceC18512v1 = this.configEventSubscription;
        if (interfaceC18512v1 == null) {
            return null;
        }
        InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        return Unit.INSTANCE;
    }
}
