package com.aliexpress.aer.module.reviews.gallery.p080ui;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.res.AbstractC1576a;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import androidx.viewpager2.widget.ViewPager2;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cf.C3675a;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.module.reviews.gallery.data.pojo.AnalyticsEventDto;
import com.aliexpress.aer.module.reviews.gallery.p080ui.ReviewsGalleryFragment;
import com.aliexpress.aer.module.reviews.gallery.p080ui.SwipeBackLayout;
import com.aliexpress.aer.module.reviews.gallery.p080ui.model.GalleryItem;
import com.aliexpress.aer.module.reviews.gallery.viewmodel.C7119d;
import com.aliexpress.aer.module.reviews.gallery.viewmodel.C7120e;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.module.productdesc.service.pojo.Block;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.nav.Nav;
import com.google.android.material.appbar.AppBarLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import ml.AbstractC19189a;
import ml.AbstractC19191c;
import ml.AbstractC19192d;
import nl.C19476a;
import nl.C19481f;
import org.jetbrains.annotations.NotNull;
import p364kf.C17759a;
import p483p3.AbstractC20042a;
import p645ue.AbstractC22210a;
import p649uj.AbstractC22255g;
import p650ul.AbstractC22262a;
import p754xq.AbstractC23029c;
import rd0.C20766f;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;
import tl.C21895c;
import va0.AbstractC22454i;
import va0.C22471z;
import zd0.C23396b;

