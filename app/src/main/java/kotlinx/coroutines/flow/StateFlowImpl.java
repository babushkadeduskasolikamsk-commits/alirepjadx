package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractC18319a;
import kotlinx.coroutines.flow.internal.AbstractC18321c;
import kotlinx.coroutines.flow.internal.AbstractC18330l;
import kotlinx.coroutines.flow.internal.InterfaceC18327i;
import kotlinx.coroutines.internal.C18394c0;

/* loaded from: classes3.dex */
public final class StateFlowImpl extends AbstractC18319a implements InterfaceC18369w0, InterfaceC18285a, InterfaceC18327i {

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53499f = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: e */
    public int f53500e;

    public StateFlowImpl(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Path cross not found for [B:29:0x008f, B:45:0x00c5], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:33:0x009e, B:35:0x00a4], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:35:0x00a4, B:33:0x009e], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:35:0x00a4, B:43:0x00bf], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:45:0x00c5, B:29:0x008f], limit reached: 48 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d5 -> B:29:0x008f). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.InterfaceC18287a1, kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo7947a(kotlinx.coroutines.flow.InterfaceC18297e r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StateFlowImpl.mo7947a(kotlinx.coroutines.flow.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18367v0
    /* renamed from: b */
    public boolean mo58744b(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC18327i
    /* renamed from: d */
    public InterfaceC18294d mo58745d(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return AbstractC18311i1.m58845d(this, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18369w0
    /* renamed from: e */
    public boolean mo58754e(Object obj, Object obj2) {
        if (obj == null) {
            obj = AbstractC18330l.f53560a;
        }
        if (obj2 == null) {
            obj2 = AbstractC18330l.f53560a;
        }
        return m58757r(obj, obj2);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18367v0, kotlinx.coroutines.flow.InterfaceC18297e
    public Object emit(Object obj, Continuation continuation) {
        setValue(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18367v0
    /* renamed from: f */
    public void mo58746f() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18369w0, kotlinx.coroutines.flow.InterfaceC18308h1
    public Object getValue() {
        C18394c0 c18394c0 = AbstractC18330l.f53560a;
        Object obj = f53499f.get(this);
        if (obj == c18394c0) {
            return null;
        }
        return obj;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC18319a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C18340j1 mo58747j() {
        return new C18340j1();
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC18319a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C18340j1[] mo58748k(int i11) {
        return new C18340j1[i11];
    }

    /* renamed from: r */
    public final boolean m58757r(Object obj, Object obj2) {
        int i11;
        AbstractC18321c[] abstractC18321cArrM58867n;
        synchronized (this) {
            Object obj3 = f53499f.get(this);
            if (obj != null && !Intrinsics.areEqual(obj3, obj)) {
                return false;
            }
            if (Intrinsics.areEqual(obj3, obj2)) {
                return true;
            }
            f53499f.set(this, obj2);
            int i12 = this.f53500e;
            if ((i12 & 1) != 0) {
                this.f53500e = i12 + 2;
                return true;
            }
            int i13 = i12 + 1;
            this.f53500e = i13;
            AbstractC18321c[] abstractC18321cArrM58867n2 = m58867n();
            Unit unit = Unit.INSTANCE;
            while (true) {
                C18340j1[] c18340j1Arr = (C18340j1[]) abstractC18321cArrM58867n2;
                if (c18340j1Arr != null) {
                    for (C18340j1 c18340j1 : c18340j1Arr) {
                        if (c18340j1 != null) {
                            c18340j1.m58885g();
                        }
                    }
                }
                synchronized (this) {
                    i11 = this.f53500e;
                    if (i11 == i13) {
                        this.f53500e = i13 + 1;
                        return true;
                    }
                    abstractC18321cArrM58867n = m58867n();
                    Unit unit2 = Unit.INSTANCE;
                }
                abstractC18321cArrM58867n2 = abstractC18321cArrM58867n;
                i13 = i11;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18369w0
    public void setValue(Object obj) {
        if (obj == null) {
            obj = AbstractC18330l.f53560a;
        }
        m58757r(null, obj);
    }
}
