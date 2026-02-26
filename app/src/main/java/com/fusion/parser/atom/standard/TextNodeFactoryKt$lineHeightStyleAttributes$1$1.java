package com.fusion.parser.atom.standard;

import com.fusion.nodes.standard.TextNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class TextNodeFactoryKt$lineHeightStyleAttributes$1$1 extends FunctionReferenceImpl implements Function1<Object, TextNode.LineHeightStyle.Trim> {
    public TextNodeFactoryKt$lineHeightStyleAttributes$1$1(Object obj) {
        super(1, obj, TextNode.LineHeightStyle.Trim.Companion.class, "parse", "parse$fusion_engine_release(Ljava/lang/Object;)Lcom/fusion/nodes/standard/TextNode$LineHeightStyle$Trim;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final TextNode.LineHeightStyle.Trim invoke(@Nullable Object obj) {
        return ((TextNode.LineHeightStyle.Trim.Companion) this.receiver).m33261a(obj);
    }
}
