package com.aliexpress.aer.kernel.design.filters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17778b;
import p365kj.AbstractC17779c;
import p365kj.AbstractC17780d;
import p365kj.AbstractC17785i;
import p365kj.AbstractC17786j;
import p557rj.C20828d;
import p649uj.AbstractC22253e;
import p649uj.AbstractC22255g;
import p677vj.C22516c;

@Metadata(m57990d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001NB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u0010\u001bR\u0018\u00102\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00101R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00103R\u0016\u00106\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u00107R\u0016\u0010:\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00109R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00109R\u0016\u0010<\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00109R\u0016\u0010=\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00109R\u0016\u0010>\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u00109R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010@R\u0011\u0010E\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0011\u0010G\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0011\u0010K\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0011\u0010M\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bL\u0010J¨\u0006O"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/filters/FilterButton;", "Landroid/widget/FrameLayout;", "Landroid/widget/Checkable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "h", "(Landroid/util/AttributeSet;II)V", "", "checked", "Landroid/graphics/drawable/Drawable;", "b", "(Z)Landroid/graphics/drawable/Drawable;", "", "cornerRadiusPx", "strokeColor", "strokeWidthPx", "a", "(FIF)Landroid/graphics/drawable/Drawable;", "j", "()V", "g", "e", "d", "i", "c", "f", "Lvj/c;", "getFilterData", "()Lvj/c;", "data", "setFilterData", "(Lvj/c;)V", "", "color", "setCheckedBorderColor", "(Ljava/lang/String;)V", "setChecked", "(Z)V", "isChecked", "()Z", "toggle", "Lvj/c;", "filterData", "Z", "Lcom/aliexpress/aer/kernel/design/filters/FilterButton$Style;", "Lcom/aliexpress/aer/kernel/design/filters/FilterButton$Style;", "style", "Ljava/lang/Integer;", "checkedBorderColor", "I", "iconsSize", "sideMargin", "middleMargin", "progressSize", "textAppearance", "Lrj/d;", "Lrj/d;", "binding", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getLeftImageView", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "leftImageView", "getRightImageView", "rightImageView", "Landroid/widget/TextView;", "getMainTextView", "()Landroid/widget/TextView;", "mainTextView", "getCounterTextView", "counterTextView", "Style", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class FilterButton extends FrameLayout implements Checkable {

    /* renamed from: a, reason: from kotlin metadata */
    public C22516c filterData;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean checked;

    /* renamed from: c, reason: from kotlin metadata */
    public Style style;

    /* renamed from: d, reason: from kotlin metadata */
    public Integer checkedBorderColor;

    /* renamed from: e, reason: from kotlin metadata */
    public int iconsSize;

    /* renamed from: f, reason: from kotlin metadata */
    public int sideMargin;

    /* renamed from: g, reason: from kotlin metadata */
    public int middleMargin;

    /* renamed from: h, reason: from kotlin metadata */
    public int progressSize;

    /* renamed from: i, reason: from kotlin metadata */
    public int textAppearance;

    /* renamed from: j, reason: from kotlin metadata */
    public final C20828d binding;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/filters/FilterButton$Style;", "", "<init>", "(Ljava/lang/String;I)V", "XS", "S", "M", "L", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;

        /* renamed from: XS */
        public static final Style f19167XS = new Style("XS", 0);

        /* renamed from: S */
        public static final Style f19166S = new Style("S", 1);

        /* renamed from: M */
        public static final Style f19165M = new Style("M", 2);

        /* renamed from: L */
        public static final Style f19164L = new Style("L", 3);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{f19167XS, f19166S, f19165M, f19164L};
        }

        static {
            Style[] styleArr$values = $values();
            $VALUES = styleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr$values);
        }

        private Style(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.filters.FilterButton$a */
    public /* synthetic */ class C5599a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19168a;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.f19167XS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.f19166S.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.f19165M.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Style.f19164L.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f19168a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: a */
    public final Drawable m22513a(float cornerRadiusPx, int strokeColor, float strokeWidthPx) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ColorStateList.valueOf(ContextCompat.m6900d(getContext(), AbstractC17779c.f52789a)));
        gradientDrawable.setCornerRadius(cornerRadiusPx);
        gradientDrawable.setStroke(MathKt.roundToInt(strokeWidthPx), strokeColor);
        return gradientDrawable;
    }

    /* renamed from: b */
    public final Drawable m22514b(boolean checked) throws Resources.NotFoundException {
        float dimension;
        int iM6900d;
        Style style = this.style;
        if (style == null) {
            Intrinsics.throwUninitializedPropertyAccessException("style");
            style = null;
        }
        int i11 = C5599a.f19168a[style.ordinal()];
        if (i11 == 1) {
            dimension = getResources().getDimension(AbstractC17780d.f52807h);
        } else if (i11 == 2) {
            dimension = getResources().getDimension(AbstractC17780d.f52806g);
        } else if (i11 == 3) {
            dimension = getResources().getDimension(AbstractC17780d.f52805f);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            dimension = getResources().getDimension(AbstractC17780d.f52804e);
        }
        if (checked) {
            Integer num = this.checkedBorderColor;
            iM6900d = num != null ? num.intValue() : ContextCompat.m6900d(getContext(), AbstractC17779c.f52791c);
        } else {
            iM6900d = ContextCompat.m6900d(getContext(), AbstractC17779c.f52790b);
        }
        return m22513a(dimension, iM6900d, checked ? getResources().getDimension(AbstractC17780d.f52803d) : getResources().getDimension(AbstractC17780d.f52802c));
    }

    /* renamed from: c */
    public final void m22515c() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC22253e.m70898d(this.iconsSize));
        layoutParams.setMarginEnd(AbstractC22253e.m70898d(this.sideMargin));
        layoutParams.gravity = 16;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, AbstractC22253e.m70898d(this.iconsSize));
        layoutParams2.setMarginStart(AbstractC22253e.m70898d(this.sideMargin));
        layoutParams2.gravity = 16;
        this.binding.f61621d.setLayoutParams(layoutParams);
        this.binding.f61624g.setLayoutParams(layoutParams2);
    }

    /* renamed from: d */
    public final void m22516d() {
        this.iconsSize = 24;
        this.sideMargin = 8;
        this.middleMargin = 12;
        this.progressSize = 28;
        this.textAppearance = AbstractC17785i.f53004e;
    }

    /* renamed from: e */
    public final void m22517e() {
        this.iconsSize = 20;
        this.sideMargin = 4;
        this.middleMargin = 8;
        this.progressSize = 20;
        this.textAppearance = AbstractC17785i.f53004e;
    }

    /* renamed from: f */
    public final void m22518f() {
        ProgressBar progressBar = this.binding.f61623f;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(AbstractC22253e.m70898d(this.progressSize), AbstractC22253e.m70898d(this.progressSize));
        layoutParams.gravity = 17;
        progressBar.setLayoutParams(layoutParams);
    }

    /* renamed from: g */
    public final void m22519g() {
        this.iconsSize = 16;
        this.sideMargin = 4;
        this.middleMargin = 8;
        this.progressSize = 16;
        this.textAppearance = AbstractC17785i.f53005f;
    }

    @NotNull
    public final TextView getCounterTextView() {
        TextView counterText = this.binding.f61620c;
        Intrinsics.checkNotNullExpressionValue(counterText, "counterText");
        return counterText;
    }

    @Nullable
    public final C22516c getFilterData() {
        return this.filterData;
    }

    @NotNull
    public final RemoteImageView getLeftImageView() {
        RemoteImageView leftImage = this.binding.f61621d;
        Intrinsics.checkNotNullExpressionValue(leftImage, "leftImage");
        return leftImage;
    }

    @NotNull
    public final TextView getMainTextView() {
        TextView mainText = this.binding.f61622e;
        Intrinsics.checkNotNullExpressionValue(mainText, "mainText");
        return mainText;
    }

    @NotNull
    public final RemoteImageView getRightImageView() {
        RemoteImageView rightImage = this.binding.f61624g;
        Intrinsics.checkNotNullExpressionValue(rightImage, "rightImage");
        return rightImage;
    }

    /* renamed from: h */
    public final void m22520h(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC17786j.f53069l0, defStyleAttr, defStyleRes);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(AbstractC17786j.f53071m0, 0);
            this.style = Style.values()[integer];
            int i11 = C5599a.f19168a[Style.values()[integer].ordinal()];
            if (i11 == 1) {
                m22522j();
            } else if (i11 == 2) {
                m22519g();
            } else if (i11 == 3) {
                m22517e();
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                m22516d();
            }
        } catch (Throwable th2) {
            try {
                Log.e("FilterButton", "Error while parsing attrs", th2);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* renamed from: i */
    public final void m22521i() {
        TextViewCompat.m7799q(this.binding.f61622e, this.textAppearance);
        TextViewCompat.m7799q(this.binding.f61620c, this.textAppearance);
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(AbstractC17778b.f52787i, typedValue, true)) {
            this.binding.f61620c.setTextColor(typedValue.data);
        }
        TextView textView = this.binding.f61620c;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(AbstractC22253e.m70898d(this.middleMargin), layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
        textView.setLayoutParams(layoutParams2);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.checked;
    }

    /* renamed from: j */
    public final void m22522j() {
        this.iconsSize = 16;
        this.sideMargin = 4;
        this.middleMargin = 6;
        this.progressSize = 12;
        this.textAppearance = AbstractC17785i.f53005f;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        this.checked = checked;
        setBackground(m22514b(checked));
    }

    public final void setCheckedBorderColor(@Nullable String color) {
        Integer numValueOf = null;
        if (color != null) {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(color));
            } catch (Exception unused) {
                Log.e("FilterButton", "Failed to parse color from '" + color + "'");
            }
        }
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(ContextCompat.m6900d(getContext(), AbstractC17779c.f52791c));
        }
        this.checkedBorderColor = numValueOf;
        setBackground(m22514b(this.checked));
    }

    public final void setFilterData(@NotNull C22516c data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C20828d c20828d = this.binding;
        this.filterData = data;
        if (data.m71834b() != null) {
            c20828d.f61621d.setImageDrawable(data.m71834b());
            RemoteImageView leftImage = c20828d.f61621d;
            Intrinsics.checkNotNullExpressionValue(leftImage, "leftImage");
            AbstractC22255g.m70904d(leftImage);
        } else {
            RemoteImageView leftImage2 = c20828d.f61621d;
            Intrinsics.checkNotNullExpressionValue(leftImage2, "leftImage");
            AbstractC22255g.m70901a(leftImage2);
        }
        if (data.m71836d() != null) {
            c20828d.f61624g.setImageDrawable(data.m71836d());
            RemoteImageView rightImage = c20828d.f61624g;
            Intrinsics.checkNotNullExpressionValue(rightImage, "rightImage");
            AbstractC22255g.m70904d(rightImage);
        } else {
            RemoteImageView rightImage2 = c20828d.f61624g;
            Intrinsics.checkNotNullExpressionValue(rightImage2, "rightImage");
            AbstractC22255g.m70901a(rightImage2);
        }
        if (data.m71833a() == null || data.m71833a().intValue() <= 0) {
            TextView counterText = c20828d.f61620c;
            Intrinsics.checkNotNullExpressionValue(counterText, "counterText");
            AbstractC22255g.m70901a(counterText);
        } else {
            c20828d.f61620c.setText(data.m71833a().toString());
            TextView counterText2 = c20828d.f61620c;
            Intrinsics.checkNotNullExpressionValue(counterText2, "counterText");
            AbstractC22255g.m70904d(counterText2);
        }
        c20828d.f61622e.setText(data.m71835c());
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    public /* synthetic */ FilterButton(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterButton(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C20828d c20828dM66693b = C20828d.m66693b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20828dM66693b, "inflate(...)");
        this.binding = c20828dM66693b;
        m22520h(attributeSet, i11, i12);
        m22521i();
        m22515c();
        m22518f();
    }
}
