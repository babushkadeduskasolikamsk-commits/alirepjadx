package com.fusion.engine.atom.lazylist;

import android.content.Context;
import com.fusion.engine.FusionView;
import com.fusion.nodes.standard.C8848k;
import kotlin.jvm.internal.Intrinsics;
import p044bx.C3459a;

/* renamed from: com.fusion.engine.atom.lazylist.a */
/* loaded from: classes.dex */
public abstract class AbstractC8611a extends LazyList {
    @Override // com.fusion.engine.atom.lazylist.LazyList
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public InterfaceC8616f mo32613Y(FusionView fusionView, C8848k node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C8612b(context);
    }

    @Override // com.fusion.engine.atom.lazylist.LazyList
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void mo32614k0(C3459a decorator, C8612b view, int i11) {
        Intrinsics.checkNotNullParameter(decorator, "decorator");
        Intrinsics.checkNotNullParameter(view, "view");
        C3459a.m15355k(decorator, view, 0, i11, 2, null);
    }
}
