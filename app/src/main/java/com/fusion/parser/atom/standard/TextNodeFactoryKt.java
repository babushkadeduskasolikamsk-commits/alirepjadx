package com.fusion.parser.atom.standard;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.standard.TextNode;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class TextNodeFactoryKt {
    /* renamed from: a */
    public static final TextNode.LineHeightStyle m33456a(FusionAttributesScope fusionAttributesScope, C8810a attrs) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new TextNode.LineHeightStyle(fusionAttributesScope.m33405f(attrs, AtomTypes.f27163d.m32986r().m65689m(), new TextNodeFactoryKt$lineHeightStyleAttributes$1$1(TextNode.LineHeightStyle.Trim.INSTANCE)));
    }
}
