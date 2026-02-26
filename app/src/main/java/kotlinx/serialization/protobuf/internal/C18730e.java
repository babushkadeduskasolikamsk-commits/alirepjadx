package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import wa0.AbstractC22720a;

/* renamed from: kotlinx.serialization.protobuf.internal.e */
/* loaded from: classes6.dex */
public final class C18730e extends ProtobufDecoder {

    /* renamed from: k */
    public final long f54298k;

    /* renamed from: l */
    public boolean f54299l;

    /* renamed from: m */
    public boolean f54300m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18730e(AbstractC22720a proto, C18733h decoder, long j11, InterfaceC21492f descriptor) {
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f54298k = j11;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: Z */
    public String mo60284Z(long j11) {
        String strMo68986h;
        if (j11 != 19501) {
            return super.mo60284Z(j11);
        }
        InterfaceC21492f interfaceC21492fM60311d = AbstractC18727b.m60311d(this.f54286e, mo60070a(), (int) (this.f54298k & 2147483647L));
        if (interfaceC21492fM60311d != null && (strMo68986h = interfaceC21492fM60311d.mo68986h()) != null) {
            return strMo68986h;
        }
        throw new SerializationException("Cannot find a subclass of " + this.f54286e.mo68986h() + " annotated with @ProtoNumber(" + ((int) (this.f54298k & 2147483647L)) + ").");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: a0 */
    public long mo60285a0(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        if (i11 == 0) {
            return 19501L;
        }
        return AbstractC18727b.m60309b(interfaceC21492f, 0);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return Intrinsics.areEqual(descriptor, this.f54286e) ? this : new C18729d(this.f54284c, this.f54285d, descriptor);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.f54299l) {
            this.f54299l = true;
            return 0;
        }
        if (this.f54300m) {
            return -1;
        }
        this.f54300m = true;
        return 1;
    }
}
