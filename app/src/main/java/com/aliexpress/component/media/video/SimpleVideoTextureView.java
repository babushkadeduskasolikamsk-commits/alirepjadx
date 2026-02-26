package com.aliexpress.component.media.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u000fR\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/component/media/video/SimpleVideoTextureView;", "Landroid/view/TextureView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoWidth", "videoHeight", "", "a", "(II)V", "", "rotation", "setRotation", "(F)V", "widthSpec", "heightSpec", "onMeasure", "I", "b", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SimpleVideoTextureView extends TextureView {

    /* renamed from: a, reason: from kotlin metadata */
    public int videoHeight;

    /* renamed from: b, reason: from kotlin metadata */
    public int videoWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVideoTextureView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: a */
    public final void m29552a(int videoWidth, int videoHeight) {
        if (this.videoWidth == videoWidth || this.videoHeight == videoHeight) {
            return;
        }
        this.videoWidth = videoWidth;
        this.videoHeight = videoHeight;
        requestLayout();
    }

    @Override // android.view.View
    public void onMeasure(int widthSpec, int heightSpec) {
        int i11;
        float rotation = getRotation();
        if (rotation == 90.0f || rotation == 270.0f) {
            heightSpec = widthSpec;
            widthSpec = heightSpec;
        }
        int defaultSize = View.getDefaultSize(this.videoWidth, widthSpec);
        int defaultSize2 = View.getDefaultSize(this.videoHeight, heightSpec);
        if (this.videoWidth > 0 && this.videoHeight > 0) {
            int mode = View.MeasureSpec.getMode(widthSpec);
            int size = View.MeasureSpec.getSize(widthSpec);
            int mode2 = View.MeasureSpec.getMode(heightSpec);
            int size2 = View.MeasureSpec.getSize(heightSpec);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i12 = this.videoWidth;
                int i13 = i12 * size2;
                int i14 = this.videoHeight;
                if (i13 < size * i14) {
                    defaultSize = (i12 * size2) / i14;
                } else if (i12 * size2 > size * i14) {
                    defaultSize2 = (i14 * size) / i12;
                    defaultSize = size;
                } else {
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else if (mode == 1073741824) {
                int i15 = this.videoHeight;
                int i16 = this.videoWidth;
                int i17 = (size * i15) / i16;
                if (mode2 != Integer.MIN_VALUE || i17 <= size2) {
                    defaultSize = size;
                    defaultSize2 = i17;
                } else {
                    defaultSize = (i16 * size2) / i15;
                    defaultSize2 = size2;
                }
            } else {
                if (mode2 == 1073741824) {
                    int i18 = this.videoWidth;
                    int i19 = this.videoHeight;
                    int i21 = (size2 * i18) / i19;
                    if (mode != Integer.MIN_VALUE || i21 <= size) {
                        defaultSize2 = size2;
                        defaultSize = i21;
                    } else {
                        defaultSize2 = (i19 * size) / i18;
                    }
                } else {
                    int i22 = this.videoWidth;
                    int i23 = this.videoHeight;
                    if (mode2 != Integer.MIN_VALUE || i23 <= size2) {
                        i11 = i22;
                        size2 = i23;
                    } else {
                        i11 = (size2 * i22) / i23;
                    }
                    if (mode != Integer.MIN_VALUE || i11 <= size) {
                        defaultSize = i11;
                        defaultSize2 = size2;
                    } else {
                        defaultSize2 = (i23 * size) / i22;
                    }
                }
                defaultSize = size;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public void setRotation(float rotation) {
        if (rotation == getRotation()) {
            return;
        }
        super.setRotation(rotation);
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVideoTextureView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
