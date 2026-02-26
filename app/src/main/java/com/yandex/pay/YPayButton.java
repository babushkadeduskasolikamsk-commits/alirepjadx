package com.yandex.pay;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import com.yandex.pay.button.AbstractC13450e;
import com.yandex.pay.button.C13446a;
import com.yandex.pay.core.utils.annotation.PublicApi;
import com.yandex.pay.wigets.button.C13790a;
import com.yandex.pay.wigets.button.YPayButtonState;
import e90.AbstractC14194a;
import e90.C14196c;
import i80.C15330b;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z80.AbstractC23369b;
import z80.AbstractC23374g;

@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u00014B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020 H\u0014¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020 2\u0006\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0007H\u0014¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108R*\u0010&\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010(R*\u0010D\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010J\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010P\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020R0Q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, m57991d2 = {"Lcom/yandex/pay/YPayButton;", "Landroid/widget/FrameLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/yandex/pay/wigets/button/YPayButtonState;", "", "isCardPaymentEnabled", "Le90/a;", "b", "(Lcom/yandex/pay/wigets/button/YPayButtonState;Z)Ljava/lang/String;", "isSplitPaymentEnabled", "h", "(Lcom/yandex/pay/wigets/button/YPayButtonState;Z)Z", "Lcom/yandex/pay/YPayButtonType;", "c", "(Landroid/util/AttributeSet;)Lcom/yandex/pay/YPayButtonType;", "Lcom/yandex/pay/YPayButtonColorScheme;", "d", "(Landroid/util/AttributeSet;)Lcom/yandex/pay/YPayButtonColorScheme;", "", "e", "(Landroid/util/AttributeSet;)F", "f", "(Landroid/util/AttributeSet;)Z", "state", "", "i", "(Lcom/yandex/pay/wigets/button/YPayButtonState;)V", "Le90/c;", "g", "(Lcom/yandex/pay/wigets/button/YPayButtonState;)Le90/c;", "buttonType", "setConfigurator", "(Lcom/yandex/pay/YPayButtonType;)V", "onAttachedToWindow", "()V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Li80/b;", "a", "Li80/b;", "binding", "Lcom/yandex/pay/wigets/button/YPayButton;", "Lcom/yandex/pay/wigets/button/YPayButton;", "button", "value", "Lcom/yandex/pay/YPayButtonType;", "getButtonType", "()Lcom/yandex/pay/YPayButtonType;", "setButtonType", "Lcom/yandex/pay/YPayButtonColorScheme;", "getColorScheme", "()Lcom/yandex/pay/YPayButtonColorScheme;", "setColorScheme", "(Lcom/yandex/pay/YPayButtonColorScheme;)V", "colorScheme", "F", "getCornerRadius", "()F", "setCornerRadius", "(F)V", "cornerRadius", "Z", "getHasOutlineBorder", "()Z", "setHasOutlineBorder", "(Z)V", "hasOutlineBorder", "", "Lcom/yandex/pay/PaymentMethodType;", "getSelectedPaymentMethods", "()Ljava/util/List;", "selectedPaymentMethods", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nYPayButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPayButton.kt\ncom/yandex/pay/YPayButton\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,261:1\n326#2,4:262\n*S KotlinDebug\n*F\n+ 1 YPayButton.kt\ncom/yandex/pay/YPayButton\n*L\n248#1:262,4\n*E\n"})
/* loaded from: classes4.dex */
public final class YPayButton extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C15330b binding;

    /* renamed from: b, reason: from kotlin metadata */
    public final com.yandex.pay.wigets.button.YPayButton button;

    /* renamed from: c, reason: from kotlin metadata */
    public YPayButtonType buttonType;

    /* renamed from: d, reason: from kotlin metadata */
    public YPayButtonColorScheme colorScheme;

    /* renamed from: e, reason: from kotlin metadata */
    public float cornerRadius;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean hasOutlineBorder;

    /* renamed from: com.yandex.pay.YPayButton$b */
    public /* synthetic */ class C13435b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40134a;

        static {
            int[] iArr = new int[YPayButtonType.values().length];
            try {
                iArr[YPayButtonType.PAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[YPayButtonType.CHECKOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40134a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public YPayButton(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C15330b c15330bM53324b = C15330b.m53324b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c15330bM53324b, "inflate(...)");
        this.binding = c15330bM53324b;
        com.yandex.pay.wigets.button.YPayButton ypayButton = c15330bM53324b.f45349b;
        Intrinsics.checkNotNullExpressionValue(ypayButton, "ypayButton");
        this.button = ypayButton;
        this.buttonType = m47893c(attributeSet);
        this.colorScheme = m47894d(attributeSet);
        this.cornerRadius = m47895e(attributeSet);
        this.hasOutlineBorder = m47896f(attributeSet);
    }

    private final List<PaymentMethodType> getSelectedPaymentMethods() {
        return CollectionsKt.listOf((Object[]) new PaymentMethodType[]{PaymentMethodType.CARD, PaymentMethodType.SPLIT});
    }

    private final void setConfigurator(YPayButtonType buttonType) {
        C13790a c13790a;
        com.yandex.pay.wigets.button.YPayButton yPayButton = this.button;
        int i11 = C13435b.f40134a[buttonType.ordinal()];
        if (i11 == 1) {
            c13790a = new C13790a(this.button.getBinding());
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            c13790a = new C13446a(this.button.getBinding());
        }
        yPayButton.setConfigurator(c13790a);
    }

    /* renamed from: b */
    public final String m47892b(YPayButtonState yPayButtonState, boolean z11) {
        String strM50211a = yPayButtonState.m49022e().m50211a();
        if (strM50211a == null || Intrinsics.areEqual(strM50211a, "0") || !z11) {
            return null;
        }
        return AbstractC14194a.m50206a(strM50211a + "%");
    }

    /* renamed from: c */
    public final YPayButtonType m47893c(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC13775l.f41069a, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC13775l.f41070b, 0);
            typedArrayObtainStyledAttributes.recycle();
            YPayButtonType yPayButtonType = (YPayButtonType) CollectionsKt.getOrNull(YPayButtonType.getEntries(), i11);
            if (yPayButtonType != null) {
                setConfigurator(yPayButtonType);
                return yPayButtonType;
            }
            throw new IllegalStateException("Unsupported button type: " + i11);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: d */
    public final YPayButtonColorScheme m47894d(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC13775l.f41069a, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC13775l.f41071c, 0);
            typedArrayObtainStyledAttributes.recycle();
            YPayButtonColorScheme yPayButtonColorScheme = (YPayButtonColorScheme) CollectionsKt.getOrNull(YPayButtonColorScheme.getEntries(), i11);
            if (yPayButtonColorScheme != null) {
                this.button.setButtonColorScheme(AbstractC13450e.m47962a(yPayButtonColorScheme));
                return yPayButtonColorScheme;
            }
            throw new IllegalStateException("Unsupported color scheme: " + i11);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: e */
    public final float m47895e(AttributeSet attrs) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC23374g.f69634a, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC23374g.f69636c, getResources().getDimension(AbstractC23369b.f69590a));
            typedArrayObtainStyledAttributes.recycle();
            this.button.setCornerRadius(dimension);
            return dimension;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: f */
    public final boolean m47896f(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC23374g.f69634a, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC23374g.f69637d, true);
            typedArrayObtainStyledAttributes.recycle();
            this.button.setHasOutlineBorder(z11);
            return z11;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: g */
    public final C14196c m47897g(YPayButtonState state) {
        return new C14196c(m47892b(state, getSelectedPaymentMethods().contains(PaymentMethodType.CARD)), m47898h(state, getSelectedPaymentMethods().contains(PaymentMethodType.SPLIT)), null);
    }

    @NotNull
    public final YPayButtonType getButtonType() {
        return this.buttonType;
    }

    @NotNull
    public final YPayButtonColorScheme getColorScheme() {
        return this.colorScheme;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final boolean getHasOutlineBorder() {
        return this.hasOutlineBorder;
    }

    /* renamed from: h */
    public final boolean m47898h(YPayButtonState yPayButtonState, boolean z11) {
        return yPayButtonState.m49022e().m50212b() & z11;
    }

    /* renamed from: i */
    public final void m47899i(YPayButtonState state) {
        this.button.m49014j(m47897g(state));
        this.button.m49010f(state.m49020c());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        com.yandex.pay.wigets.button.YPayButton yPayButton = this.button;
        ViewGroup.LayoutParams layoutParams = yPayButton.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = widthMeasureSpec;
        layoutParams.height = heightMeasureSpec;
        yPayButton.setLayoutParams(layoutParams);
        super.onMeasure(this.button.getMeasuredWidth(), this.button.getMeasuredHeight());
    }

    public final void setButtonType(@NotNull YPayButtonType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.buttonType = value;
        setConfigurator(value);
    }

    public final void setColorScheme(@NotNull YPayButtonColorScheme value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.colorScheme != value) {
            this.colorScheme = value;
            this.button.setButtonColorScheme(AbstractC13450e.m47962a(value));
        }
    }

    public final void setCornerRadius(float f11) {
        this.cornerRadius = f11;
        this.button.setCornerRadius(f11);
    }

    public final void setHasOutlineBorder(boolean z11) {
        if (this.hasOutlineBorder != z11) {
            this.hasOutlineBorder = z11;
            this.button.setHasOutlineBorder(z11);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l11) {
        throw new IllegalStateException("Use setOnClickListener(YPayButton.OnClickListener) override for setting the listener");
    }
}
