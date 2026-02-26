package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.A3 */
/* loaded from: classes2.dex */
public final class C17104A3 extends AbstractC17114C3 implements Spliterator, Consumer {

    /* renamed from: f */
    public Object f49896f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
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

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        this.f49896f = obj;
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        while (m56358f() != EnumC17109B3.NO_MORE && this.f49911a.tryAdvance(this)) {
            if (m56357a(1L) == 1) {
                consumer.m56376n(this.f49896f);
                this.f49896f = null;
                return true;
            }
        }
        return false;
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        C17244c3 c17244c3 = null;
        while (true) {
            EnumC17109B3 enumC17109B3M56358f = m56358f();
            if (enumC17109B3M56358f == EnumC17109B3.NO_MORE) {
                return;
            }
            EnumC17109B3 enumC17109B3 = EnumC17109B3.MAYBE_MORE;
            Spliterator spliterator = this.f49911a;
            if (enumC17109B3M56358f == enumC17109B3) {
                int i11 = this.f49913c;
                if (c17244c3 == null) {
                    c17244c3 = new C17244c3(i11);
                } else {
                    c17244c3.f50156a = 0;
                }
                long j11 = 0;
                while (spliterator.tryAdvance(c17244c3)) {
                    j11++;
                    if (j11 >= i11) {
                        break;
                    }
                }
                if (j11 == 0) {
                    return;
                }
                long jM56357a = m56357a(j11);
                for (int i12 = 0; i12 < jM56357a; i12++) {
                    consumer.m56376n(c17244c3.f50144b[i12]);
                }
            } else {
                spliterator.forEachRemaining(consumer);
                return;
            }
        }
    }

    @Override // p315j$.util.stream.AbstractC17114C3
    /* renamed from: b */
    public final Spliterator mo56347b(Spliterator spliterator) {
        return new C17104A3(spliterator, this);
    }
}