@Metadata(m57990d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001k\b\u0000\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u0002:\u0002\u0088\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0005*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J'\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J+\u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004R\u001b\u00106\u001a\u0002018VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:R\u001d\u0010@\u001a\u0004\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u0010?R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00103\u001a\u0004\bB\u0010CR\u001d\u0010F\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00103\u001a\u0004\bE\u0010CR\u001d\u0010I\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u00103\u001a\u0004\bH\u0010CR\u001d\u0010N\u001a\u0004\u0018\u00010J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\bL\u0010MR\u001d\u0010Q\u001a\u0004\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u00103\u001a\u0004\bP\u0010?R\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u00103\u001a\u0004\bT\u0010UR\u001b\u0010Y\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u00103\u001a\u0004\bX\u0010UR\u001d\u0010\\\u001a\u0004\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u00103\u001a\u0004\b[\u0010?R\u0016\u0010_\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001b\u0010e\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u00103\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u00103\u001a\u0004\bv\u0010wR\u001b\u0010}\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u00103\u001a\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010^R\u0018\u0010\u0081\u0001\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010^R \u0010\u0086\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u00103\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0089\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/ui/ReviewsGalleryFragment;", "Lxq/c;", "Lcom/aliexpress/aer/core/navigation/presenter/j;", "<init>", "()V", "", "g6", "n6", "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;", "analyticsEventDto", "D6", "(Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;)V", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem;", "item", "h6", "(Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem;)V", "Landroidx/recyclerview/widget/RecyclerView;", "", "position", "w6", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "x6", "(I)V", "A6", "Landroid/view/View;", "view", "Landroid/view/animation/Animation;", "show", "hide", "B6", "(Landroid/view/View;Landroid/view/animation/Animation;Landroid/view/animation/Animation;)V", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description$Data;", ShareConstants.SHARE_DESC, "Z5", "(Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem$Description$Data;)Ljava/lang/Integer;", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "E3", "v3", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "J0", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/e;", "K0", "T5", "()Lsg/e;", "navigator", "", "L0", "c6", "()Ljava/lang/String;", ShareConstants.SHARE_TITLE, "M0", "Y5", "()Ljava/lang/Integer;", "N0", "d6", "totalCount", "O0", "W5", "pageSize", "Lzd0/b;", "P0", "R5", "()Lzd0/b;", "eventsController", "Q0", "S5", "mixerEventName", "", "R0", "U5", "()Z", "needLeftTopBarButton", "S0", "i6", "isMuted", "T0", "V5", "output", "U0", "Z", "hasReview", "Lnl/f;", "V0", "Lby/kirich1409/viewbindingdelegate/f;", "e6", "()Lnl/f;", "viewBinding", "Lnl/a;", "W0", "a6", "()Lnl/a;", "reviewBinding", "com/aliexpress/aer/module/reviews/gallery/ui/ReviewsGalleryFragment$f", "X0", "Lcom/aliexpress/aer/module/reviews/gallery/ui/ReviewsGalleryFragment$f;", "swipeBackListener", "Lcom/aliexpress/aer/module/reviews/gallery/ui/c;", "Y0", "X5", "()Lcom/aliexpress/aer/module/reviews/gallery/ui/c;", "pagerAdapter", "Ltl/c;", "Z0", "b6", "()Ltl/c;", "thumbnailsAdapter", "Lcom/aliexpress/aer/module/reviews/gallery/ui/a;", "a1", "Q5", "()Lcom/aliexpress/aer/module/reviews/gallery/ui/a;", "centerSmoothScroller", "b1", "isPagerScrolled", "c1", "isFullScreenMode", "Lcom/aliexpress/aer/module/reviews/gallery/viewmodel/d;", "d1", "f6", "()Lcom/aliexpress/aer/module/reviews/gallery/viewmodel/d;", "viewModel", "e1", "a", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewsGalleryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewsGalleryFragment.kt\ncom/aliexpress/aer/module/reviews/gallery/ui/ReviewsGalleryFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,607:1\n15#2,11:608\n68#3,3:619\n68#3,3:622\n106#4,15:625\n262#5,2:640\n260#5:656\n29#6,2:642\n29#6,2:644\n31#6:648\n31#6:649\n216#7,2:646\n216#7:655\n217#7:657\n11228#8:650\n11563#8,3:651\n1#9:654\n*S KotlinDebug\n*F\n+ 1 ReviewsGalleryFragment.kt\ncom/aliexpress/aer/module/reviews/gallery/ui/ReviewsGalleryFragment\n*L\n69#1:608,11\n112#1:619,3\n113#1:622,3\n176#1:625,15\n222#1:640,2\n496#1:656\n419#1:642,2\n421#1:644,2\n421#1:648\n419#1:649\n422#1:646,2\n495#1:655\n495#1:657\n437#1:650\n437#1:651,3\n*E\n"})
/* loaded from: classes4.dex */
public final class ReviewsGalleryFragment extends AbstractC23029c implements InterfaceC5175j {

    /* renamed from: U0, reason: from kotlin metadata */
    public boolean hasReview;

    /* renamed from: b1, reason: from kotlin metadata */
    public boolean isPagerScrolled;

    /* renamed from: c1, reason: from kotlin metadata */
    public boolean isFullScreenMode;

    /* renamed from: d1, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: f1 */
    public static final /* synthetic */ KProperty[] f22231f1 = {Reflection.property1(new PropertyReference1Impl(ReviewsGalleryFragment.class, "viewBinding", "getViewBinding()Lcom/aliexpress/aer/module/gallery/databinding/ReviewsGalleryFragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(ReviewsGalleryFragment.class, "reviewBinding", "getReviewBinding()Lcom/aliexpress/aer/module/gallery/databinding/GalleryReviewBinding;", 0))};

    /* renamed from: e1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: J0, reason: from kotlin metadata */
    public final Lazy presenter = LazyKt.lazy(new C7064e(this, 0, this));

    /* renamed from: K0, reason: from kotlin metadata */
    public final Lazy navigator = AbstractC21542i.m69149b(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26965l6(this.f22343a);
        }
    });

    /* renamed from: L0, reason: from kotlin metadata */
    public final Lazy title = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.b0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26990z6(this.f22294a);
        }
    });

    /* renamed from: M0, reason: from kotlin metadata */
    public final Lazy position = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.c0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26984v6(this.f22314a);
        }
    });

    /* renamed from: N0, reason: from kotlin metadata */
    public final Lazy totalCount = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26933C6(this.f22331a);
        }
    });

    /* renamed from: O0, reason: from kotlin metadata */
    public final Lazy pageSize = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26978s6(this.f22333a);
        }
    });

    /* renamed from: P0, reason: from kotlin metadata */
    public final Lazy eventsController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26947P5(this.f22334a);
        }
    });

    /* renamed from: Q0, reason: from kotlin metadata */
    public final Lazy mixerEventName = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26963k6(this.f22335a);
        }
    });

    /* renamed from: R0, reason: from kotlin metadata */
    public final Lazy needLeftTopBarButton = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.q
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ReviewsGalleryFragment.m26967m6(this.f22336a));
        }
    });

    /* renamed from: S0, reason: from kotlin metadata */
    public final Lazy isMuted = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ReviewsGalleryFragment.m26961j6(this.f22337a));
        }
    });

    /* renamed from: T0, reason: from kotlin metadata */
    public final Lazy output = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.s
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26976r6(this.f22338a);
        }
    });

    /* renamed from: V0, reason: from kotlin metadata */
    public final InterfaceC3469f viewBinding = AbstractC3468e.m15365a(this, new Function1<ReviewsGalleryFragment, C19481f>() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$special$$inlined$viewBindingFragment$default$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final C19481f invoke(@NotNull ReviewsGalleryFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return C19481f.m62429a(fragment.m9628u4());
        }
    });

    /* renamed from: W0, reason: from kotlin metadata */
    public final InterfaceC3469f reviewBinding = AbstractC3468e.m15365a(this, new Function1<ReviewsGalleryFragment, C19476a>() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$special$$inlined$viewBindingFragment$default$2
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final C19476a invoke(@NotNull ReviewsGalleryFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return C19476a.m62417a(fragment.m9628u4());
        }
    });

    /* renamed from: X0, reason: from kotlin metadata */
    public final C7065f swipeBackListener = new C7065f();

    /* renamed from: Y0, reason: from kotlin metadata */
    public final Lazy pagerAdapter = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.x
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26980t6(this.f22344a);
        }
    });

    /* renamed from: Z0, reason: from kotlin metadata */
    public final Lazy thumbnailsAdapter = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26988y6(this.f22345a);
        }
    });

    /* renamed from: a1, reason: from kotlin metadata */
    public final Lazy centerSmoothScroller = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.z
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReviewsGalleryFragment.m26946O5(this.f22346a);
        }
    });

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Fragment m27012a(String str, Long l11, Long l12, String str2, String str3, String str4, String str5, String str6, String str7, boolean z11, boolean z12, String str8) {
            ReviewsGalleryFragment reviewsGalleryFragment = new ReviewsGalleryFragment();
            reviewsGalleryFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to(ShareConstants.SHARE_TITLE, str), TuplesKt.m57998to("productId", l11), TuplesKt.m57998to("productSource", l12), TuplesKt.m57998to("totalCount", str2), TuplesKt.m57998to("position", str3), TuplesKt.m57998to("paginationPageSize", str4), TuplesKt.m57998to(Block.BLOCK_TYPE_MEDIA, str5), TuplesKt.m57998to("mixerId", str6), TuplesKt.m57998to("mixerEventName", str7), TuplesKt.m57998to("needLeftTopBarButton", Boolean.valueOf(z11)), TuplesKt.m57998to("isMuted", Boolean.valueOf(z12)), TuplesKt.m57998to("output", str8)));
            return reviewsGalleryFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$b */
    public static final class C7061b extends RecyclerView.AbstractC2567i {

        /* renamed from: b */
        public final /* synthetic */ C19481f f22254b;

        public C7061b(C19481f c19481f) {
            this.f22254b = c19481f;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: d */
        public void mo11124d(int i11, int i12) {
            GalleryItem.Media media;
            super.mo11124d(i11, i12);
            Integer numM27000Y5 = ReviewsGalleryFragment.this.m27000Y5();
            int iIntValue = numM27000Y5 != null ? numM27000Y5.intValue() : 0;
            Integer numM26998W5 = ReviewsGalleryFragment.this.m26998W5();
            int iIntValue2 = iIntValue % (numM26998W5 != null ? numM26998W5.intValue() : 1);
            this.f22254b.f57124f.m13491j(iIntValue2, false);
            ReviewsGalleryFragment.this.m27003b6().m69936T(iIntValue2);
            ReviewsGalleryFragment reviewsGalleryFragment = ReviewsGalleryFragment.this;
            RecyclerView thumbnailsList = this.f22254b.f57126h;
            Intrinsics.checkNotNullExpressionValue(thumbnailsList, "thumbnailsList");
            reviewsGalleryFragment.m27010w6(thumbnailsList, iIntValue2);
            GalleryItem galleryItemM27064V = ReviewsGalleryFragment.this.m26999X5().m27064V(iIntValue2);
            if (Intrinsics.areEqual((galleryItemM27064V == null || (media = galleryItemM27064V.getMedia()) == null) ? null : media.getType(), "video")) {
                AppCompatImageView searchByPhoto = this.f22254b.f57123e.f57118g;
                Intrinsics.checkNotNullExpressionValue(searchByPhoto, "searchByPhoto");
                searchByPhoto.setVisibility(8);
            } else {
                AppCompatImageView searchByPhoto2 = this.f22254b.f57123e.f57118g;
                Intrinsics.checkNotNullExpressionValue(searchByPhoto2, "searchByPhoto");
                searchByPhoto2.setVisibility(ReviewsGalleryFragment.this.m26996U5() ? 0 : 8);
            }
            ReviewsGalleryFragment.this.m26999X5().mo11880I(this);
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$c */
    public static final class C7062c extends ViewPager2.AbstractC2861i {

        /* renamed from: b */
        public final /* synthetic */ C19481f f22256b;

        /* renamed from: c */
        public final /* synthetic */ ViewPager2 f22257c;

        public C7062c(C19481f c19481f, ViewPager2 viewPager2) {
            this.f22256b = c19481f;
            this.f22257c = viewPager2;
        }

        /* renamed from: e */
        public static final void m27014e(ReviewsGalleryFragment reviewsGalleryFragment, GalleryItem.Description.Data data, View view) {
            String reviewUrl;
            if (!C17759a.m57808F0()) {
                Nav.m30740h(reviewsGalleryFragment.m9619r4()).m30750D(data != null ? data.getReviewUrl() : null);
                return;
            }
            InterfaceC21538e interfaceC21538eM26949T5 = reviewsGalleryFragment.m26949T5();
            if (data == null || (reviewUrl = data.getReviewUrl()) == null) {
                return;
            }
            InterfaceC21538e.b.m69139c(interfaceC21538eM26949T5, reviewUrl, null, null, 6, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: b */
        public void mo13522b(int i11, float f11, int i12) {
            ReviewsGalleryFragment.this.isPagerScrolled = true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: c */
        public void mo13502c(int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            int i12;
            C23396b c23396bM26948R5;
            String strM26995S5 = ReviewsGalleryFragment.this.m26995S5();
            if (strM26995S5 != null && (c23396bM26948R5 = ReviewsGalleryFragment.this.m26948R5()) != null) {
                C23396b.m74045g(c23396bM26948R5, strM26995S5, AbstractC22454i.m71699b(Integer.valueOf(i11)), null, 4, null);
            }
            HashMap mapM27065W = ReviewsGalleryFragment.this.m26999X5().m27065W();
            C19481f c19481f = this.f22256b;
            ReviewsGalleryFragment reviewsGalleryFragment = ReviewsGalleryFragment.this;
            Iterator it = mapM27065W.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Number) entry.getKey()).intValue() != i11) {
                    ((AEVideoPlayerView) entry.getValue()).pause();
                    AppCompatImageView searchByPhoto = c19481f.f57123e.f57118g;
                    Intrinsics.checkNotNullExpressionValue(searchByPhoto, "searchByPhoto");
                    searchByPhoto.setVisibility(reviewsGalleryFragment.m26996U5() ? 0 : 8);
                } else {
                    ((AEVideoPlayerView) entry.getValue()).resume();
                    AppCompatImageView searchByPhoto2 = c19481f.f57123e.f57118g;
                    Intrinsics.checkNotNullExpressionValue(searchByPhoto2, "searchByPhoto");
                    searchByPhoto2.setVisibility(8);
                }
            }
            ReviewsGalleryFragment.this.m27003b6().m69936T(i11);
            if (ReviewsGalleryFragment.this.isPagerScrolled) {
                ReviewsGalleryFragment reviewsGalleryFragment2 = ReviewsGalleryFragment.this;
                RecyclerView thumbnailsList = this.f22256b.f57126h;
                Intrinsics.checkNotNullExpressionValue(thumbnailsList, "thumbnailsList");
                reviewsGalleryFragment2.m27010w6(thumbnailsList, i11);
                ReviewsGalleryFragment.this.isPagerScrolled = false;
            }
            GalleryItem galleryItemM27064V = ReviewsGalleryFragment.this.m26999X5().m27064V(i11);
            if (galleryItemM27064V != null) {
                ReviewsGalleryFragment.this.m27011x6(galleryItemM27064V.getId());
            }
            GalleryItem galleryItemM27064V2 = ReviewsGalleryFragment.this.m26999X5().m27064V(i11);
            GalleryItem.Description description = galleryItemM27064V2 != null ? galleryItemM27064V2.getDescription() : null;
            final GalleryItem.Description.Data data = description instanceof GalleryItem.Description.Data ? (GalleryItem.Description.Data) description : null;
            ReviewsGalleryFragment.this.hasReview = data != null;
            Group reviewGroup = ReviewsGalleryFragment.this.m27002a6().f57096k;
            Intrinsics.checkNotNullExpressionValue(reviewGroup, "reviewGroup");
            if (reviewGroup.getVisibility() != 0 && !ReviewsGalleryFragment.this.isFullScreenMode) {
                i12 = 1;
            }
            if (ReviewsGalleryFragment.this.hasReview && i12 != 0) {
                Group reviewGroup2 = ReviewsGalleryFragment.this.m27002a6().f57096k;
                Intrinsics.checkNotNullExpressionValue(reviewGroup2, "reviewGroup");
                AbstractC22255g.m70904d(reviewGroup2);
            }
            C19476a c19476aM27002a6 = ReviewsGalleryFragment.this.m27002a6();
            final ReviewsGalleryFragment reviewsGalleryFragment3 = ReviewsGalleryFragment.this;
            ViewPager2 viewPager2 = this.f22257c;
            String content = data != null ? data.getContent() : null;
            if (content == null || StringsKt.isBlank(content)) {
                AppCompatTextView reviewText = c19476aM27002a6.f57098m;
                Intrinsics.checkNotNullExpressionValue(reviewText, "reviewText");
                AbstractC22255g.m70901a(reviewText);
            } else {
                Group reviewGroup3 = c19476aM27002a6.f57096k;
                Intrinsics.checkNotNullExpressionValue(reviewGroup3, "reviewGroup");
                if (reviewGroup3.getVisibility() == 0) {
                    AppCompatTextView reviewText2 = c19476aM27002a6.f57098m;
                    Intrinsics.checkNotNullExpressionValue(reviewText2, "reviewText");
                    AbstractC22255g.m70904d(reviewText2);
                }
                c19476aM27002a6.f57098m.setText(data != null ? data.getContent() : null);
            }
            String userName = data != null ? data.getUserName() : null;
            if (userName != null && !StringsKt.isBlank(userName)) {
                Group reviewGroup4 = c19476aM27002a6.f57096k;
                Intrinsics.checkNotNullExpressionValue(reviewGroup4, "reviewGroup");
                if (reviewGroup4.getVisibility() == 0) {
                    AppCompatTextView reviewText3 = c19476aM27002a6.f57098m;
                    Intrinsics.checkNotNullExpressionValue(reviewText3, "reviewText");
                    AbstractC22255g.m70904d(reviewText3);
                }
                c19476aM27002a6.f57094i.setText(data != null ? data.getUserName() : null);
            }
            String profileImage = data != null ? data.getProfileImage() : null;
            if (profileImage == null || profileImage.length() == 0) {
                c19476aM27002a6.f57090e.setImageDrawable(null);
                FrameLayout authorFrame = c19476aM27002a6.f57087b;
                Intrinsics.checkNotNullExpressionValue(authorFrame, "authorFrame");
                AbstractC22255g.m70901a(authorFrame);
            } else {
                Group reviewGroup5 = c19476aM27002a6.f57096k;
                Intrinsics.checkNotNullExpressionValue(reviewGroup5, "reviewGroup");
                if (reviewGroup5.getVisibility() == 0) {
                    FrameLayout authorFrame2 = c19476aM27002a6.f57087b;
                    Intrinsics.checkNotNullExpressionValue(authorFrame2, "authorFrame");
                    AbstractC22255g.m70904d(authorFrame2);
                }
                AppCompatImageView imgAuthor = c19476aM27002a6.f57090e;
                Intrinsics.checkNotNullExpressionValue(imgAuthor, "imgAuthor");
                AbstractC22262a.m70922c(imgAuthor, data != null ? data.getProfileImage() : null);
            }
            String countryImage = data != null ? data.getCountryImage() : null;
            if (countryImage == null || countryImage.length() == 0) {
                c19476aM27002a6.f57091f.setImageDrawable(null);
                FrameLayout flagFrame = c19476aM27002a6.f57089d;
                Intrinsics.checkNotNullExpressionValue(flagFrame, "flagFrame");
                AbstractC22255g.m70901a(flagFrame);
            } else {
                Group reviewGroup6 = c19476aM27002a6.f57096k;
                Intrinsics.checkNotNullExpressionValue(reviewGroup6, "reviewGroup");
                if (reviewGroup6.getVisibility() == 0) {
                    FrameLayout flagFrame2 = c19476aM27002a6.f57089d;
                    Intrinsics.checkNotNullExpressionValue(flagFrame2, "flagFrame");
                    AbstractC22255g.m70904d(flagFrame2);
                }
                AppCompatImageView imgAuthorFlag = c19476aM27002a6.f57091f;
                Intrinsics.checkNotNullExpressionValue(imgAuthorFlag, "imgAuthorFlag");
                AbstractC22262a.m70922c(imgAuthorFlag, data != null ? data.getCountryImage() : null);
            }
            if ((data != null ? Integer.valueOf(data.getGrade()) : null) == null || data.getGrade() <= 0 || data.getGrade() >= 6) {
                c19476aM27002a6.f57095j.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                Integer numM27001Z5 = reviewsGalleryFragment3.m27001Z5(data);
                if (numM27001Z5 != null) {
                    c19476aM27002a6.f57095j.setCompoundDrawablesWithIntrinsicBounds(AbstractC1576a.m7004f(viewPager2.getResources(), numM27001Z5.intValue(), viewPager2.getContext().getTheme()), (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
            String reviewUrl = data != null ? data.getReviewUrl() : null;
            if (reviewUrl == null || reviewUrl.length() == 0) {
                View clickContainer = c19476aM27002a6.f57088c;
                Intrinsics.checkNotNullExpressionValue(clickContainer, "clickContainer");
                AbstractC22255g.m70901a(clickContainer);
                c19476aM27002a6.f57088c.setOnClickListener(null);
                return;
            }
            Group reviewGroup7 = c19476aM27002a6.f57096k;
            Intrinsics.checkNotNullExpressionValue(reviewGroup7, "reviewGroup");
            if (reviewGroup7.getVisibility() == 0) {
                View clickContainer2 = c19476aM27002a6.f57088c;
                Intrinsics.checkNotNullExpressionValue(clickContainer2, "clickContainer");
                AbstractC22255g.m70904d(clickContainer2);
            }
            c19476aM27002a6.f57088c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewsGalleryFragment.C7062c.m27014e(reviewsGalleryFragment3, data, view);
                }
            });
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$d */
    public static final class C7063d extends RecyclerView.AbstractC2575q {
        public C7063d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: b */
        public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            ReviewsGalleryFragment.this.isPagerScrolled = false;
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$e */
    public static final class C7064e implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f22259a;

        /* renamed from: b */
        public final /* synthetic */ int f22260b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f22261c;

        public C7064e(Fragment fragment, int i11, Fragment fragment2) {
            this.f22259a = fragment;
            this.f22260b = i11;
            this.f22261c = fragment2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20978d(InterfaceC5141d.f17912a, this.f22259a, this.f22261c.m9502A2(), this.f22260b);
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$f */
    public static final class C7065f implements SwipeBackLayout.InterfaceC7072c {

        /* renamed from: a */
        public boolean f22262a;

        public C7065f() {
        }

        @Override // com.aliexpress.aer.module.reviews.gallery.p080ui.SwipeBackLayout.InterfaceC7072c
        /* renamed from: a */
        public void mo27016a(float f11, float f12) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            C19481f c19481fM27005e6 = ReviewsGalleryFragment.this.m27005e6();
            ReviewsGalleryFragment reviewsGalleryFragment = ReviewsGalleryFragment.this;
            if (!this.f22262a) {
                reviewsGalleryFragment.m27009n6();
                this.f22262a = true;
            }
            if (f11 == 0.0f) {
                m27018c();
                this.f22262a = false;
            }
            float f13 = 1 - f12;
            c19481fM27005e6.f57121c.setAlpha(f13);
            c19481fM27005e6.f57123e.f57114c.setAlpha(f13);
            reviewsGalleryFragment.m27002a6().f57096k.setAlpha(f13);
            c19481fM27005e6.f57126h.setAlpha(f13);
        }

        /* renamed from: b */
        public void m27017b() throws IllegalStateException {
            if (this.f22262a) {
                return;
            }
            ReviewsGalleryFragment.this.m27009n6();
        }

        /* renamed from: c */
        public final void m27018c() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) ReviewsGalleryFragment.this.m26999X5().m27065W().get(Integer.valueOf(ReviewsGalleryFragment.this.m27003b6().m69933Q()));
            if (aEVideoPlayerView == null || !aEVideoPlayerView.mo29538f()) {
                return;
            }
            aEVideoPlayerView.resume();
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$g */
    public static final class C7066g implements C21895c.c {
        public C7066g() {
        }

        @Override // tl.C21895c.c
        /* renamed from: a */
        public void mo27019a(int i11) {
            ReviewsGalleryFragment.this.m27005e6().f57124f.setCurrentItem(i11);
            ReviewsGalleryFragment.this.isPagerScrolled = false;
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$h */
    public static final class AnimationAnimationListenerC7067h implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f22265a;

        /* renamed from: b */
        public final /* synthetic */ int f22266b;

        public AnimationAnimationListenerC7067h(View view, int i11) {
            this.f22265a = view;
            this.f22266b = i11;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.f22265a.setVisibility(this.f22266b);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public ReviewsGalleryFragment() {
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsGalleryFragment.m26936E6(this.f22292a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(C7119d.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$special$$inlined$viewModels$default$4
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

    /* renamed from: C6 */
    public static final Integer m26933C6(ReviewsGalleryFragment reviewsGalleryFragment) {
        String string;
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("totalCount")) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(string);
    }

    /* renamed from: E6 */
    public static final C2169q0.b m26936E6(ReviewsGalleryFragment reviewsGalleryFragment) {
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        Long lValueOf = bundleM9588h2 != null ? Long.valueOf(bundleM9588h2.getLong("productId", -1L)) : null;
        Long l11 = (lValueOf != null && lValueOf.longValue() == -1) ? null : lValueOf;
        Bundle bundleM9588h22 = reviewsGalleryFragment.m9588h2();
        Long lValueOf2 = bundleM9588h22 != null ? Long.valueOf(bundleM9588h22.getLong("productSource", -1L)) : null;
        Long l12 = (lValueOf2 != null && lValueOf2.longValue() == -1) ? null : lValueOf2;
        Integer numM27000Y5 = reviewsGalleryFragment.m27000Y5();
        int iIntValue = numM27000Y5 != null ? numM27000Y5.intValue() : 0;
        Integer numM26998W5 = reviewsGalleryFragment.m26998W5();
        int iIntValue2 = numM26998W5 != null ? numM26998W5.intValue() : 0;
        Integer numM27004d6 = reviewsGalleryFragment.m27004d6();
        int iIntValue3 = numM27004d6 != null ? numM27004d6.intValue() : 0;
        Bundle bundleM9588h23 = reviewsGalleryFragment.m9588h2();
        String string = bundleM9588h23 != null ? bundleM9588h23.getString(Block.BLOCK_TYPE_MEDIA) : null;
        Intrinsics.checkNotNull(string);
        return new C7120e(l11, l12, iIntValue, iIntValue2, iIntValue3, string);
    }

    /* renamed from: O5 */
    public static final C7075a m26946O5(ReviewsGalleryFragment reviewsGalleryFragment) {
        return new C7075a(reviewsGalleryFragment.m9619r4());
    }

    /* renamed from: P5 */
    public static final C23396b m26947P5(ReviewsGalleryFragment reviewsGalleryFragment) {
        String string;
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("mixerId")) == null) {
            return null;
        }
        return new C23396b(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public final C23396b m26948R5() {
        return (C23396b) this.eventsController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public final InterfaceC21538e m26949T5() {
        return (InterfaceC21538e) this.navigator.getValue();
    }

    /* renamed from: c6 */
    private final String m26952c6() {
        return (String) this.title.getValue();
    }

    /* renamed from: i6 */
    private final boolean m26959i6() {
        return ((Boolean) this.isMuted.getValue()).booleanValue();
    }

    /* renamed from: j6 */
    public static final boolean m26961j6(ReviewsGalleryFragment reviewsGalleryFragment) {
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getBoolean("isMuted", true);
        }
        return true;
    }

    /* renamed from: k6 */
    public static final String m26963k6(ReviewsGalleryFragment reviewsGalleryFragment) {
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getString("mixerEventName");
        }
        return null;
    }

    /* renamed from: l6 */
    public static final InterfaceC5141d m26965l6(ReviewsGalleryFragment reviewsGalleryFragment) {
        return reviewsGalleryFragment.mo20627C0();
    }

    /* renamed from: m6 */
    public static final boolean m26967m6(ReviewsGalleryFragment reviewsGalleryFragment) {
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getBoolean("needLeftTopBarButton", true);
        }
        return true;
    }

    /* renamed from: o6 */
    public static final Unit m26970o6(ReviewsGalleryFragment reviewsGalleryFragment) {
        reviewsGalleryFragment.m26991A6();
        return Unit.INSTANCE;
    }

    /* renamed from: p6 */
    public static final void m26972p6(C19481f c19481f, ReviewsGalleryFragment reviewsGalleryFragment, View view) {
        int currentItem = c19481f.f57124f.getCurrentItem();
        if (currentItem < reviewsGalleryFragment.m26999X5().mo11122g()) {
            reviewsGalleryFragment.m27008h6(reviewsGalleryFragment.m26999X5().m27064V(currentItem));
        }
    }

    /* renamed from: q6 */
    public static final void m26974q6(ReviewsGalleryFragment reviewsGalleryFragment, View view) {
        FragmentActivity fragmentActivityM9576d2 = reviewsGalleryFragment.m9576d2();
        if (fragmentActivityM9576d2 != null) {
            fragmentActivityM9576d2.onBackPressed();
        }
    }

    /* renamed from: r6 */
    public static final String m26976r6(ReviewsGalleryFragment reviewsGalleryFragment) {
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getString("output");
        }
        return null;
    }

    /* renamed from: s6 */
    public static final Integer m26978s6(ReviewsGalleryFragment reviewsGalleryFragment) {
        String string;
        Integer intOrNull;
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        return (bundleM9588h2 == null || (string = bundleM9588h2.getString("paginationPageSize")) == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) ? reviewsGalleryFragment.m27004d6() : intOrNull;
    }

    /* renamed from: t6 */
    public static final C7079c m26980t6(final ReviewsGalleryFragment reviewsGalleryFragment) {
        return new C7079c(reviewsGalleryFragment.m26959i6(), reviewsGalleryFragment.m26948R5(), new ReviewsGalleryFragment$pagerAdapter$2$1(reviewsGalleryFragment), new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ReviewsGalleryFragment.m26982u6(this.f22339a));
            }
        });
    }

    /* renamed from: u6 */
    public static final int m26982u6(ReviewsGalleryFragment reviewsGalleryFragment) {
        RecyclerView thumbnailsList = reviewsGalleryFragment.m27005e6().f57126h;
        Intrinsics.checkNotNullExpressionValue(thumbnailsList, "thumbnailsList");
        return AbstractC22262a.m70921b(thumbnailsList);
    }

    /* renamed from: v6 */
    public static final Integer m26984v6(ReviewsGalleryFragment reviewsGalleryFragment) {
        String string;
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("position")) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(string);
    }

    /* renamed from: y6 */
    public static final C21895c m26988y6(ReviewsGalleryFragment reviewsGalleryFragment) {
        return new C21895c(reviewsGalleryFragment.new C7066g());
    }

    /* renamed from: z6 */
    public static final String m26990z6(ReviewsGalleryFragment reviewsGalleryFragment) {
        Bundle bundleM9588h2 = reviewsGalleryFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getString(ShareConstants.SHARE_TITLE);
        }
        return null;
    }

    /* renamed from: A6 */
    public final void m26991A6() {
        C19481f c19481fM27005e6 = m27005e6();
        this.isFullScreenMode = !this.isFullScreenMode;
        m27002a6().f57096k.clearAnimation();
        c19481fM27005e6.f57123e.f57114c.clearAnimation();
        c19481fM27005e6.f57126h.clearAnimation();
        Iterator it = m26999X5().m27065W().entrySet().iterator();
        while (it.hasNext()) {
            AEBaseVideoControllerView mController = ((AEVideoPlayerView) ((Map.Entry) it.next()).getValue()).getMController();
            AEDetailVideoControllerView aEDetailVideoControllerView = mController instanceof AEDetailVideoControllerView ? (AEDetailVideoControllerView) mController : null;
            if (aEDetailVideoControllerView != null) {
                RecyclerView thumbnailsList = c19481fM27005e6.f57126h;
                Intrinsics.checkNotNullExpressionValue(thumbnailsList, "thumbnailsList");
                aEDetailVideoControllerView.setNavigationVisible(!(thumbnailsList.getVisibility() == 0));
            }
        }
        if (this.hasReview) {
            Group reviewGroup = m27002a6().f57096k;
            Intrinsics.checkNotNullExpressionValue(reviewGroup, "reviewGroup");
            m26992B6(reviewGroup, new AlphaAnimation(0.0f, 1.0f), new AlphaAnimation(1.0f, 0.0f));
        }
        AppBarLayout appbarContainer = c19481fM27005e6.f57123e.f57114c;
        Intrinsics.checkNotNullExpressionValue(appbarContainer, "appbarContainer");
        m26992B6(appbarContainer, new AlphaAnimation(0.0f, 1.0f), new AlphaAnimation(1.0f, 0.0f));
        RecyclerView thumbnailsList2 = c19481fM27005e6.f57126h;
        Intrinsics.checkNotNullExpressionValue(thumbnailsList2, "thumbnailsList");
        m26992B6(thumbnailsList2, new AlphaAnimation(0.0f, 1.0f), new AlphaAnimation(1.0f, 0.0f));
        Group backgroundGradientGroup = c19481fM27005e6.f57120b;
        Intrinsics.checkNotNullExpressionValue(backgroundGradientGroup, "backgroundGradientGroup");
        m26992B6(backgroundGradientGroup, new AlphaAnimation(0.0f, 1.0f), new AlphaAnimation(1.0f, 0.0f));
    }

    /* renamed from: B6 */
    public final void m26992B6(View view, Animation show, Animation hide) {
        int i11 = view.getVisibility() == 0 ? 4 : 0;
        if (view.getVisibility() == 0) {
            show = hide;
        }
        show.setDuration(400L);
        show.setAnimationListener(new AnimationAnimationListenerC7067h(view, i11));
        view.startAnimation(show);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* renamed from: D6 */
    public final void m26993D6(AnalyticsEventDto analyticsEventDto) {
        C3675a c3675aM15903d;
        String strM26997V5 = m26997V5();
        if (strM26997V5 != null) {
            GalleryAnalyticOutput[] galleryAnalyticOutputArrValues = GalleryAnalyticOutput.values();
            ArrayList arrayList = new ArrayList(galleryAnalyticOutputArrValues.length);
            for (GalleryAnalyticOutput galleryAnalyticOutput : galleryAnalyticOutputArrValues) {
                arrayList.add(galleryAnalyticOutput.getOutputName());
            }
            Integer numValueOf = Integer.valueOf(arrayList.indexOf(strM26997V5));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf == null || (c3675aM15903d = C3675a.f12542e.m15903d(analyticsEventDto.getName(), analyticsEventDto.getSpmC(), analyticsEventDto.getSpmD(), analyticsEventDto.getParams())) == null) {
                return;
            }
            AbstractC22210a.m70841a(c3675aM15903d);
        }
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        this.swipeBackListener.m27017b();
        super.mo9515E3();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo9538M3(android.view.View r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.module.reviews.gallery.p080ui.ReviewsGalleryFragment.mo9538M3(android.view.View, android.os.Bundle):void");
    }

    /* renamed from: Q5 */
    public final C7075a m26994Q5() {
        return (C7075a) this.centerSmoothScroller.getValue();
    }

    /* renamed from: S5 */
    public final String m26995S5() {
        return (String) this.mixerEventName.getValue();
    }

    /* renamed from: U5 */
    public final boolean m26996U5() {
        return ((Boolean) this.needLeftTopBarButton.getValue()).booleanValue();
    }

    /* renamed from: V5 */
    public final String m26997V5() {
        return (String) this.output.getValue();
    }

    /* renamed from: W5 */
    public final Integer m26998W5() {
        return (Integer) this.pageSize.getValue();
    }

    /* renamed from: X5 */
    public final C7079c m26999X5() {
        return (C7079c) this.pagerAdapter.getValue();
    }

    /* renamed from: Y5 */
    public final Integer m27000Y5() {
        return (Integer) this.position.getValue();
    }

    /* renamed from: Z5 */
    public final Integer m27001Z5(GalleryItem.Description.Data desc) {
        int grade = desc.getGrade();
        if (grade == 1) {
            return Integer.valueOf(AbstractC19189a.f55929a);
        }
        if (grade == 2) {
            return Integer.valueOf(AbstractC19189a.f55930b);
        }
        if (grade == 3) {
            return Integer.valueOf(AbstractC19189a.f55931c);
        }
        if (grade == 4) {
            return Integer.valueOf(AbstractC19189a.f55932d);
        }
        if (grade != 5) {
            return null;
        }
        return Integer.valueOf(AbstractC19189a.f55933e);
    }

    /* renamed from: a6 */
    public final C19476a m27002a6() {
        return (C19476a) this.reviewBinding.getValue(this, f22231f1[1]);
    }

    /* renamed from: b6 */
    public final C21895c m27003b6() {
        return (C21895c) this.thumbnailsAdapter.getValue();
    }

    /* renamed from: d6 */
    public final Integer m27004d6() {
        return (Integer) this.totalCount.getValue();
    }

    /* renamed from: e6 */
    public final C19481f m27005e6() {
        return (C19481f) this.viewBinding.getValue(this, f22231f1[0]);
    }

    /* renamed from: f6 */
    public final C7119d m27006f6() {
        return (C7119d) this.viewModel.getValue();
    }

    /* renamed from: g6 */
    public final void m27007g6() {
        m27005e6().f57126h.setVisibility(8);
    }

    /* renamed from: h6 */
    public final void m27008h6(GalleryItem item) {
        GalleryItem.Media media;
        String url;
        if (item == null || (media = item.getMedia()) == null || (url = media.getUrl()) == null) {
            return;
        }
        if (C17759a.m57808F0()) {
            InterfaceC21538e interfaceC21538eM26949T5 = m26949T5();
            Uri uri = Uri.parse("https://m.aliexpress.com/app/imagesearch/uploading.html");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            InterfaceC21538e.b.m69138b(interfaceC21538eM26949T5, uri, MapsKt.mapOf(TuplesKt.m57998to("imageurl", url), TuplesKt.m57998to("searchTrigger", "reviewScreen-image")), null, 4, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("imageurl", url);
        bundle.putString("searchTrigger", "reviewScreen-image");
        Nav.m30740h(m9619r4()).m30755I(bundle).m30750D("https://m.aliexpress.com/app/imagesearch/uploading.html");
    }

    /* renamed from: n6 */
    public final void m27009n6() throws IllegalStateException {
        Collection collectionValues = m26999X5().m27065W().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) CollectionsKt.firstOrNull(collectionValues);
        if (aEVideoPlayerView != null) {
            aEVideoPlayerView.pause();
        }
        Boolean boolValueOf = aEVideoPlayerView != null ? Boolean.valueOf(aEVideoPlayerView.getMMute()) : null;
        C23396b c23396bM26948R5 = m26948R5();
        if (c23396bM26948R5 != null) {
            C22471z c22471z = new C22471z();
            c22471z.m71746b("isMuted", AbstractC22454i.m71698a(Boolean.valueOf(boolValueOf != null ? boolValueOf.booleanValue() : true)));
            C22471z c22471z2 = new C22471z();
            Iterator it = m26999X5().m27065W().entrySet().iterator();
            while (it.hasNext()) {
                c22471z2.m71746b(String.valueOf(((Number) ((Map.Entry) it.next()).getKey()).intValue()), AbstractC22454i.m71699b(Double.valueOf(((AEVideoPlayerView) r4.getValue()).getCurrentPosition() / 1000)));
            }
            Unit unit = Unit.INSTANCE;
            c22471z.m71746b("videoCurrentPlaybackTimes", c22471z2.m71745a());
            C23396b.m74045g(c23396bM26948R5, "onFullScreenMediaWillDismiss", c22471z.m71745a(), null, 4, null);
        }
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        C20766f.f61365a.m66502f(this);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(AbstractC19191c.f55971e, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        m27005e6().f57125g.setOnSwipeBackListener(null);
        m26999X5().m27068a0(null);
        C23396b c23396bM26948R5 = m26948R5();
        if (c23396bM26948R5 != null) {
            C23396b.m74045g(c23396bM26948R5, "onFullScreenMediaDidDismiss", Unit.INSTANCE, null, 4, null);
        }
        super.mo792v3();
    }

    /* renamed from: w6 */
    public final void m27010w6(RecyclerView recyclerView, int i11) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        m26994Q5().m12064p(i11);
        ((LinearLayoutManager) layoutManager).startSmoothScroll(m26994Q5());
    }

    /* renamed from: x6 */
    public final void m27011x6(int position) {
        m27005e6().f57123e.f57115d.setText(m9520G2().getString(AbstractC19192d.f55973a, Integer.valueOf(position + 1), m27004d6()));
    }
}
