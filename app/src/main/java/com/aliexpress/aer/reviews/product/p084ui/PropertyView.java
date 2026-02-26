package com.aliexpress.aer.reviews.product.p084ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RatingBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.reviews.product.data.pojo.Detailization;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p680vm.C22549e;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJW\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n26\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f2\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/PropertyView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Property;", "property", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "rating", "", "detailizationRatingChanged", "", "separate", "C", "(Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Property;Lkotlin/jvm/functions/Function2;Z)V", "value", "B", "(I)V", "Lvm/e;", "x", "Lvm/e;", "binding", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPropertyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PropertyView.kt\ncom/aliexpress/aer/reviews/product/ui/PropertyView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,41:1\n262#2,2:42\n*S KotlinDebug\n*F\n+ 1 PropertyView.kt\ncom/aliexpress/aer/reviews/product/ui/PropertyView\n*L\n34#1:42,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PropertyView extends ConstraintLayout {

    /* renamed from: x, reason: from kotlin metadata */
    public final C22549e binding;

    public /* synthetic */ PropertyView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* renamed from: D */
    public static final void m27661D(Function2 function2, RatingBar ratingBar, float f11, boolean z11) {
        String string;
        Long longOrNull;
        Object tag = ratingBar.getTag();
        function2.invoke(Long.valueOf((tag == null || (string = tag.toString()) == null || (longOrNull = StringsKt.toLongOrNull(string)) == null) ? 0L : longOrNull.longValue()), Integer.valueOf((int) f11));
    }

    /* renamed from: B */
    public final void m27662B(int value) {
        this.binding.f67048b.setRating(value);
    }

    /* renamed from: C */
    public final void m27663C(Detailization.Property property, final Function2 detailizationRatingChanged, boolean separate) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(detailizationRatingChanged, "detailizationRatingChanged");
        C22549e c22549e = this.binding;
        c22549e.f67049c.setText(property.getTitle());
        c22549e.f67048b.setTag(Long.valueOf(property.getId()));
        c22549e.f67048b.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: com.aliexpress.aer.reviews.product.ui.g
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public final void onRatingChanged(RatingBar ratingBar, float f11, boolean z11) {
                PropertyView.m27661D(detailizationRatingChanged, ratingBar, f11, z11);
            }
        });
        View separator = c22549e.f67050d;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        separator.setVisibility(separate ? 0 : 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PropertyView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new ConstraintLayout.C1493b(-1, -2));
        C22549e c22549eM71899b = C22549e.m71899b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c22549eM71899b, "inflate(...)");
        this.binding = c22549eM71899b;
    }
}
