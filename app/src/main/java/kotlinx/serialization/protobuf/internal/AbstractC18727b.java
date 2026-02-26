package kotlinx.serialization.protobuf.internal;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.modules.AbstractC18721b;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import kotlinx.serialization.protobuf.ProtoNumber;
import kotlinx.serialization.protobuf.ProtoOneOf;
import kotlinx.serialization.protobuf.ProtoPacked;
import kotlinx.serialization.protobuf.ProtoType;
import sa0.AbstractC21488b;
import sa0.AbstractC21490d;
import sa0.AbstractC21491e;
import sa0.AbstractC21496j;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;

/* renamed from: kotlinx.serialization.protobuf.internal.b */
/* loaded from: classes3.dex */
public abstract class AbstractC18727b {
    /* renamed from: a */
    public static final void m60308a(int i11, int i12, InterfaceC21492f interfaceC21492f) {
        if (i11 > 0) {
            return;
        }
        throw new SerializationException(i11 + " is not allowed in ProtoNumber for property '" + interfaceC21492f.mo68983e(i12) + "' of '" + interfaceC21492f.mo68986h() + "', because protobuf supports field numbers in range 1..2147483647");
    }

    /* renamed from: b */
    public static final long m60309b(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        List listMo68984f = interfaceC21492f.mo68984f(i11);
        int i12 = i11 + 1;
        ProtoIntegerType protoIntegerTypeType = ProtoIntegerType.DEFAULT;
        int size = listMo68984f.size();
        int iNumber = i12;
        boolean z11 = false;
        boolean z12 = false;
        for (int i13 = 0; i13 < size; i13++) {
            Annotation annotation = (Annotation) listMo68984f.get(i13);
            if (annotation instanceof ProtoNumber) {
                iNumber = ((ProtoNumber) annotation).number();
                m60308a(iNumber, i13, interfaceC21492f);
            } else if (annotation instanceof ProtoType) {
                protoIntegerTypeType = ((ProtoType) annotation).type();
            } else if (annotation instanceof ProtoPacked) {
                z12 = true;
            } else if (annotation instanceof ProtoOneOf) {
                z11 = true;
            }
        }
        if (!z11) {
            i12 = iNumber;
        }
        return i12 | (z11 ? 68719476736L : 0L) | (z12 ? 4294967296L : 0L) | protoIntegerTypeType.getSignature();
    }

    /* renamed from: c */
    public static final int m60310c(InterfaceC21492f descriptor, int i11, boolean z11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        List listMo68984f = descriptor.mo68984f(i11);
        if (!z11) {
            i11++;
        }
        int size = listMo68984f.size();
        for (int i12 = 0; i12 < size; i12++) {
            Annotation annotation = (Annotation) listMo68984f.get(i12);
            if (annotation instanceof ProtoOneOf) {
                return -2;
            }
            if (annotation instanceof ProtoNumber) {
                i11 = ((ProtoNumber) annotation).number();
                if (!z11) {
                    m60308a(i11, i12, descriptor);
                }
            }
        }
        return i11;
    }

    /* renamed from: d */
    public static final InterfaceC21492f m60311d(InterfaceC21492f interfaceC21492f, AbstractC18721b serializersModule, int i11) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        Iterator it = m60312e(interfaceC21492f, serializersModule).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((int) (m60309b((InterfaceC21492f) next, 0) & 2147483647L)) == i11) {
                break;
            }
        }
        return (InterfaceC21492f) next;
    }

    /* renamed from: e */
    public static final List m60312e(InterfaceC21492f interfaceC21492f, AbstractC18721b serializersModule) {
        List list;
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        AbstractC21500n kind = interfaceC21492f.getKind();
        if (Intrinsics.areEqual(kind, AbstractC21490d.a.f63724a)) {
            list = AbstractC21488b.m68978c(serializersModule, interfaceC21492f);
        } else {
            if (!Intrinsics.areEqual(kind, AbstractC21490d.b.f63725a)) {
                throw new IllegalArgumentException("Class " + interfaceC21492f.mo68986h() + " should be abstract or sealed or interface to be used as @ProtoOneOf property.");
            }
            list = CollectionsKt.toList(AbstractC21496j.m68997a(interfaceC21492f.mo68985g(1)));
        }
        List<InterfaceC21492f> list2 = list;
        for (InterfaceC21492f interfaceC21492f2 : list2) {
            List listMo68984f = interfaceC21492f2.mo68984f(0);
            if (!(listMo68984f instanceof Collection) || !listMo68984f.isEmpty()) {
                Iterator it = listMo68984f.iterator();
                while (it.hasNext()) {
                    if (((Annotation) it.next()) instanceof ProtoNumber) {
                        break;
                    }
                }
            }
            throw new IllegalArgumentException(interfaceC21492f2.mo68986h() + " implementing oneOf type " + interfaceC21492f.mo68986h() + " should have @ProtoNumber annotation in its single property.");
        }
        return list2;
    }

    /* renamed from: f */
    public static final ProtoIntegerType m60313f(long j11) {
        long j12 = j11 & 25769803776L;
        ProtoIntegerType protoIntegerType = ProtoIntegerType.DEFAULT;
        if (j12 == protoIntegerType.getSignature()) {
            return protoIntegerType;
        }
        ProtoIntegerType protoIntegerType2 = ProtoIntegerType.SIGNED;
        return j12 == protoIntegerType2.getSignature() ? protoIntegerType2 : ProtoIntegerType.FIXED;
    }

    /* renamed from: g */
    public static final boolean m60314g(long j11) {
        return (j11 & 68719476736L) != 0;
    }

    /* renamed from: h */
    public static final boolean m60315h(InterfaceC21492f interfaceC21492f) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        AbstractC21500n kind = interfaceC21492f.getKind();
        return !Intrinsics.areEqual(kind, AbstractC21491e.i.f63734a) && (kind instanceof AbstractC21491e);
    }

    /* renamed from: i */
    public static final long m60316i(long j11, int i11) {
        return (j11 & 1152921500311879680L) | i11;
    }
}
