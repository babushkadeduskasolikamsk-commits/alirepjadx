package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import wa0.AbstractC22720a;

/* renamed from: kotlinx.serialization.protobuf.internal.f */
/* loaded from: classes6.dex */
public final class C18731f extends ProtobufDecoder {

    /* renamed from: k */
    public int f54301k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18731f(AbstractC22720a proto, C18733h reader, InterfaceC21492f descriptor) {
        super(proto, reader, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: Z */
    public String mo60284Z(long j11) {
        throw new SerializationException("Packing only supports primitive number types. The actual reading is for string.");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: a0 */
    public long mo60285a0(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return 19500L;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new SerializationException("Packing only supports primitive number types. The input type however was a struct: " + descriptor);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.f54285d.m60329g()) {
            return -1;
        }
        int i11 = this.f54301k;
        this.f54301k = i11 + 1;
        return i11;
    }
}
