package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.E3 */
/* loaded from: classes2.dex */
public final class C17124E3 extends AbstractC17217X2 {
    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: e */
    public final AbstractC17217X2 mo56373e(Spliterator spliterator) {
        return new C17124E3(this.f50097b, spliterator, this.f50096a);
    }

    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: d */
    public final void mo56372d() {
        C17197T2 c17197t2 = new C17197T2();
        this.f50103h = c17197t2;
        Objects.requireNonNull(c17197t2);
        this.f50100e = this.f50097b.mo56446F0(new C17119D3(c17197t2, 0));
        this.f50101f = new C17086g(this, 12);
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Object obj;
        Objects.requireNonNull(consumer);
        boolean zM56434a = m56434a();
        if (!zM56434a) {
            return zM56434a;
        }
        C17197T2 c17197t2 = (C17197T2) this.f50103h;
        long j11 = this.f50102g;
        if (c17197t2.f50141c != 0) {
            if (j11 >= c17197t2.count()) {
                throw new IndexOutOfBoundsException(Long.toString(j11));
            }
            for (int i11 = 0; i11 <= c17197t2.f50141c; i11++) {
                long j12 = c17197t2.f50142d[i11];
                Object[] objArr = c17197t2.f50045f[i11];
                if (j11 < objArr.length + j12) {
                    obj = objArr[(int) (j11 - j12)];
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(j11));
        }
        if (j11 < c17197t2.f50140b) {
            obj = c17197t2.f50044e[(int) j11];
        } else {
            throw new IndexOutOfBoundsException(Long.toString(j11));
        }
        consumer.m56376n(obj);
        return zM56434a;
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f50103h == null && !this.f50104i) {
            Objects.requireNonNull(consumer);
            m56436c();
            Objects.requireNonNull(consumer);
            C17119D3 c17119d3 = new C17119D3(consumer, 1);
            this.f50097b.mo56445E0(this.f50099d, c17119d3);
            this.f50104i = true;
            return;
        }
        while (tryAdvance(consumer)) {
        }
    }
}
