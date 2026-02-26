package com.fusion.engine.atom;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.AbstractC8653a;
import com.fusion.engine.render.InterfaceC8654b;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8674r;
import com.fusion.engine.utils.AbstractC8675s;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import ea0.C14208h;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;
import rw.InterfaceC21309a;
import uy.AbstractC22301e;
import uy.C22302f;

/* renamed from: com.fusion.engine.atom.a */
/* loaded from: classes.dex */
public final class C8597a extends ViewRendering {

    /* renamed from: d */
    public static final C8597a f26670d = new C8597a();

    /* renamed from: com.fusion.engine.atom.a$a */
    public static final class a extends AppCompatTextView implements InterfaceC8654b, InterfaceC21309a {

        /* renamed from: q */
        public static final C23687a f26671q = new C23687a(null);

        /* renamed from: h */
        public C14208h f26672h;

        /* renamed from: i */
        public Boolean f26673i;

        /* renamed from: j */
        public boolean f26674j;

        /* renamed from: k */
        public boolean f26675k;

        /* renamed from: l */
        public int f26676l;

        /* renamed from: m */
        public float f26677m;

        /* renamed from: n */
        public float f26678n;

        /* renamed from: o */
        public int f26679o;

        /* renamed from: p */
        public int f26680p;

        /* renamed from: com.fusion.engine.atom.a$a$a, reason: collision with other inner class name */
        public static final class C23687a {
            public /* synthetic */ C23687a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C23687a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.f26676l = -1;
            this.f26677m = -1.0f;
            this.f26678n = -1.0f;
            this.f26679o = Integer.MAX_VALUE;
            this.f26680p = Integer.MAX_VALUE;
        }

        private final C22302f getOnTextLayoutChanged() {
            TextNode textNode = getTextNode();
            if (textNode != null) {
                return textNode.m33255I();
            }
            return null;
        }

        private final C22302f getOnTextOverflowStateChanged() {
            TextNode textNode = getTextNode();
            if (textNode != null) {
                return textNode.m33256J();
            }
            return null;
        }

        private final TextNode getTextNode() {
            AbstractC8853p abstractC8853pM32787a = AbstractC8653a.m32787a(this);
            if (abstractC8853pM32787a instanceof TextNode) {
                return (TextNode) abstractC8853pM32787a;
            }
            return null;
        }

        @Nullable
        public final C14208h getLogger$fusion_engine_release() {
            return this.f26672h;
        }

        public int getMaximumHeight() {
            return this.f26680p;
        }

        public int getMaximumWidth() {
            return this.f26679o;
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
        public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            super.onLayout(z11, i11, i12, i13, i14);
            m32592v(z11);
            m32593w();
            m32591u();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
        public void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            boolean z11 = false;
            boolean z12 = measuredWidth > getMaximumWidth() && mode != 1073741824;
            if (measuredHeight > getMaximumHeight() && mode2 != 1073741824) {
                z11 = true;
            }
            if (z12) {
                measuredWidth = getMaximumWidth();
            }
            if (z11) {
                measuredHeight = getMaximumHeight();
            }
            setMeasuredDimension(measuredWidth, measuredHeight);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            super.onTextChanged(charSequence, i11, i12, i13);
            this.f26674j = false;
            if (isLayoutRequested()) {
                return;
            }
            m32593w();
            m32591u();
        }

