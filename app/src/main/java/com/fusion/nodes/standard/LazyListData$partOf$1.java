package com.fusion.nodes.standard;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"T", "Lcom/fusion/nodes/standard/g;", "it", "", "invoke", "(Lcom/fusion/nodes/standard/g;)Ljava/lang/CharSequence;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLazyListData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListData.kt\ncom/fusion/nodes/standard/LazyListData$partOf$1\n*L\n1#1,218:1\n*E\n"})
/* loaded from: classes4.dex */
public final class LazyListData$partOf$1 extends Lambda implements Function1<C8844g, CharSequence> {
    public static final LazyListData$partOf$1 INSTANCE = new LazyListData$partOf$1();

    public LazyListData$partOf$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final CharSequence invoke(@NotNull C8844g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.m33311h());
    }
}
