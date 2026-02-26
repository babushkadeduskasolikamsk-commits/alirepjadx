package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC18186a;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.selects.InterfaceC18482g;

/* renamed from: kotlinx.coroutines.channels.h */
/* loaded from: classes6.dex */
public abstract class AbstractC18211h extends AbstractC18186a implements InterfaceC18210g {

    /* renamed from: d */
    public final InterfaceC18210g f53364d;

    public AbstractC18211h(CoroutineContext coroutineContext, InterfaceC18210g interfaceC18210g, boolean z11, boolean z12) {
        super(coroutineContext, z11, z12);
        this.f53364d = interfaceC18210g;
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: B */
    public Object mo11151B(Object obj, Continuation continuation) {
        return this.f53364d.mo11151B(obj, continuation);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: C */
    public boolean mo58381C() {
        return this.f53364d.mo58381C();
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: V */
    public void mo58247V(Throwable th2) {
        CancellationException cancellationExceptionM58217T0 = JobSupport.m58217T0(this, th2, null, 1, null);
        this.f53364d.mo58417b(cancellationExceptionM58217T0);
        m58244T(cancellationExceptionM58217T0);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: b */
    public final void mo58259b(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(mo58253Y(), null, this);
        }
        mo58247V(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: d */
    public void mo11153d(Function1 function1) {
        this.f53364d.mo11153d(function1);
    }

    /* renamed from: e1 */
    public final InterfaceC18210g m58542e1() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: f */
    public Object mo58426f(Object obj) {
        return this.f53364d.mo58426f(obj);
    }

    /* renamed from: f1 */
    public final InterfaceC18210g m58543f1() {
        return this.f53364d;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public ChannelIterator iterator() {
        return this.f53364d.iterator();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    public boolean offer(Object obj) {
        return this.f53364d.offer(obj);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: r */
    public InterfaceC18482g mo58442r() {
        return this.f53364d.mo58442r();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: t */
    public InterfaceC18482g mo58446t() {
        return this.f53364d.mo58446t();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: u */
    public Object mo58448u() {
        return this.f53364d.mo58448u();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: v */
    public Object mo58451v(Continuation continuation) {
        Object objMo58451v = this.f53364d.mo58451v(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objMo58451v;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: y */
    public Object mo58457y(Continuation continuation) {
        return this.f53364d.mo58457y(continuation);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: z */
    public boolean mo11154z(Throwable th2) {
        return this.f53364d.mo11154z(th2);
    }
}
