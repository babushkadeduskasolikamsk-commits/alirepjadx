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
import com.yandex.pay.core.widgets.buttons.StartPlusButtonStateView;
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
import t70.C21798k;
import u60.AbstractC22049d;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0018B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u000f¨\u0006\""}, m57991d2 = {"Lcom/yandex/pay/core/widgets/buttons/StartPlusButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView;", "state", "", "c", "(Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView;)V", "e", "()V", "d", "f", "", "b", "(Landroid/util/AttributeSet;)Ljava/lang/String;", "Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView$Size;", "a", "(Landroid/util/AttributeSet;)Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView$Size;", "Lt70/k;", "Lt70/k;", "binding", "value", "Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView;", "getState", "()Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView;", "setState", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class StartPlusButton extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C21798k binding;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile StartPlusButtonStateView state;

    /* renamed from: com.yandex.pay.core.widgets.buttons.StartPlusButton$a */
    public final class C13692a extends ViewOutlineProvider {

        /* renamed from: a */
        public final int f40816a;

        public C13692a() {
            this.f40816a = StartPlusButton.this.getContext().getResources().getDimensionPixelSize(AbstractC21449c.f63511a);
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f40816a);
        }
    }

    /* renamed from: com.yandex.pay.core.widgets.buttons.StartPlusButton$b */
    public /* synthetic */ class C13693b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40818a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f40819b;

        static {
            int[] iArr = new int[StartPlusButtonStateView.State.values().length];
            try {
                iArr[StartPlusButtonStateView.State.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StartPlusButtonStateView.State.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StartPlusButtonStateView.State.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40818a = iArr;
            int[] iArr2 = new int[StartPlusButtonStateView.Size.values().length];
            try {
                iArr2[StartPlusButtonStateView.Size.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[StartPlusButtonStateView.Size.FULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f40819b = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StartPlusButton(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: a */
    public final StartPlusButtonStateView.Size m48688a(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC21451e.f63555b, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC21451e.f63557d, 0);
            typedArrayObtainStyledAttributes.recycle();
            StartPlusButtonStateView.Size size = (StartPlusButtonStateView.Size) CollectionsKt.getOrNull(StartPlusButtonStateView.Size.getEntries(), i11);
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
    public final String m48689b(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC21451e.f63555b, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            String string = typedArrayObtainStyledAttributes.getString(AbstractC21451e.f63558e);
            return string == null ? "" : string;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: c */
    public final void m48690c(StartPlusButtonStateView state) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int i11 = C13693b.f40818a[state.m48697d().ordinal()];
        if (i11 == 1) {
            m48692e();
        } else if (i11 == 2) {
            m48691d();
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            m48693f();
        }
        int i12 = C13693b.f40819b[state.m48698e().ordinal()];
        if (i12 == 1) {
            LinearLayout yPayContainerPlusButton = this.binding.f64289c;
            Intrinsics.checkNotNullExpressionValue(yPayContainerPlusButton, "yPayContainerPlusButton");
            AbstractC22049d.m70299g(yPayContainerPlusButton);
            ImageView icon = this.binding.f64288b;
            Intrinsics.checkNotNullExpressionValue(icon, "icon");
            AbstractC22049d.m70305m(icon);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            LinearLayout yPayContainerPlusButton2 = this.binding.f64289c;
            Intrinsics.checkNotNullExpressionValue(yPayContainerPlusButton2, "yPayContainerPlusButton");
            AbstractC22049d.m70305m(yPayContainerPlusButton2);
            ImageView icon2 = this.binding.f64288b;
            Intrinsics.checkNotNullExpressionValue(icon2, "icon");
            AbstractC22049d.m70299g(icon2);
        }
        this.binding.f64290d.setText(state.m48699f());
    }

    /* renamed from: d */
    public final void m48691d() {
        this.binding.f64290d.setTextColor(getContext().getColor(AbstractC21448b.f63507o));
        setEnabled(false);
        setClickable(false);
        setForeground(null);
    }

    /* renamed from: e */
    public final void m48692e() {
        this.binding.f64290d.setTextColor(getContext().getColor(AbstractC21448b.f63502j));
        setBackground(AbstractC22049d.m70296d(this, AbstractC21448b.f63501i));
        setEnabled(true);
        setClickable(true);
        setForeground(null);
    }

    /* renamed from: f */
    public final void m48693f() throws XmlPullParserException, Resources.NotFoundException, IOException {
        this.binding.f64290d.setTextColor(getContext().getColor(this.state.m48700g() ? AbstractC21448b.f63509q : AbstractC21448b.f63510r));
        setClickable(false);
        C15034c c15034cM52520a = C15034c.m52520a(getContext(), AbstractC21450d.f63529b);
        setForeground(c15034cM52520a);
        if (c15034cM52520a != null) {
            c15034cM52520a.start();
        }
    }

    @NotNull
    public final StartPlusButtonStateView getState() {
        return this.state;
    }

    public final void setState(@NotNull StartPlusButtonStateView value) throws XmlPullParserException, Resources.NotFoundException, IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        m48690c(value);
    }

    public /* synthetic */ StartPlusButton(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartPlusButton(Context context, AttributeSet attributeSet, int i11, int i12) throws XmlPullParserException, Resources.NotFoundException, IOException {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C21798k c21798kM69691b = C21798k.m69691b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c21798kM69691b, "inflate(...)");
        this.binding = c21798kM69691b;
        this.state = StartPlusButtonStateView.f40820f.m48701a();
        setBackground(AbstractC22049d.m70296d(this, AbstractC21450d.f63534g));
        setState(StartPlusButtonStateView.m48695c(this.state, null, m48688a(attributeSet), m48689b(attributeSet), null, false, 25, null));
        setClipToOutline(true);
        setOutlineProvider(new C13692a());
    }
}
