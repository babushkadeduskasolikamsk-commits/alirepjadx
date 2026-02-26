package kotlinx.serialization.protobuf.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.protobuf.ProtoNumber;
import sa0.AbstractC21490d;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import wa0.AbstractC22720a;

/* renamed from: kotlinx.serialization.protobuf.internal.d */
/* loaded from: classes6.dex */
public final class C18729d extends ProtobufDecoder {

    /* renamed from: k */
    public final int f54296k;

    /* renamed from: l */
    public boolean f54297l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18729d(AbstractC22720a proto, C18733h decoder, InterfaceC21492f descriptor) {
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor.mo68982d() != 1) {
            throw new IllegalArgumentException(("Implementation of oneOf type " + descriptor.mo68986h() + " should contain only 1 element, but get " + descriptor.mo68982d()).toString());
        }
        List listMo68984f = descriptor.mo68984f(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo68984f) {
            if (obj instanceof ProtoNumber) {
                arrayList.add(obj);
            }
        }
        ProtoNumber protoNumber = (ProtoNumber) CollectionsKt.singleOrNull((List) arrayList);
        if (protoNumber != null) {
            this.f54296k = protoNumber.number();
            return;
        }
        throw new IllegalArgumentException(("Implementation of oneOf type " + descriptor.mo68986h() + " should have @ProtoNumber annotation").toString());
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        AbstractC21500n kind = descriptor.getKind();
        if (!Intrinsics.areEqual(kind, AbstractC21501o.a.f63757a) && !Intrinsics.areEqual(kind, AbstractC21501o.d.f63760a) && !(kind instanceof AbstractC21490d)) {
            throw new SerializationException("Type " + descriptor.getKind() + " cannot be directly child of oneof element");
        }
        long jM60351K = m60351K();
        if (jM60351K == 19500 && Intrinsics.areEqual(this.f54286e, descriptor)) {
            return this;
        }
        if (AbstractC18727b.m60314g(jM60351K)) {
            throw new SerializationException("An oneof element cannot be directly child of another oneof element");
        }
        return new ProtobufDecoder(this.f54284c, AbstractC18732g.m60319c(this.f54285d, jM60351K), descriptor);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.f54297l) {
            return -1;
        }
        this.f54297l = true;
        return 0;
    }
}
