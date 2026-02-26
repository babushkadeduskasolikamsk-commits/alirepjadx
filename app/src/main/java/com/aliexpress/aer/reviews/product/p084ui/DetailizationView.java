package com.aliexpress.aer.reviews.product.p084ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.AbstractC1576a;
import com.aliexpress.aer.reviews.product.data.pojo.Detailization;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p649uj.AbstractC22255g;
import p651um.AbstractC22265c;
import p680vm.C22547c;

@Metadata(m57990d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJs\u0010\u0019\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e26\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000f0\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u000f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010$JU\u0010*\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'26\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000f0\u0012H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0004\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/ui/DetailizationView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization;", "detailizationConfig", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;", "state", "Lkotlin/Function0;", "", "recommendClick", "unrecommendClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "rating", "detailizationRatingChanged", "C", "(Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization;Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "detailization", "H", "(Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState$Detailization;)V", "", "ratings", "F", "(Ljava/util/Map;)V", "G", "L", "()V", "K", "I", "", "Lcom/aliexpress/aer/reviews/product/data/pojo/Detailization$Property;", "properties", "J", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "Lvm/c;", "x", "Lvm/c;", "binding", "y", "Ljava/util/Map;", "propertiesTagsToIds", "Landroid/graphics/drawable/Drawable;", "z", "Landroid/graphics/drawable/Drawable;", "iconCheck", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDetailizationView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailizationView.kt\ncom/aliexpress/aer/reviews/product/ui/DetailizationView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1#2:137\n216#3,2:138\n1563#4:140\n1634#4,3:141\n1869#4,2:144\n774#4:146\n865#4,2:147\n1573#4:149\n1604#4,4:150\n*S KotlinDebug\n*F\n+ 1 DetailizationView.kt\ncom/aliexpress/aer/reviews/product/ui/DetailizationView\n*L\n60#1:138,2\n110#1:140\n110#1:141,3\n111#1:144,2\n118#1:146\n118#1:147,2\n119#1:149\n119#1:150,4\n*E\n"})
/* loaded from: classes4.dex */
public final class DetailizationView extends ConstraintLayout {

    /* renamed from: x, reason: from kotlin metadata */
    public final C22547c binding;

    /* renamed from: y, reason: from kotlin metadata */
    public Map propertiesTagsToIds;

    /* renamed from: z, reason: from kotlin metadata */
    public final Drawable iconCheck;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DetailizationView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: D */
    public static final void m27650D(Function0 function0, View view) {
        function0.invoke();
    }

    /* renamed from: E */
    public static final void m27651E(Function0 function0, View view) {
        function0.invoke();
    }

    /* renamed from: C */
    public final void m27652C(Detailization detailizationConfig, ProductState.Detailization state, final Function0 recommendClick, final Function0 unrecommendClick, Function2 detailizationRatingChanged) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(recommendClick, "recommendClick");
        Intrinsics.checkNotNullParameter(unrecommendClick, "unrecommendClick");
        Intrinsics.checkNotNullParameter(detailizationRatingChanged, "detailizationRatingChanged");
        C22547c c22547c = this.binding;
        if (detailizationConfig != null) {
            c22547c.f67037b.setText(detailizationConfig.getTitle());
            c22547c.f67039d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DetailizationView.m27650D(recommendClick, view);
                }
            });
            c22547c.f67040e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.reviews.product.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DetailizationView.m27651E(unrecommendClick, view);
                }
            });
            c22547c.f67044i.setText(detailizationConfig.getRecommendation().getTitle());
            c22547c.f67042g.setText(detailizationConfig.getRecommendation().getButtonTitleAgree());
            c22547c.f67043h.setText(detailizationConfig.getRecommendation().getButtonTitleDisagree());
            m27657J(detailizationConfig.getProperties(), detailizationRatingChanged);
            m27655H(state);
            AbstractC22255g.m70904d(this);
        }
    }

    /* renamed from: F */
    public final void m27653F(Map ratings) {
        for (Map.Entry entry : ratings.entrySet()) {
            Integer num = (Integer) this.propertiesTagsToIds.get(Integer.valueOf((int) ((Number) entry.getKey()).longValue()));
            if (num != null) {
                View viewM6402l = m6402l(num.intValue());
                PropertyView propertyView = viewM6402l instanceof PropertyView ? (PropertyView) viewM6402l : null;
                if (propertyView != null) {
                    propertyView.m27662B(((Number) entry.getValue()).intValue());
                }
            }
        }
    }

    /* renamed from: G */
    public final void m27654G(ProductState.Detailization detailization) {
        m27656I();
        Boolean boolIsUserRecommendation = detailization.isUserRecommendation();
        if (Intrinsics.areEqual(boolIsUserRecommendation, Boolean.TRUE)) {
            m27659L();
        } else if (Intrinsics.areEqual(boolIsUserRecommendation, Boolean.FALSE)) {
            m27658K();
        } else {
            if (boolIsUserRecommendation != null) {
                throw new NoWhenBranchMatchedException();
            }
            m27656I();
        }
    }

    /* renamed from: H */
    public final void m27655H(ProductState.Detailization detailization) {
        m27654G(detailization);
        Map<Long, Integer> ratings = detailization.getRatings();
        if (ratings != null) {
            m27653F(ratings);
        }
    }

    /* renamed from: I */
    public final void m27656I() {
        this.binding.f67042g.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.binding.f67043h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* renamed from: J */
    public final void m27657J(List properties, Function2 detailizationRatingChanged) {
        View viewM6402l;
        List list = properties;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) ((Detailization.Property) it.next()).getId()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        Iterator it2 = CollectionsKt.subtract(this.propertiesTagsToIds.keySet(), set).iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) this.propertiesTagsToIds.get(Integer.valueOf(((Number) it2.next()).intValue()));
            if (num != null && (viewM6402l = m6402l(num.intValue())) != null) {
                removeView(viewM6402l);
            }
        }
        Set setSubtract = CollectionsKt.subtract(set, this.propertiesTagsToIds.keySet());
        if (setSubtract.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (setSubtract.contains(Integer.valueOf((int) ((Detailization.Property) obj).getId()))) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        int i11 = 0;
        for (Object obj2 : arrayList2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Detailization.Property property = (Detailization.Property) obj2;
            boolean z11 = i11 != CollectionsKt.getLastIndex(properties);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PropertyView propertyView = new PropertyView(context, null, 0, 6, null);
            propertyView.setId(View.generateViewId());
            propertyView.setTag(Long.valueOf(property.getId()));
            propertyView.setSaveEnabled(false);
            propertyView.setSaveFromParentEnabled(false);
            propertyView.m27663C(property, detailizationRatingChanged, z11);
            addView(propertyView);
            arrayList3.add(TuplesKt.m57998to(Integer.valueOf(Integer.parseInt(propertyView.getTag().toString())), Integer.valueOf(propertyView.getId())));
            i11 = i12;
        }
        Map map = MapsKt.toMap(arrayList3);
        this.propertiesTagsToIds = map;
        this.binding.f67038c.setReferencedIds(CollectionsKt.toIntArray(map.values()));
    }

    /* renamed from: K */
    public final void m27658K() {
        this.binding.f67043h.setCompoundDrawablesWithIntrinsicBounds(this.iconCheck, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* renamed from: L */
    public final void m27659L() {
        this.binding.f67042g.setCompoundDrawablesWithIntrinsicBounds(this.iconCheck, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public /* synthetic */ DetailizationView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DetailizationView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.propertiesTagsToIds = MapsKt.emptyMap();
        this.iconCheck = AbstractC1576a.m7004f(context.getResources(), AbstractC22265c.f66016c, context.getTheme());
        C22547c c22547cM71894b = C22547c.m71894b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c22547cM71894b, "inflate(...)");
        this.binding = c22547cM71894b;
    }
}
