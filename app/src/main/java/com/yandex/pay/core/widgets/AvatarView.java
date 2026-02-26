package com.yandex.pay.core.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.res.AbstractC1576a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import o70.AbstractC19585b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s60.AbstractC21450d;
import u60.AbstractC22049d;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u000e¨\u0006\u0018"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/AvatarView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/yandex/pay/core/widgets/a;", "stateView", "", "c", "(Lcom/yandex/pay/core/widgets/a;)V", "d", "I", "defaultPlaceholder", "value", "e", "Lcom/yandex/pay/core/widgets/a;", "getStateView", "()Lcom/yandex/pay/core/widgets/a;", "setStateView", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AvatarView extends AppCompatImageView {

    /* renamed from: d, reason: from kotlin metadata */
    public int defaultPlaceholder;

    /* renamed from: e, reason: from kotlin metadata */
    public volatile C13688a stateView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AvatarView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultPlaceholder = AbstractC21450d.f63537j;
        this.stateView = C13688a.f40796c.m48671a();
        setClipToOutline(true);
        setBackground(AbstractC22049d.m70295c(context, AbstractC21450d.f63528a));
        setImageDrawable(AbstractC22049d.m70295c(context, this.defaultPlaceholder));
    }

    /* renamed from: c */
    public final void m48661c(C13688a stateView) {
        Drawable drawableM48669b = stateView.m48669b();
        if (drawableM48669b == null) {
            drawableM48669b = AbstractC1576a.m7004f(getResources(), this.defaultPlaceholder, getContext().getTheme());
        }
        setImageDrawable(drawableM48669b);
        String strM48670c = stateView.m48670c();
        if (strM48670c == null || strM48670c.length() == 0) {
            return;
        }
        setContentDescription(getContext().getString(AbstractC19585b.f57493a, stateView.m48670c()));
    }

    @NotNull
    public final C13688a getStateView() {
        return this.stateView;
    }

    public final void setStateView(@NotNull C13688a value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.stateView = value;
        m48661c(value);
    }
}
