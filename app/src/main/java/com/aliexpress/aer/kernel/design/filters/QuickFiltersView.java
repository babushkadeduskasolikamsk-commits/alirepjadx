package com.aliexpress.aer.kernel.design.filters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.aliexpress.aer.kernel.design.filters.QuickFiltersView;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17785i;
import p557rj.C20829e;
import p649uj.AbstractC22253e;
import p649uj.AbstractC22255g;
import p677vj.C22516c;

@Metadata(m57990d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\u0004\b\u0015\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0018J0\u0010!\u001a\u00020\u000e2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u000e0\u001c¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u000e2\b\b\u0001\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010$\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b$\u0010'J+\u0010*\u001a\u00020\u000e2\u001c\u0010 \u001a\u0018\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R,\u0010:\u001a\u0018\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000e\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00109¨\u0006;"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/filters/QuickFiltersView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lvj/c;", "filters", "", "setQuickFilters", "(Ljava/util/List;)V", "Landroid/view/View;", "getQuickFilterButtons", "()Ljava/util/List;", "filterButtons", "setQuickFilterButtons", "visibility", "setFilterCounterTextVisibility", "(I)V", "setFilterCounterVisibility", "count", "setFilterCounter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", MtopJSBridge.MtopJSParam.f38572V, "listener", "setFilterCounterViewClickListener", "(Lkotlin/jvm/functions/Function1;)V", "iconRes", "setFilterCounterViewIcon", "Landroid/graphics/drawable/Drawable;", "icon", "(Landroid/graphics/drawable/Drawable;)V", "Lkotlin/Function2;", "Lcom/aliexpress/aer/kernel/design/filters/FilterButton;", "setOnFilterClickListener", "(Lkotlin/jvm/functions/Function2;)V", "d", "()V", "filterButton", "c", "(Landroid/view/View;)V", "Landroid/widget/LinearLayout;", "a", "Landroid/widget/LinearLayout;", "container", "Lrj/e;", "b", "Lrj/e;", "filterCounterViewBinding", "Lkotlin/jvm/functions/Function2;", "onFilterClickListener", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nQuickFiltersView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickFiltersView.kt\ncom/aliexpress/aer/kernel/design/filters/QuickFiltersView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1869#2,2:120\n1563#2:122\n1634#2,3:123\n1869#2,2:126\n*S KotlinDebug\n*F\n+ 1 QuickFiltersView.kt\ncom/aliexpress/aer/kernel/design/filters/QuickFiltersView\n*L\n45#1:120,2\n54#1:122\n54#1:123,3\n61#1:126,2\n*E\n"})
/* loaded from: classes4.dex */
public final class QuickFiltersView extends HorizontalScrollView {

    /* renamed from: a, reason: from kotlin metadata */
    public LinearLayout container;

    /* renamed from: b, reason: from kotlin metadata */
    public C20829e filterCounterViewBinding;

    /* renamed from: c, reason: from kotlin metadata */
    public Function2 onFilterClickListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QuickFiltersView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: e */
    public static final void m22525e(Function1 function1, View view) {
        function1.invoke(view);
    }

    /* renamed from: f */
    public static final void m22526f(QuickFiltersView quickFiltersView, FilterButton filterButton, C22516c c22516c, View view) {
        Function2 function2 = quickFiltersView.onFilterClickListener;
        if (function2 != null) {
            function2.invoke(filterButton, c22516c);
        }
    }

    /* renamed from: c */
    public final void m22527c(View filterButton) {
        this.container.addView(filterButton);
        ViewGroup.LayoutParams layoutParams = filterButton.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(AbstractC22253e.m70898d(8), layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
        filterButton.setLayoutParams(layoutParams2);
    }

    /* renamed from: d */
    public final void m22528d() {
        LinearLayout linearLayout = this.container;
        linearLayout.removeViews(1, linearLayout.getChildCount() - 1);
    }

    @NotNull
    public final List<View> getQuickFilterButtons() {
        IntRange intRangeUntil = RangesKt.until(1, this.container.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(this.container.getChildAt(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    public final void setFilterCounter(int count) {
        TextView counterText = this.filterCounterViewBinding.f61626b;
        Intrinsics.checkNotNullExpressionValue(counterText, "counterText");
        if (count <= 0) {
            AbstractC22255g.m70901a(counterText);
        } else if (count >= 100) {
            counterText.setText("99+");
            AbstractC22255g.m70904d(counterText);
        } else {
            counterText.setText(String.valueOf(count));
            AbstractC22255g.m70904d(counterText);
        }
    }

    public final void setFilterCounterTextVisibility(int visibility) {
        this.filterCounterViewBinding.f61626b.setVisibility(visibility);
    }

    public final void setFilterCounterViewClickListener(@NotNull final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.filterCounterViewBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: vj.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuickFiltersView.m22525e(listener, view);
            }
        });
    }

    public final void setFilterCounterViewIcon(@DrawableRes int iconRes) {
        this.filterCounterViewBinding.f61627c.setImageResource(iconRes);
    }

    public final void setFilterCounterVisibility(int visibility) {
        this.filterCounterViewBinding.getRoot().setVisibility(visibility);
    }

    public final void setOnFilterClickListener(@Nullable Function2<? super FilterButton, ? super C22516c, Unit> listener) {
        this.onFilterClickListener = listener;
    }

    public final void setQuickFilterButtons(@NotNull List<? extends View> filterButtons) {
        Intrinsics.checkNotNullParameter(filterButtons, "filterButtons");
        m22528d();
        Iterator<T> it = filterButtons.iterator();
        while (it.hasNext()) {
            m22527c((View) it.next());
        }
    }

    public final void setQuickFilters(@NotNull List<C22516c> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        m22528d();
        for (final C22516c c22516c : filters) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final FilterButton filterButton = new FilterButton(context, null, 0, AbstractC17785i.f53000a);
            filterButton.setFilterData(c22516c);
            m22527c(filterButton);
            filterButton.setOnClickListener(new View.OnClickListener() { // from class: vj.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuickFiltersView.m22526f(this.f66887a, filterButton, c22516c, view);
                }
            });
        }
    }

    public /* synthetic */ QuickFiltersView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    public final void setFilterCounterViewIcon(@Nullable Drawable icon) {
        this.filterCounterViewBinding.f61627c.setImageDrawable(icon);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickFiltersView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.container = linearLayout;
        addView(linearLayout, -1, -2);
        C20829e c20829eM66695c = C20829e.m66695c(LayoutInflater.from(context), this.container, false);
        Intrinsics.checkNotNullExpressionValue(c20829eM66695c, "inflate(...)");
        this.filterCounterViewBinding = c20829eM66695c;
        this.container.addView(c20829eM66695c.getRoot());
    }
}
