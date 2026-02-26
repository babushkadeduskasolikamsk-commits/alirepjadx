package com.google.protobuf;

import com.google.protobuf.InterfaceC12560l0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.google.protobuf.a */
/* loaded from: classes.dex */
public abstract class AbstractC12528a implements InterfaceC12560l0 {
    protected int memoizedHashCode = 0;

    /* renamed from: com.google.protobuf.a$a */
    public static abstract class a implements InterfaceC12560l0.a {
        /* renamed from: m */
        public static void m45197m(Iterable iterable, List list) {
            AbstractC12579v.m45707a(iterable);
            if (!(iterable instanceof InterfaceC12532b0)) {
                if (iterable instanceof InterfaceC12578u0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    m45198n(iterable, list);
                    return;
                }
            }
            List underlyingElements = ((InterfaceC12532b0) iterable).getUnderlyingElements();
            InterfaceC12532b0 interfaceC12532b0 = (InterfaceC12532b0) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC12532b0.size() - size) + " is null.";
                    for (int size2 = interfaceC12532b0.size() - 1; size2 >= size; size2--) {
                        interfaceC12532b0.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ByteString) {
                    interfaceC12532b0.mo45203G((ByteString) obj);
                } else {
                    interfaceC12532b0.add((String) obj);
                }
            }
        }

        /* renamed from: n */
        public static void m45198n(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        /* renamed from: q */
        public static UninitializedMessageException m45199q(InterfaceC12560l0 interfaceC12560l0) {
            return new UninitializedMessageException(interfaceC12560l0);
        }

        @Override // com.google.protobuf.InterfaceC12560l0.a
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public a mo45200k(byte[] bArr) {
            return mo45067p(bArr, 0, bArr.length);
        }

        /* renamed from: p */
        public abstract a mo45067p(byte[] bArr, int i11, int i12);
    }

    /* renamed from: b */
    public static void m45194b(Iterable iterable, List list) {
        a.m45197m(iterable, list);
    }

    @Override // com.google.protobuf.InterfaceC12560l0
    /* renamed from: a */
    public byte[] mo45195a() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamM44953Y = CodedOutputStream.m44953Y(bArr);
            mo45052f(codedOutputStreamM44953Y);
            codedOutputStreamM44953Y.m45003d();
            return bArr;
        } catch (IOException e11) {
            throw new RuntimeException(m45196m("byte array"), e11);
        }
    }

    /* renamed from: g */
    public abstract int mo45053g(InterfaceC12586y0 interfaceC12586y0);

    /* renamed from: m */
    public final String m45196m(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }
}
