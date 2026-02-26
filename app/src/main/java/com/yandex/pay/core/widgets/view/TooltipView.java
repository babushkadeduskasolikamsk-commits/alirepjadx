package com.yandex.pay.core.widgets.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s60.AbstractC21449c;
import t70.C21803p;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u0000 ,2\u00020\u0001:\u0002-\u0012B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(¨\u0006."}, m57991d2 = {"Lcom/yandex/pay/core/widgets/view/TooltipView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "stringId", "", "setText", "(I)V", "Landroid/view/View;", "view", "setAnchor", "(Landroid/view/View;)V", "a", "I", "tooltipRadius", "b", "tooltipPointerWidth", "c", "horizontalPadding", "d", "offsetToMiddleOfPointer", "Lt70/p;", "e", "Lt70/p;", "binding", "f", "Landroid/view/View;", "anchor", "", "g", "Z", "canChangeVisibleState", "", "getMinTargetXForCenteringPointer", "()F", "minTargetXForCenteringPointer", "getMaxTargetXForCenteringPointer", "maxTargetXForCenteringPointer", "h", "PointerPosition", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nTooltipView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TooltipView.kt\ncom/yandex/pay/core/widgets/view/TooltipView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,170:1\n254#2:171\n310#2:172\n326#2,4:173\n311#2:177\n*S KotlinDebug\n*F\n+ 1 TooltipView.kt\ncom/yandex/pay/core/widgets/view/TooltipView\n*L\n74#1:171\n105#1:172\n105#1:173,4\n105#1:177\n*E\n"})
/* loaded from: classes4.dex */
public final class TooltipView extends LinearLayout {

    /* renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int tooltipRadius;

    /* renamed from: b, reason: from kotlin metadata */
    public final int tooltipPointerWidth;

    /* renamed from: c, reason: from kotlin metadata */
    public final int horizontalPadding;

    /* renamed from: d, reason: from kotlin metadata */
    public final int offsetToMiddleOfPointer;

    /* renamed from: e, reason: from kotlin metadata */
    public final C21803p binding;

    /* renamed from: f, reason: from kotlin metadata */
    public View anchor;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean canChangeVisibleState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/view/TooltipView$PointerPosition;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_START", "TOP_CENTER", "TOP_END", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class PointerPosition {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PointerPosition[] $VALUES;
        public static final PointerPosition TOP_START = new PointerPosition("TOP_START", 0);
        public static final PointerPosition TOP_CENTER = new PointerPosition("TOP_CENTER", 1);
        public static final PointerPosition TOP_END = new PointerPosition("TOP_END", 2);

        private static final /* synthetic */ PointerPosition[] $values() {
            return new PointerPosition[]{TOP_START, TOP_CENTER, TOP_END};
        }

        static {
            PointerPosition[] pointerPositionArr$values = $values();
            $VALUES = pointerPositionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(pointerPositionArr$values);
        }

        private PointerPosition(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<PointerPosition> getEntries() {
            return $ENTRIES;
        }

        public static PointerPosition valueOf(String str) {
            return (PointerPosition) Enum.valueOf(PointerPosition.class, str);
        }

        public static PointerPosition[] values() {
            return (PointerPosition[]) $VALUES.clone();
        }
    }

    /* renamed from: com.yandex.pay.core.widgets.view.TooltipView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final int m48766a(ViewParent viewParent) {
            Intrinsics.checkNotNullParameter(viewParent, "<this>");
            return ((View) viewParent).getWidth();
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TooltipView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimension = (int) getResources().getDimension(AbstractC21449c.f63526p);
        this.tooltipRadius = dimension;
        int dimension2 = (int) getResources().getDimension(AbstractC21449c.f63525o);
        this.tooltipPointerWidth = dimension2;
        int dimension3 = (int) getResources().getDimension(AbstractC21449c.f63524n);
        this.horizontalPadding = dimension3;
        this.offsetToMiddleOfPointer = dimension + (dimension2 / 2) + dimension3;
        C21803p c21803pM69704b = C21803p.m69704b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c21803pM69704b, "inflate(...)");
        this.binding = c21803pM69704b;
        this.canChangeVisibleState = true;
        setOrientation(1);
        setPadding(dimension3, 0, dimension3, 0);
    }

    private final float getMaxTargetXForCenteringPointer() {
        Companion companion = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(getParent(), "getParent(...)");
        return (companion.m48766a(r1) - (getMeasuredWidth() / 2.0f)) - this.horizontalPadding;
    }

    private final float getMinTargetXForCenteringPointer() {
        return (getMeasuredWidth() / 2.0f) + this.horizontalPadding;
    }

    public final void setAnchor(@Nullable View view) {
        this.anchor = view;
    }

    public final void setText(@StringRes int stringId) {
        this.binding.f64323c.setText(getResources().getString(stringId));
    }
}
