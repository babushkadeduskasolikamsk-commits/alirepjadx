package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;
import wa0.AbstractC22720a;

/* renamed from: kotlinx.serialization.protobuf.internal.c */
/* loaded from: classes6.dex */
public final class C18728c extends ProtobufDecoder {

    /* renamed from: k */
    public final long f54295k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18728c(AbstractC22720a proto, C18733h decoder, long j11, InterfaceC21492f descriptor) {
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f54295k = j11;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: a0 */
    public long mo60285a0(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        if (i11 % 2 == 0) {
            return AbstractC18727b.m60313f(this.f54295k).getSignature() | 1;
        }
        return 2 | AbstractC18727b.m60313f(this.f54295k).getSignature();
    }
}
