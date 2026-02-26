package p315j$.util.stream;

import java.util.function.Predicate;

/* renamed from: j$.util.stream.m0 */
/* loaded from: classes2.dex */
public final class C17291m0 extends AbstractC17311q0 {

    /* renamed from: c */
    public final /* synthetic */ EnumC17316r0 f50201c;

    /* renamed from: d */
    public final /* synthetic */ Predicate f50202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17291m0(EnumC17316r0 enumC17316r0, Predicate predicate) {
        super(enumC17316r0);
        this.f50201c = enumC17316r0;
        this.f50202d = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.f50234a) {
            return;
        }
        boolean zTest = this.f50202d.test(obj);
        EnumC17316r0 enumC17316r0 = this.f50201c;
        if (zTest == enumC17316r0.f50241a) {
            this.f50234a = true;
            this.f50235b = enumC17316r0.f50242b;
        }
    }
}
