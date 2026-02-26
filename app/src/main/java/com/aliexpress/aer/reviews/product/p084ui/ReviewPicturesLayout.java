package com.aliexpress.aer.reviews.product.p084ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.AbstractC1576a;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.reviews.product.data.pojo.Translations;
import com.aliexpress.aer.reviews.product.p084ui.ReviewPictureView;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p649uj.AbstractC22255g;
import p651um.AbstractC22265c;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

@Metadata(m57990d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J)\u0010&\u001a\u00020\u000b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0#2\u0006\u0010%\u001a\u00020\u001a¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u000b¢\u0006\u0004\b.\u0010-J\r\u0010/\u001a\u00020\u000b¢\u0006\u0004\b/\u0010-R#\u00106\u001a\n 1*\u0004\u0018\u000100008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R#\u0010;\u001a\n 1*\u0004\u0018\u000107078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R$\u0010G\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR#\u0010L\u001a\n 1*\u0004\u0018\u00010H0H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00103\u001a\u0004\bJ\u0010KR#\u0010Q\u001a\n 1*\u0004\u0018\u00010M0M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00103\u001a\u0004\bO\u0010PR#\u0010T\u001a\n 1*\u0004\u0018\u00010M0M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u00103\u001a\u0004\bS\u0010PR#\u0010Y\u001a\n 1*\u0004\u0018\u00010U0U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u00103\u001a\u0004\bW\u0010XR#\u0010^\u001a\n 1*\u0004\u0018\u00010Z0Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u00103\u001a\u0004\b\\\u0010]R#\u0010c\u001a\n 1*\u0004\u0018\u00010_0_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u00103\u001a\u0004\ba\u0010bR#\u0010h\u001a\n 1*\u0004\u0018\u00010d0d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u00103\u001a\u0004\bf\u0010g¨\u0006i"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/ReviewPicturesLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "", "photoIds", "", "z", "(Ljava/util/Set;)V", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/Photo;", "photo", "G", "(Lcom/aliexpress/aer/reviews/product/viewmodel/model/Photo;)V", "l", "photoId", "E", "(Ljava/lang/String;)V", "Lcom/aliexpress/aer/reviews/product/ui/ReviewPictureView;", "pictureView", "m", "(Lcom/aliexpress/aer/reviews/product/ui/ReviewPictureView;)V", "", "count", "H", "(I)V", "maxPhotoCount", "Lcom/aliexpress/aer/reviews/product/data/pojo/Translations;", "translations", "B", "(ILcom/aliexpress/aer/reviews/product/data/pojo/Translations;)V", "", "photos", "notErrorPhotoCount", "n", "(Ljava/util/Map;I)V", "Lcom/aliexpress/aer/reviews/product/ui/a;", "addPictureListener", "t", "(Lcom/aliexpress/aer/reviews/product/ui/a;)V", "q", "()V", "r", "w", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getPicturesTable", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "picturesTable", "Landroidx/constraintlayout/helper/widget/Flow;", "b", "getPicturesFlow", "()Landroidx/constraintlayout/helper/widget/Flow;", "picturesFlow", "", "c", "Ljava/util/Map;", "photoViews", "Lcom/aliexpress/aer/reviews/product/ui/f;", "d", "Lcom/aliexpress/aer/reviews/product/ui/f;", "getPictureActionListener", "()Lcom/aliexpress/aer/reviews/product/ui/f;", "setPictureActionListener", "(Lcom/aliexpress/aer/reviews/product/ui/f;)V", "pictureActionListener", "Landroid/view/ViewGroup;", "e", "getFocusOnPhotoContainer", "()Landroid/view/ViewGroup;", "focusOnPhotoContainer", "Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "f", "getCameraButton", "()Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "cameraButton", "g", "getGalleryButton", "galleryButton", "Landroid/widget/LinearLayout;", "h", "getButtonsContainer", "()Landroid/widget/LinearLayout;", "buttonsContainer", "Landroid/widget/TextView;", "i", "getDisclaimer", "()Landroid/widget/TextView;", "disclaimer", "Landroid/widget/ImageView;", "j", "getTick", "()Landroid/widget/ImageView;", "tick", "Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "k", "getImagesProgress", "()Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "imagesProgress", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewPicturesLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewPicturesLayout.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewPicturesLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,198:1\n262#2,2:199\n1869#3,2:201\n1869#3,2:203\n1#4:205\n48#5:206\n48#5:207\n*S KotlinDebug\n*F\n+ 1 ReviewPicturesLayout.kt\ncom/aliexpress/aer/reviews/product/ui/ReviewPicturesLayout\n*L\n71#1:199,2\n80#1:201,2\n128#1:203,2\n173#1:206\n179#1:207\n*E\n"})
/* loaded from: classes4.dex */
public final class ReviewPicturesLayout extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy picturesTable;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy picturesFlow;

    /* renamed from: c, reason: from kotlin metadata */
    public final Map photoViews;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC7306f pictureActionListener;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy focusOnPhotoContainer;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy cameraButton;

    /* renamed from: g, reason: from kotlin metadata */
    public final Lazy galleryButton;

    /* renamed from: h, reason: from kotlin metadata */
    public final Lazy buttonsContainer;

    /* renamed from: i, reason: from kotlin metadata */
    public final Lazy disclaimer;

    /* renamed from: j, reason: from kotlin metadata */
    public final Lazy tick;

    /* renamed from: k, reason: from kotlin metadata */
    public final Lazy imagesProgress;

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewPicturesLayout$a */
    public static final class C7289a implements ReviewPictureView.InterfaceC7288a {
        public C7289a() {
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.ReviewPictureView.InterfaceC7288a
        /* renamed from: a */
        public void mo27764a(ReviewPictureView pictureView) {
            InterfaceC7306f pictureActionListener;
            Intrinsics.checkNotNullParameter(pictureView, "pictureView");
            Object tag = pictureView.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if (str == null || (pictureActionListener = ReviewPicturesLayout.this.getPictureActionListener()) == null) {
                return;
            }
            pictureActionListener.mo27749b(str);
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.ReviewPictureView.InterfaceC7288a
        /* renamed from: b */
        public void mo27765b(ReviewPictureView pictureView) {
            InterfaceC7306f pictureActionListener;
            Intrinsics.checkNotNullParameter(pictureView, "pictureView");
            Object tag = pictureView.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if (str == null || (pictureActionListener = ReviewPicturesLayout.this.getPictureActionListener()) == null) {
                return;
            }
            pictureActionListener.mo27748a(str);
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.ReviewPictureView.InterfaceC7288a
        /* renamed from: c */
        public void mo27766c(ReviewPictureView pictureView) {
            InterfaceC7306f pictureActionListener;
            Intrinsics.checkNotNullParameter(pictureView, "pictureView");
            Object tag = pictureView.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if (str == null || (pictureActionListener = ReviewPicturesLayout.this.getPictureActionListener()) == null) {
                return;
            }
            pictureActionListener.remove(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewPicturesLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.picturesTable = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27769D(this.f22871a);
            }
        });
        this.picturesFlow = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.o0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27768C(this.f22875a);
            }
        });
        this.photoViews = new LinkedHashMap();
        this.focusOnPhotoContainer = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27787x(this.f22877a);
            }
        });
        this.cameraButton = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.q0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27783p(this.f22879a);
            }
        });
        this.galleryButton = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27788y(this.f22881a);
            }
        });
        this.buttonsContainer = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27782o(this.f22883a);
            }
        });
        this.disclaimer = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27784s(this.f22885a);
            }
        });
        this.tick = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27770F(this.f22887a);
            }
        });
        this.imagesProgress = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.product.ui.v0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewPicturesLayout.m27767A(this.f22890a);
            }
        });
        View.inflate(context, AbstractC22267e.f66098m, this);
    }

    /* renamed from: A */
    public static final CircularProgressIndicator m27767A(ReviewPicturesLayout reviewPicturesLayout) {
        return (CircularProgressIndicator) reviewPicturesLayout.findViewById(AbstractC22266d.f66023B);
    }

    /* renamed from: C */
    public static final Flow m27768C(ReviewPicturesLayout reviewPicturesLayout) {
        return (Flow) reviewPicturesLayout.findViewById(AbstractC22266d.f66033L);
    }

    /* renamed from: D */
    public static final ConstraintLayout m27769D(ReviewPicturesLayout reviewPicturesLayout) {
        return (ConstraintLayout) reviewPicturesLayout.findViewById(AbstractC22266d.f66032K);
    }

    /* renamed from: F */
    public static final ImageView m27770F(ReviewPicturesLayout reviewPicturesLayout) {
        return (ImageView) reviewPicturesLayout.findViewById(AbstractC22266d.f66069k0);
    }

    private final LinearLayout getButtonsContainer() {
        return (LinearLayout) this.buttonsContainer.getValue();
    }

    private final AerButton getCameraButton() {
        return (AerButton) this.cameraButton.getValue();
    }

    private final TextView getDisclaimer() {
        return (TextView) this.disclaimer.getValue();
    }

    private final ViewGroup getFocusOnPhotoContainer() {
        return (ViewGroup) this.focusOnPhotoContainer.getValue();
    }

    private final AerButton getGalleryButton() {
        return (AerButton) this.galleryButton.getValue();
    }

    private final CircularProgressIndicator getImagesProgress() {
        return (CircularProgressIndicator) this.imagesProgress.getValue();
    }

    private final Flow getPicturesFlow() {
        return (Flow) this.picturesFlow.getValue();
    }

    private final ConstraintLayout getPicturesTable() {
        return (ConstraintLayout) this.picturesTable.getValue();
    }

    private final ImageView getTick() {
        return (ImageView) this.tick.getValue();
    }

    /* renamed from: o */
    public static final LinearLayout m27782o(ReviewPicturesLayout reviewPicturesLayout) {
        return (LinearLayout) reviewPicturesLayout.findViewById(AbstractC22266d.f66058f);
    }

    /* renamed from: p */
    public static final AerButton m27783p(ReviewPicturesLayout reviewPicturesLayout) {
        return (AerButton) reviewPicturesLayout.findViewById(AbstractC22266d.f66060g);
    }

    /* renamed from: s */
    public static final TextView m27784s(ReviewPicturesLayout reviewPicturesLayout) {
        return (TextView) reviewPicturesLayout.findViewById(AbstractC22266d.f66030I);
    }

    /* renamed from: u */
    public static final void m27785u(InterfaceC7291a interfaceC7291a, View view) {
        interfaceC7291a.mo27747b();
    }

    /* renamed from: v */
    public static final void m27786v(InterfaceC7291a interfaceC7291a, View view) {
        interfaceC7291a.mo27746a();
    }

    /* renamed from: x */
    public static final ViewGroup m27787x(ReviewPicturesLayout reviewPicturesLayout) {
        return (ViewGroup) reviewPicturesLayout.findViewById(AbstractC22266d.f66083x);
    }

    /* renamed from: y */
    public static final AerButton m27788y(ReviewPicturesLayout reviewPicturesLayout) {
        return (AerButton) reviewPicturesLayout.findViewById(AbstractC22266d.f66085z);
    }

    /* renamed from: B */
    public final void m27789B(int maxPhotoCount, Translations translations) {
        Intrinsics.checkNotNullParameter(translations, "translations");
        ViewGroup focusOnPhotoContainer = getFocusOnPhotoContainer();
        Intrinsics.checkNotNullExpressionValue(focusOnPhotoContainer, "<get-focusOnPhotoContainer>(...)");
        focusOnPhotoContainer.setVisibility(0);
        getImagesProgress().setMax(maxPhotoCount);
        getCameraButton().setText(translations.getTakePhotoButton());
        getGalleryButton().setText(translations.getPhotoFromGalleryButton());
        getDisclaimer().setText(translations.getAddPhotoSuggestionText());
    }

    /* renamed from: E */
    public final void m27790E(String photoId) {
        ReviewPictureView reviewPictureView = (ReviewPictureView) getPicturesTable().findViewWithTag(photoId);
        getPicturesTable().removeView(reviewPictureView);
        getPicturesFlow().m6390p(reviewPictureView);
        ConstraintLayout picturesTable = getPicturesTable();
        Intrinsics.checkNotNullExpressionValue(picturesTable, "<get-picturesTable>(...)");
        if (picturesTable.getChildCount() == 0) {
            ConstraintLayout picturesTable2 = getPicturesTable();
            Intrinsics.checkNotNullExpressionValue(picturesTable2, "<get-picturesTable>(...)");
            AbstractC22255g.m70901a(picturesTable2);
        }
    }

    /* renamed from: G */
    public final void m27791G(Photo photo) {
        ReviewPictureView reviewPictureView = (ReviewPictureView) this.photoViews.get(photo.getId());
        if (reviewPictureView == null) {
            m27793l(photo);
        } else {
            reviewPictureView.m27763l(photo);
        }
    }

    /* renamed from: H */
    public final void m27792H(int count) {
        getImagesProgress().setProgress(count);
        getTick().setImageDrawable(ContextCompat.m6903g(getContext(), count > 0 ? AbstractC22265c.f66017d : AbstractC22265c.f66018e));
    }

    @Nullable
    public final InterfaceC7306f getPictureActionListener() {
        return this.pictureActionListener;
    }

    /* renamed from: l */
    public final void m27793l(Photo photo) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ReviewPictureView reviewPictureView = new ReviewPictureView(context, null, 0, 6, null);
        this.photoViews.put(photo.getId(), reviewPictureView);
        reviewPictureView.m27762k(photo, new C7289a());
        if (reviewPictureView.getParent() == null) {
            m27794m(reviewPictureView);
        }
    }

    /* renamed from: m */
    public final void m27794m(ReviewPictureView pictureView) {
        ConstraintLayout picturesTable = getPicturesTable();
        Intrinsics.checkNotNullExpressionValue(picturesTable, "<get-picturesTable>(...)");
        if (picturesTable.getChildCount() != 0) {
            ConstraintLayout picturesTable2 = getPicturesTable();
            Intrinsics.checkNotNullExpressionValue(picturesTable2, "<get-picturesTable>(...)");
            AbstractC22255g.m70904d(picturesTable2);
        }
        getPicturesTable().addView(pictureView);
        getPicturesFlow().m6383g(pictureView);
    }

    /* renamed from: n */
    public final void m27795n(Map photos, int notErrorPhotoCount) {
        Intrinsics.checkNotNullParameter(photos, "photos");
        m27800z(photos.keySet());
        Iterator it = photos.values().iterator();
        while (it.hasNext()) {
            m27791G((Photo) it.next());
        }
        m27792H(notErrorPhotoCount);
    }

    /* renamed from: q */
    public final void m27796q() {
        getButtonsContainer().setBackground(AbstractC1576a.m7004f(getResources(), AbstractC22265c.f66021h, getContext().getTheme()));
        AerButton cameraButton = getCameraButton();
        cameraButton.setOnClickListener(null);
        cameraButton.setActivated(false);
        AerButton galleryButton = getGalleryButton();
        galleryButton.setOnClickListener(null);
        galleryButton.setActivated(false);
    }

    /* renamed from: r */
    public final void m27797r() {
        for (int i11 : getPicturesFlow().getReferencedIds()) {
            ((ReviewPictureView) findViewById(i11)).m27758d();
        }
    }

    public final void setPictureActionListener(@Nullable InterfaceC7306f interfaceC7306f) {
        this.pictureActionListener = interfaceC7306f;
    }

    /* renamed from: t */
    public final void m27798t(final InterfaceC7291a addPictureListener) {
        Intrinsics.checkNotNullParameter(addPictureListener, "addPictureListener");
        getButtonsContainer().setBackground(AbstractC1576a.m7004f(getResources(), AbstractC22265c.f66020g, getContext().getTheme()));
        getCameraButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewPicturesLayout.m27786v(addPictureListener, view);
            }
        });
        getCameraButton().setActivated(true);
        getGalleryButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewPicturesLayout.m27785u(addPictureListener, view);
            }
        });
        getGalleryButton().setActivated(true);
    }

    /* renamed from: w */
    public final void m27799w() {
        for (int i11 : getPicturesFlow().getReferencedIds()) {
            ((ReviewPictureView) findViewById(i11)).m27759e();
        }
    }

    /* renamed from: z */
    public final void m27800z(Set photoIds) {
        for (String str : CollectionsKt.subtract(this.photoViews.keySet(), photoIds)) {
            this.photoViews.remove(str);
            m27790E(str);
        }
    }
}
