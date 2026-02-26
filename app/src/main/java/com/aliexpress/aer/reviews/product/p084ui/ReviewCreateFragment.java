package com.aliexpress.aer.reviews.product.p084ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RatingBar;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.mediapicker.C4903p;
import com.aliexpress.aer.core.mediapicker.ExtensionsKt;
import com.aliexpress.aer.core.mediapicker.InterfaceC4891d;
import com.aliexpress.aer.core.mediapicker.InterfaceC4892e;
import com.aliexpress.aer.core.mediapicker.InterfaceC4902o;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.core.mixer.experimental.view.modules.C5086b;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.data.pojo.Detailization;
import com.aliexpress.aer.reviews.product.data.pojo.DetailizationState;
import com.aliexpress.aer.reviews.product.data.pojo.Product;
import com.aliexpress.aer.reviews.product.data.pojo.ProductImage;
import com.aliexpress.aer.reviews.product.data.pojo.SkuProperty;
import com.aliexpress.aer.reviews.product.data.pojo.Translations;
import com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h;
import com.aliexpress.aer.reviews.product.viewmodel.C7379d;
import com.aliexpress.aer.reviews.product.viewmodel.C7381e;
import com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import kw.InterfaceC18801k;
import org.jetbrains.annotations.NotNull;
import p193en.InterfaceC14274a;
import p193en.InterfaceC14275b;
import p222fn.AbstractC14515d;
import p222fn.AbstractC14518g;
import p483p3.AbstractC20042a;
import p649uj.AbstractC22255g;
import p651um.AbstractC22267e;
import p680vm.C22550f;
import p680vm.C22552h;
import p680vm.C22553i;
import p680vm.C22555k;

