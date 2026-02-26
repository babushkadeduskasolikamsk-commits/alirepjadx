package androidx.paging;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public abstract class FlowExtKt {

    /* renamed from: a */
    public static final Object f8325a = new Object();

    /* renamed from: b */
    public static final InterfaceC18294d m10980b(InterfaceC18294d simpleRunningReduce, Function3 operation) {
        Intrinsics.checkNotNullParameter(simpleRunningReduce, "$this$simpleRunningReduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return AbstractC18300f.m58786J(new FlowExtKt$simpleRunningReduce$1(simpleRunningReduce, operation, null));
    }

    /* renamed from: c */
    public static final InterfaceC18294d m10981c(InterfaceC18294d simpleScan, Object obj, Function3 operation) {
        Intrinsics.checkNotNullParameter(simpleScan, "$this$simpleScan");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return AbstractC18300f.m58786J(new FlowExtKt$simpleScan$1(simpleScan, obj, operation, null));
    }

    /* renamed from: d */
    public static final InterfaceC18294d m10982d(InterfaceC18294d simpleTransformLatest, Function3 transform) {
        Intrinsics.checkNotNullParameter(simpleTransformLatest, "$this$simpleTransformLatest");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return SimpleChannelFlowKt.m11150a(new FlowExtKt$simpleTransformLatest$1(simpleTransformLatest, transform, null));
    }
}
