package com.aliexpress.aer.reviews.delivery.p082ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewKt;
import com.aliexpress.aer.reviews.delivery.data.pojo.DeliveryPropertySectionItem;
import com.aliexpress.aer.reviews.delivery.data.pojo.DeliveryPropertySectionPoint;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015R#\u0010\u001d\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010\"\u001a\n \u0018*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewOptionsNewLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySectionItem;", "items", "", "n", "(Ljava/util/List;)V", "h", "()V", "j", "f", "Landroid/view/View;", "pictureView", "e", "(Landroid/view/View;)V", "m", "Landroidx/constraintlayout/helper/widget/Flow;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getOptionsFlow", "()Landroidx/constraintlayout/helper/widget/Flow;", "optionsFlow", "Landroidx/constraintlayout/widget/ConstraintLayout;", "b", "getOptionsArea", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "optionsArea", "Lcom/aliexpress/aer/reviews/delivery/ui/a;", "c", "Lcom/aliexpress/aer/reviews/delivery/ui/a;", "getCheckboxActionListener", "()Lcom/aliexpress/aer/reviews/delivery/ui/a;", "setCheckboxActionListener", "(Lcom/aliexpress/aer/reviews/delivery/ui/a;)V", "checkboxActionListener", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDeliveryReviewOptionsNewLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeliveryReviewOptionsNewLayout.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewOptionsNewLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,80:1\n1869#2:81\n1878#2,3:83\n1870#2:86\n1#3:82\n13493#4,2:87\n1321#5,2:89\n1321#5,2:91\n*S KotlinDebug\n*F\n+ 1 DeliveryReviewOptionsNewLayout.kt\ncom/aliexpress/aer/reviews/delivery/ui/DeliveryReviewOptionsNewLayout\n*L\n34#1:81\n41#1:83,3\n34#1:86\n57#1:87,2\n74#1:89,2\n78#1:91,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DeliveryReviewOptionsNewLayout extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy optionsFlow;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy optionsArea;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC7214a checkboxActionListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryReviewOptionsNewLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.optionsFlow = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewOptionsNewLayout.m27521l(this.f22701a);
            }
        });
        this.optionsArea = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeliveryReviewOptionsNewLayout.m27520k(this.f22702a);
            }
        });
        View.inflate(context, AbstractC22267e.f66092g, this);
    }

    /* renamed from: g */
    public static final C7241s m27518g(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C7241s) {
            return (C7241s) it;
        }
        return null;
    }

    private final ConstraintLayout getOptionsArea() {
        return (ConstraintLayout) this.optionsArea.getValue();
    }

    private final Flow getOptionsFlow() {
        return (Flow) this.optionsFlow.getValue();
    }

    /* renamed from: i */
    public static final C7241s m27519i(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C7241s) {
            return (C7241s) it;
        }
        return null;
    }

    /* renamed from: k */
    public static final ConstraintLayout m27520k(DeliveryReviewOptionsNewLayout deliveryReviewOptionsNewLayout) {
        return (ConstraintLayout) deliveryReviewOptionsNewLayout.findViewById(AbstractC22266d.f66026E);
    }

    /* renamed from: l */
    public static final Flow m27521l(DeliveryReviewOptionsNewLayout deliveryReviewOptionsNewLayout) {
        return (Flow) deliveryReviewOptionsNewLayout.findViewById(AbstractC22266d.f66027F);
    }

    /* renamed from: e */
    public final void m27522e(View pictureView) {
        getOptionsArea().addView(pictureView);
        getOptionsFlow().m6383g(pictureView);
    }

    /* renamed from: f */
    public final void m27523f() {
        int[] referencedIds = getOptionsFlow().getReferencedIds();
        Intrinsics.checkNotNullExpressionValue(referencedIds, "getReferencedIds(...)");
        for (int i11 : referencedIds) {
            View viewFindViewById = findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            m27526m(viewFindViewById);
        }
    }

    @Nullable
    public final InterfaceC7214a getCheckboxActionListener() {
        return this.checkboxActionListener;
    }

    /* renamed from: h */
    public final void m27524h() {
        Flow optionsFlow = getOptionsFlow();
        Intrinsics.checkNotNullExpressionValue(optionsFlow, "<get-optionsFlow>(...)");
        Iterator it = SequencesKt.filterNotNull(SequencesKt.map(ViewKt.m7415a(optionsFlow), new Function1() { // from class: com.aliexpress.aer.reviews.delivery.ui.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeliveryReviewOptionsNewLayout.m27518g((View) obj);
            }
        })).iterator();
        while (it.hasNext()) {
            ((C7241s) it.next()).m27561d();
        }
    }

    /* renamed from: j */
    public final void m27525j() {
        Flow optionsFlow = getOptionsFlow();
        Intrinsics.checkNotNullExpressionValue(optionsFlow, "<get-optionsFlow>(...)");
        Iterator it = SequencesKt.filterNotNull(SequencesKt.map(ViewKt.m7415a(optionsFlow), new Function1() { // from class: com.aliexpress.aer.reviews.delivery.ui.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeliveryReviewOptionsNewLayout.m27519i((View) obj);
            }
        })).iterator();
        while (it.hasNext()) {
            ((C7241s) it.next()).m27562e();
        }
    }

    /* renamed from: m */
    public final void m27526m(View pictureView) {
        getOptionsArea().removeView(pictureView);
        getOptionsFlow().m6390p(pictureView);
    }

    /* renamed from: n */
    public final void m27527n(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        m27523f();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            DeliveryPropertySectionItem deliveryPropertySectionItem = (DeliveryPropertySectionItem) it.next();
            String title = deliveryPropertySectionItem.getTitle();
            boolean z11 = title == null || title.length() == 0;
            int i11 = 2;
            AttributeSet attributeSet = null;
            byte b11 = 0;
            byte b12 = 0;
            byte b13 = 0;
            if (!z11) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C7243u c7243u = new C7243u(context, attributeSet, i11, b13 == true ? 1 : 0);
                String title2 = deliveryPropertySectionItem.getTitle();
                if (title2 != null) {
                    c7243u.m27566c(title2);
                }
                m27522e(c7243u);
            }
            int i12 = 0;
            for (Object obj : deliveryPropertySectionItem.getReasons()) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DeliveryPropertySectionPoint deliveryPropertySectionPoint = (DeliveryPropertySectionPoint) obj;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C7241s c7241s = new C7241s(context2, b12 == true ? 1 : 0, i11, b11 == true ? 1 : 0);
                InterfaceC7214a interfaceC7214a = this.checkboxActionListener;
                if (interfaceC7214a != null) {
                    c7241s.m27563g(deliveryPropertySectionPoint.getTitle(), String.valueOf(deliveryPropertySectionPoint.getId()), interfaceC7214a, i12 == 0 && z11);
                }
                m27522e(c7241s);
                i12 = i13;
            }
        }
    }

    public final void setCheckboxActionListener(@Nullable InterfaceC7214a interfaceC7214a) {
        this.checkboxActionListener = interfaceC7214a;
    }
}