@Metadata(m57990d1 = {"\u0000µ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006*\u0001[\b\u0000\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001iB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u0005*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u0005*\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ+\u0010\"\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010 2\u0006\u0010\f\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J%\u0010*\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u00050(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010+J!\u00100\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0004R\u001a\u0010:\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010@\u001a\u00020;8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010F\u001a\u00020A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001b\u0010U\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010R\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010R\u001a\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020&0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006j"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/ReviewCreateFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lcom/aliexpress/aer/core/mediapicker/d;", "<init>", "()V", "", "o6", "y6", "Lkotlinx/coroutines/v1;", "z6", "()Lkotlinx/coroutines/v1;", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState;", "state", "v6", "(Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState;)V", "Lvm/h;", "Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigResult;", "config", "u6", "(Lvm/h;Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigResult;)V", "h6", "(Lvm/h;)V", "x6", "Len/a$g;", "redirect", "f6", "(Len/a$g;)V", "Q5", "(Lcom/aliexpress/aer/reviews/product/data/pojo/ConfigResult;)V", "O5", "Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationState;", "visibility", "Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization;", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;", "K5", "(Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationState;Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;)V", "T5", "S5", "Lcom/aliexpress/aer/reviews/product/ui/h;", "broadcastEvent", "Lkotlin/Function1;", "Lkw/k;", "V5", "(Lcom/aliexpress/aer/reviews/product/ui/h;)Lkotlin/jvm/functions/Function1;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "N3", "(Landroid/os/Bundle;)V", "v3", "Lcom/aliexpress/aer/reviews/product/viewmodel/d;", "A0", "Lcom/aliexpress/aer/reviews/product/viewmodel/d;", "U5", "()Lcom/aliexpress/aer/reviews/product/viewmodel/d;", "analytics", "", "B0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lcom/aliexpress/aer/core/mediapicker/e;", "C0", "Lcom/aliexpress/aer/core/mediapicker/e;", "j0", "()Lcom/aliexpress/aer/core/mediapicker/e;", "mediaRequestLauncher", "Lcom/aliexpress/aer/reviews/product/ui/i0;", "D0", "Lcom/aliexpress/aer/reviews/product/ui/i0;", "navigator", "E0", "Lby/kirich1409/viewbindingdelegate/f;", "d6", "()Lvm/h;", "viewBinding", "Lcom/aliexpress/aer/reviews/product/viewmodel/ReviewViewModel;", "F0", "Lkotlin/Lazy;", "e6", "()Lcom/aliexpress/aer/reviews/product/viewmodel/ReviewViewModel;", "viewModel", "Lcom/aliexpress/aer/core/mediapicker/o;", "G0", "c6", "()Lcom/aliexpress/aer/core/mediapicker/o;", "mediaPickerCallback", "com/aliexpress/aer/reviews/product/ui/ReviewCreateFragment$d", "H0", "b6", "()Lcom/aliexpress/aer/reviews/product/ui/ReviewCreateFragment$d;", "mediaActionHandler", "Lcom/aliexpress/aer/core/mixer/experimental/view/modules/b;", "I0", "Lcom/aliexpress/aer/core/mixer/experimental/view/modules/b;", "broadcastCenter", "", "J0", "Ljava/util/List;", "broadcastEventNames", "K0", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewCreateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewCreateFragment.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewCreateFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n68#2,3:388\n106#3,15:391\n262#4,2:406\n262#4,2:408\n262#4,2:410\n262#4,2:412\n262#4,2:416\n262#4,2:418\n262#4,2:420\n262#4,2:422\n262#4,2:425\n1869#5,2:414\n1#6:424\n*S KotlinDebug\n*F\n+ 1 ReviewCreateFragment.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewCreateFragment\n*L\n89#1:388,3\n91#1:391,15\n142#1:406,2\n143#1:408,2\n144#1:410,2\n161#1:412,2\n186#1:416,2\n187#1:418,2\n191#1:420,2\n192#1:422,2\n311#1:425,2\n176#1:414,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ReviewCreateFragment extends AbstractC4774e implements InterfaceC4891d {

    /* renamed from: A0, reason: from kotlin metadata */
    public final C7379d analytics;

    /* renamed from: B0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: C0, reason: from kotlin metadata */
    public final InterfaceC4892e mediaRequestLauncher;

    /* renamed from: D0, reason: from kotlin metadata */
    public final C7315i0 navigator;

    /* renamed from: E0, reason: from kotlin metadata */
    public final InterfaceC3469f viewBinding;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy mediaPickerCallback;

    /* renamed from: H0, reason: from kotlin metadata */
    public final Lazy mediaActionHandler;

    /* renamed from: I0, reason: from kotlin metadata */
    public final C5086b broadcastCenter;

    /* renamed from: J0, reason: from kotlin metadata */
    public final List broadcastEventNames;

    /* renamed from: L0 */
    public static final /* synthetic */ KProperty[] f22790L0 = {Reflection.property1(new PropertyReference1Impl(ReviewCreateFragment.class, "viewBinding", "getViewBinding()Lcom/aliexpress/aer/reviews/databinding/ReviewCreateFragmentBinding;", 0))};

    /* renamed from: K0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ReviewCreateFragment m27745a(long j11, String str, Boolean bool, String[] strArr, boolean z11, String str2) {
            ReviewCreateFragment reviewCreateFragment = new ReviewCreateFragment();
            reviewCreateFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("rating", str), TuplesKt.m57998to("order_line_id", Long.valueOf(j11)), TuplesKt.m57998to("additional", bool), TuplesKt.m57998to("mixerId", strArr), TuplesKt.m57998to("fromPush", Boolean.valueOf(z11)), TuplesKt.m57998to("from", str2)));
            return reviewCreateFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$b */
    public /* synthetic */ class C7283b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22801a;

        static {
            int[] iArr = new int[DetailizationState.values().length];
            try {
                iArr[DetailizationState.CURRENT_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f22801a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$c */
    public static final class C7284c implements InterfaceC7291a {
        public C7284c() {
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7291a
        /* renamed from: a */
        public void mo27746a() {
            ReviewCreateFragment.this.m27737e6().m27933C0(InterfaceC14275b.c.a.f42170a);
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7291a
        /* renamed from: b */
        public void mo27747b() {
            ReviewCreateFragment.this.m27737e6().m27933C0(InterfaceC14275b.c.b.f42171a);
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$d */
    public static final class C7285d implements InterfaceC7306f {
        public C7285d() {
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7306f
        /* renamed from: a */
        public void mo27748a(String photoId) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            ReviewCreateFragment.this.m27737e6().m27933C0(new InterfaceC14275b.c.f(photoId));
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7306f
        /* renamed from: b */
        public void mo27749b(String photoId) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            ReviewCreateFragment.this.m27737e6().m27933C0(new InterfaceC14275b.c.d(photoId));
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7306f
        public void remove(String photoId) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            ReviewCreateFragment.this.m27737e6().m27933C0(new InterfaceC14275b.c.e(photoId));
        }
    }

    public ReviewCreateFragment() {
        super(AbstractC22267e.f66096k);
        final Function0 function0 = null;
        this.analytics = new C7379d(null, 1, null);
        this.localTrackerPageName = getAnalytics().m19967x();
        this.mediaRequestLauncher = ExtensionsKt.m20354k(this, new C4903p(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewCreateFragment.m27720t6(this.f22884a);
            }
        }));
        this.navigator = new C7315i0(this);
        this.viewBinding = AbstractC3468e.m15365a(this, new Function1<ReviewCreateFragment, C22552h>() { // from class: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22552h invoke(@NotNull ReviewCreateFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22552h.m71904a(fragment.m9628u4());
            }
        });
        Function0 function02 = new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewCreateFragment.m27675A6(this.f22894a);
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function03.invoke();
            }
        });
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(ReviewViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function04 = function0;
                if (function04 != null && (abstractC20042a = (AbstractC20042a) function04.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, function02);
        this.mediaPickerCallback = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewCreateFragment.m27716r6(this.f22896a);
            }
        });
        this.mediaActionHandler = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewCreateFragment.m27714q6(this.f22832a);
            }
        });
        this.broadcastCenter = new C5086b(null, 1, null);
        this.broadcastEventNames = InterfaceC7312h.f22851a.m27831a();
    }

    /* renamed from: A6 */
    public static final C2169q0.b m27675A6(ReviewCreateFragment reviewCreateFragment) {
        Context applicationContext = reviewCreateFragment.m9619r4().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new C7381e(applicationContext, reviewCreateFragment.getAnalytics(), reviewCreateFragment.navigator.m27846j(), reviewCreateFragment.navigator.m27848l(), reviewCreateFragment.navigator.m27847k(), reviewCreateFragment);
    }

    /* renamed from: L5 */
    public static final Unit m27685L5(ReviewCreateFragment reviewCreateFragment) {
        reviewCreateFragment.m27737e6().m27933C0(InterfaceC14275b.b.c.f42169a);
        return Unit.INSTANCE;
    }

    /* renamed from: M5 */
    public static final Unit m27686M5(ReviewCreateFragment reviewCreateFragment) {
        reviewCreateFragment.m27737e6().m27933C0(InterfaceC14275b.b.C23713b.f42168a);
        return Unit.INSTANCE;
    }

    /* renamed from: N5 */
    public static final Unit m27687N5(ReviewCreateFragment reviewCreateFragment, long j11, int i11) {
        reviewCreateFragment.m27737e6().m27933C0(new InterfaceC14275b.b.a(j11, i11));
        return Unit.INSTANCE;
    }

    /* renamed from: P5 */
    public static final CharSequence m27688P5(SkuProperty it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* renamed from: R5 */
    public static final CharSequence m27689R5(SkuProperty it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* renamed from: V5 */
    private final Function1 m27690V5(InterfaceC7312h broadcastEvent) {
        if (broadcastEvent instanceof InterfaceC7312h.f) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.product.ui.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReviewCreateFragment.m27691W5(this.f22837a, (InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.b) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.product.ui.d0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReviewCreateFragment.m27692X5((InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.e) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.product.ui.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReviewCreateFragment.m27693Y5(this.f22842a, (InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.d) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.product.ui.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReviewCreateFragment.m27694Z5(this.f22844a, (InterfaceC18801k) obj);
                }
            };
        }
        if (broadcastEvent instanceof InterfaceC7312h.c) {
            return new Function1() { // from class: com.aliexpress.aer.reviews.product.ui.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReviewCreateFragment.m27695a6(this.f22862a, (InterfaceC18801k) obj);
                }
            };
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: W5 */
    public static final Unit m27691W5(ReviewCreateFragment reviewCreateFragment, InterfaceC18801k interfaceC18801k) {
        reviewCreateFragment.getAnalytics().m28050Z();
        return Unit.INSTANCE;
    }

    /* renamed from: X5 */
    public static final Unit m27692X5(InterfaceC18801k interfaceC18801k) {
        return Unit.INSTANCE;
    }

    /* renamed from: Y5 */
    public static final Unit m27693Y5(ReviewCreateFragment reviewCreateFragment, InterfaceC18801k interfaceC18801k) {
        reviewCreateFragment.getAnalytics().m28066j0("return");
        return Unit.INSTANCE;
    }

    /* renamed from: Z5 */
    public static final Unit m27694Z5(ReviewCreateFragment reviewCreateFragment, InterfaceC18801k interfaceC18801k) {
        reviewCreateFragment.m27737e6().m27933C0(new InterfaceC14275b.d.a(true));
        return Unit.INSTANCE;
    }

    /* renamed from: a6 */
    public static final Unit m27695a6(ReviewCreateFragment reviewCreateFragment, InterfaceC18801k interfaceC18801k) {
        reviewCreateFragment.getAnalytics().m28049Y();
        reviewCreateFragment.navigator.m27839c();
        return Unit.INSTANCE;
    }

    /* renamed from: g6 */
    public static final Unit m27696g6(ReviewCreateFragment reviewCreateFragment) {
        reviewCreateFragment.m27737e6().m27933C0(InterfaceC14275b.a.e.f42164a);
        return Unit.INSTANCE;
    }

    /* renamed from: i6 */
    public static final void m27698i6(ReviewCreateFragment reviewCreateFragment, CompoundButton compoundButton, boolean z11) {
        reviewCreateFragment.m27737e6().m27933C0(new InterfaceC14275b.a.C23712a(z11));
    }

    /* renamed from: j6 */
    public static final void m27700j6(ReviewCreateFragment reviewCreateFragment, View view) {
        reviewCreateFragment.m27737e6().m27933C0(InterfaceC14275b.a.b.f42161a);
    }

    /* renamed from: k6 */
    public static final void m27702k6(ReviewCreateFragment reviewCreateFragment, String str) {
        reviewCreateFragment.m27737e6().m27933C0(new InterfaceC14275b.a.c(str));
    }

    /* renamed from: l6 */
    public static final Unit m27704l6(ReviewCreateFragment reviewCreateFragment) {
        reviewCreateFragment.m27737e6().m27933C0(InterfaceC14275b.a.d.f42163a);
        return Unit.INSTANCE;
    }

    /* renamed from: m6 */
    public static final void m27706m6(ReviewCreateFragment reviewCreateFragment, View view) {
        reviewCreateFragment.m27737e6().m27933C0(new InterfaceC14275b.d.a(false, 1, null));
    }

    /* renamed from: n6 */
    public static final void m27708n6(ReviewCreateFragment reviewCreateFragment, C22552h c22552h, RatingBar ratingBar, float f11, boolean z11) {
        if (AbstractC14518g.m51086a(f11) != -1) {
            reviewCreateFragment.m27737e6().m27933C0(new InterfaceC14275b.a.f(c22552h.f67071i.getRating()));
        } else {
            c22552h.f67071i.setRating(1.0f);
        }
    }

    /* renamed from: o6 */
    private final void m27710o6() {
        C22552h c22552hM27736d6 = m27736d6();
        ConstraintLayout appBarContainer = c22552hM27736d6.f67065c.f67052b;
        Intrinsics.checkNotNullExpressionValue(appBarContainer, "appBarContainer");
        AbstractC14515d.m51074b(appBarContainer);
        ScrollView reviewScrollview = c22552hM27736d6.f67074l;
        Intrinsics.checkNotNullExpressionValue(reviewScrollview, "reviewScrollview");
        AbstractC14515d.m51074b(reviewScrollview);
        AppCompatCheckBox anonymouslyCheckBox = c22552hM27736d6.f67064b;
        Intrinsics.checkNotNullExpressionValue(anonymouslyCheckBox, "anonymouslyCheckBox");
        anonymouslyCheckBox.setVisibility(!this.navigator.m27848l() ? 0 : 8);
        c22552hM27736d6.f67066d.setMinHeight(80);
        c22552hM27736d6.f67066d.m27827v();
        c22552hM27736d6.f67069g.f67078b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewCreateFragment.m27712p6(this.f22859a, view);
            }
        });
        c22552hM27736d6.f67072j.f67089b.setPainterImageShapeType(PainterShapeType.CIRCLE);
        c22552hM27736d6.f67072j.f67089b.m17330e(6);
        m27732T5();
    }

    /* renamed from: p6 */
    public static final void m27712p6(ReviewCreateFragment reviewCreateFragment, View view) {
        reviewCreateFragment.navigator.m27839c();
    }

    /* renamed from: q6 */
    public static final C7285d m27714q6(ReviewCreateFragment reviewCreateFragment) {
        return reviewCreateFragment.new C7285d();
    }

    /* renamed from: r6 */
    public static final InterfaceC4902o m27716r6(final ReviewCreateFragment reviewCreateFragment) {
        return new InterfaceC4902o() { // from class: com.aliexpress.aer.reviews.product.ui.x
            @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4902o
            /* renamed from: u */
            public final void mo20381u(MediaResult mediaResult) {
                ReviewCreateFragment.m27718s6(this.f22892a, mediaResult);
            }
        };
    }

    /* renamed from: s6 */
    public static final void m27718s6(ReviewCreateFragment reviewCreateFragment, MediaResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof MediaResult.Success) {
            reviewCreateFragment.m27737e6().m27933C0(new InterfaceC14275b.c.C23714c(((MediaResult.Success) result).getFiles(), result.getSource()));
        }
    }

    /* renamed from: t6 */
    public static final InterfaceC4902o m27720t6(ReviewCreateFragment reviewCreateFragment) {
        return reviewCreateFragment.m27735c6();
    }

    /* renamed from: w6 */
    public static final void m27724w6(ReviewCreateFragment reviewCreateFragment, View view) {
        reviewCreateFragment.m27737e6().m27934E0();
    }

    /* renamed from: K5 */
    public final void m27728K5(DetailizationState visibility, Detailization config, ProductState.Detailization state) {
        if ((visibility == null ? -1 : C7283b.f22801a[visibility.ordinal()]) == 1) {
            m27736d6().f67068f.m27652C(config, state, new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReviewCreateFragment.m27685L5(this.f22870a);
                }
            }, new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReviewCreateFragment.m27686M5(this.f22872a);
                }
            }, new Function2() { // from class: com.aliexpress.aer.reviews.product.ui.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReviewCreateFragment.m27687N5(this.f22874a, ((Long) obj).longValue(), ((Integer) obj2).intValue());
                }
            });
            return;
        }
        DetailizationView detailization = m27736d6().f67068f;
        Intrinsics.checkNotNullExpressionValue(detailization, "detailization");
        AbstractC22255g.m70901a(detailization);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m27710o6();
        m27743y6();
        m27744z6();
        m27742x6();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: N3 */
    public void mo9540N3(Bundle savedInstanceState) {
        super.mo9540N3(savedInstanceState);
        if (savedInstanceState != null) {
            C22553i c22553i = m27736d6().f67069g;
            FrameLayout loaderLayout = c22553i.f67080d;
            Intrinsics.checkNotNullExpressionValue(loaderLayout, "loaderLayout");
            loaderLayout.setVisibility(0);
            AppCompatImageView closeButton = c22553i.f67078b;
            Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
            closeButton.setVisibility(0);
            CircularProgressView progressBar = c22553i.f67081e;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            progressBar.setVisibility(0);
        }
        m27737e6().m27934E0();
    }

    /* renamed from: O5 */
    public final void m27729O5(ConfigResult config) {
        C22550f c22550f = m27736d6().f67065c;
        ConstraintLayout appBarContainer = c22550f.f67052b;
        Intrinsics.checkNotNullExpressionValue(appBarContainer, "appBarContainer");
        AbstractC22255g.m70903c(appBarContainer, true);
        if (this.navigator.m27849m()) {
            c22550f.f67054d.setText(config.getStaticText().getScreenTitle());
            AppCompatTextView appbarSubtitle = c22550f.f67053c;
            Intrinsics.checkNotNullExpressionValue(appbarSubtitle, "appbarSubtitle");
            appbarSubtitle.setVisibility(8);
            return;
        }
        c22550f.f67054d.setText(config.getProduct().getTitle());
        AppCompatTextView appCompatTextView = c22550f.f67053c;
        List<SkuProperty> skuProperties = config.getProduct().getSkuProperties();
        String strJoinToString$default = skuProperties != null ? CollectionsKt.joinToString$default(skuProperties, " | ", null, null, 0, null, new Function1() { // from class: com.aliexpress.aer.reviews.product.ui.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReviewCreateFragment.m27688P5((SkuProperty) obj);
            }
        }, 30, null) : null;
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        appCompatTextView.setText(strJoinToString$default);
    }

    /* renamed from: Q5 */
    public final void m27730Q5(ConfigResult config) {
        String url;
        C22555k c22555k = m27736d6().f67072j;
        if (!this.navigator.m27849m()) {
            ConstraintLayout root = c22555k.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            AbstractC22255g.m70901a(root);
            return;
        }
        Product product = config.getProduct();
        ConstraintLayout root2 = c22555k.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        AbstractC22255g.m70904d(root2);
        c22555k.f67091d.setText(product.getTitle());
        ProductImage image = product.getImage();
        if (image != null && (url = image.getUrl()) != null) {
            c22555k.f67089b.m17335j(url);
        }
        AppCompatTextView appCompatTextView = c22555k.f67090c;
        List<SkuProperty> skuProperties = product.getSkuProperties();
        String strJoinToString$default = skuProperties != null ? CollectionsKt.joinToString$default(skuProperties, " | ", null, null, 0, null, new Function1() { // from class: com.aliexpress.aer.reviews.product.ui.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReviewCreateFragment.m27689R5((SkuProperty) obj);
            }
        }, 30, null) : null;
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        appCompatTextView.setText(strJoinToString$default);
        AppCompatTextView subtitle = c22555k.f67090c;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        AbstractC22255g.m70904d(subtitle);
    }

    /* renamed from: S5 */
    public final void m27731S5() {
        C22552h c22552hM27736d6 = m27736d6();
        c22552hM27736d6.f67070h.m27796q();
        c22552hM27736d6.f67070h.m27797r();
        c22552hM27736d6.f67066d.m27825r();
        c22552hM27736d6.f67064b.setEnabled(false);
        c22552hM27736d6.f67071i.setIsIndicator(true);
    }

    /* renamed from: T5 */
    public final void m27732T5() {
        C22552h c22552hM27736d6 = m27736d6();
        c22552hM27736d6.f67070h.m27798t(new C7284c());
        c22552hM27736d6.f67070h.m27799w();
        c22552hM27736d6.f67066d.m27826s();
        c22552hM27736d6.f67064b.setEnabled(true);
        c22552hM27736d6.f67071i.setIsIndicator(false);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4, reason: from getter */
    public String getLocalTrackerPageName() {
        return this.localTrackerPageName;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U5, reason: from getter */
    public C7379d getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b6 */
    public final C7285d m27734b6() {
        return (C7285d) this.mediaActionHandler.getValue();
    }

    /* renamed from: c6 */
    public final InterfaceC4902o m27735c6() {
        return (InterfaceC4902o) this.mediaPickerCallback.getValue();
    }

    /* renamed from: d6 */
    public final C22552h m27736d6() {
        return (C22552h) this.viewBinding.getValue(this, f22790L0[0]);
    }

    /* renamed from: e6 */
    public final ReviewViewModel m27737e6() {
        return (ReviewViewModel) this.viewModel.getValue();
    }

    /* renamed from: f6 */
    public final void m27738f6(InterfaceC14274a.g redirect) {
        if (Intrinsics.areEqual(redirect, InterfaceC14274a.g.c.f42153a)) {
            this.navigator.m27851o(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.b0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReviewCreateFragment.m27696g6(this.f22835a);
                }
            });
            return;
        }
        if (redirect instanceof InterfaceC14274a.g.b) {
            this.navigator.m27858x((InterfaceC14274a.g.b) redirect);
        } else if (redirect instanceof InterfaceC14274a.g.a) {
            this.navigator.m27854t((InterfaceC14274a.g.a) redirect);
        } else {
            if (!(redirect instanceof InterfaceC14274a.g.d)) {
                throw new NoWhenBranchMatchedException();
            }
            this.navigator.m27837A((InterfaceC14274a.g.d) redirect);
        }
    }

    /* renamed from: h6 */
    public final void m27739h6(final C22552h c22552h) {
        c22552h.f67070h.setPictureActionListener(m27734b6());
        c22552h.f67064b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.reviews.product.ui.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                ReviewCreateFragment.m27698i6(this.f22876a, compoundButton, z11);
            }
        });
        c22552h.f67065c.f67055e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewCreateFragment.m27700j6(this.f22878a, view);
            }
        });
        c22552h.f67066d.setTextChangedListener(new InterfaceC7297c() { // from class: com.aliexpress.aer.reviews.product.ui.r
            @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7297c
            /* renamed from: x */
            public final void mo27422x(String str) {
                ReviewCreateFragment.m27702k6(this.f22880a, str);
            }
        });
        c22552h.f67066d.setTextAreaOnTouchListener(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewCreateFragment.m27704l6(this.f22882a);
            }
        });
        c22552h.f67075m.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewCreateFragment.m27706m6(this.f22886a, view);
            }
        });
        c22552h.f67071i.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: com.aliexpress.aer.reviews.product.ui.v
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public final void onRatingChanged(RatingBar ratingBar, float f11, boolean z11) {
                ReviewCreateFragment.m27708n6(this.f22888a, c22552h, ratingBar, f11, z11);
            }
        });
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4891d
    /* renamed from: j0, reason: from getter */
    public InterfaceC4892e getMediaRequestLauncher() {
        return this.mediaRequestLauncher;
    }

    /* renamed from: u6 */
    public final void m27740u6(C22552h c22552h, ConfigResult configResult) {
        Translations staticText = configResult.getStaticText();
        m27730Q5(configResult);
        m27729O5(configResult);
        c22552h.f67067e.setText(staticText.getTextInputTitle());
        c22552h.f67070h.m27789B(configResult.getImageParams().getImagesCountLimit(), staticText);
        c22552h.f67064b.setText(staticText.getPublishAsAnonTitle());
        c22552h.f67066d.setHint(staticText.getTextInputPlaceholder());
        c22552h.f67066d.m27828x(configResult.getTextLimit(), configResult.getStaticText().getTextLimitExceededError());
        ScrollView reviewScrollview = c22552h.f67074l;
        Intrinsics.checkNotNullExpressionValue(reviewScrollview, "reviewScrollview");
        AbstractC22255g.m70903c(reviewScrollview, true);
        FrameLayout sendReviewButtonLayout = c22552h.f67076n;
        Intrinsics.checkNotNullExpressionValue(sendReviewButtonLayout, "sendReviewButtonLayout");
        AbstractC22255g.m70903c(sendReviewButtonLayout, true);
        m27739h6(c22552h);
        getAnalytics().m28052a0();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.broadcastCenter.m20913d();
    }

    /* renamed from: v6 */
    public final void m27741v6(ProductState state) {
        String title;
        C22552h c22552hM27736d6 = m27736d6();
        C22553i c22553i = c22552hM27736d6.f67069g;
        FrameLayout loaderLayout = c22553i.f67080d;
        Intrinsics.checkNotNullExpressionValue(loaderLayout, "loaderLayout");
        loaderLayout.setVisibility(state.getConfig() == null ? 0 : 8);
        ErrorScreenView errorMessageContainer = c22553i.f67079c;
        Intrinsics.checkNotNullExpressionValue(errorMessageContainer, "errorMessageContainer");
        errorMessageContainer.setVisibility(state.getPage().getError() != null ? 0 : 8);
        c22553i.f67079c.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewCreateFragment.m27724w6(this.f22865a, view);
            }
        });
        AppCompatImageView closeButton = c22553i.f67078b;
        Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
        closeButton.setVisibility(state.getPage().isLoading() ? 0 : 8);
        CircularProgressView progressBar = c22553i.f67081e;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(state.getPage().isLoading() ? 0 : 8);
        ConfigResult config = state.getConfig();
        if (config != null) {
            m27740u6(c22552hM27736d6, config);
        }
        c22552hM27736d6.f67070h.m27795n(state.getPhotos(), state.getNotErrorPhotoCount());
        ConfigResult config2 = state.getConfig();
        DetailizationState detailizationState = config2 != null ? config2.getDetailizationState() : null;
        ConfigResult config3 = state.getConfig();
        m27728K5(detailizationState, config3 != null ? config3.getDetailization() : null, state.getDetailization());
        c22552hM27736d6.f67066d.m27824m(state.getComment());
        ProductState.Rating rating = state.getRating();
        if (rating != null && (title = rating.getTitle()) != null) {
            c22552hM27736d6.f67073k.setText(title);
        }
        ProductState.Rating rating2 = state.getRating();
        if (rating2 != null) {
            c22552hM27736d6.f67071i.setRating(rating2.getValue());
        }
        c22552hM27736d6.f67075m.setActivated(state.getSendButton().isEnabled(state));
        c22552hM27736d6.f67075m.setText(state.getSendButton().getText());
        if (!state.isEditable()) {
            m27731S5();
            c22552hM27736d6.f67075m.m22457l();
        } else {
            m27732T5();
            if (state.getSendButton().isEnabled(state)) {
                c22552hM27736d6.f67075m.m22456k();
            }
        }
    }

    /* renamed from: x6 */
    public final InterfaceC18512v1 m27742x6() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        return AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new ReviewCreateFragment$subscribeForEffects$1(this, null), 3, null);
    }

    /* renamed from: y6 */
    public final void m27743y6() {
        for (InterfaceC7312h interfaceC7312h : this.broadcastEventNames) {
            this.broadcastCenter.m20912b(interfaceC7312h.mo27830a(), m27690V5(interfaceC7312h));
        }
    }

    /* renamed from: z6 */
    public final InterfaceC18512v1 m27744z6() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        return AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new ReviewCreateFragment$subscribeForState$1(this, null), 3, null);
    }
}
