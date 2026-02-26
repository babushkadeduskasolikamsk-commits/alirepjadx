package com.fusion.parser.atom.standard;

import com.fusion.nodes.standard.ImageNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class ImageNodeFactory$buildNode$1$6 extends FunctionReferenceImpl implements Function1<Object, ImageNode.AbstractC8824a> {
    public ImageNodeFactory$buildNode$1$6(Object obj) {
        super(1, obj, ImageNode.AbstractC8824a.a.class, "parse", "parse$fusion_engine_release(Ljava/lang/Object;)Lcom/fusion/nodes/standard/ImageNode$AnimationType;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final ImageNode.AbstractC8824a invoke(@Nullable Object obj) {
        return ((ImageNode.AbstractC8824a.a) this.receiver).m33206a(obj);
    }
}
