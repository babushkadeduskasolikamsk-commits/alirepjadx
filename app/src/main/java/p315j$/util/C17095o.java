package p315j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.stream.InterfaceC17278j2;

/* renamed from: j$.util.o */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17095o implements DoubleConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f49886a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f49887b;

    public /* synthetic */ C17095o(Consumer consumer, int i11) {
        this.f49886a = i11;
        this.f49887b = consumer;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d11) {
        switch (this.f49886a) {
            case 0:
                this.f49887b.accept(Double.valueOf(d11));
                break;
            default:
                ((InterfaceC17278j2) this.f49887b).accept(d11);
                break;
        }
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f49886a) {
        }
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }
}
