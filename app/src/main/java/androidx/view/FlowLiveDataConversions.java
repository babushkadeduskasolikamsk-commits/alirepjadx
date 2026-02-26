package androidx.view;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public abstract class FlowLiveDataConversions {
    /* renamed from: a */
    public static final InterfaceC18294d m10251a(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return AbstractC18300f.m58828o(AbstractC18300f.m58817h(new FlowLiveDataConversions$asFlow$1(liveData, null)));
    }
}
