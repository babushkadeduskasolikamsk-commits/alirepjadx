package p315j$.util.stream;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.h1 */
/* loaded from: classes2.dex */
public abstract class AbstractC17267h1 implements Spliterator {

    /* renamed from: a */
    public InterfaceC17121E0 f50165a;

    /* renamed from: b */
    public int f50166b;

    /* renamed from: c */
    public Spliterator f50167c;

    /* renamed from: d */
    public Spliterator f50168d;

    /* renamed from: e */
    public Deque f50169e;

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return 64;
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public AbstractC17267h1(InterfaceC17121E0 interfaceC17121E0) {
        this.f50165a = interfaceC17121E0;
    }

    /* renamed from: b */
    public final Deque m56466b() {
        ArrayDeque arrayDeque = new ArrayDeque(8);
        int iMo56371o = this.f50165a.mo56371o();
        while (true) {
            iMo56371o--;
            if (iMo56371o < this.f50166b) {
                return arrayDeque;
            }
            arrayDeque.addFirst(this.f50165a.mo56360a(iMo56371o));
        }
    }

    /* renamed from: a */
    public static InterfaceC17121E0 m56465a(Deque deque) {
        while (true) {
            ArrayDeque arrayDeque = (ArrayDeque) deque;
            InterfaceC17121E0 interfaceC17121E0 = (InterfaceC17121E0) arrayDeque.pollFirst();
            if (interfaceC17121E0 == null) {
                return null;
            }
            if (interfaceC17121E0.mo56371o() != 0) {
                for (int iMo56371o = interfaceC17121E0.mo56371o() - 1; iMo56371o >= 0; iMo56371o--) {
                    arrayDeque.addFirst(interfaceC17121E0.mo56360a(iMo56371o));
                }
            } else if (interfaceC17121E0.count() > 0) {
                return interfaceC17121E0;
            }
        }
    }

    /* renamed from: c */
    public final boolean m56467c() {
        if (this.f50165a == null) {
            return false;
        }
        if (this.f50168d != null) {
            return true;
        }
        Spliterator spliterator = this.f50167c;
        if (spliterator == null) {
            Deque dequeM56466b = m56466b();
            this.f50169e = dequeM56466b;
            InterfaceC17121E0 interfaceC17121E0M56465a = m56465a(dequeM56466b);
            if (interfaceC17121E0M56465a != null) {
                this.f50168d = interfaceC17121E0M56465a.spliterator();
                return true;
            }
            this.f50165a = null;
            return false;
        }
        this.f50168d = spliterator;
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        InterfaceC17121E0 interfaceC17121E0 = this.f50165a;
        if (interfaceC17121E0 == null || this.f50168d != null) {
            return null;
        }
        Spliterator spliterator = this.f50167c;
        if (spliterator != null) {
            return spliterator.trySplit();
        }
        if (this.f50166b < interfaceC17121E0.mo56371o() - 1) {
            InterfaceC17121E0 interfaceC17121E02 = this.f50165a;
            int i11 = this.f50166b;
            this.f50166b = i11 + 1;
            return interfaceC17121E02.mo56360a(i11).spliterator();
        }
        InterfaceC17121E0 interfaceC17121E0Mo56360a = this.f50165a.mo56360a(this.f50166b);
        this.f50165a = interfaceC17121E0Mo56360a;
        if (interfaceC17121E0Mo56360a.mo56371o() == 0) {
            Spliterator spliterator2 = this.f50165a.spliterator();
            this.f50167c = spliterator2;
            return spliterator2.trySplit();
        }
        InterfaceC17121E0 interfaceC17121E03 = this.f50165a;
        this.f50166b = 1;
        return interfaceC17121E03.mo56360a(0).spliterator();
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        long jCount = 0;
        if (this.f50165a == null) {
            return 0L;
        }
        Spliterator spliterator = this.f50167c;
        if (spliterator != null) {
            return spliterator.estimateSize();
        }
        for (int i11 = this.f50166b; i11 < this.f50165a.mo56371o(); i11++) {
            jCount += this.f50165a.mo56360a(i11).count();
        }
        return jCount;
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17033K trySplit() {
        return (InterfaceC17033K) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17027E trySplit() {
        return (InterfaceC17027E) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17030H trySplit() {
        return (InterfaceC17030H) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17024B trySplit() {
        return (InterfaceC17024B) trySplit();
    }
}
