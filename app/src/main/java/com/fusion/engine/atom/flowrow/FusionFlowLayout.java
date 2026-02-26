package com.fusion.engine.atom.flowrow;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.Rendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8840c;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p723ww.AbstractC22839a;
import uy.AbstractC22301e;

@Metadata(m57990d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u00021\u001bB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u0011J+\u0010(\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020$2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020$0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00102R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010<\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00106\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010?\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00106\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\"\u0010C\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00106\u001a\u0004\bA\u00109\"\u0004\bB\u0010;R0\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006K"}, m57991d2 = {"Lcom/fusion/engine/atom/flowrow/FusionFlowLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/fusion/nodes/standard/c$b;", "items", "Lcom/fusion/engine/FusionView;", "fusionView", "", "h", "(Ljava/util/List;Lcom/fusion/engine/FusionView;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "availableWidth", "e", "(III)V", "d", "()V", "i", "Landroid/view/View;", "reuseView", "Lcom/fusion/nodes/standard/c$a;", "child", "g", "(Landroid/view/View;Lcom/fusion/engine/FusionView;Lcom/fusion/nodes/standard/c$a;)Landroid/view/View;", "childView", "Lcom/fusion/nodes/standard/p;", "childNode", "j", "(Landroid/view/View;Lcom/fusion/nodes/standard/p;)V", "", "Lcom/fusion/engine/atom/flowrow/FusionFlowLayout$a;", "a", "Ljava/util/List;", "lines", "hiddenChildren", "c", "I", "maxLineWidth", "getVerticalSpacing", "()I", "setVerticalSpacing", "(I)V", "verticalSpacing", "getHorizontalSpacing", "setHorizontalSpacing", "horizontalSpacing", "f", "getMaxLinesCount", "setMaxLinesCount", "maxLinesCount", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnVisibleItemsCountChangedListener", "()Lkotlin/jvm/functions/Function1;", "setOnVisibleItemsCountChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "onVisibleItemsCountChangedListener", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFusionFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FusionFlowLayout.kt\ncom/fusion/engine/atom/flowrow/FusionFlowLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 FlowRowNodePart.kt\ncom/fusion/engine/atom/flowrow/FlowRowNodePartKt\n*L\n1#1,278:1\n1#2:279\n302#3:280\n1855#4,2:281\n1855#4,2:283\n1855#4:285\n1855#4,2:286\n1856#4:288\n1855#4:292\n1856#4:296\n51#5:289\n6#6,2:290\n8#6,3:293\n11#6,2:297\n*S KotlinDebug\n*F\n+ 1 FusionFlowLayout.kt\ncom/fusion/engine/atom/flowrow/FusionFlowLayout\n*L\n134#1:280\n172#1:281,2\n179#1:283,2\n189#1:285\n190#1:286,2\n189#1:288\n221#1:292\n221#1:296\n217#1:289\n221#1:290,2\n221#1:293,3\n221#1:297,2\n*E\n"})
/* loaded from: classes4.dex */
public final class FusionFlowLayout extends ViewGroup {

    /* renamed from: a, reason: from kotlin metadata */
    public final List lines;

    /* renamed from: b, reason: from kotlin metadata */
    public final List hiddenChildren;

    /* renamed from: c, reason: from kotlin metadata */
    public int maxLineWidth;

    /* renamed from: d, reason: from kotlin metadata */
    public int verticalSpacing;

    /* renamed from: e, reason: from kotlin metadata */
    public int horizontalSpacing;

    /* renamed from: f, reason: from kotlin metadata */
    public int maxLinesCount;

    /* renamed from: g, reason: from kotlin metadata */
    public Function1 onVisibleItemsCountChangedListener;

    /* renamed from: com.fusion.engine.atom.flowrow.FusionFlowLayout$a */
    public static final class C8600a {

        /* renamed from: a */
        public int f26694a;

        /* renamed from: b */
        public List f26695b = new ArrayList();

        /* renamed from: a */
        public final List m32607a() {
            return this.f26695b;
        }

        /* renamed from: b */
        public final int m32608b() {
            return this.f26694a;
        }

        /* renamed from: c */
        public final void m32609c(int i11) {
            this.f26694a = i11;
        }

        public String toString() {
            return "LineContainer(lineHeight=" + this.f26694a + ",line=" + this.f26695b + ")";
        }
    }

    /* renamed from: com.fusion.engine.atom.flowrow.FusionFlowLayout$b */
    public static final class C8601b {

        /* renamed from: a */
        public static final C8601b f26696a = new C8601b();

        /* renamed from: b */
        public static final List f26697b = new ArrayList();

