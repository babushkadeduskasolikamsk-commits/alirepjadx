package p315j$.util.stream;

import java.util.Deque;
import java.util.function.Consumer;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.g1 */
/* loaded from: classes2.dex */
public final class C17262g1 extends AbstractC17267h1 {
    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        InterfaceC17121E0 interfaceC17121E0M56465a;
        if (!m56467c()) {
            return false;
        }
        boolean zTryAdvance = this.f50168d.tryAdvance(consumer);
        if (!zTryAdvance) {
            if (this.f50167c == null && (interfaceC17121E0M56465a = AbstractC17267h1.m56465a(this.f50169e)) != null) {
                Spliterator spliterator = interfaceC17121E0M56465a.spliterator();
                this.f50168d = spliterator;
                return spliterator.tryAdvance(consumer);
            }
            this.f50165a = null;
        }
        return zTryAdvance;
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f50165a == null) {
            return;
        }
        if (this.f50168d == null) {
            Spliterator spliterator = this.f50167c;
            if (spliterator == null) {
                Deque dequeM56466b = m56466b();
                while (true) {
                    InterfaceC17121E0 interfaceC17121E0M56465a = AbstractC17267h1.m56465a(dequeM56466b);
                    if (interfaceC17121E0M56465a != null) {
                        interfaceC17121E0M56465a.forEach(consumer);
                    } else {
                        this.f50165a = null;
                        return;
                    }
                }
            } else {
                spliterator.forEachRemaining(consumer);
            }
        } else {
            while (tryAdvance(consumer)) {
            }
        }
    }
}