        /* renamed from: q */
        public final CharSequence m32587q(int i11) {
            TextNode textNode = getTextNode();
            if (textNode == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Context context = getContext();
            TextValue textValue = (TextValue) textNode.m33258L().getValue();
            TextNode.C8834a c8834a = (TextNode.C8834a) textNode.m33249C().getValue();
            Double d11 = (Double) textNode.m33254H().getValue();
            Intrinsics.checkNotNull(context);
            return AbstractC8674r.m32826c(context, textValue, i11, c8834a, d11);
        }

        /* renamed from: r */
        public final boolean m32588r(android.text.Layout layout) {
            Iterable iterableUntil = RangesKt.until(0, layout.getLineCount());
            if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                return false;
            }
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (layout.getEllipsisCount(((IntIterator) it).nextInt()) > 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.fusion.engine.render.InterfaceC8654b
        public void reset() {
            this.f26673i = null;
            this.f26674j = false;
            this.f26675k = false;
            this.f26676l = -1;
            this.f26677m = -1.0f;
            this.f26678n = -1.0f;
        }

        /* renamed from: s */
        public final void m32589s(C22302f c22302f) {
            Pair pairM57998to = TuplesKt.m57998to("lineCount", Integer.valueOf(this.f26676l));
            Pair pairM57998to2 = TuplesKt.m57998to("hasVisualOverflow", Boolean.valueOf(this.f26675k));
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair pairM57998to3 = TuplesKt.m57998to("height", Double.valueOf(AbstractC8661e.m32801c(context, this.f26677m)));
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Pair pairM57998to4 = TuplesKt.m57998to("size", MapsKt.mapOf(pairM57998to3, TuplesKt.m57998to("width", Double.valueOf(AbstractC8661e.m32801c(context2, this.f26678n)))));
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Pair pairM57998to5 = TuplesKt.m57998to("ap", new AbstractC22301e.b.a(AbstractC8661e.m32801c(context3, this.f26677m)));
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            Pair pairM57998to6 = TuplesKt.m57998to("height", MapsKt.mapOf(pairM57998to5, TuplesKt.m57998to("np", new AbstractC22301e.b.C23849b(AbstractC8661e.m32803e(context4, this.f26677m)))));
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            Pair pairM57998to7 = TuplesKt.m57998to("ap", new AbstractC22301e.b.a(AbstractC8661e.m32801c(context5, this.f26678n)));
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            c22302f.m71180c(MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to4, TuplesKt.m57998to("fittedTextSize", MapsKt.mapOf(pairM57998to6, TuplesKt.m57998to("width", MapsKt.mapOf(pairM57998to7, TuplesKt.m57998to("np", new AbstractC22301e.b.C23849b(AbstractC8661e.m32803e(context6, this.f26678n)))))))));
        }

        public final void setLogger$fusion_engine_release(@Nullable C14208h c14208h) {
            this.f26672h = c14208h;
        }

        @Override // rw.InterfaceC21309a
        public void setMaximumHeight(int i11) {
            if (i11 == this.f26680p) {
                return;
            }
            this.f26680p = i11;
            requestLayout();
        }

        @Override // rw.InterfaceC21309a
        public void setMaximumWidth(int i11) {
            if (i11 == this.f26679o) {
                return;
            }
            this.f26679o = i11;
            requestLayout();
        }

        /* renamed from: t */
        public final float m32590t(android.text.Layout layout) {
            Iterator<Integer> it = RangesKt.until(0, layout.getLineCount()).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            IntIterator intIterator = (IntIterator) it;
            float lineWidth = layout.getLineWidth(intIterator.nextInt());
            while (it.hasNext()) {
                lineWidth = Math.max(lineWidth, layout.getLineWidth(intIterator.nextInt()));
            }
            return lineWidth;
        }

        /* renamed from: u */
        public final void m32591u() {
            android.text.Layout layout;
            C22302f onTextLayoutChanged = getOnTextLayoutChanged();
            if (onTextLayoutChanged == null || (layout = getLayout()) == null) {
                return;
            }
            int lineCount = layout.getLineCount();
            boolean z11 = this.f26674j || m32588r(layout);
            float fM32590t = m32590t(layout);
            float height = layout.getHeight();
            if (z11 == this.f26675k && lineCount == this.f26676l && height == this.f26677m && fM32590t == this.f26678n) {
                return;
            }
            this.f26675k = z11;
            this.f26676l = lineCount;
            this.f26677m = height;
            this.f26678n = fM32590t;
            m32589s(onTextLayoutChanged);
        }

        /* renamed from: v */
        public final void m32592v(boolean z11) {
            if (getEllipsize() != TextUtils.TruncateAt.END || !z11 || getWidth() == 0 || getHeight() == 0) {
                return;
            }
            int lineCount = getLineCount();
            for (int i11 = 0; i11 < lineCount; i11++) {
                if (getLayout().getEllipsisCount(i11) > 0) {
                    int lineStart = getLayout().getLineStart(i11) + getLayout().getEllipsisStart(i11);
                    if (lineStart >= 0 && lineStart <= getText().length()) {
                        setText(m32587q(lineStart + 1));
                        onPreDraw();
                        this.f26674j = true;
                        return;
                    }
                    String str = "Ellipsis bug fix failed. ec = " + getLayout().getEllipsisCount(i11) + ", es = " + getLayout().getEllipsisStart(i11) + ", ls = " + getLayout().getLineStart(i11) + ", tl = " + getText().length();
                    C14208h c14208h = this.f26672h;
                    if (c14208h != null) {
                        C14208h.m50248g(c14208h, str, null, new IndexOutOfBoundsException(str), null, 10, null);
                    }
                }
            }
        }

        /* renamed from: w */
        public final void m32593w() {
            android.text.Layout layout;
            C22302f onTextOverflowStateChanged = getOnTextOverflowStateChanged();
            if (onTextOverflowStateChanged == null || (layout = getLayout()) == null) {
                return;
            }
            boolean z11 = this.f26674j || m32588r(layout);
            if (Intrinsics.areEqual(Boolean.valueOf(z11), this.f26673i)) {
                return;
            }
            this.f26673i = Boolean.valueOf(z11);
            onTextOverflowStateChanged.m71180c(Boolean.valueOf(z11));
        }
    }

