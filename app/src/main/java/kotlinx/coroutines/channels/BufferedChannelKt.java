package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.internal.AbstractC18400f0;
import kotlinx.coroutines.internal.C18394c0;

/* loaded from: classes3.dex */
public abstract class BufferedChannelKt {

    /* renamed from: a */
    public static final C18214k f53332a = new C18214k(-1, null, null, 0);

    /* renamed from: b */
    public static final int f53333b = AbstractC18400f0.m59014e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* renamed from: c */
    public static final int f53334c = AbstractC18400f0.m59014e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* renamed from: d */
    public static final C18394c0 f53335d = new C18394c0("BUFFERED");

    /* renamed from: e */
    public static final C18394c0 f53336e = new C18394c0("SHOULD_BUFFER");

    /* renamed from: f */
    public static final C18394c0 f53337f = new C18394c0("S_RESUMING_BY_RCV");

    /* renamed from: g */
    public static final C18394c0 f53338g = new C18394c0("RESUMING_BY_EB");

    /* renamed from: h */
    public static final C18394c0 f53339h = new C18394c0("POISONED");

    /* renamed from: i */
    public static final C18394c0 f53340i = new C18394c0("DONE_RCV");

    /* renamed from: j */
    public static final C18394c0 f53341j = new C18394c0("INTERRUPTED_SEND");

    /* renamed from: k */
    public static final C18394c0 f53342k = new C18394c0("INTERRUPTED_RCV");

    /* renamed from: l */
    public static final C18394c0 f53343l = new C18394c0("CHANNEL_CLOSED");

    /* renamed from: m */
    public static final C18394c0 f53344m = new C18394c0("SUSPEND");

    /* renamed from: n */
    public static final C18394c0 f53345n = new C18394c0("SUSPEND_NO_WAITER");

    /* renamed from: o */
    public static final C18394c0 f53346o = new C18394c0("FAILED");

    /* renamed from: p */
    public static final C18394c0 f53347p = new C18394c0("NO_RECEIVE_RESULT");

    /* renamed from: q */
    public static final C18394c0 f53348q = new C18394c0("CLOSE_HANDLER_CLOSED");

    /* renamed from: r */
    public static final C18394c0 f53349r = new C18394c0("CLOSE_HANDLER_INVOKED");

    /* renamed from: s */
    public static final C18394c0 f53350s = new C18394c0("NO_CLOSE_CAUSE");

    /* renamed from: A */
    public static final long m58470A(int i11) {
        if (i11 != 0) {
            return i11 != Integer.MAX_VALUE ? i11 : LongCompanionObject.MAX_VALUE;
        }
        return 0L;
    }

    /* renamed from: B */
    public static final boolean m58471B(InterfaceC18443m interfaceC18443m, Object obj, Function3 function3) {
        Object objMo59126A = interfaceC18443m.mo59126A(obj, null, function3);
        if (objMo59126A == null) {
            return false;
        }
        interfaceC18443m.mo59127D(objMo59126A);
        return true;
    }

    /* renamed from: C */
    public static /* synthetic */ boolean m58472C(InterfaceC18443m interfaceC18443m, Object obj, Function3 function3, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            function3 = null;
        }
        return m58471B(interfaceC18443m, obj, function3);
    }

    /* renamed from: v */
    public static final long m58494v(long j11, boolean z11) {
        return (z11 ? 4611686018427387904L : 0L) + j11;
    }

    /* renamed from: w */
    public static final long m58495w(long j11, int i11) {
        return (i11 << 60) + j11;
    }

    /* renamed from: x */
    public static final C18214k m58496x(long j11, C18214k c18214k) {
        return new C18214k(j11, c18214k, c18214k.m58572y(), 0);
    }

    /* renamed from: y */
    public static final KFunction m58497y() {
        return BufferedChannelKt$createSegmentFunction$1.INSTANCE;
    }

    /* renamed from: z */
    public static final C18394c0 m58498z() {
        return f53343l;
    }
}
