package androidx.paging;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public abstract class CancelableChannelFlowKt {
    /* renamed from: a */
    public static final InterfaceC18294d m10960a(InterfaceC18512v1 controller, Function2 block) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(block, "block");
        return SimpleChannelFlowKt.m11150a(new CancelableChannelFlowKt$cancelableChannelFlow$1(controller, block, null));
    }
}
