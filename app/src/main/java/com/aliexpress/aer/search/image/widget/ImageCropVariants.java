package com.aliexpress.aer.search.image.widget;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.aliexpress.aer.search.image.mixer.events.UploadImageResponse;
import com.aliexpress.aer.search.image.widget.ImageCropVariants;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p525qn.AbstractC20498b;
import p525qn.AbstractC20504h;
import p649uj.AbstractC22253e;
import p649uj.AbstractC22255g;

@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\r*\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R6\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/widget/ImageCropVariants;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Bitmap;", "originalImage", "", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "regions", "", "e", "(Landroid/graphics/Bitmap;Ljava/util/List;)V", "d", "()V", "croppedBitmap", "", "selected", "Lcom/google/android/material/imageview/ShapeableImageView;", "c", "(Landroid/graphics/Bitmap;Z)Lcom/google/android/material/imageview/ShapeableImageView;", "b", "(Lcom/google/android/material/imageview/ShapeableImageView;Z)V", "Lkotlin/Function2;", "", "a", "Lkotlin/jvm/functions/Function2;", "getOnClickImageListener", "()Lkotlin/jvm/functions/Function2;", "setOnClickImageListener", "(Lkotlin/jvm/functions/Function2;)V", "onClickImageListener", "Landroid/view/ViewGroup;", "getContainer", "()Landroid/view/ViewGroup;", "container", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nImageCropVariants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageCropVariants.kt\ncom/aliexpress/aer/search/image/widget/ImageCropVariants\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,108:1\n1878#2,3:109\n1321#3,2:112\n*S KotlinDebug\n*F\n+ 1 ImageCropVariants.kt\ncom/aliexpress/aer/search/image/widget/ImageCropVariants\n*L\n40#1:109,3\n65#1:112,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ImageCropVariants extends HorizontalScrollView {

    /* renamed from: a, reason: from kotlin metadata */
    public Function2 onClickImageListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageCropVariants(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addView(new LinearLayout(context));
    }

    /* renamed from: f */
    public static final void m28350f(ImageCropVariants imageCropVariants, ShapeableImageView shapeableImageView, Bitmap bitmap, UploadImageResponse.Region region, View view) {
        imageCropVariants.m28353d();
        imageCropVariants.m28351b(shapeableImageView, true);
        String strM65509b = AbstractC20498b.m65509b(bitmap);
        Function2 function2 = imageCropVariants.onClickImageListener;
        if (function2 != null) {
            function2.invoke(strM65509b, region);
        }
    }

    private final ViewGroup getContainer() {
        Object objFirst = SequencesKt.first(ViewGroupKt.m7411a(this));
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) objFirst;
    }

    /* renamed from: b */
    public final void m28351b(ShapeableImageView shapeableImageView, boolean z11) {
        shapeableImageView.setShapeAppearanceModel(shapeableImageView.getShapeAppearanceModel().m39514v().m39544q(0, z11 ? AbstractC22253e.m70895a(8.0f) : AbstractC22253e.m70895a(4.0f)).m39541m());
        shapeableImageView.setStrokeWidth(z11 ? AbstractC22253e.m70895a(2.0f) : 0.0f);
    }

    /* renamed from: c */
    public final ShapeableImageView m28352c(Bitmap croppedBitmap, boolean selected) {
        ShapeableImageView shapeableImageView = new ShapeableImageView(getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(AbstractC22253e.m70898d(48), AbstractC22253e.m70898d(48));
        marginLayoutParams.setMarginEnd(AbstractC22253e.m70898d(4));
        shapeableImageView.setLayoutParams(marginLayoutParams);
        AbstractC22255g.m70902b(shapeableImageView, AbstractC22253e.m70897c(4.0f));
        AbstractC20504h.m65531a(shapeableImageView, croppedBitmap);
        m28351b(shapeableImageView, selected);
        shapeableImageView.setStrokeColorResource(R.color.white);
        return shapeableImageView;
    }

    /* renamed from: d */
    public final void m28353d() {
        for (View view : ViewGroupKt.m7411a(getContainer())) {
            ShapeableImageView shapeableImageView = view instanceof ShapeableImageView ? (ShapeableImageView) view : null;
            if (shapeableImageView != null) {
                m28351b(shapeableImageView, false);
            }
        }
    }

    /* renamed from: e */
    public final void m28354e(Bitmap originalImage, List regions) {
        Intrinsics.checkNotNullParameter(originalImage, "originalImage");
        Intrinsics.checkNotNullParameter(regions, "regions");
        getContainer().removeAllViews();
        int i11 = 0;
        for (Object obj : regions) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final UploadImageResponse.Region region = (UploadImageResponse.Region) obj;
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(originalImage, region.getTopLeftX(), region.getTopLeftY(), region.getBottomRightX() - region.getTopLeftX(), region.getBottomRightY() - region.getTopLeftY());
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            final ShapeableImageView shapeableImageViewM28352c = m28352c(bitmapCreateBitmap, i11 == 0);
            shapeableImageViewM28352c.setOnClickListener(new View.OnClickListener() { // from class: rn.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageCropVariants.m28350f(this.f61710a, shapeableImageViewM28352c, bitmapCreateBitmap, region, view);
                }
            });
            getContainer().addView(shapeableImageViewM28352c);
            i11 = i12;
        }
    }

    @Nullable
    public final Function2<String, UploadImageResponse.Region, Unit> getOnClickImageListener() {
        return this.onClickImageListener;
    }

    public final void setOnClickImageListener(@Nullable Function2<? super String, ? super UploadImageResponse.Region, Unit> function2) {
        this.onClickImageListener = function2;
    }
}
