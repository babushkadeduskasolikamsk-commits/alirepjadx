package kotlinx.coroutines.flow.internal;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.AbstractC18456p0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC18219p;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* loaded from: classes3.dex */
public abstract class ChannelFlow implements InterfaceC18327i {

    /* renamed from: a */
    public final CoroutineContext f53518a;

    /* renamed from: b */
    public final int f53519b;

    /* renamed from: c */
    public final BufferOverflow f53520c;

    public ChannelFlow(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        this.f53518a = coroutineContext;
        this.f53519b = i11;
        this.f53520c = bufferOverflow;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m58846h(ChannelFlow channelFlow, InterfaceC18297e interfaceC18297e, Continuation continuation) {
        Object objM59185f = AbstractC18452o0.m59185f(new ChannelFlow$collect$2(interfaceC18297e, channelFlow, null), continuation);
        return objM59185f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59185f : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        return m58846h(this, interfaceC18297e, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // kotlinx.coroutines.flow.internal.InterfaceC18327i
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kotlinx.coroutines.flow.InterfaceC18294d mo58745d(kotlin.coroutines.CoroutineContext r2, int r3, kotlinx.coroutines.channels.BufferOverflow r4) {
        /*
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1.f53518a
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r0)
            kotlinx.coroutines.channels.BufferOverflow r0 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            if (r4 == r0) goto Lb
            goto L25
        Lb:
            int r4 = r1.f53519b
            r0 = -3
            if (r4 != r0) goto L11
            goto L23
        L11:
            if (r3 != r0) goto L15
        L13:
            r3 = r4
            goto L23
        L15:
            r0 = -2
            if (r4 != r0) goto L19
            goto L23
        L19:
            if (r3 != r0) goto L1c
            goto L13
        L1c:
            int r3 = r3 + r4
            if (r3 < 0) goto L20
            goto L23
        L20:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L23:
            kotlinx.coroutines.channels.BufferOverflow r4 = r1.f53520c
        L25:
            kotlin.coroutines.CoroutineContext r0 = r1.f53518a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L36
            int r0 = r1.f53519b
            if (r3 != r0) goto L36
            kotlinx.coroutines.channels.BufferOverflow r0 = r1.f53520c
            if (r4 != r0) goto L36
            return r1
        L36:
            kotlinx.coroutines.flow.internal.ChannelFlow r2 = r1.mo58632j(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.ChannelFlow.mo58745d(kotlin.coroutines.CoroutineContext, int, kotlinx.coroutines.channels.BufferOverflow):kotlinx.coroutines.flow.d");
    }

    /* renamed from: g */
    public String mo58759g() {
        return null;
    }

    /* renamed from: i */
    public abstract Object mo58631i(InterfaceC18219p interfaceC18219p, Continuation continuation);

    /* renamed from: j */
    public abstract ChannelFlow mo58632j(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow);

    /* renamed from: k */
    public InterfaceC18294d mo58760k() {
        return null;
    }

    /* renamed from: l */
    public final Function2 m58847l() {
        return new ChannelFlow$collectToFun$1(this, null);
    }

    /* renamed from: m */
    public final int m58848m() {
        int i11 = this.f53519b;
        if (i11 == -3) {
            return -2;
        }
        return i11;
    }

    /* renamed from: n */
    public ReceiveChannel mo58761n(InterfaceC18448n0 interfaceC18448n0) {
        return ProduceKt.m58529e(interfaceC18448n0, this.f53518a, m58848m(), this.f53520c, CoroutineStart.ATOMIC, null, m58847l(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo58759g = mo58759g();
        if (strMo58759g != null) {
            arrayList.add(strMo58759g);
        }
        if (this.f53518a != EmptyCoroutineContext.INSTANCE) {
            arrayList.add("context=" + this.f53518a);
        }
        if (this.f53519b != -3) {
            arrayList.add("capacity=" + this.f53519b);
        }
        if (this.f53520c != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f53520c);
        }
        return AbstractC18456p0.m59194a(this) + '[' + CollectionsKt.joinToString$default(arrayList, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, null, 62, null) + ']';
    }
}
