package com.yandex.pay.core.widgets.plus.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.AttrRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yandex.pay.core.widgets.plus.card.C13703a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o70.AbstractC19585b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s60.AbstractC21448b;
import s60.AbstractC21450d;
import t70.C21801n;
import u60.AbstractC22047b;
import u60.AbstractC22049d;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d¨\u0006\u001e"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/plus/card/DefaultPlusCardView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/yandex/pay/core/widgets/plus/card/b;", "state", "", "a", "(Lcom/yandex/pay/core/widgets/plus/card/b;)V", "", "isLocked", "setLocked", "(Z)V", "Lcom/yandex/pay/core/widgets/plus/card/a;", "d", "(Lcom/yandex/pay/core/widgets/plus/card/a;)V", "b", "()V", "c", "Lt70/n;", "Lt70/n;", "binding", "Lcom/yandex/pay/core/widgets/plus/card/b;", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class DefaultPlusCardView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public C21801n binding;

    /* renamed from: b, reason: from kotlin metadata */
    public C13704b state;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DefaultPlusCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: a */
    public final void m48732a(C13704b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ImageView ypayCardPlusLogo = this.binding.f64304c;
        Intrinsics.checkNotNullExpressionValue(ypayCardPlusLogo, "ypayCardPlusLogo");
        AbstractC22047b.m70289b(ypayCardPlusLogo, state.m48753b().m48748e(), state.m48753b().m48746c());
        C13703a.e eVarM48749f = state.m48753b().m48749f();
        if (Intrinsics.areEqual(eVarM48749f, C13703a.e.c.f40867a)) {
            m48735d(state.m48753b());
        } else if (eVarM48749f instanceof C13703a.e.a) {
            m48733b();
        } else {
            if (!Intrinsics.areEqual(eVarM48749f, C13703a.e.b.f40866a)) {
                throw new NoWhenBranchMatchedException();
            }
            m48734c();
        }
        this.state = state;
    }

    /* renamed from: b */
    public final void m48733b() {
        C21801n c21801n = this.binding;
        ImageView imageView = c21801n.f64309h;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(AbstractC22049d.m70295c(context, AbstractC21450d.f63540m));
        c21801n.f64309h.setVisibility(8);
        c21801n.f64304c.setVisibility(0);
        c21801n.f64303b.setText(getContext().getString(AbstractC19585b.f57513u));
        c21801n.f64307f.setVisibility(0);
        c21801n.f64306e.setVisibility(8);
        c21801n.f64310i.setTextColor(getContext().getColor(AbstractC21448b.f63504l));
        c21801n.f64310i.setText(getContext().getString(AbstractC19585b.f57514v));
        c21801n.f64310i.setVisibility(0);
        c21801n.f64311j.setVisibility(8);
    }

    /* renamed from: c */
    public final void m48734c() {
        C21801n c21801n = this.binding;
        ImageView imageView = c21801n.f64309h;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(AbstractC22049d.m70295c(context, AbstractC21450d.f63539l));
        c21801n.f64309h.setVisibility(0);
        c21801n.f64304c.setVisibility(0);
        c21801n.f64307f.setVisibility(8);
        c21801n.f64306e.setVisibility(8);
        c21801n.f64310i.setVisibility(8);
        c21801n.f64311j.setVisibility(0);
    }

    /* renamed from: d */
    public final void m48735d(C13703a state) {
        C21801n c21801n = this.binding;
        c21801n.f64309h.setVisibility(8);
        c21801n.f64304c.setVisibility(0);
        c21801n.f64303b.setText(getResources().getString(AbstractC19585b.f57503k));
        c21801n.f64307f.setVisibility(0);
        c21801n.f64306e.setVisibility(8);
        state.m48747d();
        c21801n.f64310i.setVisibility(8);
        c21801n.f64311j.setVisibility(8);
    }

    public final void setLocked(boolean isLocked) {
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        AbstractC22049d.m70304l(root, isLocked);
    }

    public /* synthetic */ DefaultPlusCardView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPlusCardView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C21801n c21801nM69698c = C21801n.m69698c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c21801nM69698c, "inflate(...)");
        this.binding = c21801nM69698c;
        m48732a(C13704b.f40868c.m48754a());
    }
}
