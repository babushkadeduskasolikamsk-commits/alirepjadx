package com.aliexpress.aer.kernel.design.filters;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatButton;
import com.aliexpress.aer.kernel.design.filters.FilterAreaLayout;
import com.p125uc.webview.export.cyclone.StatAction;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17784h;
import p365kj.AbstractC17785i;
import p365kj.AbstractC17786j;
import p503q0.C20334d;

@Metadata(m57990d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u00045GJDB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0014J7\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ'\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0014¢\u0006\u0004\b)\u0010*J7\u00101\u001a\u00020\n2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H\u0014¢\u0006\u0004\b1\u00102J\u001b\u00104\u001a\u00020\n2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b4\u0010\u0014J\u001b\u00105\u001a\u00020\n2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b5\u0010\u0014J\u0015\u00108\u001a\u00020\n2\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=R\"\u0010@\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER \u0010L\u001a\f\u0012\b\u0012\u00060IR\u00020\u00000\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR \u0010N\u001a\f\u0012\b\u0012\u00060IR\u00020\u00000M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010KR\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010PR\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010RR\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010ER\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010ER\u0016\u0010U\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010ER\u0016\u0010V\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010ER\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010ER\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020X0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010KR\u0014\u0010\\\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010ER\u0014\u0010]\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010ER\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\u0011¨\u0006`"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "q", "()V", "i", "", "Landroid/view/View;", "g", "()Ljava/util/List;", "childrenLeft", "h", "(Ljava/util/List;)V", "k", "(Ljava/util/List;)I", "j", "child", "maxWidth", "maxHeight", "Lkotlin/Pair;", "l", "(Landroid/view/View;II)Lkotlin/Pair;", "position", "p", "(Ljava/util/List;I)V", "o", "childLayoutParam", StatAction.KEY_MAX, "parentMode", "f", "(III)I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "leftPosition", "topPosition", "rightPosition", "bottomPosition", "onLayout", "(ZIIII)V", "views", "setFilterViews", "e", "Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$c;", "renderer", "setMoreButtonTextRenderer", "(Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$c;)V", "Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$d;", "changer", "setOnVisibleButtonsCountChangeListener", "(Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$d;)V", "a", "Z", "isMoreButtonAvailable", "()Z", "setMoreButtonAvailable", "(Z)V", "b", "I", "horizontalSpacing", "c", "verticalSpacing", "Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$e;", "d", "Ljava/util/List;", "currentRows", "", "rows", "Landroid/widget/Button;", "Landroid/widget/Button;", "moreButtonView", "Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$c;", "maxInternalWidth", "maxInternalHeight", "widthMode", "heightMode", "firstChildHeight", "Landroid/view/View$OnClickListener;", "m", "moreButtonsClickListeners", "n", "verticalPadding", "horizontalPadding", "getLayoutChildren", "layoutChildren", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFilterAreaLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterAreaLayout.kt\ncom/aliexpress/aer/kernel/design/filters/FilterAreaLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,422:1\n1869#2,2:423\n1869#2,2:425\n*S KotlinDebug\n*F\n+ 1 FilterAreaLayout.kt\ncom/aliexpress/aer/kernel/design/filters/FilterAreaLayout\n*L\n380#1:423,2\n80#1:425,2\n*E\n"})
/* loaded from: classes4.dex */
public final class FilterAreaLayout extends ViewGroup {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isMoreButtonAvailable;

    /* renamed from: b, reason: from kotlin metadata */
    public final int horizontalSpacing;

    /* renamed from: c, reason: from kotlin metadata */
    public final int verticalSpacing;

    /* renamed from: d, reason: from kotlin metadata */
    public List currentRows;

    /* renamed from: e, reason: from kotlin metadata */
    public List rows;

    /* renamed from: f, reason: from kotlin metadata */
    public Button moreButtonView;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC5596c renderer;

    /* renamed from: h, reason: from kotlin metadata */
    public int maxInternalWidth;

    /* renamed from: i, reason: from kotlin metadata */
    public int maxInternalHeight;

    /* renamed from: j, reason: from kotlin metadata */
    public int widthMode;

    /* renamed from: k, reason: from kotlin metadata */
    public int heightMode;

    /* renamed from: l, reason: from kotlin metadata */
    public int firstChildHeight;

    /* renamed from: m, reason: from kotlin metadata */
    public final List moreButtonsClickListeners;

    /* renamed from: n, reason: from kotlin metadata */
    public final int verticalPadding;

    /* renamed from: o, reason: from kotlin metadata */
    public final int horizontalPadding;

    /* renamed from: com.aliexpress.aer.kernel.design.filters.FilterAreaLayout$a */
    public static final class C5594a implements InterfaceC5596c {

        /* renamed from: a */
        public final /* synthetic */ Context f19148a;

        public C5594a(Context context) {
            this.f19148a = context;
        }

        @Override // com.aliexpress.aer.kernel.design.filters.FilterAreaLayout.InterfaceC5596c
        /* renamed from: a */
        public String mo22507a(int i11) {
            String string = this.f19148a.getString(AbstractC17784h.f52998y, Integer.valueOf(i11));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.filters.FilterAreaLayout$c */
    public interface InterfaceC5596c {
        /* renamed from: a */
        String mo22507a(int i11);
    }

    /* renamed from: com.aliexpress.aer.kernel.design.filters.FilterAreaLayout$d */
    public interface InterfaceC5597d {
    }

    /* renamed from: com.aliexpress.aer.kernel.design.filters.FilterAreaLayout$e */
    public final class C5598e {

        /* renamed from: a */
        public final int f19149a;

        /* renamed from: b */
        public final int f19150b;

        /* renamed from: c */
        public int f19151c;

        /* renamed from: d */
        public int f19152d;

        public C5598e(int i11, int i12) {
            this.f19149a = i11;
            this.f19150b = i12;
        }

        /* renamed from: a */
        public final void m22508a(int i11, int i12) {
            this.f19151c = m22510c(i11);
            this.f19152d = Math.max(this.f19152d, i12);
        }

        /* renamed from: b */
        public final int m22509b() {
            return this.f19152d;
        }

        /* renamed from: c */
        public final int m22510c(int i11) {
            int i12 = this.f19151c;
            return i12 == 0 ? i11 : i12 + FilterAreaLayout.this.horizontalSpacing + i11;
        }

        /* renamed from: d */
        public final int m22511d() {
            return this.f19151c;
        }

        /* renamed from: e */
        public final boolean m22512e(int i11) {
            return this.f19150b != 0 && m22510c(i11) > this.f19149a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterAreaLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: c */
    public static final void m22492c(FilterAreaLayout filterAreaLayout, View view) {
        Iterator it = filterAreaLayout.moreButtonsClickListeners.iterator();
        while (it.hasNext()) {
            ((View.OnClickListener) it.next()).onClick(view);
        }
    }

    private final List<View> getLayoutChildren() {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                Intrinsics.checkNotNull(childAt);
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public static /* synthetic */ Pair m22494m(FilterAreaLayout filterAreaLayout, View view, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = filterAreaLayout.maxInternalWidth;
        }
        if ((i13 & 4) != 0) {
            i12 = filterAreaLayout.maxInternalHeight;
        }
        return filterAreaLayout.m22503l(view, i11, i12);
    }

    /* renamed from: n */
    public static final void m22495n(FilterAreaLayout filterAreaLayout, View view) {
        filterAreaLayout.isMoreButtonAvailable = !filterAreaLayout.isMoreButtonAvailable;
        filterAreaLayout.requestLayout();
        filterAreaLayout.invalidate();
    }

    /* renamed from: e */
    public final void m22496e(List views) {
        Intrinsics.checkNotNullParameter(views, "views");
        Button button = this.moreButtonView;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
            button = null;
        }
        removeView(button);
        Iterator it = views.iterator();
        while (it.hasNext()) {
            addView((View) it.next());
        }
        Button button3 = this.moreButtonView;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
        } else {
            button2 = button3;
        }
        addView(button2);
    }

    /* renamed from: f */
    public final int m22497f(int childLayoutParam, int max, int parentMode) {
        if (childLayoutParam != -2) {
            return childLayoutParam != -1 ? View.MeasureSpec.makeMeasureSpec(childLayoutParam, UCCore.VERIFY_POLICY_QUICK) : View.MeasureSpec.makeMeasureSpec(max, UCCore.VERIFY_POLICY_QUICK);
        }
        return View.MeasureSpec.makeMeasureSpec(max, parentMode == 0 ? 0 : Integer.MIN_VALUE);
    }

    /* renamed from: g */
    public final List m22498g() {
        C5598e c5598e = new C5598e(this.maxInternalWidth, this.widthMode);
        this.rows.add(c5598e);
        int lastIndex = CollectionsKt.getLastIndex(getLayoutChildren());
        int i11 = 0;
        for (View view : getLayoutChildren()) {
            Pair pairM22494m = m22494m(this, view, 0, 0, 6, null);
            int iIntValue = ((Number) pairM22494m.component1()).intValue();
            int iIntValue2 = ((Number) pairM22494m.component2()).intValue();
            if (i11 == 0) {
                this.firstChildHeight = iIntValue2;
            } else if (i11 == lastIndex) {
                view.setVisibility(8);
            }
            if (c5598e.m22512e(iIntValue)) {
                break;
            }
            if (i11 != lastIndex) {
                c5598e.m22508a(iIntValue, iIntValue2);
                i11++;
            }
        }
        int size = getLayoutChildren().size() - 1;
        return i11 >= size ? CollectionsKt.emptyList() : getLayoutChildren().subList(i11, size);
    }

    /* renamed from: h */
    public final void m22499h(List childrenLeft) {
        if (!childrenLeft.isEmpty()) {
            C5598e c5598e = new C5598e(this.maxInternalWidth, this.widthMode);
            this.rows.add(c5598e);
            Iterator it = childrenLeft.iterator();
            while (it.hasNext()) {
                Pair pairM22494m = m22494m(this, (View) it.next(), 0, 0, 6, null);
                int iIntValue = ((Number) pairM22494m.component1()).intValue();
                int iIntValue2 = ((Number) pairM22494m.component2()).intValue();
                if (c5598e.m22512e(iIntValue)) {
                    c5598e = new C5598e(this.maxInternalWidth, this.widthMode);
                    this.rows.add(c5598e);
                }
                c5598e.m22508a(iIntValue, iIntValue2);
            }
        }
    }

    /* renamed from: i */
    public final void m22500i() throws NumberFormatException {
        List listM22498g = m22498g();
        Button button = null;
        if (m22502k(listM22498g) <= 1 || !this.isMoreButtonAvailable) {
            m22499h(listM22498g);
            Button button2 = this.moreButtonView;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
            } else {
                button = button2;
            }
            button.setVisibility(8);
            return;
        }
        m22501j(listM22498g);
        Button button3 = this.moreButtonView;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
        } else {
            button = button3;
        }
        button.setVisibility(0);
    }

    /* renamed from: j */
    public final void m22501j(List childrenLeft) throws NumberFormatException {
        int i11 = Integer.parseInt(StringsKt.repeat("9", String.valueOf(childrenLeft.size()).length() + 1));
        Button button = this.moreButtonView;
        InterfaceC5596c interfaceC5596c = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
            button = null;
        }
        InterfaceC5596c interfaceC5596c2 = this.renderer;
        if (interfaceC5596c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            interfaceC5596c2 = null;
        }
        button.setText(interfaceC5596c2.mo22507a(i11));
        Button button2 = this.moreButtonView;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
            button2 = null;
        }
        Pair pairM22494m = m22494m(this, button2, 0, this.firstChildHeight, 2, null);
        int iIntValue = ((Number) pairM22494m.component1()).intValue();
        int iIntValue2 = ((Number) pairM22494m.component2()).intValue();
        int i12 = (this.maxInternalWidth - (this.horizontalSpacing * 2)) - iIntValue;
        C5598e c5598e = new C5598e(i12, this.widthMode);
        this.rows.add(c5598e);
        Iterator it = childrenLeft.iterator();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i15 = i14 + 1;
            Pair pairM22494m2 = m22494m(this, (View) it.next(), i12, 0, 4, null);
            int iIntValue3 = ((Number) pairM22494m2.component1()).intValue();
            int iIntValue4 = ((Number) pairM22494m2.component2()).intValue();
            if (c5598e.m22512e(iIntValue3)) {
                m22505p(childrenLeft, i14);
                i13 = i14;
                break;
            } else {
                c5598e.m22508a(iIntValue3, iIntValue4);
                i14 = i15;
            }
        }
        int size = childrenLeft.size() - i13;
        Button button3 = this.moreButtonView;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
            button3 = null;
        }
        InterfaceC5596c interfaceC5596c3 = this.renderer;
        if (interfaceC5596c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
        } else {
            interfaceC5596c = interfaceC5596c3;
        }
        button3.setText(interfaceC5596c.mo22507a(size));
        c5598e.m22508a(iIntValue, iIntValue2);
    }

    /* renamed from: k */
    public final int m22502k(List childrenLeft) {
        C5598e c5598e = new C5598e(this.maxInternalWidth, this.widthMode);
        Iterator it = childrenLeft.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Pair pairM22494m = m22494m(this, (View) it.next(), 0, 0, 6, null);
            int iIntValue = ((Number) pairM22494m.component1()).intValue();
            int iIntValue2 = ((Number) pairM22494m.component2()).intValue();
            if (c5598e.m22512e(iIntValue)) {
                break;
            }
            c5598e.m22508a(iIntValue, iIntValue2);
            i11++;
        }
        return childrenLeft.size() - i11;
    }

    /* renamed from: l */
    public final Pair m22503l(View child, int maxWidth, int maxHeight) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        child.measure(m22497f(layoutParams.width, maxWidth, this.widthMode), m22497f(layoutParams.height, maxHeight, this.heightMode));
        return new Pair(Integer.valueOf(child.getMeasuredWidth()), Integer.valueOf(child.getMeasuredHeight()));
    }

    /* renamed from: o */
    public final void m22504o() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            getChildAt(i11).setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int leftPosition, int topPosition, int rightPosition, int bottomPosition) {
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        Iterator it = this.currentRows.iterator();
        C5598e c5598e = (C5598e) it.next();
        for (View view : getLayoutChildren()) {
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (paddingLeft + measuredWidth2 > measuredWidth) {
                paddingLeft = getPaddingLeft();
                paddingTop += c5598e.m22509b() + this.verticalSpacing;
                if (it.hasNext()) {
                    c5598e = (C5598e) it.next();
                }
            }
            view.layout(paddingLeft, paddingTop, paddingLeft + measuredWidth2, measuredHeight + paddingTop);
            paddingLeft += measuredWidth2 + this.horizontalSpacing;
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) throws NumberFormatException {
        this.widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        this.heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        this.maxInternalWidth = View.MeasureSpec.getSize(widthMeasureSpec) - this.horizontalPadding;
        this.maxInternalHeight = View.MeasureSpec.getSize(heightMeasureSpec) - this.verticalPadding;
        this.rows.clear();
        m22504o();
        m22500i();
        int size = this.rows.size();
        int iM22509b = 0;
        int iMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C5598e c5598e = (C5598e) this.rows.get(i11);
            iM22509b += c5598e.m22509b();
            if (i11 < this.rows.size() - 1) {
                iM22509b += this.verticalSpacing;
            }
            iMax = Math.max(iMax, c5598e.m22511d());
        }
        setMeasuredDimension(this.widthMode == 1073741824 ? View.MeasureSpec.getSize(widthMeasureSpec) : this.horizontalPadding + iMax, this.heightMode == 1073741824 ? View.MeasureSpec.getSize(heightMeasureSpec) : this.verticalPadding + iM22509b);
        this.currentRows = CollectionsKt.toList(this.rows);
    }

    /* renamed from: p */
    public final void m22505p(List childrenLeft, int position) {
        int lastIndex = CollectionsKt.getLastIndex(childrenLeft);
        if (position > lastIndex) {
            return;
        }
        while (true) {
            ((View) childrenLeft.get(position)).setVisibility(8);
            if (position == lastIndex) {
                return;
            } else {
                position++;
            }
        }
    }

    /* renamed from: q */
    public final void m22506q() {
        int i11 = AbstractC17785i.f53015p;
        Button button = null;
        AppCompatButton appCompatButton = new AppCompatButton(new C20334d(getContext(), i11), null, i11);
        this.moreButtonView = appCompatButton;
        appCompatButton.setId(View.generateViewId());
        Button button2 = this.moreButtonView;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
            button2 = null;
        }
        button2.setMaxLines(1);
        Button button3 = this.moreButtonView;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
        } else {
            button = button3;
        }
        button.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
    }

    public final void setFilterViews(@NotNull List<? extends View> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        removeAllViews();
        m22496e(views);
    }

    public final void setMoreButtonAvailable(boolean z11) {
        this.isMoreButtonAvailable = z11;
    }

    public final void setMoreButtonTextRenderer(@NotNull InterfaceC5596c renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        this.renderer = renderer;
    }

    public final void setOnVisibleButtonsCountChangeListener(@NotNull InterfaceC5597d changer) {
        Intrinsics.checkNotNullParameter(changer, "changer");
    }

    public /* synthetic */ FilterAreaLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterAreaLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isMoreButtonAvailable = true;
        this.currentRows = CollectionsKt.emptyList();
        this.rows = new ArrayList();
        this.moreButtonsClickListeners = CollectionsKt.mutableListOf(new View.OnClickListener() { // from class: vj.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterAreaLayout.m22495n(this.f66880a, view);
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17786j.f53063i0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.horizontalSpacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17786j.f53065j0, 5);
        this.verticalSpacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17786j.f53067k0, 5);
        typedArrayObtainStyledAttributes.recycle();
        m22506q();
        setMoreButtonTextRenderer(new C5594a(context));
        Button button = this.moreButtonView;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreButtonView");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: vj.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterAreaLayout.m22492c(this.f66881a, view);
            }
        });
        this.verticalPadding = getPaddingTop() + getPaddingBottom();
        this.horizontalPadding = getPaddingLeft() + getPaddingRight();
    }
}
