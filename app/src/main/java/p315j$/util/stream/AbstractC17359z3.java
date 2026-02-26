package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.z3 */
/* loaded from: classes2.dex */
public abstract class AbstractC17359z3 extends AbstractC17114C3 implements InterfaceC17033K {
    /* renamed from: g */
    public abstract void mo56539g(Object obj);

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    /* renamed from: i */
    public abstract AbstractC17239b3 mo56540i(int i11);

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        while (m56358f() != EnumC17109B3.NO_MORE && ((InterfaceC17033K) this.f49911a).tryAdvance(this)) {
            if (m56357a(1L) == 1) {
                mo56539g(obj);
                return true;
            }
        }
        return false;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        AbstractC17239b3 abstractC17239b3Mo56540i = null;
        while (true) {
            EnumC17109B3 enumC17109B3M56358f = m56358f();
            if (enumC17109B3M56358f == EnumC17109B3.NO_MORE) {
                return;
            }
            EnumC17109B3 enumC17109B3 = EnumC17109B3.MAYBE_MORE;
            Spliterator spliterator = this.f49911a;
            if (enumC17109B3M56358f == enumC17109B3) {
                int i11 = this.f49913c;
                if (abstractC17239b3Mo56540i == null) {
                    abstractC17239b3Mo56540i = mo56540i(i11);
                } else {
                    abstractC17239b3Mo56540i.f50138b = 0;
                }
                long j11 = 0;
                while (((InterfaceC17033K) spliterator).tryAdvance(abstractC17239b3Mo56540i)) {
                    j11++;
                    if (j11 >= i11) {
                        break;
                    }
                }
                if (j11 == 0) {
                    return;
                } else {
                    abstractC17239b3Mo56540i.mo56437a(obj, m56357a(j11));
                }
            } else {
                ((InterfaceC17033K) spliterator).forEachRemaining(obj);
                return;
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
