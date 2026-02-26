package com.aliexpress.aer.search.image;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.search.image.i */
/* loaded from: classes4.dex */
public abstract class AbstractC7421i {
    /* renamed from: a */
    public static final void m28247a(View view, boolean z11) {
        RenderEffect renderEffectCreateBlurEffect;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z11) {
            view.setTag(69100500, Boolean.valueOf(view.getClipToOutline()));
            view.setClipToOutline(true);
            renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(180.0f, 180.0f, Shader.TileMode.CLAMP);
        } else {
            Object tag = view.getTag(69100500);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null) {
                view.setClipToOutline(bool.booleanValue());
            }
            renderEffectCreateBlurEffect = null;
        }
        view.setRenderEffect(renderEffectCreateBlurEffect);
    }
}
