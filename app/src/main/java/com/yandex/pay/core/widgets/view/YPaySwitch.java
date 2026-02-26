package com.yandex.pay.core.widgets.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p613t2.AbstractC21672a;
import s60.AbstractC21448b;
import s60.AbstractC21449c;
import s60.AbstractC21450d;
import u60.AbstractC22049d;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0010\u0018\u0000 /2\u00020\u0001:\u00010B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u0014\u0010 \u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010,\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u000f¨\u00061"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/view/YPaySwitch;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "enabled", "", "setEnabled", "(Z)V", "A", "()V", "x", "I", "thumbViewId", "Landroid/view/View;", "y", "Landroid/view/View;", "thumb", "z", "sceneViewId", "Landroidx/constraintlayout/widget/ConstraintLayout;", ShareConstants.SHARE_SCENE, "B", "trackViewId", "C", "track", "", "D", "J", "getAnimationDuration", "()J", "setAnimationDuration", "(J)V", "animationDuration", "value", "E", "Z", "isChecked", "()Z", "setChecked", "F", "a", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nYPaySwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPaySwitch.kt\ncom/yandex/pay/core/widgets/view/YPaySwitch\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,138:1\n163#2,2:139\n*S KotlinDebug\n*F\n+ 1 YPaySwitch.kt\ncom/yandex/pay/core/widgets/view/YPaySwitch\n*L\n63#1:139,2\n*E\n"})
/* loaded from: classes4.dex */
public final class YPaySwitch extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public final ConstraintLayout scene;

    /* renamed from: B, reason: from kotlin metadata */
    public final int trackViewId;

    /* renamed from: C, reason: from kotlin metadata */
    public final View track;

    /* renamed from: D, reason: from kotlin metadata */
    public long animationDuration;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean isChecked;

    /* renamed from: x, reason: from kotlin metadata */
    public final int thumbViewId;

    /* renamed from: y, reason: from kotlin metadata */
    public final View thumb;

    /* renamed from: z, reason: from kotlin metadata */
    public final int sceneViewId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public YPaySwitch(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: A */
    public final void m48767A() {
        int i11 = (isEnabled() && this.isChecked) ? AbstractC21448b.f63494b : (!isEnabled() || this.isChecked) ? AbstractC21448b.f63495c : AbstractC21448b.f63496d;
        Drawable drawableM6903g = ContextCompat.m6903g(getContext(), AbstractC21450d.f63531d);
        if (drawableM6903g != null) {
            AbstractC21672a.m69443n(AbstractC21672a.m69447r(drawableM6903g), ContextCompat.m6900d(getContext(), i11));
            this.track.setBackground(drawableM6903g);
        }
        C1496a c1496a = new C1496a();
        c1496a.m6445j(this);
        c1496a.m6447l(this.trackViewId, 6, 0, 6);
        c1496a.m6447l(this.trackViewId, 7, 0, 7);
        c1496a.m6447l(this.trackViewId, 3, 0, 3);
        c1496a.m6447l(this.trackViewId, 4, 0, 4);
        if (this.isChecked) {
            c1496a.m6443h(this.thumbViewId, 6);
            c1496a.m6447l(this.thumbViewId, 7, 0, 7);
            c1496a.m6447l(this.thumbViewId, 3, 0, 3);
            c1496a.m6447l(this.thumbViewId, 4, 0, 4);
        } else {
            c1496a.m6443h(this.thumbViewId, 7);
            c1496a.m6447l(this.thumbViewId, 6, 0, 6);
            c1496a.m6447l(this.thumbViewId, 3, 0, 3);
            c1496a.m6447l(this.thumbViewId, 4, 0, 4);
        }
        c1496a.m6439d(this);
        AbstractC22049d.m70301i(this, Long.valueOf(this.animationDuration));
    }

    public final long getAnimationDuration() {
        return this.animationDuration;
    }

    public final void setAnimationDuration(long j11) {
        this.animationDuration = j11;
    }

    public final void setChecked(boolean z11) {
        this.isChecked = z11;
        m48767A();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        m48767A();
    }

    public /* synthetic */ YPaySwitch(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YPaySwitch(Context context, AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        int iGenerateViewId = View.generateViewId();
        this.thumbViewId = iGenerateViewId;
        View view = new View(context);
        view.setId(iGenerateViewId);
        this.thumb = view;
        int iGenerateViewId2 = View.generateViewId();
        this.sceneViewId = iGenerateViewId2;
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        constraintLayout.setId(iGenerateViewId2);
        this.scene = constraintLayout;
        int iGenerateViewId3 = View.generateViewId();
        this.trackViewId = iGenerateViewId3;
        View view2 = new View(context);
        view2.setId(iGenerateViewId3);
        this.track = view2;
        this.animationDuration = 300L;
        setClipChildren(false);
        setClipToOutline(false);
        setClipToPadding(false);
        view.setClipToOutline(false);
        constraintLayout.setLayoutParams(new ConstraintLayout.C1493b(getResources().getDimensionPixelSize(AbstractC21449c.f63523m), getResources().getDimensionPixelSize(AbstractC21449c.f63516f)));
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC21449c.f63517g);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(AbstractC21449c.f63518h);
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        Drawable drawableM6903g = ContextCompat.m6903g(context, AbstractC21450d.f63531d);
        if (drawableM6903g != null) {
            AbstractC21672a.m69443n(AbstractC21672a.m69447r(drawableM6903g), ContextCompat.m6900d(context, AbstractC21448b.f63498f));
            view.setBackground(drawableM6903g);
        }
        view.setElevation(getResources().getDimensionPixelSize(AbstractC21449c.f63513c));
        addView(view2, new ConstraintLayout.C1493b(getResources().getDimensionPixelSize(AbstractC21449c.f63522l), getResources().getDimensionPixelSize(AbstractC21449c.f63521k)));
        addView(view, new ConstraintLayout.C1493b(getResources().getDimensionPixelSize(AbstractC21449c.f63519i), getResources().getDimensionPixelSize(AbstractC21449c.f63519i)));
        m48767A();
    }
}
