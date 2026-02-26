package com.aliexpress.aer.kernel.design.constructor.product;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.google.android.flexbox.FlexboxLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17785i;
import p365kj.AbstractC17786j;
import p557rj.C20825a;
import p649uj.AbstractC22254f;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR$\u0010#\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8F@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR$\u0010(\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/AerPriceView;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "previousCurrency", "newCurrency", "", "B", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "Lrj/a;", "q", "Lrj/a;", "getBinding", "()Lrj/a;", "binding", "value", "r", "Ljava/lang/CharSequence;", "getCurrency", "()Ljava/lang/CharSequence;", "setCurrency", "(Ljava/lang/CharSequence;)V", "currency", "getPrice", "setPrice", "price", "getPriceWithoutDiscount", "setPriceWithoutDiscount", "priceWithoutDiscount", "getPriceWithoutDiscountVisibility", "()I", "setPriceWithoutDiscountVisibility", "(I)V", "priceWithoutDiscountVisibility", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerPriceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerPriceView.kt\ncom/aliexpress/aer/kernel/design/constructor/product/AerPriceView\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,86:1\n52#2,9:87\n*S KotlinDebug\n*F\n+ 1 AerPriceView.kt\ncom/aliexpress/aer/kernel/design/constructor/product/AerPriceView\n*L\n30#1:87,9\n*E\n"})
/* loaded from: classes4.dex */
public final class AerPriceView extends FlexboxLayout {

    /* renamed from: q, reason: from kotlin metadata */
    public final C20825a binding;

    /* renamed from: r, reason: from kotlin metadata */
    public CharSequence currency;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: B */
    public final void m22473B(CharSequence previousCurrency, CharSequence newCurrency) {
        this.binding.f61604b.setText(newCurrency);
        CharSequence text = this.binding.f61606d.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this.binding.f61606d.setText(((Object) StringsKt.removeSuffix(text, previousCurrency)) + " " + ((Object) newCurrency));
    }

    @NotNull
    public final C20825a getBinding() {
        return this.binding;
    }

    @NotNull
    public final CharSequence getCurrency() {
        return this.currency;
    }

    @NotNull
    public final CharSequence getPrice() {
        CharSequence text = this.binding.f61605c.getText();
        return text == null ? "" : text;
    }

    @NotNull
    public final CharSequence getPriceWithoutDiscount() {
        CharSequence text = this.binding.f61606d.getText();
        return text == null ? "" : text;
    }

    public final int getPriceWithoutDiscountVisibility() {
        return this.binding.f61606d.getVisibility();
    }

    public final void setCurrency(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        m22473B(this.currency, value);
        this.currency = value;
    }

    public final void setPrice(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.binding.f61605c.setText(value);
    }

    @SuppressLint({"SetTextI18n"})
    public final void setPriceWithoutDiscount(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i11 = StringsKt.isBlank(value) ? 8 : 0;
        this.binding.f61606d.setText(((Object) value) + " " + ((Object) this.currency));
        setPriceWithoutDiscountVisibility(i11);
    }

    public final void setPriceWithoutDiscountVisibility(int i11) {
        this.binding.f61606d.setVisibility(i11);
    }

    public /* synthetic */ AerPriceView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C20825a c20825aM66685c = C20825a.m66685c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c20825aM66685c, "inflate(...)");
        this.binding = c20825aM66685c;
        setFlexDirection(0);
        setFlexWrap(1);
        TextView priceWithoutDiscountText = c20825aM66685c.f61606d;
        Intrinsics.checkNotNullExpressionValue(priceWithoutDiscountText, "priceWithoutDiscountText");
        AbstractC22254f.m70900a(priceWithoutDiscountText);
        int[] AerPriceView = AbstractC17786j.f53022D;
        Intrinsics.checkNotNullExpressionValue(AerPriceView, "AerPriceView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AerPriceView, 0, 0);
        TextViewCompat.m7799q(c20825aM66685c.f61604b, typedArrayObtainStyledAttributes.getResourceId(AbstractC17786j.f53024E, AbstractC17785i.f53009j));
        TextViewCompat.m7799q(c20825aM66685c.f61605c, typedArrayObtainStyledAttributes.getResourceId(AbstractC17786j.f53025F, AbstractC17785i.f53009j));
        typedArrayObtainStyledAttributes.recycle();
        this.currency = "";
    }
}
