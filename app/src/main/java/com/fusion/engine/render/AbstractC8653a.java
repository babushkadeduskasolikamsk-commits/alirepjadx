package com.fusion.engine.render;

import android.view.View;
import com.fusion.AbstractC8777i;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.render.a */
/* loaded from: classes.dex */
public abstract class AbstractC8653a {
    /* renamed from: a */
    public static final AbstractC8853p m32787a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(AbstractC8777i.f27123a);
        if (tag instanceof AbstractC8853p) {
            return (AbstractC8853p) tag;
        }
        return null;
    }

    /* renamed from: b */
    public static final AbstractC8853p m32788b(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AbstractC8853p abstractC8853pM32787a = m32787a(view);
        if (abstractC8853pM32787a != null) {
            return abstractC8853pM32787a;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
