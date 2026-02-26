package com.fusion.parser.atom.standard;

import com.fusion.nodes.standard.ImageNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class ImageNodeFactory$buildNode$1$7 extends FunctionReferenceImpl implements Function1<Object, ImageNode.AbstractC8825b> {
    public ImageNodeFactory$buildNode$1$7(Object obj) {
        super(1, obj, ImageNode.AbstractC8825b.c.class, "parse", "parse$fusion_engine_release(Ljava/lang/Object;)Lcom/fusion/nodes/standard/ImageNode$Placeholder;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final ImageNode.AbstractC8825b invoke(@Nullable Object obj) {
        return ((ImageNode.AbstractC8825b.c) this.receiver).m33209a(obj);
    }
}
