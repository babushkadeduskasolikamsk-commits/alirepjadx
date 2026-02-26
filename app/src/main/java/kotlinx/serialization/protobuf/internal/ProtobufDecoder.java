package kotlinx.serialization.protobuf.internal;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.modules.AbstractC18721b;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.AbstractC21490d;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ua0.AbstractC22076a;
import ua0.AbstractC22128k1;
import ua0.C22092d0;
import wa0.AbstractC22720a;

/* loaded from: classes3.dex */
public class ProtobufDecoder extends AbstractC18735j {

    /* renamed from: c */
    public final AbstractC22720a f54284c;

    /* renamed from: d */
    public final C18733h f54285d;

    /* renamed from: e */
    public final InterfaceC21492f f54286e;

    /* renamed from: f */
    public int[] f54287f;

    /* renamed from: g */
    public Map f54288g;

    /* renamed from: h */
    public Map f54289h;

    /* renamed from: i */
    public boolean f54290i;

    /* renamed from: j */
    public final C22092d0 f54291j;

    public ProtobufDecoder(AbstractC22720a proto, C18733h reader, InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f54284c = proto;
        this.f54285d = reader;
        this.f54286e = descriptor;
        this.f54291j = new C22092d0(descriptor, new ProtobufDecoder$elementMarker$1(this));
        m60292i0(descriptor);
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j, ta0.InterfaceC21831e
    /* renamed from: F */
    public boolean mo60058F() {
        return !this.f54290i;
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: O */
    public Object mo60274O(InterfaceC20416a deserializer, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        try {
            return deserializer instanceof AbstractC22128k1 ? m60287d0(deserializer, obj) : Intrinsics.areEqual(deserializer.getDescriptor(), AbstractC20722a.m66292c().getDescriptor()) ? m60286c0((byte[]) obj) : deserializer instanceof AbstractC22076a ? ((AbstractC22076a) deserializer).m70409f(this, obj) : deserializer.deserialize(this);
        } catch (ProtobufDecodingException e11) {
            long jM60351K = m60351K();
            if (Intrinsics.areEqual(this.f54286e, deserializer.getDescriptor())) {
                string = "Error while decoding " + this.f54286e.mo68986h();
            } else if (Intrinsics.areEqual(this.f54286e.getKind(), AbstractC21501o.b.f63758a) && !Intrinsics.areEqual(deserializer.getDescriptor().getKind(), AbstractC21501o.c.f63759a)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Error while decoding index ");
                sb2.append(((int) (jM60351K & 2147483647L)) - 1);
                sb2.append(" in repeated field of ");
                sb2.append(deserializer.getDescriptor().mo68986h());
                string = sb2.toString();
            } else if (Intrinsics.areEqual(this.f54286e.getKind(), AbstractC21501o.c.f63759a)) {
                int i11 = ((int) (jM60351K & 2147483647L)) - 1;
                int i12 = i11 / 2;
                string = "Error while decoding " + (i11 % 2 == 0 ? ExperimentGroupDO.COLUMN_KEY : "value") + " of index " + i12 + " in map field of " + deserializer.getDescriptor().mo68986h();
            } else {
                string = "Error while decoding " + deserializer.getDescriptor().mo68986h() + " at proto number " + ((int) (jM60351K & 2147483647L)) + " of " + this.f54286e.mo68986h();
            }
            throw new ProtobufDecodingException(string, e11);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: P */
    public boolean mo60275P(long j11) {
        int iMo60281W = mo60281W(j11);
        if (iMo60281W == 0) {
            return false;
        }
        if (iMo60281W == 1) {
            return true;
        }
        throw new SerializationException("Unexpected boolean value: " + iMo60281W);
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: Q */
    public byte mo60276Q(long j11) {
        return (byte) mo60281W(j11);
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: R */
    public char mo60277R(long j11) {
        return (char) mo60281W(j11);
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: S */
    public double mo60278S(long j11) {
        try {
            return j11 == 19500 ? this.f54285d.m60336n() : this.f54285d.m60335m();
        } catch (ProtobufDecodingException e11) {
            throw new ProtobufDecodingException("Error while decoding proto number " + ((int) (j11 & 2147483647L)) + " of " + this.f54286e.mo68986h(), e11);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: T */
    public int mo60279T(long j11, InterfaceC21492f enumDescription) {
        Intrinsics.checkNotNullParameter(enumDescription, "enumDescription");
        return m60288e0(enumDescription, mo60281W(j11));
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: U */
    public float mo60280U(long j11) {
        try {
            return j11 == 19500 ? this.f54285d.m60338p() : this.f54285d.m60337o();
        } catch (ProtobufDecodingException e11) {
            throw new ProtobufDecodingException("Error while decoding proto number " + ((int) (j11 & 2147483647L)) + " of " + this.f54286e.mo68986h(), e11);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: W */
    public int mo60281W(long j11) {
        try {
            return j11 == 19500 ? this.f54285d.m60340r() : this.f54285d.m60339q(AbstractC18727b.m60313f(j11));
        } catch (ProtobufDecodingException e11) {
            throw new ProtobufDecodingException("Error while decoding proto number " + ((int) (j11 & 2147483647L)) + " of " + this.f54286e.mo68986h(), e11);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: X */
    public long mo60282X(long j11) {
        try {
            return j11 == 19500 ? this.f54285d.m60344v() : this.f54285d.m60342t(AbstractC18727b.m60313f(j11));
        } catch (ProtobufDecodingException e11) {
            throw new ProtobufDecodingException("Error while decoding proto number " + ((int) (j11 & 2147483647L)) + " of " + this.f54286e.mo68986h(), e11);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: Y */
    public short mo60283Y(long j11) {
        return (short) mo60281W(j11);
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: Z */
    public String mo60284Z(long j11) {
        try {
            return j11 == 19500 ? this.f54285d.m60346x() : this.f54285d.m60345w();
        } catch (ProtobufDecodingException e11) {
            throw new ProtobufDecodingException("Error while decoding proto number " + ((int) (j11 & 2147483647L)) + " of " + this.f54286e.mo68986h(), e11);
        }
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: a */
    public AbstractC18721b mo60070a() {
        return this.f54284c.mo65355a();
    }

    @Override // kotlinx.serialization.protobuf.internal.AbstractC18735j
    /* renamed from: a0 */
    public long mo60285a0(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return AbstractC18727b.m60309b(interfaceC21492f, i11);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Integer num;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        try {
            AbstractC21500n kind = descriptor.getKind();
            AbstractC21501o.b bVar = AbstractC21501o.b.f63758a;
            if (Intrinsics.areEqual(kind, bVar)) {
                long jM60351K = m60351K();
                if (!Intrinsics.areEqual(this.f54286e.getKind(), bVar) || jM60351K == 19500 || Intrinsics.areEqual(this.f54286e, descriptor)) {
                    return (this.f54285d.f54304c == ProtoWireType.SIZE_DELIMITED && AbstractC18727b.m60315h(descriptor.mo68985g(0))) ? new C18731f(this.f54284c, new C18733h(this.f54285d.m60330h()), descriptor) : new C18736k(this.f54284c, this.f54285d, jM60351K, descriptor);
                }
                C18733h c18733hM60319c = AbstractC18732g.m60319c(this.f54285d, jM60351K);
                c18733hM60319c.m60347y();
                return new C18736k(this.f54284c, c18733hM60319c, ProtoIntegerType.DEFAULT.getSignature() | 1, descriptor);
            }
            if (!Intrinsics.areEqual(kind, AbstractC21501o.a.f63757a) && !Intrinsics.areEqual(kind, AbstractC21501o.d.f63760a) && !(kind instanceof AbstractC21490d)) {
                if (Intrinsics.areEqual(kind, AbstractC21501o.c.f63759a)) {
                    return new C18728c(this.f54284c, AbstractC18732g.m60320d(this.f54285d, m60351K()), m60351K(), descriptor);
                }
                throw new SerializationException("Primitives are not supported at top-level");
            }
            long jM60351K2 = m60351K();
            if (jM60351K2 == 19500 && Intrinsics.areEqual(this.f54286e, descriptor)) {
                return this;
            }
            if (!AbstractC18727b.m60314g(jM60351K2)) {
                return new ProtobufDecoder(this.f54284c, AbstractC18732g.m60319c(this.f54285d, jM60351K2), descriptor);
            }
            int i11 = ((int) (jM60351K2 & 2147483647L)) - 1;
            Map map = this.f54289h;
            if (map != null && (num = (Integer) map.get(Integer.valueOf(i11))) != null) {
                jM60351K2 = AbstractC18727b.m60316i(jM60351K2, num.intValue());
            }
            return new C18730e(this.f54284c, this.f54285d, jM60351K2, descriptor);
        } catch (ProtobufDecodingException e11) {
            throw new ProtobufDecodingException("Fail to begin structure for " + descriptor.mo68986h() + " in " + this.f54286e.mo68986h() + " at proto number " + ((int) (m60351K() & 2147483647L)), e11);
        }
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: c */
    public void mo60072c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [long] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v8, types: [byte[]] */
    /* renamed from: c0 */
    public final byte[] m60286c0(byte[] bArr) {
        long jM60351K = m60351K();
        try {
            jM60351K = jM60351K == 19500 ? this.f54285d.m60334l() : this.f54285d.m60333k();
            return bArr == null ? jM60351K : ArraysKt.plus(bArr, (byte[]) jM60351K);
        } catch (ProtobufDecodingException e11) {
            throw new ProtobufDecodingException("Error while decoding proto number " + ((int) (jM60351K & 2147483647L)) + " of " + this.f54286e.mo68986h(), e11);
        }
    }

    /* renamed from: d0 */
    public final Object m60287d0(InterfaceC20416a interfaceC20416a, Object obj) {
        Intrinsics.checkNotNull(interfaceC20416a, "null cannot be cast to non-null type kotlinx.serialization.internal.MapLikeSerializer<kotlin.Any?, kotlin.Any?, T of kotlinx.serialization.protobuf.internal.ProtobufDecoder.deserializeMap, *>");
        AbstractC22128k1 abstractC22128k1 = (AbstractC22128k1) interfaceC20416a;
        InterfaceC20417b interfaceC20417bM66299j = AbstractC20722a.m66299j(abstractC22128k1.m70561m(), abstractC22128k1.m70562n());
        Map map = obj instanceof Map ? (Map) obj : null;
        Set setEntrySet = map != null ? map.entrySet() : null;
        InterfaceC20417b interfaceC20417bM66303n = AbstractC20722a.m66303n(interfaceC20417bM66299j);
        Intrinsics.checkNotNull(interfaceC20417bM66303n, "null cannot be cast to non-null type kotlinx.serialization.internal.AbstractCollectionSerializer<kotlin.collections.Map.Entry<kotlin.Any?, kotlin.Any?>, kotlin.collections.Set<kotlin.collections.Map.Entry<kotlin.Any?, kotlin.Any?>>, *>");
        Set<Map.Entry> set = (Set) ((AbstractC22076a) interfaceC20417bM66303n).m70409f(this, setEntrySet);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        for (Map.Entry entry : set) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    /* renamed from: e0 */
    public final int m60288e0(InterfaceC21492f interfaceC21492f, int i11) {
        return (i11 >= interfaceC21492f.mo68982d() || i11 < 0 || AbstractC18727b.m60310c(interfaceC21492f, i11, true) != i11) ? m60289f0(interfaceC21492f, i11) : i11;
    }

    /* renamed from: f0 */
    public final int m60289f0(InterfaceC21492f interfaceC21492f, int i11) {
        int iMo68982d = interfaceC21492f.mo68982d();
        for (int i12 = 0; i12 < iMo68982d; i12++) {
            if (AbstractC18727b.m60310c(interfaceC21492f, i12, true) == i11) {
                return i12;
            }
        }
        throw new ProtobufDecodingException(i11 + " is not among valid " + this.f54286e.mo68986h() + " enum proto numbers", null, 2, null);
    }

    /* renamed from: g0 */
    public final int m60290g0(int i11) {
        int[] iArr = this.f54287f;
        if (iArr == null) {
            return m60291h0(i11);
        }
        if (i11 < 0 || i11 >= iArr.length) {
            return -1;
        }
        return iArr[i11];
    }

    /* renamed from: h0 */
    public final int m60291h0(int i11) {
        Map map = this.f54288g;
        Intrinsics.checkNotNull(map);
        Object obj = map.get(Integer.valueOf(i11));
        if (obj == null) {
            obj = -1;
        }
        return ((Number) obj).intValue();
    }

    /* renamed from: i0 */
    public final void m60292i0(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int iMo68982d = descriptor.mo68982d();
        if (iMo68982d >= 32) {
            m60293j0(descriptor, iMo68982d);
            return;
        }
        int i11 = iMo68982d + 1;
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = -1;
        }
        for (int i13 = 0; i13 < iMo68982d; i13++) {
            int iM60310c = AbstractC18727b.m60310c(descriptor, i13, false);
            if (iM60310c > iMo68982d || iM60310c == -2) {
                m60293j0(descriptor, iMo68982d);
                return;
            }
            iArr[iM60310c] = i13;
        }
        this.f54287f = iArr;
    }

    /* renamed from: j0 */
    public final void m60293j0(InterfaceC21492f interfaceC21492f, int i11) {
        HashMap map = new HashMap(i11, 1.0f);
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (AbstractC18727b.m60310c(interfaceC21492f, i13, false) == -2) {
                List listM60312e = AbstractC18727b.m60312e(interfaceC21492f.mo68985g(i13), mo60070a());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM60312e, 10));
                Iterator it = listM60312e.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((int) (AbstractC18727b.m60309b((InterfaceC21492f) it.next(), 0) & 2147483647L)));
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    m60294k0(map, ((Number) it2.next()).intValue(), i13);
                }
                i12++;
            } else {
                m60294k0(map, AbstractC18727b.m60310c(interfaceC21492f, i13, false), i13);
            }
        }
        if (i12 > 0) {
            this.f54289h = new HashMap(i12, 1.0f);
        }
        this.f54288g = map;
    }

    /* renamed from: k0 */
    public final void m60294k0(Map map, int i11, int i12) {
        map.put(Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* renamed from: l0 */
    public final boolean m60295l0(InterfaceC21492f interfaceC21492f, int i11) {
        if (!interfaceC21492f.mo68987i(i11)) {
            InterfaceC21492f interfaceC21492fMo68985g = interfaceC21492f.mo68985g(i11);
            AbstractC21500n kind = interfaceC21492fMo68985g.getKind();
            if (Intrinsics.areEqual(kind, AbstractC21501o.c.f63759a) || Intrinsics.areEqual(kind, AbstractC21501o.b.f63758a)) {
                this.f54290i = false;
                return true;
            }
            if (interfaceC21492fMo68985g.mo68980b()) {
                this.f54290i = true;
                return true;
            }
        }
        return false;
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Map map;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (true) {
            try {
                int iM60347y = this.f54285d.m60347y();
                if (iM60347y == -1) {
                    return this.f54291j.m70462d();
                }
                if (iM60347y == 0) {
                    throw new SerializationException("0 is not allowed as the protobuf field number in " + descriptor.mo68986h() + ", the input bytes may have been corrupted");
                }
                int iM60290g0 = m60290g0(iM60347y);
                if (iM60290g0 != -1) {
                    if (AbstractC18727b.m60314g(AbstractC18727b.m60309b(descriptor, iM60290g0)) && (map = this.f54289h) != null) {
                    }
                    this.f54291j.m70459a(iM60290g0);
                    return iM60290g0;
                }
                this.f54285d.m60348z();
            } catch (ProtobufDecodingException e11) {
                throw new ProtobufDecodingException("Fail to get element index for " + descriptor.mo68986h() + " in " + this.f54286e.mo68986h(), e11);
            }
        }
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: x */
    public Object mo60089x(InterfaceC20416a deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return mo60274O(deserializer, null);
    }
}