        /* renamed from: a */
        public final C8600a m32610a() {
            List list = f26697b;
            return !list.isEmpty() ? (C8600a) list.remove(0) : new C8600a();
        }

        /* renamed from: b */
        public final void m32611b(C8600a container) {
            Intrinsics.checkNotNullParameter(container, "container");
            container.m32609c(0);
            container.m32607a().clear();
            f26697b.add(container);
        }
    }

    public /* synthetic */ FusionFlowLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* renamed from: f */
    public static final void m32600f(FusionFlowLayout this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1 function1 = this$0.onVisibleItemsCountChangedListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this$0.getChildCount() - this$0.hiddenChildren.size()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItemsInternal$lambda$7(FusionFlowLayout this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1 function1 = this$0.onVisibleItemsCountChangedListener;
        if (function1 != null) {
            function1.invoke(0);
        }
    }

    /* renamed from: d */
    public final void m32601d() {
        List list = this.lines;
        C8601b c8601b = C8601b.f26696a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c8601b.m32611b((C8600a) it.next());
        }
        this.lines.clear();
        this.hiddenChildren.clear();
        this.maxLineWidth = 0;
    }

    /* renamed from: e */
    public final void m32602e(int widthMeasureSpec, int heightMeasureSpec, int availableWidth) {
        C8600a c8600aM32610a = C8601b.f26696a.m32610a();
        boolean z11 = false;
        int measuredWidth = 0;
        for (View view : ViewGroupKt.m7411a(this)) {
            if (view.getVisibility() == 8 || z11) {
                AbstractC22839a.m72468a(view);
                this.hiddenChildren.add(view);
            } else {
                measureChild(view, widthMeasureSpec, heightMeasureSpec);
                if (view.getMeasuredWidth() + measuredWidth <= availableWidth || c8600aM32610a.m32607a().isEmpty()) {
                    measuredWidth += view.getMeasuredWidth() + this.horizontalSpacing;
                    c8600aM32610a.m32607a().add(view);
                    c8600aM32610a.m32609c(Math.max(c8600aM32610a.m32608b(), view.getMeasuredHeight()));
                    this.maxLineWidth = Math.max(this.maxLineWidth, measuredWidth);
                } else {
                    this.lines.add(c8600aM32610a);
                    c8600aM32610a = C8601b.f26696a.m32610a();
                    if (this.lines.size() >= this.maxLinesCount) {
                        AbstractC22839a.m72468a(view);
                        this.hiddenChildren.add(view);
                        z11 = true;
                    } else {
                        c8600aM32610a.m32607a().add(view);
                        c8600aM32610a.m32609c(Math.max(c8600aM32610a.m32608b(), view.getMeasuredHeight()));
                        measuredWidth = view.getMeasuredWidth() + this.horizontalSpacing;
                        this.maxLineWidth = Math.max(this.maxLineWidth, measuredWidth);
                    }
                }
            }
        }
        if (!c8600aM32610a.m32607a().isEmpty()) {
            this.lines.add(c8600aM32610a);
        }
        int i11 = this.maxLineWidth;
        if (i11 > 0) {
            this.maxLineWidth = i11 - this.horizontalSpacing;
        }
        this.maxLineWidth += getPaddingLeft() + getPaddingRight();
    }

    /* renamed from: g */
    public final View m32603g(View reuseView, FusionView fusionView, C8840c.a child) {
        return Rendering.f26812a.m32770a(reuseView, fusionView, child.m33283a(), child.m33285c(), child.m33284b(), new FusionFlowLayout$render$1(this));
    }

    public final int getHorizontalSpacing() {
        return this.horizontalSpacing;
    }

