package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0;
import java.io.IOException;

/* renamed from: com.google.crypto.tink.shaded.protobuf.a */
/* loaded from: classes.dex */
public abstract class AbstractC11858a implements InterfaceC11884j0 {
    protected int memoizedHashCode = 0;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.a$a */
    public static abstract class a implements InterfaceC11884j0.a {
        /* renamed from: l */
        public static UninitializedMessageException m42316l(InterfaceC11884j0 interfaceC11884j0) {
            return new UninitializedMessageException(interfaceC11884j0);
        }

        /* renamed from: e */
        public abstract a mo42179e(AbstractC11858a abstractC11858a);

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a mo42320u1(InterfaceC11884j0 interfaceC11884j0) {
            if (getDefaultInstanceForType().getClass().isInstance(interfaceC11884j0)) {
                return mo42179e((AbstractC11858a) interfaceC11884j0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a mo42319k(byte[] bArr) {
            return mo42181j(bArr, 0, bArr.length);
        }

        /* renamed from: j */
        public abstract a mo42181j(byte[] bArr, int i11, int i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0
    /* renamed from: a */
    public byte[] mo42311a() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamM42078V = CodedOutputStream.m42078V(bArr);
            mo42168d(codedOutputStreamM42078V);
            codedOutputStreamM42078V.m42121d();
            return bArr;
        } catch (IOException e11) {
            throw new RuntimeException(m42314f("byte array"), e11);
        }
    }

    /* renamed from: b */
    public abstract int mo42167b();

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0
    /* renamed from: c */
    public ByteString mo42312c() {
        try {
            ByteString.C11824g c11824gNewCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            mo42168d(c11824gNewCodedBuilder.m42056b());
            return c11824gNewCodedBuilder.m42055a();
        } catch (IOException e11) {
            throw new RuntimeException(m42314f("ByteString"), e11);
        }
    }

    /* renamed from: e */
    public int m42313e(InterfaceC11912x0 interfaceC11912x0) {
        int iMo42167b = mo42167b();
        if (iMo42167b != -1) {
            return iMo42167b;
        }
        int iMo42745d = interfaceC11912x0.mo42745d(this);
        mo42169h(iMo42745d);
        return iMo42745d;
    }

    /* renamed from: f */
    public final String m42314f(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* renamed from: g */
    public UninitializedMessageException m42315g() {
        return new UninitializedMessageException(this);
    }

    /* renamed from: h */
    public abstract void mo42169h(int i11);
}
