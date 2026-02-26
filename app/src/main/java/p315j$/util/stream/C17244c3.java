package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.c3 */
/* loaded from: classes2.dex */
public final class C17244c3 extends AbstractC17249d3 implements Consumer {

    /* renamed from: b */
    public final Object[] f50144b;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public C17244c3(int i11) {
        this.f50144b = new Object[i11];
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f50156a;
        this.f50156a = i11 + 1;
        this.f50144b[i11] = obj;
    }
}
