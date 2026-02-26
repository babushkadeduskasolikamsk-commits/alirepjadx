package com.yandex.pay.core.widgets.plus.card;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import com.yandex.pay.core.widgets.plus.card.C13703a;
import com.yandex.pay.core.widgets.plus.card.SmallPlusCardView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o70.AbstractC19585b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p613t2.AbstractC21672a;
import s60.AbstractC21448b;
import s60.AbstractC21450d;
import t70.C21802o;
import u60.AbstractC22047b;
import u60.AbstractC22049d;

@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJc\u0010\u0015\u001a\u00020\u00102!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122#\u0010\u0014\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010 J\u0019\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010*¨\u0006+"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/plus/card/SmallPlusCardView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lkotlin/Function1;", "Lcom/yandex/pay/core/widgets/plus/card/a$d;", "Lkotlin/ParameterName;", "name", "id", "", "onSelectPlusCardAction", "Lkotlin/Function0;", "onOpenPlusCardAction", "onRetrySyncCardWithBackend", "d", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/pay/core/widgets/plus/card/b;", "state", "c", "(Lcom/yandex/pay/core/widgets/plus/card/b;)V", "Lcom/yandex/pay/core/widgets/plus/card/a;", "stateView", "h", "(Lcom/yandex/pay/core/widgets/plus/card/a;)V", "f", "()V", "g", "Lcom/yandex/pay/core/widgets/plus/card/a$b;", "cashback", "b", "(Lcom/yandex/pay/core/widgets/plus/card/a$b;)V", "Lt70/o;", "a", "Lt70/o;", "binding", "Lcom/yandex/pay/core/widgets/plus/card/b;", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSmallPlusCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmallPlusCardView.kt\ncom/yandex/pay/core/widgets/plus/card/SmallPlusCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1#2:157\n*E\n"})
/* loaded from: classes4.dex */
public final class SmallPlusCardView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public C21802o binding;

    /* renamed from: b, reason: from kotlin metadata */
    public C13704b state;

    /* renamed from: com.yandex.pay.core.widgets.plus.card.SmallPlusCardView$a */
    public /* synthetic */ class C13702a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40857a;

        static {
            int[] iArr = new int[PlusCardErrorType.values().length];
            try {
                iArr[PlusCardErrorType.ERROR_SYNCING_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlusCardErrorType.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40857a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmallPlusCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: e */
    public static final void m48737e(SmallPlusCardView this$0, Function1 onRetrySyncCardWithBackend, Function0 onOpenPlusCardAction, Function1 onSelectPlusCardAction, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onRetrySyncCardWithBackend, "$onRetrySyncCardWithBackend");
        Intrinsics.checkNotNullParameter(onOpenPlusCardAction, "$onOpenPlusCardAction");
        Intrinsics.checkNotNullParameter(onSelectPlusCardAction, "$onSelectPlusCardAction");
        C13704b c13704b = this$0.state;
        C13704b c13704b2 = null;
        if (c13704b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            c13704b = null;
        }
        C13703a.e eVarM48749f = c13704b.m48753b().m48749f();
        if (!(eVarM48749f instanceof C13703a.e.a)) {
            if (eVarM48749f instanceof C13703a.e.c) {
                onOpenPlusCardAction.invoke();
                return;
            }
            return;
        }
        int i11 = C13702a.f40857a[((C13703a.e.a) eVarM48749f).m48751a().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        C13704b c13704b3 = this$0.state;
        if (c13704b3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        } else {
            c13704b2 = c13704b3;
        }
        onRetrySyncCardWithBackend.invoke(c13704b2.m48753b().m48745b());
    }

    /* renamed from: b */
    public final void m48738b(C13703a.b cashback) {
        this.binding.f64314c.setVisibility(8);
    }

    /* renamed from: c */
    public final void m48739c(C13704b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ImageView ypayPlusCardSmallLogo = this.binding.f64317f;
        Intrinsics.checkNotNullExpressionValue(ypayPlusCardSmallLogo, "ypayPlusCardSmallLogo");
        AbstractC22047b.m70289b(ypayPlusCardSmallLogo, state.m48753b().m48748e(), state.m48753b().m48746c());
        C13703a.e eVarM48749f = state.m48753b().m48749f();
        if (eVarM48749f instanceof C13703a.e.c) {
            m48743h(state.m48753b());
        } else if (eVarM48749f instanceof C13703a.e.a) {
            m48741f();
        } else {
            if (!(eVarM48749f instanceof C13703a.e.b)) {
                throw new NoWhenBranchMatchedException();
            }
            m48742g();
        }
        this.state = state;
    }

    /* renamed from: d */
    public final void m48740d(final Function1 onSelectPlusCardAction, final Function0 onOpenPlusCardAction, final Function1 onRetrySyncCardWithBackend) {
        Intrinsics.checkNotNullParameter(onSelectPlusCardAction, "onSelectPlusCardAction");
        Intrinsics.checkNotNullParameter(onOpenPlusCardAction, "onOpenPlusCardAction");
        Intrinsics.checkNotNullParameter(onRetrySyncCardWithBackend, "onRetrySyncCardWithBackend");
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: x70.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmallPlusCardView.m48737e(this.f67891a, onRetrySyncCardWithBackend, onOpenPlusCardAction, onSelectPlusCardAction, view);
            }
        });
    }

    /* renamed from: f */
    public final void m48741f() {
        C21802o c21802o = this.binding;
        View view = c21802o.f64313b;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackground(AbstractC22049d.m70295c(context, AbstractC21450d.f63535h));
        c21802o.f64314c.setVisibility(8);
        c21802o.f64315d.setVisibility(0);
        c21802o.f64318g.setText(getContext().getString(AbstractC19585b.f57495c));
        c21802o.f64318g.setTextColor(getContext().getColor(AbstractC21448b.f63504l));
        c21802o.f64318g.setVisibility(0);
        TextView textView = c21802o.f64318g;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM70295c = AbstractC22049d.m70295c(context2, AbstractC21450d.f63527A);
        if (drawableM70295c != null) {
            AbstractC21672a.m69443n(drawableM70295c, getContext().getColor(AbstractC21448b.f63504l));
            Unit unit = Unit.INSTANCE;
        } else {
            drawableM70295c = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableM70295c, (Drawable) null);
        c21802o.f64320i.setVisibility(8);
    }

    /* renamed from: g */
    public final void m48742g() {
        C21802o c21802o = this.binding;
        View view = c21802o.f64313b;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackground(AbstractC22049d.m70295c(context, AbstractC21450d.f63535h));
        c21802o.f64315d.setVisibility(0);
        TextView ypayPlusCardSmallSubtitle = c21802o.f64318g;
        Intrinsics.checkNotNullExpressionValue(ypayPlusCardSmallSubtitle, "ypayPlusCardSmallSubtitle");
        AbstractC22049d.m70293a(ypayPlusCardSmallSubtitle);
        c21802o.f64314c.setVisibility(8);
        c21802o.f64318g.setVisibility(8);
        c21802o.f64320i.setVisibility(0);
    }

    /* renamed from: h */
    public final void m48743h(C13703a stateView) {
        C21802o c21802o = this.binding;
        View view = c21802o.f64313b;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackground(AbstractC22049d.m70295c(context, AbstractC21450d.f63535h));
        stateView.m48747d();
        m48738b(null);
        c21802o.f64315d.setVisibility(0);
        c21802o.f64318g.setText(getContext().getString(AbstractC19585b.f57503k));
        c21802o.f64318g.setTextColor(getContext().getColor(AbstractC21448b.f63500h));
        c21802o.f64318g.setVisibility(0);
        TextView ypayPlusCardSmallSubtitle = c21802o.f64318g;
        Intrinsics.checkNotNullExpressionValue(ypayPlusCardSmallSubtitle, "ypayPlusCardSmallSubtitle");
        AbstractC22049d.m70303k(ypayPlusCardSmallSubtitle, 0, 0, AbstractC21450d.f63536i, 0, 11, null);
        c21802o.f64320i.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmallPlusCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SmallPlusCardView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallPlusCardView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C21802o c21802oM69701c = C21802o.m69701c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c21802oM69701c, "inflate(...)");
        this.binding = c21802oM69701c;
        m48739c(C13704b.f40868c.m48754a());
    }
}
