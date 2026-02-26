package p315j$.util;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.stream.InterfaceC17278j2;

/* renamed from: j$.util.r */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17098r implements IntConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f49890a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f49891b;

    public /* synthetic */ C17098r(Consumer consumer, int i11) {
        this.f49890a = i11;
        this.f49891b = consumer;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        switch (this.f49890a) {
            case 0:
                this.f49891b.accept(Integer.valueOf(i11));
                break;
            default:
                ((InterfaceC17278j2) this.f49891b).accept(i11);
                break;
        }
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f49890a) {
        }
        return AbstractC16906a.m55949f(this, intConsumer);
    }
}
