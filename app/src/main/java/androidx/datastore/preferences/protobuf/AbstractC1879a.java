package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InterfaceC1914m0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.a */
/* loaded from: classes3.dex */
public abstract class AbstractC1879a implements InterfaceC1914m0 {
    protected int memoizedHashCode = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.a$a */
    public static abstract class a implements InterfaceC1914m0.a {
        /* renamed from: d */
        public static void m8434d(Iterable iterable, List list) {
            AbstractC1933w.m9076a(iterable);
            if (!(iterable instanceof InterfaceC1880a0)) {
                if (iterable instanceof InterfaceC1932v0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    m8435e(iterable, list);
                    return;
                }
            }
            List underlyingElements = ((InterfaceC1880a0) iterable).getUnderlyingElements();
            InterfaceC1880a0 interfaceC1880a0 = (InterfaceC1880a0) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC1880a0.size() - size) + " is null.";
                    for (int size2 = interfaceC1880a0.size() - 1; size2 >= size; size2--) {
                        interfaceC1880a0.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ByteString) {
                    interfaceC1880a0.m8439f1((ByteString) obj);
                } else if (obj instanceof byte[]) {
                    interfaceC1880a0.m8439f1(ByteString.copyFrom((byte[]) obj));
                } else {
                    interfaceC1880a0.add((String) obj);
                }
            }
        }

        /* renamed from: e */
        public static void m8435e(Iterable iterable, List list) {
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

        /* renamed from: j */
        public static UninitializedMessageException m8436j(InterfaceC1914m0 interfaceC1914m0) {
            return new UninitializedMessageException(interfaceC1914m0);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC1914m0.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a mo8438k(byte[] bArr) {
            return mo8302h(bArr, 0, bArr.length);
        }

        /* renamed from: h */
        public abstract a mo8302h(byte[] bArr, int i11, int i12);
    }

    /* renamed from: b */
    public static void m8429b(Iterable iterable, List list) {
        a.m8434d(iterable, list);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1914m0
    /* renamed from: a */
    public byte[] mo8430a() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamM8173b0 = CodedOutputStream.m8173b0(bArr);
            mo8285c(codedOutputStreamM8173b0);
            codedOutputStreamM8173b0.m8224d();
            return bArr;
        } catch (IOException e11) {
            throw new RuntimeException(m8431e("byte array"), e11);
        }
    }

    /* renamed from: d */
    public abstract int mo8286d(InterfaceC1881a1 interfaceC1881a1);

    /* renamed from: e */
    public final String m8431e(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* renamed from: f */
    public UninitializedMessageException m8432f() {
        return new UninitializedMessageException(this);
    }

    /* renamed from: g */
    public void m8433g(OutputStream outputStream) {
        CodedOutputStream codedOutputStreamM8172a0 = CodedOutputStream.m8172a0(outputStream, CodedOutputStream.m8153E(getSerializedSize()));
        mo8285c(codedOutputStreamM8172a0);
        codedOutputStreamM8172a0.mo8220X();
    }
}
