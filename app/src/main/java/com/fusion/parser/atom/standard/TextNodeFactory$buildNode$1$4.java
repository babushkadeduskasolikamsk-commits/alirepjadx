package com.fusion.parser.atom.standard;

import com.fusion.nodes.standard.TextNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class TextNodeFactory$buildNode$1$4 extends FunctionReferenceImpl implements Function1<Object, TextNode.Overflow> {
    public TextNodeFactory$buildNode$1$4(Object obj) {
        super(1, obj, TextNode.Overflow.Companion.class, "parse", "parse$fusion_engine_release(Ljava/lang/Object;)Lcom/fusion/nodes/standard/TextNode$Overflow;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final TextNode.Overflow invoke(@Nullable Object obj) {
        return ((TextNode.Overflow.Companion) this.receiver).m33262a(obj);
    }
}
