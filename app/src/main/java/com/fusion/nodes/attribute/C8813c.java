package com.fusion.nodes.attribute;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.attribute.c */
/* loaded from: classes.dex */
public final class C8813c extends C8815e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8813c(String name, C8819i updateCallbackHolder, C8817g scopeContext, Function2 evaluate) {
        super(name, updateCallbackHolder, scopeContext, evaluate);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(updateCallbackHolder, "updateCallbackHolder");
        Intrinsics.checkNotNullParameter(scopeContext, "scopeContext");
        Intrinsics.checkNotNullParameter(evaluate, "evaluate");
    }

    @Override // com.fusion.nodes.attribute.C8815e, com.fusion.nodes.attribute.InterfaceC8816f
    /* renamed from: c */
    public boolean mo33159c() {
        return true;
    }
}
