package com.aliexpress.aer.kernel.design.filters.price;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.filters.FilterButton;
import com.aliexpress.aer.kernel.design.filters.price.PriceFilterView;
import com.aliexpress.aer.kernel.design.input.AerInput;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.android.flexbox.FlexboxLayout;
import com.p125uc.webview.export.cyclone.StatAction;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17780d;
import p365kj.AbstractC17785i;
import p557rj.C20830f;
import p677vj.C22516c;
import p711wj.AbstractC22768d;
import p711wj.C22765a;
import p711wj.C22766b;
import p711wj.C22767c;
import p711wj.C22772h;

@Metadata(m57990d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0010\u0018\u0000 p2\u00020\u0001:\u0003qrsB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000fH\u0002¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u00102\u0006\u0010)\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\u0015J#\u00102\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\f2\u0006\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020\"H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u00020\f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f¢\u0006\u0004\b;\u0010\u0013J\u0017\u0010=\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b?\u0010>J\r\u0010@\u001a\u00020\f¢\u0006\u0004\b@\u0010\u0015J\r\u0010A\u001a\u00020\f¢\u0006\u0004\bA\u0010\u0015J\u0015\u0010B\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001e¢\u0006\u0004\bB\u0010.R\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010M\u001a\u00020%2\u0006\u0010<\u001a\u00020%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010^\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR(\u0010i\u001a\u0004\u0018\u00010d2\b\u0010<\u001a\u0004\u0018\u00010d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR(\u0010l\u001a\u0004\u0018\u00010d2\b\u0010<\u001a\u0004\u0018\u00010d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010f\"\u0004\bk\u0010hR(\u0010o\u001a\u0004\u0018\u00010d2\b\u0010<\u001a\u0004\u0018\u00010d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010f\"\u0004\bn\u0010h¨\u0006t"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/aer/kernel/design/input/AerInput;", "inputField", "", "setupInputField", "(Lcom/aliexpress/aer/kernel/design/input/AerInput;)V", "", "Lvj/c;", "filters", "D", "(Ljava/util/List;)V", "H", "()V", "Lcom/aliexpress/aer/kernel/design/filters/FilterButton;", "excludedButton", "J", "(Lcom/aliexpress/aer/kernel/design/filters/FilterButton;)V", "getFilterButtons", "()Ljava/util/List;", "button", "I", "Lwj/d;", "data", "G", "(Ljava/util/List;)Ljava/util/List;", "", StatAction.KEY_MIN, StatAction.KEY_MAX, "", "R", "(Ljava/lang/String;Ljava/lang/String;)Z", "filter", "isChecked", "P", "(Lvj/c;Z)V", "priceFilterData", "S", "(Lwj/d;)V", "O", "minInt", "maxInt", "N", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lwj/d;", "M", "(Lvj/c;)Lcom/aliexpress/aer/kernel/design/filters/FilterButton;", "minValue", "maxValue", "T", "(Ljava/lang/String;Ljava/lang/String;)V", "suggestions", "setSuggestions", "value", "setMinValue", "(Ljava/lang/Integer;)V", "setMaxValue", "F", "Q", "L", "Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$c;", "x", "Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$c;", "getPriceDataFormatter", "()Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$c;", "setPriceDataFormatter", "(Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$c;)V", "priceDataFormatter", "y", "Z", "isTitleVisible", "()Z", "setTitleVisible", "(Z)V", "", "z", "Ljava/util/Map;", "filterMap", "Landroid/widget/TextView$OnEditorActionListener;", "A", "Landroid/widget/TextView$OnEditorActionListener;", "editorActionListener", "Lrj/f;", "B", "Lrj/f;", "binding", "Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$b;", "filterSelectionListener", "Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$b;", "getFilterSelectionListener", "()Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$b;", "setFilterSelectionListener", "(Lcom/aliexpress/aer/kernel/design/filters/price/PriceFilterView$b;)V", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", ShareConstants.SHARE_TITLE, "getHintMin", "setHintMin", "hintMin", "getHintMax", "setHintMax", "hintMax", "C", "c", "b", "a", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPriceFilterView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PriceFilterView.kt\ncom/aliexpress/aer/kernel/design/filters/price/PriceFilterView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,318:1\n1563#2:319\n1634#2,3:320\n1869#2,2:323\n1869#2,2:325\n1563#2:327\n1634#2,3:328\n1869#2,2:331\n*S KotlinDebug\n*F\n+ 1 PriceFilterView.kt\ncom/aliexpress/aer/kernel/design/filters/price/PriceFilterView\n*L\n119#1:319\n119#1:320,3\n141#1:323,2\n147#1:325,2\n173#1:327\n173#1:328,3\n291#1:331,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PriceFilterView extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public final TextView.OnEditorActionListener editorActionListener;

    /* renamed from: B, reason: from kotlin metadata */
    public final C20830f binding;

    /* renamed from: x, reason: from kotlin metadata */
    public InterfaceC5602c priceDataFormatter;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isTitleVisible;

    /* renamed from: z, reason: from kotlin metadata */
    public final Map filterMap;

    /* renamed from: com.aliexpress.aer.kernel.design.filters.price.PriceFilterView$b */
    public interface InterfaceC5601b {
    }

    /* renamed from: com.aliexpress.aer.kernel.design.filters.price.PriceFilterView$c */
    public interface InterfaceC5602c {
        /* renamed from: a */
        String mo22550a(AbstractC22768d abstractC22768d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceFilterView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.priceDataFormatter = new C5603a();
        this.isTitleVisible = true;
        this.filterMap = new LinkedHashMap();
        this.editorActionListener = new TextView.OnEditorActionListener() { // from class: wj.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
                return PriceFilterView.m22533K(this.f67622a, textView, i12, keyEvent);
            }
        };
        C20830f c20830fM66698b = C20830f.m66698b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20830fM66698b, "inflate(...)");
        this.binding = c20830fM66698b;
        AerInput filterPriceMin = c20830fM66698b.f61630c;
        Intrinsics.checkNotNullExpressionValue(filterPriceMin, "filterPriceMin");
        setupInputField(filterPriceMin);
        AerInput filterPriceMax = c20830fM66698b.f61629b;
        Intrinsics.checkNotNullExpressionValue(filterPriceMax, "filterPriceMax");
        setupInputField(filterPriceMax);
    }

    /* renamed from: E */
    public static final void m22532E(PriceFilterView priceFilterView, View view) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.aliexpress.aer.kernel.design.filters.FilterButton");
        FilterButton filterButton = (FilterButton) view;
        filterButton.toggle();
        priceFilterView.m22545P(filterButton.getFilterData(), filterButton.getChecked());
        if (filterButton.getChecked()) {
            priceFilterView.m22540J(filterButton);
        }
    }

    /* renamed from: K */
    public static final boolean m22533K(PriceFilterView priceFilterView, TextView textView, int i11, KeyEvent keyEvent) {
        if (i11 != 0 && i11 != 6) {
            return false;
        }
        priceFilterView.m22546Q();
        priceFilterView.clearFocus();
        return false;
    }

    /* renamed from: U */
    public static final void m22534U(PriceFilterView priceFilterView, View view, boolean z11) {
        if (z11) {
            return;
        }
        priceFilterView.m22546Q();
    }

    private final List<FilterButton> getFilterButtons() {
        ArrayList arrayList = new ArrayList();
        int childCount = this.binding.f61632e.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.binding.f61632e.getChildAt(i11);
            FilterButton filterButton = childAt instanceof FilterButton ? (FilterButton) childAt : null;
            if (filterButton != null) {
                arrayList.add(filterButton);
            }
        }
        return arrayList;
    }

    private final void setupInputField(AerInput inputField) {
        inputField.getEditText().setSaveEnabled(false);
        inputField.getEditText().setSaveFromParentEnabled(false);
        inputField.getEditText().setInputType(2);
        inputField.getEditText().setImeOptions(6);
        inputField.m22565j();
        inputField.m22566k();
        inputField.getEditText().setOnEditorActionListener(this.editorActionListener);
        inputField.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: wj.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                PriceFilterView.m22534U(this.f67621a, view, z11);
            }
        });
    }

    /* renamed from: D */
    public final void m22535D(List filters) throws Resources.NotFoundException {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(AbstractC17780d.f52801b);
        List<C22516c> list = filters;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (C22516c c22516c : list) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FilterButton filterButton = new FilterButton(context, null, 0, AbstractC17785i.f53000a);
            filterButton.setFilterData(c22516c);
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, dimensionPixelSize, dimensionPixelSize);
            filterButton.setLayoutParams(layoutParams);
            filterButton.setOnClickListener(new View.OnClickListener() { // from class: wj.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PriceFilterView.m22532E(this.f67620a, view);
                }
            });
            this.binding.f61632e.addView(filterButton);
            arrayList.add(Unit.INSTANCE);
        }
    }

    /* renamed from: F */
    public final void m22536F() {
        m22549T("", "");
    }

    /* renamed from: G */
    public final List m22537G(List data) {
        this.filterMap.clear();
        List<AbstractC22768d> list = data;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AbstractC22768d abstractC22768d : list) {
            C22516c c22516c = new C22516c("", null, null, this.priceDataFormatter.mo22550a(abstractC22768d), null);
            this.filterMap.put(c22516c, abstractC22768d);
            arrayList.add(c22516c);
        }
        return arrayList;
    }

    /* renamed from: H */
    public final void m22538H() {
        Iterator<T> it = getFilterButtons().iterator();
        while (it.hasNext()) {
            m22539I((FilterButton) it.next());
        }
    }

    /* renamed from: I */
    public final void m22539I(FilterButton button) {
        if (button == null || !button.getChecked()) {
            return;
        }
        button.toggle();
    }

    /* renamed from: J */
    public final void m22540J(FilterButton excludedButton) {
        for (FilterButton filterButton : getFilterButtons()) {
            if (!Intrinsics.areEqual(filterButton, excludedButton)) {
                m22539I(filterButton);
            }
        }
    }

    /* renamed from: L */
    public final void m22541L(AbstractC22768d filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        boolean z11 = false;
        for (Map.Entry entry : this.filterMap.entrySet()) {
            C22516c c22516c = (C22516c) entry.getKey();
            if (Intrinsics.areEqual((AbstractC22768d) entry.getValue(), filter)) {
                FilterButton filterButtonM22542M = m22542M(c22516c);
                if (filterButtonM22542M != null && !filterButtonM22542M.getChecked()) {
                    filterButtonM22542M.toggle();
                }
                z11 = true;
            }
        }
        if (z11) {
            return;
        }
        m22538H();
    }

    /* renamed from: M */
    public final FilterButton m22542M(C22516c data) {
        for (FilterButton filterButton : getFilterButtons()) {
            if (Intrinsics.areEqual(filterButton.getFilterData(), data)) {
                return filterButton;
            }
        }
        return null;
    }

    /* renamed from: N */
    public final AbstractC22768d m22543N(Integer minInt, Integer maxInt) {
        return minInt == null ? maxInt == null ? C22765a.f67617a : new C22766b(maxInt.intValue()) : maxInt == null ? new C22767c(minInt.intValue()) : new C22772h(minInt.intValue(), maxInt.intValue());
    }

    /* renamed from: O */
    public final void m22544O() {
        m22541L(m22543N(StringsKt.toIntOrNull(this.binding.f61630c.getEditText().getText().toString()), StringsKt.toIntOrNull(this.binding.f61629b.getEditText().getText().toString())));
    }

    /* renamed from: P */
    public final void m22545P(C22516c filter, boolean isChecked) {
        AbstractC22768d abstractC22768d = (AbstractC22768d) this.filterMap.get(filter);
        if (abstractC22768d != null) {
            if (isChecked) {
                m22548S(abstractC22768d);
            } else {
                m22536F();
            }
            m22544O();
        }
    }

    /* renamed from: Q */
    public final void m22546Q() {
        String string = this.binding.f61630c.getEditText().getText().toString();
        String string2 = this.binding.f61629b.getEditText().getText().toString();
        if (!m22547R(string, string2)) {
            try {
                if (Integer.parseInt(string) > Integer.parseInt(string2)) {
                    m22549T(string2, string);
                }
            } catch (NumberFormatException e11) {
                AbstractC8190i.m30869g("PriceFilterLayout", "Cannot parse number", e11, new Object[0]);
            }
            m22544O();
            return;
        }
        AbstractC8190i.m30867e("PriceFilterLayout", "Skipping because input (" + string + AVFSCacheConstants.COMMA_SEP + string2 + ") is same as filter", new Object[0]);
    }

    /* renamed from: R */
    public final boolean m22547R(String min, String max) {
        FilterButton filterButtonM22542M;
        AbstractC22768d abstractC22768dM22543N = m22543N(min != null ? StringsKt.toIntOrNull(min) : null, max != null ? StringsKt.toIntOrNull(max) : null);
        for (Map.Entry entry : this.filterMap.entrySet()) {
            C22516c c22516c = (C22516c) entry.getKey();
            if (Intrinsics.areEqual((AbstractC22768d) entry.getValue(), abstractC22768dM22543N) && (filterButtonM22542M = m22542M(c22516c)) != null && filterButtonM22542M.getChecked()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: S */
    public final void m22548S(AbstractC22768d priceFilterData) {
        if (priceFilterData instanceof C22772h) {
            C22772h c22772h = (C22772h) priceFilterData;
            m22549T(String.valueOf(c22772h.m72420b()), String.valueOf(c22772h.m72419a()));
        } else if (priceFilterData instanceof C22766b) {
            m22549T("", String.valueOf(((C22766b) priceFilterData).m72417a()));
        } else if (priceFilterData instanceof C22767c) {
            m22549T(String.valueOf(((C22767c) priceFilterData).m72418a()), "");
        } else {
            if (!(priceFilterData instanceof C22765a)) {
                throw new NoWhenBranchMatchedException();
            }
            m22549T("", "");
        }
    }

    /* renamed from: T */
    public final void m22549T(String minValue, String maxValue) {
        this.binding.f61630c.getEditText().setText(minValue);
        this.binding.f61629b.getEditText().setText(maxValue);
    }

    @Nullable
    public final InterfaceC5601b getFilterSelectionListener() {
        return null;
    }

    @Nullable
    public final CharSequence getHintMax() {
        return this.binding.f61629b.getEditText().getHint();
    }

    @Nullable
    public final CharSequence getHintMin() {
        return this.binding.f61630c.getEditText().getHint();
    }

    @NotNull
    public final InterfaceC5602c getPriceDataFormatter() {
        return this.priceDataFormatter;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.binding.f61633f.getText();
    }

    public final void setFilterSelectionListener(@Nullable InterfaceC5601b interfaceC5601b) {
    }

    public final void setHintMax(@Nullable CharSequence charSequence) {
        this.binding.f61629b.getEditText().setHint(charSequence);
    }

    public final void setHintMin(@Nullable CharSequence charSequence) {
        this.binding.f61630c.getEditText().setHint(charSequence);
    }

    public final void setMaxValue(@Nullable Integer value) {
        String string;
        EditText editText = this.binding.f61629b.getEditText();
        if (value == null || (string = value.toString()) == null) {
            string = "";
        }
        editText.setText(string);
    }

    public final void setMinValue(@Nullable Integer value) {
        String string;
        EditText editText = this.binding.f61630c.getEditText();
        if (value == null || (string = value.toString()) == null) {
            string = "";
        }
        editText.setText(string);
    }

    public final void setPriceDataFormatter(@NotNull InterfaceC5602c interfaceC5602c) {
        Intrinsics.checkNotNullParameter(interfaceC5602c, "<set-?>");
        this.priceDataFormatter = interfaceC5602c;
    }

    public final void setSuggestions(@NotNull List<? extends AbstractC22768d> suggestions) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        this.binding.f61632e.removeAllViews();
        m22535D(m22537G(suggestions));
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.binding.f61633f.setText(charSequence);
    }

    public final void setTitleVisible(boolean z11) {
        this.isTitleVisible = z11;
        this.binding.f61633f.setVisibility(z11 ? 0 : 8);
    }
}
