package p315j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.concurrent.j */
/* loaded from: classes2.dex */
public final class C17062j extends C17068p implements Spliterator {

    /* renamed from: i */
    public final /* synthetic */ int f49804i;

    /* renamed from: j */
    public long f49805j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17062j(C17064l[] c17064lArr, int i11, int i12, int i13, long j11, int i14) {
        super(c17064lArr, i11, i12, i13);
        this.f49804i = i14;
        this.f49805j = j11;
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        switch (this.f49804i) {
            case 0:
                return 4353;
            default:
                return 4352;
        }
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        switch (this.f49804i) {
        }
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        switch (this.f49804i) {
        }
        return AbstractC16906a.m55961r(this, i11);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        switch (this.f49804i) {
            case 0:
                throw new IllegalStateException();
            default:
                throw new IllegalStateException();
        }
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        switch (this.f49804i) {
            case 0:
                int i11 = this.f49822f;
                int i12 = this.f49823g;
                int i13 = (i11 + i12) >>> 1;
                if (i13 <= i11) {
                    return null;
                }
                C17064l[] c17064lArr = this.f49817a;
                this.f49823g = i13;
                long j11 = this.f49805j >>> 1;
                this.f49805j = j11;
                return new C17062j(c17064lArr, this.f49824h, i13, i12, j11, 0);
            default:
                int i14 = this.f49822f;
                int i15 = this.f49823g;
                int i16 = (i14 + i15) >>> 1;
                if (i16 <= i14) {
                    return null;
                }
                C17064l[] c17064lArr2 = this.f49817a;
                this.f49823g = i16;
                long j12 = this.f49805j >>> 1;
                this.f49805j = j12;
                return new C17062j(c17064lArr2, this.f49824h, i16, i15, j12, 1);
        }
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        switch (this.f49804i) {
            case 0:
                consumer.getClass();
                while (true) {
                    C17064l c17064lM56309a = m56309a();
                    if (c17064lM56309a == null) {
                        break;
                    } else {
                        consumer.m56376n(c17064lM56309a.f49810b);
                    }
                }
            default:
                consumer.getClass();
                while (true) {
                    C17064l c17064lM56309a2 = m56309a();
                    if (c17064lM56309a2 == null) {
                        break;
                    } else {
                        consumer.m56376n(c17064lM56309a2.f49811c);
                    }
                }
        }
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        switch (this.f49804i) {
            case 0:
                consumer.getClass();
                C17064l c17064lM56309a = m56309a();
                if (c17064lM56309a != null) {
                    consumer.m56376n(c17064lM56309a.f49810b);
                    break;
                }
                break;
            default:
                consumer.getClass();
                C17064l c17064lM56309a2 = m56309a();
                if (c17064lM56309a2 != null) {
                    consumer.m56376n(c17064lM56309a2.f49811c);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        switch (this.f49804i) {
        }
        return this.f49805j;
    }
}