    /* renamed from: com.fusion.engine.atom.a$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26681a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f26682b;

        static {
            int[] iArr = new int[TextNode.Align.values().length];
            try {
                iArr[TextNode.Align.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextNode.Align.End.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextNode.Align.Justify.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextNode.Align.Center.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26681a = iArr;
            int[] iArr2 = new int[TextNode.Overflow.values().length];
            try {
                iArr2[TextNode.Overflow.Ellipsis.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TextNode.Overflow.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f26682b = iArr2;
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public a mo22295B(FusionView fusionView, TextNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        a aVar = new a(context);
        aVar.setIncludeFontPadding(false);
        C8597a c8597a = f26670d;
        c8597a.m32583Q(aVar, TextNode.Align.Start);
        c8597a.m32585S(aVar, TextNode.Overflow.Ellipsis);
        AbstractC8675s.m32849n(aVar, null, null);
        return aVar;
    }

    /* renamed from: Q */
    public final void m32583Q(TextView textView, TextNode.Align align) {
        int i11 = b.f26681a[align.ordinal()];
        int i12 = 8388611;
        if (i11 != 1) {
            if (i11 == 2) {
                i12 = 8388613;
            } else if (i11 != 3) {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i12 = 17;
            }
        }
        textView.setGravity(i12 | 16);
        if (Build.VERSION.SDK_INT >= 26) {
            textView.setJustificationMode(align != TextNode.Align.Justify ? 0 : 1);
        }
    }

    /* renamed from: R */
    public final void m32584R(TextView textView, Integer num) {
        textView.setMaxLines(num != null ? num.intValue() : Integer.MAX_VALUE);
    }

    /* renamed from: S */
    public final void m32585S(TextView textView, TextNode.Overflow overflow) {
        TextUtils.TruncateAt truncateAt;
        int i11 = b.f26682b[overflow.ordinal()];
        if (i11 == 1) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            truncateAt = null;
        }
        textView.setEllipsize(truncateAt);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public void mo32580V(a view, TextNode node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        AbstractC8675s.m32843h(view, node.m33258L(), node.m33249C(), node.m33254H());
        AbstractC8675s.m32846k(view, node.m33249C(), node.m33250D());
        AbstractC8675s.m32839d(view, node.m33251E(), node.m33252F());
        InterfaceC8816f interfaceC8816fM33248B = node.m33248B();
        if (interfaceC8816fM33248B.mo33159c()) {
            TextNode.Align align = (TextNode.Align) interfaceC8816fM33248B.getValue();
            C8597a c8597a = f26670d;
            if (align == null) {
                align = TextNode.Align.Start;
            }
            c8597a.m32583Q(view, align);
        }
        InterfaceC8816f interfaceC8816fM33257K = node.m33257K();
        if (interfaceC8816fM33257K.mo33159c()) {
            TextNode.Overflow overflow = (TextNode.Overflow) interfaceC8816fM33257K.getValue();
            C8597a c8597a2 = f26670d;
            if (overflow == null) {
                overflow = TextNode.Overflow.Ellipsis;
            }
            c8597a2.m32585S(view, overflow);
        }
        InterfaceC8816f interfaceC8816fM33253G = node.m33253G();
        if (interfaceC8816fM33253G.mo33159c()) {
            f26670d.m32584R(view, (Integer) interfaceC8816fM33253G.getValue());
        }
        view.setLogger$fusion_engine_release(fusionView.getLogger());
    }
}
