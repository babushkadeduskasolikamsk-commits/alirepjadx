package com.yandex.pay.core.widgets.buttons;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import com.yandex.pay.core.widgets.buttons.MainButtonStateView;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParserException;
import p257h4.C15034c;
import s60.AbstractC21448b;
import s60.AbstractC21449c;
import s60.AbstractC21450d;
import s60.AbstractC21451e;
import t70.C21800m;
import u60.AbstractC22049d;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001bB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR*\u0010\f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u000f¨\u0006%"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/buttons/MainButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView;", "state", "", "d", "(Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView;)V", "f", "()V", "e", "g", "", "c", "(Landroid/util/AttributeSet;)Ljava/lang/String;", "", "b", "(Landroid/util/AttributeSet;)Z", "Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView$Size;", "a", "(Landroid/util/AttributeSet;)Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView$Size;", "Lt70/m;", "Lt70/m;", "binding", "value", "Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView;", "getState", "()Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView;", "setState", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MainButton extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C21800m binding;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile MainButtonStateView state;

    /* renamed from: com.yandex.pay.core.widgets.buttons.MainButton$a */
    public final class C13689a extends ViewOutlineProvider {

        /* renamed from: a */
        public final int f40803a;

        public C13689a() {
            this.f40803a = MainButton.this.getContext().getResources().getDimensionPixelSize(AbstractC21449c.f63511a);
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f40803a);
        }
    }

    /* renamed from: com.yandex.pay.core.widgets.buttons.MainButton$b */
    public /* synthetic */ class C13690b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40805a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f40806b;

        static {
            int[] iArr = new int[MainButtonStateView.State.values().length];
            try {
                iArr[MainButtonStateView.State.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MainButtonStateView.State.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MainButtonStateView.State.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40805a = iArr;
            int[] iArr2 = new int[MainButtonStateView.Size.values().length];
            try {
                iArr2[MainButtonStateView.Size.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MainButtonStateView.Size.FULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f40806b = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: a */
    public final MainButtonStateView.Size m48672a(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC21451e.f63555b, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC21451e.f63557d, 0);
            typedArrayObtainStyledAttributes.recycle();
            MainButtonStateView.Size size = (MainButtonStateView.Size) CollectionsKt.getOrNull(MainButtonStateView.Size.getEntries(), i11);
            if (size != null) {
                return size;
            }
            throw new IllegalStateException("Unsupported size: " + i11);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: b */
    public final boolean m48673b(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC21451e.f63555b, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return typedArrayObtainStyledAttributes.getBoolean(AbstractC21451e.f63556c, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: c */
    public final String m48674c(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC21451e.f63555b, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            String string = typedArrayObtainStyledAttributes.getString(AbstractC21451e.f63558e);
            return string == null ? "" : string;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: d */
    public final void m48675d(MainButtonStateView state) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int i11 = C13690b.f40805a[state.m48682d().ordinal()];
        if (i11 == 1) {
            m48677f();
        } else if (i11 == 2) {
            m48676e();
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            m48678g();
        }
        int i12 = C13690b.f40806b[state.m48683e().ordinal()];
        if (i12 == 1) {
            LinearLayout ypayContainerMainbutton = this.binding.f64299c;
            Intrinsics.checkNotNullExpressionValue(ypayContainerMainbutton, "ypayContainerMainbutton");
            AbstractC22049d.m70299g(ypayContainerMainbutton);
            ImageView icon = this.binding.f64298b;
            Intrinsics.checkNotNullExpressionValue(icon, "icon");
            AbstractC22049d.m70305m(icon);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            LinearLayout ypayContainerMainbutton2 = this.binding.f64299c;
            Intrinsics.checkNotNullExpressionValue(ypayContainerMainbutton2, "ypayContainerMainbutton");
            AbstractC22049d.m70305m(ypayContainerMainbutton2);
            ImageView icon2 = this.binding.f64298b;
            Intrinsics.checkNotNullExpressionValue(icon2, "icon");
            AbstractC22049d.m70299g(icon2);
        }
        this.binding.f64301e.setText(state.m48685g());
        if (state.m48684f() == null) {
            this.binding.f64300d.setVisibility(8);
            return;
        }
        String strM48684f = state.m48684f();
        if (strM48684f != null) {
            this.binding.f64300d.setText(strM48684f);
        }
        this.binding.f64300d.setVisibility(0);
    }

    /* renamed from: e */
    public final void m48676e() {
        this.binding.f64301e.setTextColor(getContext().getColor(AbstractC21448b.f63507o));
        this.binding.f64300d.setTextColor(getContext().getColor(AbstractC21448b.f63507o));
        setEnabled(false);
        setClickable(false);
        setForeground(null);
    }

    /* renamed from: f */
    public final void m48677f() {
        this.binding.f64301e.setTextColor(getContext().getColor(this.state.m48686h() ? AbstractC21448b.f63505m : AbstractC21448b.f63506n));
        this.binding.f64300d.setTextColor(getContext().getColor(AbstractC21448b.f63508p));
        setBackground(AbstractC22049d.m70296d(this, this.state.m48686h() ? AbstractC21450d.f63533f : AbstractC21450d.f63532e));
        setEnabled(true);
        setClickable(true);
        setForeground(null);
    }

    /* renamed from: g */
    public final void m48678g() throws XmlPullParserException, Resources.NotFoundException, IOException {
        this.binding.f64301e.setTextColor(getContext().getColor(this.state.m48686h() ? AbstractC21448b.f63509q : AbstractC21448b.f63510r));
        setClickable(false);
        C15034c c15034cM52520a = C15034c.m52520a(getContext(), AbstractC21450d.f63529b);
        setForeground(c15034cM52520a);
        if (c15034cM52520a != null) {
            c15034cM52520a.start();
        }
    }

    @NotNull
    public final MainButtonStateView getState() {
        return this.state;
    }

    public final void setState(@NotNull MainButtonStateView value) throws XmlPullParserException, Resources.NotFoundException, IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        m48675d(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainButton(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MainButton(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainButton(Context context, AttributeSet attributeSet, int i11, int i12) throws XmlPullParserException, Resources.NotFoundException, IOException {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C21800m c21800mM69696b = C21800m.m69696b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c21800mM69696b, "inflate(...)");
        this.binding = c21800mM69696b;
        this.state = MainButtonStateView.f40807f.m48687a();
        setBackground(AbstractC22049d.m70296d(this, AbstractC21450d.f63532e));
        setState(MainButtonStateView.m48680c(this.state, null, m48672a(attributeSet), m48674c(attributeSet), null, m48673b(attributeSet), 9, null));
        setClipToOutline(true);
        setOutlineProvider(new C13689a());
    }
}
