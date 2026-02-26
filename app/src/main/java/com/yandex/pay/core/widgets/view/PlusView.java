package com.yandex.pay.core.widgets.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yandex.pay.core.widgets.view.PlusStateView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import o70.AbstractC19584a;
import o70.AbstractC19585b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t70.C21799l;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0011R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u000f¨\u0006\""}, m57991d2 = {"Lcom/yandex/pay/core/widgets/view/PlusView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/yandex/pay/core/widgets/view/PlusStateView;", "state", "", "A", "(Lcom/yandex/pay/core/widgets/view/PlusStateView;)V", "C", "()V", "points", "B", "(I)V", "F", "E", "D", "Lt70/l;", "x", "Lt70/l;", "binding", "value", "y", "Lcom/yandex/pay/core/widgets/view/PlusStateView;", "getState", "()Lcom/yandex/pay/core/widgets/view/PlusStateView;", "setState", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PlusView extends ConstraintLayout {

    /* renamed from: x, reason: from kotlin metadata */
    public final C21799l binding;

    /* renamed from: y, reason: from kotlin metadata */
    public PlusStateView state;

    /* renamed from: com.yandex.pay.core.widgets.view.PlusView$a */
    public /* synthetic */ class C13706a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40884a;

        static {
            int[] iArr = new int[PlusStateView.State.values().length];
            try {
                iArr[PlusStateView.State.PLUS_POINTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlusStateView.State.ALMOST_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlusStateView.State.LIMIT_REACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlusStateView.State.NO_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlusStateView.State.PLUS_AFTER_TRIAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f40884a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlusView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: A */
    public final void m48760A(PlusStateView state) {
        int i11 = C13706a.f40884a[state.m48758c().ordinal()];
        if (i11 == 1) {
            m48765F(state.m48757b());
            return;
        }
        if (i11 == 2) {
            m48761B(state.m48757b());
            return;
        }
        if (i11 == 3) {
            m48762C();
        } else if (i11 == 4) {
            m48763D();
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            m48764E(state.m48757b());
        }
    }

    /* renamed from: B */
    public final void m48761B(int points) {
        C21799l c21799l = this.binding;
        if (points == 0) {
            m48763D();
            return;
        }
        setVisibility(0);
        TextView textView = c21799l.f64295e;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s.", Arrays.copyOf(new Object[]{getResources().getQuantityString(AbstractC19584a.f57492a, points, Integer.valueOf(points))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        c21799l.f64296f.setVisibility(0);
        c21799l.f64294d.setVisibility(0);
    }

    /* renamed from: C */
    public final void m48762C() {
        C21799l c21799l = this.binding;
        setVisibility(0);
        c21799l.f64295e.setText(getContext().getString(AbstractC19585b.f57506n));
        c21799l.f64296f.setVisibility(8);
        c21799l.f64294d.setVisibility(8);
    }

    /* renamed from: D */
    public final void m48763D() {
        setVisibility(8);
    }

    /* renamed from: E */
    public final void m48764E(int points) {
        C21799l c21799l = this.binding;
        setVisibility(0);
        c21799l.f64295e.setText(getResources().getString(AbstractC19585b.f57499g, String.valueOf(points)));
        c21799l.f64296f.setVisibility(8);
        c21799l.f64294d.setVisibility(8);
    }

    /* renamed from: F */
    public final void m48765F(int points) {
        C21799l c21799l = this.binding;
        if (points == 0) {
            m48763D();
            return;
        }
        setVisibility(0);
        c21799l.f64295e.setText(getResources().getQuantityString(AbstractC19584a.f57492a, points, Integer.valueOf(points)));
        c21799l.f64296f.setVisibility(0);
        c21799l.f64294d.setVisibility(8);
    }

    @NotNull
    public final PlusStateView getState() {
        return this.state;
    }

    public final void setState(@NotNull PlusStateView value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        m48760A(value);
    }

    public /* synthetic */ PlusView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlusView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C21799l c21799lM69693c = C21799l.m69693c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c21799lM69693c, "inflate(...)");
        this.binding = c21799lM69693c;
        this.state = PlusStateView.f40874d.m48759a();
    }
}
