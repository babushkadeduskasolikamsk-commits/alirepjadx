package com.fusion.engine.atom;

import android.content.Context;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.nodes.standard.C8852o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.atom.b */
/* loaded from: classes.dex */
public final class C8598b extends ViewRendering {

    /* renamed from: d */
    public static final C8598b f26683d = new C8598b();

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C8599c mo22295B(FusionView fusionView, C8852o node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C8599c(context);
    }
}
