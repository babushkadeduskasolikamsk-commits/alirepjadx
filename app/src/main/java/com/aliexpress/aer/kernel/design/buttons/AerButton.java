package com.aliexpress.aer.kernel.design.buttons;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.DynamicDrawableSpan;
import android.util.AttributeSet;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.google.android.material.button.MaterialButton;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17786j;
import p404m0.AbstractC19008a;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001!\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R.\u0010,\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u00020-2\u0006\u0010.\u001a\u00020-8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "Lcom/google/android/material/button/MaterialButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "l", "()V", "k", "Landroidx/swiperefreshlayout/widget/CircularProgressDrawable;", "u", "Landroidx/swiperefreshlayout/widget/CircularProgressDrawable;", "progressDrawable", "Landroid/text/SpannableString;", MtopJSBridge.MtopJSParam.f38572V, "Landroid/text/SpannableString;", "spannableProgress", "", "w", "Ljava/lang/CharSequence;", "currentText", "Landroid/graphics/drawable/Drawable;", "x", "Landroid/graphics/drawable/Drawable;", "currentIconRes", "y", "I", "baseMinWidth", "com/aliexpress/aer/kernel/design/buttons/AerButton$c", "z", "Lcom/aliexpress/aer/kernel/design/buttons/AerButton$c;", "textWatcher", "value", "A", "Ljava/lang/Integer;", "getIconRes", "()Ljava/lang/Integer;", "setIconRes", "(Ljava/lang/Integer;)V", "iconRes", "", "isProgress", "()Z", "setProgress", "(Z)V", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AerButton extends MaterialButton {

    /* renamed from: A, reason: from kotlin metadata */
    public Integer iconRes;

    /* renamed from: u, reason: from kotlin metadata */
    public final CircularProgressDrawable progressDrawable;

    /* renamed from: v, reason: from kotlin metadata */
    public final SpannableString spannableProgress;

    /* renamed from: w, reason: from kotlin metadata */
    public CharSequence currentText;

    /* renamed from: x, reason: from kotlin metadata */
    public Drawable currentIconRes;

    /* renamed from: y, reason: from kotlin metadata */
    public int baseMinWidth;

    /* renamed from: z, reason: from kotlin metadata */
    public final C5581c textWatcher;

    /* renamed from: com.aliexpress.aer.kernel.design.buttons.AerButton$a */
    public static final class C5579a implements Drawable.Callback {
        public C5579a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable who) {
            Intrinsics.checkNotNullParameter(who, "who");
            AerButton.this.invalidate();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable who, Runnable what, long j11) {
            Intrinsics.checkNotNullParameter(who, "who");
            Intrinsics.checkNotNullParameter(what, "what");
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable who, Runnable what) {
            Intrinsics.checkNotNullParameter(who, "who");
            Intrinsics.checkNotNullParameter(what, "what");
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.buttons.AerButton$b */
    public static final class C5580b extends DynamicDrawableSpan {

        /* renamed from: a */
        public final /* synthetic */ LayerDrawable f19067a;

        public C5580b(LayerDrawable layerDrawable) {
            this.f19067a = layerDrawable;
        }

        @Override // android.text.style.DynamicDrawableSpan
        public Drawable getDrawable() {
            return this.f19067a;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.buttons.AerButton$c */
    public static final class C5581c implements TextWatcher {
        public C5581c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            AerButton.this.currentText = charSequence;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Integer getIconRes() {
        return this.iconRes;
    }

    /* renamed from: k */
    public final void m22456k() {
        setMinWidth(this.baseMinWidth);
        this.progressDrawable.stop();
        setText(this.currentText);
        setIcon(this.currentIconRes);
        setEnabled(true);
        setActivated(true);
    }

    /* renamed from: l */
    public final void m22457l() {
        setMinWidth(getWidth());
        removeTextChangedListener(this.textWatcher);
        this.progressDrawable.start();
        setText(this.spannableProgress);
        setIcon(null);
        setEnabled(false);
        setActivated(false);
        addTextChangedListener(this.textWatcher);
    }

    public final void setIconRes(@Nullable Integer num) {
        if (num != null) {
            Drawable drawableM60966b = AbstractC19008a.m60966b(getContext(), num.intValue());
            if (drawableM60966b != null) {
                setIcon(drawableM60966b);
                setIconTint(null);
            }
        }
        this.iconRes = num;
    }

    public final void setProgress(boolean z11) {
        if (z11) {
            m22457l();
        } else {
            m22456k();
        }
    }

    public /* synthetic */ AerButton(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C5581c c5581c = new C5581c();
        this.textWatcher = c5581c;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17786j.f53046a, i11, 0);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53052d, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53050c, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53054e, AbstractC22253e.m70896b(2));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53056f, AbstractC22253e.m70896b(9));
        this.baseMinWidth = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53048b, AbstractC22253e.m70896b(88));
        typedArrayObtainStyledAttributes.recycle();
        int i12 = ((int) (dimension + dimension2)) * 2;
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(context);
        circularProgressDrawable.setColorSchemeColors(color);
        circularProgressDrawable.setCenterRadius(dimension);
        circularProgressDrawable.setStrokeWidth(dimension2);
        circularProgressDrawable.setBounds(0, 0, i12, i12);
        circularProgressDrawable.setStrokeCap(Paint.Cap.ROUND);
        this.progressDrawable = circularProgressDrawable;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke((int) dimension2, color2);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, circularProgressDrawable});
        layerDrawable.setBounds(0, 0, i12, i12);
        circularProgressDrawable.setCallback(new C5579a());
        C5580b c5580b = new C5580b(layerDrawable);
        SpannableString spannableString = new SpannableString(" ");
        spannableString.setSpan(c5580b, 0, 1, 33);
        this.spannableProgress = spannableString;
        this.currentText = getText();
        addTextChangedListener(c5581c);
        this.currentIconRes = getIcon();
        setActivated(true);
    }
}
