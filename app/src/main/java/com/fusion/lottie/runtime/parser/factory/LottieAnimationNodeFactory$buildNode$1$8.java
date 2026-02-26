package com.fusion.lottie.runtime.parser.factory;

import com.fusion.lottie.runtime.parser.node.LottieAnimationNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LottieAnimationNodeFactory$buildNode$1$8 extends FunctionReferenceImpl implements Function1<Object, LottieAnimationNode.BackgroundBehavior> {
    public LottieAnimationNodeFactory$buildNode$1$8(Object obj) {
        super(1, obj, LottieAnimationNode.BackgroundBehavior.Companion.class, "parse", "parse$lottie_runtime_release(Ljava/lang/Object;)Lcom/fusion/lottie/runtime/parser/node/LottieAnimationNode$BackgroundBehavior;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final LottieAnimationNode.BackgroundBehavior invoke(@Nullable Object obj) {
        return ((LottieAnimationNode.BackgroundBehavior.Companion) this.receiver).m33040a(obj);
    }
}