    public final int getMaxLinesCount() {
        return this.maxLinesCount;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnVisibleItemsCountChangedListener() {
        return this.onVisibleItemsCountChangedListener;
    }

    public final int getVerticalSpacing() {
        return this.verticalSpacing;
    }

    /* renamed from: h */
    public final void m32604h(List items, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        m32605i(items, fusionView);
    }

    /* renamed from: i */
    public final void m32605i(List items, FusionView fusionView) {
        List list = items;
        Iterator it = list.iterator();
        int i11 = 0;
        int size = 0;
        while (it.hasNext()) {
            size += ((C8840c.b) it.next()).m33286a().size();
        }
        if (size == 0) {
            if (getChildCount() != 0) {
                removeAllViews();
            }
            post(new Runnable() { // from class: com.fusion.engine.atom.flowrow.b
                @Override // java.lang.Runnable
                public final void run() {
                    FusionFlowLayout.setItemsInternal$lambda$7(this.f26699a);
                }
            });
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            for (C8840c.a aVar : ((C8840c.b) it2.next()).m33286a()) {
                int i12 = i11 + 1;
                View childAt = getChildAt(i11);
                View viewM32603g = m32603g(childAt, fusionView, aVar);
                if (viewM32603g != null) {
                    if (childAt == null) {
                        addView(viewM32603g);
                    } else if (viewM32603g != childAt) {
                        removeViewAt(i11);
                        addView(viewM32603g, i11);
                    }
                }
                i11 = i12;
            }
        }
        if (getChildCount() > size) {
            removeViews(size, getChildCount() - size);
        } else {
            if (isLayoutRequested()) {
                return;
            }
            requestLayout();
        }
    }

    /* renamed from: j */
    public final void m32606j(View childView, AbstractC8853p childNode) {
        boolean z11;
        int iM32805g;
        AbstractC8853p.a aVarMo33037j = childNode.mo33037j();
        Context context = childView.getContext();
        ViewGroup.LayoutParams layoutParams = childView.getLayoutParams();
        boolean z12 = true;
        int iM32805g2 = -2;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
            z11 = true;
        } else {
            z11 = false;
        }
        if (aVarMo33037j.m33379e().mo33159c()) {
            AbstractC22301e abstractC22301eM33368s = childNode.m33368s();
            if (abstractC22301eM33368s != null) {
                Intrinsics.checkNotNull(context);
                iM32805g = AbstractC8661e.m32805g(abstractC22301eM33368s, context);
            } else {
                iM32805g = -2;
            }
            layoutParams.width = iM32805g;
            z11 = true;
        }
        if (aVarMo33037j.m33376b().mo33159c()) {
            AbstractC22301e abstractC22301eM33361i = childNode.m33361i();
            if (abstractC22301eM33361i != null) {
                Intrinsics.checkNotNull(context);
                iM32805g2 = AbstractC8661e.m32805g(abstractC22301eM33361i, context);
            }
            layoutParams.height = iM32805g2;
        } else {
            z12 = z11;
        }
        if (z12) {
            childView.setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int iM32608b;
        Iterator it = this.hiddenChildren.iterator();
        while (true) {
            iM32608b = 0;
            if (!it.hasNext()) {
                break;
            } else {
                ((View) it.next()).layout(0, 0, 0, 0);
            }
        }
        Iterator it2 = this.lines.iterator();
        while (it2.hasNext()) {
            iM32608b += ((C8600a) it2.next()).m32608b();
        }
        if (iM32608b <= 0 || this.lines.isEmpty()) {
            return;
        }
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        for (C8600a c8600a : this.lines) {
            for (View view : c8600a.m32607a()) {
                view.layout(paddingLeft, paddingTop, view.getMeasuredWidth() + paddingLeft, c8600a.m32608b() + paddingTop);
                paddingLeft += view.getMeasuredWidth() + this.horizontalSpacing;
            }
            paddingLeft = getPaddingLeft();
            paddingTop += c8600a.m32608b() + this.verticalSpacing;
        }
        post(new Runnable() { // from class: com.fusion.engine.atom.flowrow.a
            @Override // java.lang.Runnable
            public final void run() {
                FusionFlowLayout.m32600f(this.f26698a);
            }
        });
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int i11 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        m32601d();
        m32602e(widthMeasureSpec, heightMeasureSpec, (i11 - getPaddingLeft()) - getPaddingRight());
        if (mode != 1073741824) {
            size = this.maxLineWidth;
        }
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (View.MeasureSpec.getMode(heightMeasureSpec) != 1073741824) {
            Iterator it = this.lines.iterator();
            int iM32608b = 0;
            while (it.hasNext()) {
                iM32608b += ((C8600a) it.next()).m32608b() + this.verticalSpacing;
            }
            if (iM32608b > 0) {
                iM32608b -= this.verticalSpacing;
            }
            size2 = getPaddingBottom() + iM32608b + getPaddingTop();
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(size2, UCCore.VERIFY_POLICY_QUICK));
    }

    public final void setHorizontalSpacing(int i11) {
        this.horizontalSpacing = i11;
    }

    public final void setMaxLinesCount(int i11) {
        this.maxLinesCount = i11;
    }

    public final void setOnVisibleItemsCountChangedListener(@Nullable Function1<? super Integer, Unit> function1) {
        this.onVisibleItemsCountChangedListener = function1;
    }

    public final void setVerticalSpacing(int i11) {
        this.verticalSpacing = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FusionFlowLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lines = new ArrayList();
        this.hiddenChildren = new ArrayList();
        this.maxLinesCount = Integer.MAX_VALUE;
    }
}
