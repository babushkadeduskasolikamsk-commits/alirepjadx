package p315j$.util.stream;

/* renamed from: j$.util.stream.a2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17232a2 extends AbstractC17238b2 {
    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: P0 */
    public final boolean mo56431P0() {
        return false;
    }

    @Override // p315j$.util.stream.BaseStream
    public final BaseStream unordered() {
        return !EnumC17207V2.ORDERED.m56428m(this.f50123m) ? this : new C17216X1(this, EnumC17207V2.f50077r);
    }
}
