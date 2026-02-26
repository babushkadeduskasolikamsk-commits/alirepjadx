package com.fusion.engine.utils;

import android.content.Context;
import android.graphics.drawable.LayerDrawable;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;
import uy.C22303g;

/* renamed from: com.fusion.engine.utils.p */
/* loaded from: classes4.dex */
public abstract class AbstractC8672p {
    /* renamed from: a */
    public static final void m32821a(LayerDrawable layerDrawable, Context context, int i11, C22303g c22303g) {
        AbstractC22301e.b bVarM71182a;
        AbstractC22301e.b bVarM71185d;
        AbstractC22301e.b bVarM71184c;
        AbstractC22301e.b bVarM71183b;
        Intrinsics.checkNotNullParameter(layerDrawable, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        layerDrawable.setLayerInset(i11, (c22303g == null || (bVarM71183b = c22303g.m71183b()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71183b, context), (c22303g == null || (bVarM71185d = c22303g.m71185d()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71185d, context), (c22303g == null || (bVarM71184c = c22303g.m71184c()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71184c, context), (c22303g == null || (bVarM71182a = c22303g.m71182a()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71182a, context));
    }
}
