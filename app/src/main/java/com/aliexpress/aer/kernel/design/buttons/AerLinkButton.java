package com.aliexpress.aer.kernel.design.buttons;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.DynamicDrawableSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.aliexpress.aer.kernel.design.buttons.AerLinkButton;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17786j;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001A\u0018\u0000 J2\u00020\u0001:\u0001KB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0012¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010$R\u0014\u0010(\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00108\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00103R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010F\u001a\u00020E2\u0006\u0010F\u001a\u00020E8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006L"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/buttons/AerLinkButton;", "Landroidx/appcompat/widget/AppCompatButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/swiperefreshlayout/widget/CircularProgressDrawable;", "getProgressDrawable", "()Landroidx/swiperefreshlayout/widget/CircularProgressDrawable;", "Landroid/graphics/drawable/LayerDrawable;", "getLoadingDrawable", "()Landroid/graphics/drawable/LayerDrawable;", "Landroid/graphics/drawable/Drawable;", Constants.SEND_TYPE_RES, "", "setDrawableLeft", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/view/View$OnClickListener;", "listener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "f", "()V", "c", "d", "", "J", "lastClickTime", "e", "Landroidx/swiperefreshlayout/widget/CircularProgressDrawable;", "progressDrawable", "Landroid/text/SpannableString;", "Landroid/text/SpannableString;", "spannableProgress", "g", "Ljava/lang/CharSequence;", "currentText", "h", "Landroid/graphics/drawable/Drawable;", "currentDrawableLeft", "i", "I", "baseMinWidth", "j", "circleSize", "k", "circleColor", "l", "circleBackgroundColor", "", "m", "F", "radius", "n", "strokeWidth", "com/aliexpress/aer/kernel/design/buttons/AerLinkButton$d", "o", "Lcom/aliexpress/aer/kernel/design/buttons/AerLinkButton$d;", "textWatcher", "", "isProgress", "()Z", "setProgress", "(Z)V", "p", "a", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AerLinkButton extends AppCompatButton {

    /* renamed from: d, reason: from kotlin metadata */
    public long lastClickTime;

    /* renamed from: e, reason: from kotlin metadata */
    public final CircularProgressDrawable progressDrawable;

    /* renamed from: f, reason: from kotlin metadata */
    public final SpannableString spannableProgress;

    /* renamed from: g, reason: from kotlin metadata */
    public CharSequence currentText;

    /* renamed from: h, reason: from kotlin metadata */
    public Drawable currentDrawableLeft;

    /* renamed from: i, reason: from kotlin metadata */
    public int baseMinWidth;

    /* renamed from: j, reason: from kotlin metadata */
    public int circleSize;

    /* renamed from: k, reason: from kotlin metadata */
    public final int circleColor;

    /* renamed from: l, reason: from kotlin metadata */
    public final int circleBackgroundColor;

    /* renamed from: m, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: n, reason: from kotlin metadata */
    public final float strokeWidth;

    /* renamed from: o, reason: from kotlin metadata */
    public final C5585d textWatcher;

    /* renamed from: com.aliexpress.aer.kernel.design.buttons.AerLinkButton$b */
    public static final class C5583b implements Drawable.Callback {
        public C5583b() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable who) {
            Intrinsics.checkNotNullParameter(who, "who");
            AerLinkButton.this.invalidate();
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

    /* renamed from: com.aliexpress.aer.kernel.design.buttons.AerLinkButton$c */
    public static final class C5584c extends DynamicDrawableSpan {

        /* renamed from: a */
        public final /* synthetic */ LayerDrawable f19083a;

        public C5584c(LayerDrawable layerDrawable) {
            this.f19083a = layerDrawable;
        }

        @Override // android.text.style.DynamicDrawableSpan
        public Drawable getDrawable() {
            return this.f19083a;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.buttons.AerLinkButton$d */
    public static final class C5585d implements TextWatcher {
        public C5585d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            AerLinkButton.this.currentText = charSequence;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerLinkButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: e */
    public static final void m22460e(AerLinkButton aerLinkButton, View.OnClickListener onClickListener, View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (aerLinkButton.lastClickTime + 500 <= jCurrentTimeMillis) {
            onClickListener.onClick(view);
        }
        aerLinkButton.lastClickTime = jCurrentTimeMillis;
    }

    private final LayerDrawable getLoadingDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke((int) this.strokeWidth, this.circleBackgroundColor);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, this.progressDrawable});
        int i11 = this.circleSize;
        layerDrawable.setBounds(0, 0, i11, i11);
        return layerDrawable;
    }

    private final CircularProgressDrawable getProgressDrawable() {
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getContext());
        circularProgressDrawable.setColorSchemeColors(this.circleColor);
        circularProgressDrawable.setCenterRadius(this.radius);
        circularProgressDrawable.setStrokeWidth(this.strokeWidth);
        int i11 = this.circleSize;
        circularProgressDrawable.setBounds(0, 0, i11, i11);
        return circularProgressDrawable;
    }

    private final void setDrawableLeft(Drawable res) {
        setCompoundDrawables(res, null, null, null);
    }

    /* renamed from: c */
    public final void m22461c() {
        setMinWidth(this.baseMinWidth);
        this.progressDrawable.stop();
        setText(this.currentText);
        setDrawableLeft(this.currentDrawableLeft);
        setEnabled(true);
        setActivated(true);
    }

    /* renamed from: d */
    public final void m22462d() {
        this.currentText = getText();
        this.currentDrawableLeft = getCompoundDrawables()[0];
        addTextChangedListener(this.textWatcher);
        setActivated(true);
        setTextAlignment(4);
    }

    /* renamed from: f */
    public final void m22463f() {
        setMinWidth(getWidth());
        removeTextChangedListener(this.textWatcher);
        this.progressDrawable.start();
        setText(this.spannableProgress);
        setDrawableLeft(null);
        setEnabled(false);
        setActivated(false);
        addTextChangedListener(this.textWatcher);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable final View.OnClickListener listener) {
        if (listener != null) {
            super.setOnClickListener(new View.OnClickListener() { // from class: nj.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AerLinkButton.m22460e(this.f57083a, listener, view);
                }
            });
        } else {
            super.setOnClickListener(null);
        }
    }

    public final void setProgress(boolean z11) {
        if (z11) {
            m22463f();
        } else {
            m22461c();
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        SpannableString spannableString;
        if (text == null || text.length() <= 0) {
            spannableString = null;
        } else {
            spannableString = new SpannableString(text);
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        }
        super.setText(spannableString, type);
    }

    public /* synthetic */ AerLinkButton(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerLinkButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.textWatcher = new C5585d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17786j.f53092x, i11, 0);
        this.circleColor = typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53016A, -1);
        this.circleBackgroundColor = typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53096z, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53018B, AbstractC22253e.m70896b(2));
        this.radius = dimension;
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53020C, AbstractC22253e.m70896b(9));
        this.strokeWidth = dimension2;
        this.baseMinWidth = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53094y, AbstractC22253e.m70896b(24));
        typedArrayObtainStyledAttributes.recycle();
        this.circleSize = ((int) (dimension + dimension2)) * 2;
        CircularProgressDrawable progressDrawable = getProgressDrawable();
        this.progressDrawable = progressDrawable;
        LayerDrawable loadingDrawable = getLoadingDrawable();
        progressDrawable.setCallback(new C5583b());
        C5584c c5584c = new C5584c(loadingDrawable);
        SpannableString spannableString = new SpannableString(" ");
        spannableString.setSpan(c5584c, 0, 1, 33);
        this.spannableProgress = spannableString;
        m22462d();
    }
}
