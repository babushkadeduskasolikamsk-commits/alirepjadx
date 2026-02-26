package com.aliexpress.aer.delivery.address.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.delivery.address.widget.LimePseudoInput;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p404m0.AbstractC19008a;
import p624ti.AbstractC21876c;
import p624ti.AbstractC21880g;
import vi.C22513c;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u000e\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001KB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0017J,\u0010\"\u001a\u00020\n*\u00020\u00012\u0017\u0010!\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0002\b H\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\n*\u00020\u001f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\n*\u00020\u001f2\u0012\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020$0(\"\u00020$H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010:\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010.R\u0016\u0010<\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010.R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00105R(\u0010D\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010G\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR(\u0010J\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010A\"\u0004\bI\u0010C¨\u0006L"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/widget/LimePseudoInput;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "height", "", "setInputGroupHeight", "(I)V", "K", "(Landroid/content/Context;)V", "getBaseline", "()I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "P", "Q", "()V", "J", "O", "G", "L", "H", "M", "Lkotlin/Function1;", "Landroidx/constraintlayout/widget/a;", "Lkotlin/ExtensionFunctionType;", "block", "E", "(Landroidx/constraintlayout/widget/ConstraintLayout;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "view", "C", "(Landroidx/constraintlayout/widget/a;Landroid/view/View;)V", "", "views", "D", "(Landroidx/constraintlayout/widget/a;[Landroid/view/View;)V", "", "dp", "F", "(F)I", "Lvi/c;", "x", "Lvi/c;", "binding", "y", "I", "leadingIconRes", "z", "trailingIconRes", "A", "hintTextSize", "B", "textSize", "inputGroupMinHeightPx", "", "value", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "text", "getHint", "setHint", "hint", "getError", "setError", "error", "a", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLimePseudoInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimePseudoInput.kt\ncom/aliexpress/aer/delivery/address/widget/LimePseudoInput\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,284:1\n13472#2,2:285\n*S KotlinDebug\n*F\n+ 1 LimePseudoInput.kt\ncom/aliexpress/aer/delivery/address/widget/LimePseudoInput\n*L\n272#1:285,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LimePseudoInput extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public float hintTextSize;

    /* renamed from: B, reason: from kotlin metadata */
    public float textSize;

    /* renamed from: C, reason: from kotlin metadata */
    public int inputGroupMinHeightPx;

    /* renamed from: x, reason: from kotlin metadata */
    public C22513c binding;

    /* renamed from: y, reason: from kotlin metadata */
    public int leadingIconRes;

    /* renamed from: z, reason: from kotlin metadata */
    public int trailingIconRes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LimePseudoInput(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.leadingIconRes = -1;
        this.trailingIconRes = -1;
        m22115K(context);
        m22127P(context, attributeSet);
    }

    /* renamed from: I */
    public static final Unit m22114I(LimePseudoInput limePseudoInput, C22513c c22513c, C1496a constraints) {
        Intrinsics.checkNotNullParameter(constraints, "$this$constraints");
        limePseudoInput.m22118D(constraints, c22513c.f66876d, c22513c.f66877e);
        constraints.m6448m(c22513c.f66876d.getId(), 3, 0, 3, 0);
        constraints.m6448m(c22513c.f66876d.getId(), 4, 0, 4, 0);
        return Unit.INSTANCE;
    }

    /* renamed from: K */
    private final void m22115K(Context context) {
        C22513c c22513cM71832b = C22513c.m71832b(LayoutInflater.from(context), this);
        this.binding = c22513cM71832b;
        C22513c c22513c = null;
        if (c22513cM71832b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513cM71832b = null;
        }
        this.textSize = c22513cM71832b.f66877e.getTextSize();
        C22513c c22513c2 = this.binding;
        if (c22513c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c2 = null;
        }
        this.hintTextSize = c22513c2.f66876d.getTextSize();
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c = c22513c3;
        }
        c22513c.f66875c.setBackground(AbstractC19008a.m60966b(context, AbstractC21876c.f64974f));
    }

    /* renamed from: N */
    public static final Unit m22116N(LimePseudoInput limePseudoInput, C22513c c22513c, C1496a constraints) {
        Intrinsics.checkNotNullParameter(constraints, "$this$constraints");
        limePseudoInput.m22118D(constraints, c22513c.f66876d, c22513c.f66877e);
        constraints.m6454s(0, 3, 0, 4, new int[]{c22513c.f66876d.getId(), c22513c.f66877e.getId()}, null, 2);
        constraints.m6448m(c22513c.f66876d.getId(), 3, 0, 3, limePseudoInput.m22120F(8.0f));
        constraints.m6448m(c22513c.f66876d.getId(), 4, c22513c.f66877e.getId(), 3, limePseudoInput.m22120F(2.0f));
        constraints.m6448m(c22513c.f66877e.getId(), 4, 0, 4, limePseudoInput.m22120F(8.0f));
        return Unit.INSTANCE;
    }

    private final void setInputGroupHeight(int height) {
        C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        ViewGroup.LayoutParams layoutParams = c22513c.f66875c.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) layoutParams;
        ((ViewGroup.MarginLayoutParams) c1493b).height = height;
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c3;
        }
        c22513c2.f66875c.setLayoutParams(c1493b);
    }

    /* renamed from: C */
    public final void m22117C(C1496a c1496a, View view) {
        c1496a.m6443h(view.getId(), 3);
        c1496a.m6443h(view.getId(), 4);
    }

    /* renamed from: D */
    public final void m22118D(C1496a c1496a, View... viewArr) {
        for (View view : viewArr) {
            m22117C(c1496a, view);
        }
    }

    /* renamed from: E */
    public final void m22119E(ConstraintLayout constraintLayout, Function1 function1) {
        C1496a c1496a = new C1496a();
        c1496a.m6445j(constraintLayout);
        function1.invoke(c1496a);
        c1496a.m6439d(constraintLayout);
    }

    /* renamed from: F */
    public final int m22120F(float dp2) {
        return (int) TypedValue.applyDimension(1, dp2, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: G */
    public final void m22121G() {
        C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66878f.setVisibility(this.leadingIconRes != -1 ? 0 : 8);
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c3 = null;
        }
        c22513c3.f66879g.setVisibility(0);
        C22513c c22513c4 = this.binding;
        if (c22513c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c4 = null;
        }
        c22513c4.f66879g.setImageResource(AbstractC21876c.f64970b);
        m22122H();
        C22513c c22513c5 = this.binding;
        if (c22513c5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c5 = null;
        }
        c22513c5.f66875c.setBackground(AbstractC19008a.m60966b(getContext(), AbstractC21876c.f64973e));
        C22513c c22513c6 = this.binding;
        if (c22513c6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c6;
        }
        c22513c2.f66874b.setVisibility(0);
    }

    /* renamed from: H */
    public final void m22122H() {
        final C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66877e.setVisibility(8);
        c22513c.f66876d.setTextSize(0, this.textSize);
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c3;
        }
        ConstraintLayout inputGroup = c22513c2.f66875c;
        Intrinsics.checkNotNullExpressionValue(inputGroup, "inputGroup");
        m22119E(inputGroup, new Function1() { // from class: aj.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LimePseudoInput.m22114I(this.f594a, c22513c, (C1496a) obj);
            }
        });
    }

    /* renamed from: J */
    public final void m22123J() {
        C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66878f.setVisibility(this.leadingIconRes != -1 ? 0 : 8);
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c3 = null;
        }
        c22513c3.f66879g.setVisibility(8);
        m22122H();
        C22513c c22513c4 = this.binding;
        if (c22513c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c4 = null;
        }
        c22513c4.f66875c.setBackground(AbstractC19008a.m60966b(getContext(), AbstractC21876c.f64974f));
        C22513c c22513c5 = this.binding;
        if (c22513c5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c5;
        }
        c22513c2.f66874b.setVisibility(8);
    }

    /* renamed from: L */
    public final void m22124L() {
        C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66878f.setVisibility(8);
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c3 = null;
        }
        c22513c3.f66879g.setVisibility(0);
        C22513c c22513c4 = this.binding;
        if (c22513c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c4 = null;
        }
        c22513c4.f66879g.setImageResource(AbstractC21876c.f64969a);
        m22125M();
        C22513c c22513c5 = this.binding;
        if (c22513c5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c5 = null;
        }
        c22513c5.f66875c.setBackground(AbstractC19008a.m60966b(getContext(), AbstractC21876c.f64973e));
        C22513c c22513c6 = this.binding;
        if (c22513c6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c6;
        }
        c22513c2.f66874b.setVisibility(0);
    }

    /* renamed from: M */
    public final void m22125M() {
        final C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66877e.setVisibility(0);
        c22513c.f66876d.setTextSize(0, this.hintTextSize);
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c3;
        }
        ConstraintLayout inputGroup = c22513c2.f66875c;
        Intrinsics.checkNotNullExpressionValue(inputGroup, "inputGroup");
        m22119E(inputGroup, new Function1() { // from class: aj.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LimePseudoInput.m22116N(this.f596a, c22513c, (C1496a) obj);
            }
        });
        c22513c.f66875c.requestLayout();
    }

    /* renamed from: O */
    public final void m22126O() {
        C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66878f.setVisibility(8);
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c3 = null;
        }
        c22513c3.f66879g.setVisibility(this.trailingIconRes != -1 ? 0 : 8);
        C22513c c22513c4 = this.binding;
        if (c22513c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c4 = null;
        }
        c22513c4.f66879g.setImageResource(this.trailingIconRes);
        m22125M();
        C22513c c22513c5 = this.binding;
        if (c22513c5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c5 = null;
        }
        c22513c5.f66875c.setBackground(AbstractC19008a.m60966b(getContext(), AbstractC21876c.f64974f));
        C22513c c22513c6 = this.binding;
        if (c22513c6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c6;
        }
        c22513c2.f66874b.setVisibility(8);
    }

    /* renamed from: P */
    public final void m22127P(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, AbstractC21880g.f65041a, 0, 0);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC21880g.f65043c, -1);
            this.leadingIconRes = resourceId;
            C22513c c22513c = null;
            if (resourceId != -1) {
                C22513c c22513c2 = this.binding;
                if (c22513c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    c22513c2 = null;
                }
                c22513c2.f66878f.setImageResource(this.leadingIconRes);
                C22513c c22513c3 = this.binding;
                if (c22513c3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    c22513c3 = null;
                }
                c22513c3.f66878f.setVisibility(0);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(AbstractC21880g.f65045e, -1);
            this.trailingIconRes = resourceId2;
            if (resourceId2 != -1) {
                C22513c c22513c4 = this.binding;
                if (c22513c4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    c22513c4 = null;
                }
                c22513c4.f66879g.setImageResource(this.trailingIconRes);
                C22513c c22513c5 = this.binding;
                if (c22513c5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    c22513c5 = null;
                }
                c22513c5.f66879g.setVisibility(0);
            }
            C22513c c22513c6 = this.binding;
            if (c22513c6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                c22513c = c22513c6;
            }
            TextView textView = c22513c.f66876d;
            String string = typedArrayObtainStyledAttributes.getString(AbstractC21880g.f65042b);
            if (string == null) {
                string = "";
            }
            textView.setText(string);
            String string2 = typedArrayObtainStyledAttributes.getString(AbstractC21880g.f65044d);
            setText(string2 != null ? string2 : "");
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: Q */
    public final void m22128Q() {
        C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        CharSequence text = c22513c.f66874b.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        boolean z11 = text.length() == 0;
        C22513c c22513c3 = this.binding;
        if (c22513c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c3;
        }
        CharSequence text2 = c22513c2.f66877e.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        if (text2.length() == 0) {
            if (z11) {
                m22123J();
                return;
            } else {
                m22121G();
                return;
            }
        }
        if (z11) {
            m22126O();
        } else {
            m22124L();
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        C22513c c22513c = this.binding;
        C22513c c22513c2 = null;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        if (c22513c.f66877e.getVisibility() == 8) {
            C22513c c22513c3 = this.binding;
            if (c22513c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                c22513c2 = c22513c3;
            }
            return c22513c2.f66876d.getBaseline();
        }
        C22513c c22513c4 = this.binding;
        if (c22513c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c2 = c22513c4;
        }
        return c22513c2.f66877e.getBaseline();
    }

    @Nullable
    public final CharSequence getError() {
        C22513c c22513c = this.binding;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        return c22513c.f66874b.getText();
    }

    @Nullable
    public final CharSequence getHint() {
        C22513c c22513c = this.binding;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        return c22513c.f66876d.getText();
    }

    @Nullable
    public final CharSequence getText() {
        C22513c c22513c = this.binding;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        return c22513c.f66877e.getText();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        C22513c c22513c = null;
        if (this.inputGroupMinHeightPx == 0) {
            CharSequence text = getText();
            CharSequence error = getError();
            C22513c c22513c2 = this.binding;
            if (c22513c2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c22513c2 = null;
            }
            c22513c2.f66877e.setText((CharSequence) null);
            C22513c c22513c3 = this.binding;
            if (c22513c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c22513c3 = null;
            }
            c22513c3.f66874b.setText((CharSequence) null);
            m22124L();
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            C22513c c22513c4 = this.binding;
            if (c22513c4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c22513c4 = null;
            }
            this.inputGroupMinHeightPx = c22513c4.f66875c.getMeasuredHeight();
            setText(text);
            setError(error);
        }
        setInputGroupHeight(-2);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        C22513c c22513c5 = this.binding;
        if (c22513c5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22513c = c22513c5;
        }
        int measuredHeight = c22513c.f66875c.getMeasuredHeight();
        int i11 = this.inputGroupMinHeightPx;
        if (measuredHeight < i11) {
            setInputGroupHeight(i11);
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setError(@Nullable CharSequence charSequence) {
        C22513c c22513c = this.binding;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66874b.setText(charSequence);
        m22128Q();
    }

    public final void setHint(@Nullable CharSequence charSequence) {
        C22513c c22513c = this.binding;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66876d.setText(charSequence);
        m22128Q();
    }

    public final void setText(@Nullable CharSequence charSequence) {
        C22513c c22513c = this.binding;
        if (c22513c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22513c = null;
        }
        c22513c.f66877e.setText(charSequence);
        m22128Q();
    }
}
