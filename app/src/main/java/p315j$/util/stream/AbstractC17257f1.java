package p315j$.util.stream;

import java.util.Deque;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.f1 */
/* loaded from: classes2.dex */
public abstract class AbstractC17257f1 extends AbstractC17267h1 implements InterfaceC17033K {
    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(Object obj) {
        InterfaceC17116D0 interfaceC17116D0;
        if (!m56467c()) {
            return false;
        }
        boolean zTryAdvance = ((InterfaceC17033K) this.f50168d).tryAdvance(obj);
        if (!zTryAdvance) {
            if (this.f50167c == null && (interfaceC17116D0 = (InterfaceC17116D0) AbstractC17267h1.m56465a(this.f50169e)) != null) {
                InterfaceC17033K interfaceC17033KSpliterator = interfaceC17116D0.spliterator();
                this.f50168d = interfaceC17033KSpliterator;
                return interfaceC17033KSpliterator.tryAdvance(obj);
            }
            this.f50165a = null;
        }
        return zTryAdvance;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(Object obj) {
        if (this.f50165a == null) {
            return;
        }
        if (this.f50168d == null) {
            Spliterator spliterator = this.f50167c;
            if (spliterator == null) {
                Deque dequeM56466b = m56466b();
                while (true) {
                    InterfaceC17116D0 interfaceC17116D0 = (InterfaceC17116D0) AbstractC17267h1.m56465a(dequeM56466b);
                    if (interfaceC17116D0 != null) {
                        interfaceC17116D0.mo56363g(obj);
                    } else {
                        this.f50165a = null;
                        return;
                    }
                }
            } else {
                ((InterfaceC17033K) spliterator).forEachRemaining(obj);
            }
        } else {
            while (tryAdvance(obj)) {
            }
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
