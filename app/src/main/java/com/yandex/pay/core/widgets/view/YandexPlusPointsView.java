package com.yandex.pay.core.widgets.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.p125uc.webview.export.cyclone.StatAction;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import o70.AbstractC19585b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t70.C21796i;
import u60.AbstractC22048c;
import v60.C22419a;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/view/YandexPlusPointsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "visible", "", "setSecondHeaderVisible", "(Z)V", "setLimitVisible", "point", "setTextFirstHeader", "(I)V", "setTextSecondHeader", StatAction.KEY_TOTAL, "setLimitReached", "number", "", "a", "(I)Ljava/lang/String;", "Lt70/i;", "Lt70/i;", "binding", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class YandexPlusPointsView extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C21796i binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public YandexPlusPointsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C21796i c21796iM69687b = C21796i.m69687b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c21796iM69687b, "inflate(...)");
        this.binding = c21796iM69687b;
    }

    /* renamed from: a */
    public final String m48768a(int number) {
        C22419a c22419a = C22419a.f66619a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return C22419a.m71539b(c22419a, AbstractC22048c.m70292a(context), String.valueOf(number), false, 4, null);
    }

    public final void setLimitReached(int total) {
        setLimitVisible(true);
        String strM48768a = m48768a(total);
        this.binding.f64272c.setText(getContext().getString(AbstractC19585b.f57506n));
        this.binding.f64271b.setText(getContext().getString(AbstractC19585b.f57497e, strM48768a));
    }

    public final void setLimitVisible(boolean visible) {
        this.binding.f64271b.setVisibility(visible ? 0 : 8);
        this.binding.f64276g.setVisibility(visible ? 0 : 8);
    }

    public final void setSecondHeaderVisible(boolean visible) {
        this.binding.f64275f.setVisibility(visible ? 0 : 8);
        this.binding.f64277h.setVisibility(visible ? 0 : 8);
    }

    public final void setTextFirstHeader(int point) {
        this.binding.f64272c.setVisibility(0);
        this.binding.f64272c.setText(point + " " + getContext().getString(AbstractC19585b.f57500h));
    }

    public final void setTextSecondHeader(int point) {
        this.binding.f64273d.setText(getContext().getString(AbstractC19585b.f57502j, String.valueOf(point)));
    }
}
