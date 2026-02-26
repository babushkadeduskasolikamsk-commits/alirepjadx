package com.fusion.parser.atom.standard;

import com.fusion.nodes.standard.C8838a;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.parser.atom.standard.a */
/* loaded from: classes.dex */
public final class C8856a extends LayoutNodeFactory {
    public C8856a(int i11, int i12) {
        super(i11, i12);
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C8838a mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return new C8838a(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), m33433J(fusionAttributesScope));
    }
}
