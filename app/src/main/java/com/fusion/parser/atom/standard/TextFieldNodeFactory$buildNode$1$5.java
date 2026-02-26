package com.fusion.parser.atom.standard;

import com.fusion.nodes.standard.TextFieldNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class TextFieldNodeFactory$buildNode$1$5 extends FunctionReferenceImpl implements Function1<Object, TextFieldNode.KeyboardOptions> {
    public TextFieldNodeFactory$buildNode$1$5(Object obj) {
        super(1, obj, TextFieldNode.KeyboardOptions.C8829a.class, "parse", "parse(Ljava/lang/Object;)Lcom/fusion/nodes/standard/TextFieldNode$KeyboardOptions;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final TextFieldNode.KeyboardOptions invoke(@Nullable Object obj) {
        return ((TextFieldNode.KeyboardOptions.C8829a) this.receiver).m33246b(obj);
    }
}
