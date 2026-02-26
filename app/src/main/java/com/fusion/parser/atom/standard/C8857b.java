package com.fusion.parser.atom.standard;

import com.fusion.nodes.standard.C8839b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.parser.atom.standard.b */
/* loaded from: classes.dex */
public class C8857b extends LayoutNodeFactory {
    public C8857b(int i11, int i12) {
        super(i11, i12);
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C8839b mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return new C8839b(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), m33433J(fusionAttributesScope));
    }
}
