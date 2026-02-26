package com.aliexpress.aer.kernel.design.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17781e;
import p365kj.AbstractC17786j;
import p557rj.C20826b;
import p649uj.AbstractC22253e;
import p735x7.InterfaceC22929i;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001AB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ1\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u000eJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010\u001f\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u000eJ!\u0010\"\u001a\u00020\f2\b\b\u0001\u0010 \u001a\u00020\u00062\b\b\u0001\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010%J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010%J\u001d\u0010+\u001a\u00020\f*\u00020*2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b+\u0010,JC\u00102\u001a\u00020\f*\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00107R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010?¨\u0006B"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/badge/BadgeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "color", "", "setBackgroundColor", "(I)V", "resId", "setBackgroundResource", "", "iconUrl", "leftText", "rightText", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "value", "setIconMargin", "setTextColor", "", "spValue", "setTextSize", "(F)V", "setIconColor", "setIconSize", "width", "height", "b", "(II)V", "h", "()V", "j", "i", "k", "l", "Landroid/widget/TextView;", "e", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Landroid/view/View;", "start", "top", "end", "bottom", "c", "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "I", "iconMargin", "Ljava/lang/String;", "d", "Ljava/lang/Integer;", "iconRes", "backColor", "g", "iconColor", "Lrj/b;", "Lrj/b;", "binding", "Size", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBadgeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeView.kt\ncom/aliexpress/aer/kernel/design/badge/BadgeView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1#2:255\n*E\n"})
/* loaded from: classes4.dex */
public final class BadgeView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public int iconMargin;

    /* renamed from: b, reason: from kotlin metadata */
    public String leftText;

    /* renamed from: c, reason: from kotlin metadata */
    public String rightText;

    /* renamed from: d, reason: from kotlin metadata */
    public Integer iconRes;

    /* renamed from: e, reason: from kotlin metadata */
    public String iconUrl;

    /* renamed from: f, reason: from kotlin metadata */
    public Integer backColor;

    /* renamed from: g, reason: from kotlin metadata */
    public Integer iconColor;

    /* renamed from: h, reason: from kotlin metadata */
    public final C20826b binding;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/badge/BadgeView$Size;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "XS", "S", "M", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Size {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Size[] $VALUES;
        private final int value;

        /* renamed from: XS */
        public static final Size f19041XS = new Size("XS", 0, 0);

        /* renamed from: S */
        public static final Size f19040S = new Size("S", 1, 1);

        /* renamed from: M */
        public static final Size f19039M = new Size("M", 2, 2);

        private static final /* synthetic */ Size[] $values() {
            return new Size[]{f19041XS, f19040S, f19039M};
        }

        static {
            Size[] sizeArr$values = $values();
            $VALUES = sizeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sizeArr$values);
        }

        private Size(String str, int i11, int i12) {
            this.value = i12;
        }

        @NotNull
        public static EnumEntries<Size> getEntries() {
            return $ENTRIES;
        }

        public static Size valueOf(String str) {
            return (Size) Enum.valueOf(Size.class, str);
        }

        public static Size[] values() {
            return (Size[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.badge.BadgeView$a */
    public static final class C5576a implements InterfaceC22929i {
        public C5576a() {
        }

        @Override // p735x7.InterfaceC22929i
        /* renamed from: a */
        public boolean mo22429a(ImageView imageView, Object obj) {
            BitmapDrawable bitmapDrawable = obj instanceof BitmapDrawable ? (BitmapDrawable) obj : null;
            if (bitmapDrawable == null) {
                return false;
            }
            BadgeView badgeView = BadgeView.this;
            bitmapDrawable.mutate();
            Integer num = badgeView.iconColor;
            if (num == null) {
                return false;
            }
            bitmapDrawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_ATOP);
            return false;
        }

        @Override // p735x7.InterfaceC22929i
        /* renamed from: b */
        public boolean mo22430b(ImageView imageView) {
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: d */
    public static /* synthetic */ void m22418d(BadgeView badgeView, View view, Integer num, Integer num2, Integer num3, Integer num4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        if ((i11 & 2) != 0) {
            num2 = null;
        }
        if ((i11 & 4) != 0) {
            num3 = null;
        }
        if ((i11 & 8) != 0) {
            num4 = null;
        }
        badgeView.m22421c(view, num, num2, num3, num4);
    }

    /* renamed from: g */
    public static /* synthetic */ void m22419g(BadgeView badgeView, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        badgeView.m22423f(str, str2, str3);
    }

    /* renamed from: b */
    public final void m22420b(int width, int height) {
        RemoteImageView remoteImageView = this.binding.f61609c;
        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = width;
            layoutParams.height = height;
        } else {
            layoutParams = null;
        }
        remoteImageView.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public final void m22421c(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            if (num != null) {
                marginLayoutParams2.setMarginStart(num.intValue());
            }
            if (num2 != null) {
                marginLayoutParams2.topMargin = num2.intValue();
            }
            if (num3 != null) {
                marginLayoutParams2.setMarginEnd(num3.intValue());
            }
            if (num4 != null) {
                marginLayoutParams2.bottomMargin = num4.intValue();
            }
            marginLayoutParams = marginLayoutParams2;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: e */
    public final void m22422e(TextView textView, String str) {
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    /* renamed from: f */
    public final void m22423f(String iconUrl, String leftText, String rightText) {
        this.iconUrl = iconUrl;
        this.iconRes = null;
        this.leftText = leftText;
        this.rightText = rightText;
        m22427k();
    }

    /* renamed from: h */
    public final void m22424h() {
        setTextSize(10.0f);
        setIconSize(AbstractC22253e.m70898d(10));
        this.binding.f61608b.setBackgroundResource(AbstractC17781e.f52828d);
        TextView leftTextView = this.binding.f61610d;
        Intrinsics.checkNotNullExpressionValue(leftTextView, "leftTextView");
        m22418d(this, leftTextView, null, null, null, Integer.valueOf(AbstractC22253e.m70897c(0.5f)), 7, null);
        TextView rightTextView = this.binding.f61611e;
        Intrinsics.checkNotNullExpressionValue(rightTextView, "rightTextView");
        m22418d(this, rightTextView, null, null, null, Integer.valueOf(AbstractC22253e.m70897c(0.5f)), 7, null);
        m22428l();
    }

    /* renamed from: i */
    public final void m22425i() {
        setTextSize(16.0f);
        setIconSize(AbstractC22253e.m70898d(16));
        this.binding.f61608b.setBackgroundResource(AbstractC17781e.f52831g);
        TextView leftTextView = this.binding.f61610d;
        Intrinsics.checkNotNullExpressionValue(leftTextView, "leftTextView");
        m22418d(this, leftTextView, null, null, null, Integer.valueOf(AbstractC22253e.m70897c(1.0f)), 7, null);
        TextView rightTextView = this.binding.f61611e;
        Intrinsics.checkNotNullExpressionValue(rightTextView, "rightTextView");
        m22418d(this, rightTextView, null, null, null, Integer.valueOf(AbstractC22253e.m70897c(1.0f)), 7, null);
        m22428l();
    }

    /* renamed from: j */
    public final void m22426j() {
        setTextSize(12.0f);
        setIconSize(AbstractC22253e.m70898d(12));
        this.binding.f61608b.setBackgroundResource(AbstractC17781e.f52829e);
        TextView leftTextView = this.binding.f61610d;
        Intrinsics.checkNotNullExpressionValue(leftTextView, "leftTextView");
        m22418d(this, leftTextView, null, null, null, Integer.valueOf(AbstractC22253e.m70897c(1.0f)), 7, null);
        TextView rightTextView = this.binding.f61611e;
        Intrinsics.checkNotNullExpressionValue(rightTextView, "rightTextView");
        m22418d(this, rightTextView, null, null, null, Integer.valueOf(AbstractC22253e.m70897c(1.0f)), 7, null);
        m22428l();
    }

    /* renamed from: k */
    public final void m22427k() {
        TextView rightTextView = this.binding.f61611e;
        Intrinsics.checkNotNullExpressionValue(rightTextView, "rightTextView");
        m22422e(rightTextView, this.rightText);
        TextView leftTextView = this.binding.f61610d;
        Intrinsics.checkNotNullExpressionValue(leftTextView, "leftTextView");
        m22422e(leftTextView, this.leftText);
        String str = this.iconUrl;
        if (str != null) {
            RemoteImageView remoteImageView = this.binding.f61609c;
            remoteImageView.m17335j(str);
            remoteImageView.setVisibility(0);
            Intrinsics.checkNotNull(remoteImageView);
            m22418d(this, remoteImageView, Integer.valueOf(this.leftText != null ? this.iconMargin : 0), null, Integer.valueOf(this.rightText != null ? this.iconMargin : 0), null, 10, null);
            return;
        }
        Integer num = this.iconRes;
        if (num == null) {
            this.binding.f61609c.setVisibility(8);
            return;
        }
        int iIntValue = num.intValue();
        RemoteImageView remoteImageView2 = this.binding.f61609c;
        remoteImageView2.setImageResource(iIntValue);
        remoteImageView2.setVisibility(0);
        Intrinsics.checkNotNull(remoteImageView2);
        m22418d(this, remoteImageView2, Integer.valueOf(this.leftText != null ? this.iconMargin : 0), null, Integer.valueOf(this.rightText != null ? this.iconMargin : 0), null, 10, null);
    }

    /* renamed from: l */
    public final void m22428l() {
        Integer num = this.backColor;
        if (num != null) {
            int iIntValue = num.intValue();
            Drawable drawableMutate = this.binding.f61608b.getBackground().mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            drawableMutate.setColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP);
            this.binding.f61608b.setBackground(drawableMutate);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int color) {
        this.backColor = Integer.valueOf(color);
        m22428l();
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int resId) {
        this.binding.f61608b.setBackgroundResource(resId);
        m22428l();
    }

    public final void setIconColor(@ColorInt int color) {
        this.iconColor = Integer.valueOf(color);
        this.binding.f61609c.setColorFilter(color);
    }

    public final void setIconMargin(@Px int value) {
        this.iconMargin = value;
        m22427k();
    }

    public final void setIconSize(@Px int value) {
        m22420b(value, value);
    }

    public final void setTextColor(@ColorInt int color) {
        this.binding.f61610d.setTextColor(color);
        this.binding.f61611e.setTextColor(color);
    }

    public final void setTextSize(float spValue) {
        TextView textView = this.binding.f61610d;
        if (textView != null) {
            textView.setTextSize(2, spValue);
        }
        TextView textView2 = this.binding.f61611e;
        if (textView2 != null) {
            textView2.setTextSize(2, spValue);
        }
    }

    public /* synthetic */ BadgeView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        this.iconMargin = AbstractC22253e.m70898d(4);
        C20826b c20826bM66688c = C20826b.m66688c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c20826bM66688c, "inflate(...)");
        this.binding = c20826bM66688c;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17786j.f53032M, i11, i12);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.iconMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17786j.f53036Q, this.iconMargin);
            this.leftText = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53039T);
            this.rightText = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53040U);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC17786j.f53038S)) {
                this.iconUrl = typedArrayObtainStyledAttributes.getString(AbstractC17786j.f53038S);
            } else {
                Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(AbstractC17786j.f53037R, 0));
                if (numValueOf.intValue() == 0) {
                    numValueOf = null;
                }
                this.iconRes = numValueOf;
            }
            Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53033N, 0));
            if (numValueOf2.intValue() == 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                setBackgroundColor(numValueOf2.intValue());
            }
            Integer numValueOf3 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53041V, 0));
            if (numValueOf3.intValue() == 0) {
                numValueOf3 = null;
            }
            if (numValueOf3 != null) {
                setTextColor(numValueOf3.intValue());
            }
            Integer numValueOf4 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53035P, 0));
            Integer num = numValueOf4.intValue() != 0 ? numValueOf4 : null;
            if (num != null) {
                setIconColor(num.intValue());
            }
            int i13 = AbstractC17786j.f53034O;
            Size size = Size.f19039M;
            int integer = typedArrayObtainStyledAttributes.getInteger(i13, size.getValue());
            if (integer == Size.f19041XS.getValue()) {
                m22424h();
            } else if (integer == Size.f19040S.getValue()) {
                m22426j();
            } else if (integer == size.getValue()) {
                m22425i();
            } else {
                m22425i();
            }
        } finally {
            try {
                this.binding.f61609c.m17340o(new C5576a());
                m22427k();
            } finally {
            }
        }
        this.binding.f61609c.m17340o(new C5576a());
        m22427k();
    }
}
