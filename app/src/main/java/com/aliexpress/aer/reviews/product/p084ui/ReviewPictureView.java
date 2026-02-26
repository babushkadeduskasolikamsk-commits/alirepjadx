package com.aliexpress.aer.reviews.product.p084ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.AbstractC1576a;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.aliexpress.aer.reviews.product.viewmodel.model.Status;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.engine.AbstractC8354h;
import com.bumptech.glide.load.resource.bitmap.C8396b0;
import com.bumptech.glide.load.resource.bitmap.C8408k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p197ev.C14299c;
import p649uj.AbstractC22253e;
import p649uj.AbstractC22255g;
import p651um.AbstractC22264b;
import p651um.AbstractC22265c;
import p680vm.C22554j;

@Metadata(m57990d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010,\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010)0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u0014\u00102\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00104R\u0014\u00109\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00101R\u0016\u0010=\u001a\u0004\u0018\u00010:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/ReviewPictureView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Photo;", "photo", "", "l", "(Lcom/aliexpress/aer/reviews/product/viewmodel/model/Photo;)V", "Lcom/aliexpress/aer/reviews/product/ui/ReviewPictureView$a;", "listener", "k", "(Lcom/aliexpress/aer/reviews/product/viewmodel/model/Photo;Lcom/aliexpress/aer/reviews/product/ui/ReviewPictureView$a;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "e", "()Landroidx/appcompat/widget/AppCompatImageView;", "d", "Landroid/net/Uri;", "uri", "g", "(Landroid/net/Uri;)V", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;", "status", "f", "(Lcom/aliexpress/aer/reviews/product/viewmodel/model/Status;)V", "", "a", "F", "photoHorizontalGap", "b", "pageHorizontalPaddingSummary", "c", "I", "photoRadius", "Lev/c;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "Lev/c;", "transformation", "Lvm/j;", "Lvm/j;", "binding", "getPhotoCountToGap", "()I", "photoCountToGap", "getPhotoHorizontalGapSummary", "()F", "photoHorizontalGapSummary", "getScreenWidth", "screenWidth", "getImageViewSize", "imageViewSize", "Landroid/graphics/drawable/Drawable;", "getPictureBackground", "()Landroid/graphics/drawable/Drawable;", "pictureBackground", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewPictureView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewPictureView.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewPictureView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,150:1\n168#2,2:151\n*S KotlinDebug\n*F\n+ 1 ReviewPictureView.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewPictureView\n*L\n72#1:151,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ReviewPictureView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final float photoHorizontalGap;

    /* renamed from: b, reason: from kotlin metadata */
    public final float pageHorizontalPaddingSummary;

    /* renamed from: c, reason: from kotlin metadata */
    public final int photoRadius;

    /* renamed from: d, reason: from kotlin metadata */
    public final C14299c transformation;

    /* renamed from: e, reason: from kotlin metadata */
    public final C22554j binding;

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewPictureView$a */
    public interface InterfaceC7288a {
        /* renamed from: a */
        void mo27764a(ReviewPictureView reviewPictureView);

        /* renamed from: b */
        void mo27765b(ReviewPictureView reviewPictureView);

        /* renamed from: c */
        void mo27766c(ReviewPictureView reviewPictureView);
    }

    public /* synthetic */ ReviewPictureView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    private final int getImageViewSize() {
        return ((int) getScreenWidth()) / 3;
    }

    private final int getPhotoCountToGap() {
        return 2;
    }

    private final float getPhotoHorizontalGapSummary() {
        return this.photoHorizontalGap * getPhotoCountToGap();
    }

    private final Drawable getPictureBackground() {
        return AbstractC1576a.m7004f(getResources(), AbstractC22265c.f66019f, getContext().getTheme());
    }

    private final float getScreenWidth() {
        return (getResources().getDisplayMetrics().widthPixels - this.pageHorizontalPaddingSummary) - getPhotoHorizontalGapSummary();
    }

    /* renamed from: h */
    public static final void m27755h(InterfaceC7288a interfaceC7288a, ReviewPictureView reviewPictureView, View view) {
        interfaceC7288a.mo27766c(reviewPictureView);
    }

    /* renamed from: i */
    public static final void m27756i(InterfaceC7288a interfaceC7288a, ReviewPictureView reviewPictureView, View view) {
        interfaceC7288a.mo27765b(reviewPictureView);
    }

    /* renamed from: j */
    public static final void m27757j(InterfaceC7288a interfaceC7288a, ReviewPictureView reviewPictureView, View view) {
        interfaceC7288a.mo27764a(reviewPictureView);
    }

    /* renamed from: d */
    public final AppCompatImageView m27758d() {
        AppCompatImageView appCompatImageView = this.binding.f67086e;
        appCompatImageView.setEnabled(false);
        appCompatImageView.setImageResource(AbstractC22265c.f66014a);
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "apply(...)");
        return appCompatImageView;
    }

    /* renamed from: e */
    public final AppCompatImageView m27759e() {
        AppCompatImageView appCompatImageView = this.binding.f67086e;
        appCompatImageView.setEnabled(true);
        appCompatImageView.setImageResource(AbstractC22265c.f66015b);
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "apply(...)");
        return appCompatImageView;
    }

    /* renamed from: f */
    public final void m27760f(Status status) {
        C22554j c22554j = this.binding;
        if (status instanceof Status.Loading) {
            View overlayView = c22554j.f67083b;
            Intrinsics.checkNotNullExpressionValue(overlayView, "overlayView");
            AbstractC22255g.m70904d(overlayView);
            CircularProgressView reviewPictureProgressBar = c22554j.f67087f;
            Intrinsics.checkNotNullExpressionValue(reviewPictureProgressBar, "reviewPictureProgressBar");
            AbstractC22255g.m70904d(reviewPictureProgressBar);
            AppCompatImageView refreshButton = c22554j.f67085d;
            Intrinsics.checkNotNullExpressionValue(refreshButton, "refreshButton");
            AbstractC22255g.m70901a(refreshButton);
            return;
        }
        if (status instanceof Status.Error) {
            View overlayView2 = c22554j.f67083b;
            Intrinsics.checkNotNullExpressionValue(overlayView2, "overlayView");
            AbstractC22255g.m70904d(overlayView2);
            CircularProgressView reviewPictureProgressBar2 = c22554j.f67087f;
            Intrinsics.checkNotNullExpressionValue(reviewPictureProgressBar2, "reviewPictureProgressBar");
            AbstractC22255g.m70901a(reviewPictureProgressBar2);
            AppCompatImageView refreshButton2 = c22554j.f67085d;
            Intrinsics.checkNotNullExpressionValue(refreshButton2, "refreshButton");
            AbstractC22255g.m70904d(refreshButton2);
            return;
        }
        if (!(status instanceof Status.Completed)) {
            throw new NoWhenBranchMatchedException();
        }
        View overlayView3 = c22554j.f67083b;
        Intrinsics.checkNotNullExpressionValue(overlayView3, "overlayView");
        AbstractC22255g.m70901a(overlayView3);
        CircularProgressView reviewPictureProgressBar3 = c22554j.f67087f;
        Intrinsics.checkNotNullExpressionValue(reviewPictureProgressBar3, "reviewPictureProgressBar");
        AbstractC22255g.m70901a(reviewPictureProgressBar3);
        AppCompatImageView refreshButton3 = c22554j.f67085d;
        Intrinsics.checkNotNullExpressionValue(refreshButton3, "refreshButton");
        AbstractC22255g.m70901a(refreshButton3);
    }

    /* renamed from: g */
    public final void m27761g(Uri uri) {
        ((C8307i) ((C8307i) ComponentCallbacks2C8299c.m31212x(this).mo31325t(uri).mo31874j(AbstractC8354h.f25771b)).mo31895u0(this.transformation)).m31290N0(this.binding.f67084c);
    }

    /* renamed from: k */
    public final void m27762k(Photo photo, final InterfaceC7288a listener) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        setLayoutParams(new ConstraintLayout.C1493b(getImageViewSize(), getImageViewSize()));
        if (getId() == -1) {
            setId(View.generateViewId());
        }
        this.binding.f67086e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewPictureView.m27755h(listener, this, view);
            }
        });
        this.binding.f67085d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewPictureView.m27756i(listener, this, view);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewPictureView.m27757j(listener, this, view);
            }
        });
        m27760f(photo.getStatus());
        m27761g(photo.getUri());
        setTag(photo.getId());
    }

    /* renamed from: l */
    public final void m27763l(Photo photo) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        if (!Intrinsics.areEqual(getTag(), photo.getId())) {
            m27761g(photo.getUri());
        }
        m27760f(photo.getStatus());
        setTag(photo.getId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReviewPictureView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.photoHorizontalGap = getResources().getDimension(AbstractC22264b.f66013c);
        this.pageHorizontalPaddingSummary = getResources().getDimension(AbstractC22264b.f66011a) * 2;
        int dimension = (int) getResources().getDimension(AbstractC22264b.f66012b);
        this.photoRadius = dimension;
        this.transformation = new C14299c(new C8408k(), new C8396b0(dimension));
        C22554j c22554jM71909b = C22554j.m71909b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c22554jM71909b, "inflate(...)");
        this.binding = c22554jM71909b;
        int iM70898d = AbstractC22253e.m70898d(1);
        setPadding(iM70898d, iM70898d, iM70898d, iM70898d);
        setBackground(getPictureBackground());
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        setClipToOutline(true);
        setClipToPadding(false);
    }
}
