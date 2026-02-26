package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;
import wa0.AbstractC22720a;

/* renamed from: kotlinx.serialization.protobuf.internal.k */
/* loaded from: classes6.dex */
public final class C18736k extends ProtobufDecoder {

    /* renamed from: k */
    public int f54311k;

    /* renamed from: l */
    public final long f54312l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18736k(AbstractC22720a proto, C18733h decoder, long j11, InterfaceC21492f descriptor) {
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f54311k = -1;
        if (j11 == 19500) {
            int iM60340r = this.f54285d.m60340r();
            if (iM60340r < 0) {
                throw new IllegalArgumentException(("Expected positive length for " + descriptor + ", but got " + iM60340r).toString());
            }
            j11 = -iM60340r;
        }
        this.f54312l = j11;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: a0 */
    public long mo60285a0(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        long j11 = this.f54312l;
        if (j11 > 0) {
            return j11;
        }
        return 19500L;
    }

    /* renamed from: m0 */
    public final int m60369m0() {
        long j11 = -this.f54312l;
        int i11 = this.f54311k + 1;
        this.f54311k = i11;
        if (i11 == j11 || this.f54285d.m60329g()) {
            return -1;
        }
        return i11;
    }

    /* renamed from: n0 */
    public final int m60370n0() {
        if ((this.f54311k == -1 ? this.f54285d.f54303b : this.f54285d.m60347y()) != ((int) (this.f54312l & 2147483647L))) {
            this.f54285d.m60332j();
            return -1;
        }
        int i11 = this.f54311k + 1;
        this.f54311k = i11;
        return i11;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f54312l > 0 ? m60370n0() : m60369m0();
    }
}
