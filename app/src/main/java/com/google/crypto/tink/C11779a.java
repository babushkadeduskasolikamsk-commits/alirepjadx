package com.google.crypto.tink;

import com.google.crypto.tink.C11781c;
import com.google.crypto.tink.proto.C11817a;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import h30.C15029a;
import j30.C17422t;
import j30.C17428z;
import java.security.GeneralSecurityException;
import x20.AbstractC22897t;
import x20.InterfaceC22878a;
import x20.InterfaceC22889l;
import x20.InterfaceC22890m;

/* renamed from: com.google.crypto.tink.a */
/* loaded from: classes.dex */
public final class C11779a {

    /* renamed from: a */
    public final C11817a f35763a;

    /* renamed from: b */
    public final C15029a f35764b = C15029a.f44447b;

    public C11779a(C11817a c11817a) {
        this.f35763a = c11817a;
    }

    /* renamed from: a */
    public static void m41935a(C17422t c17422t) throws GeneralSecurityException {
        if (c17422t == null || c17422t.m56874K().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* renamed from: b */
    public static void m41936b(C11817a c11817a) throws GeneralSecurityException {
        if (c11817a == null || c11817a.m42024N() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* renamed from: c */
    public static C11817a m41937c(C17422t c17422t, InterfaceC22878a interfaceC22878a, byte[] bArr) throws GeneralSecurityException {
        try {
            C11817a c11817aM42020R = C11817a.m42020R(interfaceC22878a.mo378b(c17422t.m56874K().toByteArray(), bArr), C11893o.m42790b());
            m41936b(c11817aM42020R);
            return c11817aM42020R;
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* renamed from: d */
    public static C17422t m41938d(C11817a c11817a, InterfaceC22878a interfaceC22878a, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrMo377a = interfaceC22878a.mo377a(c11817a.mo42311a(), bArr);
        try {
            if (C11817a.m42020R(interfaceC22878a.mo378b(bArrMo377a, bArr), C11893o.m42790b()).equals(c11817a)) {
                return (C17422t) C17422t.m56872L().m56877y(ByteString.copyFrom(bArrMo377a)).m56878z(AbstractC22897t.m72550b(c11817a)).m42182m();
            }
            throw new GeneralSecurityException("cannot encrypt keyset");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* renamed from: e */
    public static final C11779a m41939e(C11817a c11817a) throws GeneralSecurityException {
        m41936b(c11817a);
        return new C11779a(c11817a);
    }

    /* renamed from: j */
    public static final C11779a m41940j(InterfaceC22889l interfaceC22889l, InterfaceC22878a interfaceC22878a) {
        return m41941k(interfaceC22889l, interfaceC22878a, new byte[0]);
    }

    /* renamed from: k */
    public static final C11779a m41941k(InterfaceC22889l interfaceC22889l, InterfaceC22878a interfaceC22878a, byte[] bArr) throws GeneralSecurityException {
        C17422t c17422tMo49459a = interfaceC22889l.mo49459a();
        m41935a(c17422tMo49459a);
        return new C11779a(m41937c(c17422tMo49459a, interfaceC22878a, bArr));
    }

    /* renamed from: f */
    public C11817a m41942f() {
        return this.f35763a;
    }

    /* renamed from: g */
    public C17428z m41943g() {
        return AbstractC22897t.m72550b(this.f35763a);
    }

    /* renamed from: h */
    public Object m41944h(Class cls) throws GeneralSecurityException {
        Class clsM41987c = AbstractC11786d.m41987c(cls);
        if (clsM41987c != null) {
            return m41945i(cls, clsM41987c);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    /* renamed from: i */
    public final Object m41945i(Class cls, Class cls2) throws GeneralSecurityException {
        AbstractC22897t.m72552d(this.f35763a);
        C11781c.b bVarM41960j = C11781c.m41960j(cls2);
        bVarM41960j.m41972e(this.f35764b);
        for (C11817a.c cVar : this.f35763a.m42025O()) {
            if (cVar.m42043P() == KeyStatusType.ENABLED) {
                Object objM41988d = AbstractC11786d.m41988d(cVar.m42040M(), cls2);
                if (cVar.m42041N() == this.f35763a.m42026P()) {
                    bVarM41960j.m41968a(objM41988d, cVar);
                } else {
                    bVarM41960j.m41969b(objM41988d, cVar);
                }
            }
        }
        return AbstractC11786d.m41998n(bVarM41960j.m41971d(), cls);
    }

    /* renamed from: l */
    public void m41946l(InterfaceC22890m interfaceC22890m, InterfaceC22878a interfaceC22878a) {
        m41947m(interfaceC22890m, interfaceC22878a, new byte[0]);
    }

    /* renamed from: m */
    public void m41947m(InterfaceC22890m interfaceC22890m, InterfaceC22878a interfaceC22878a, byte[] bArr) {
        interfaceC22890m.mo49462b(m41938d(this.f35763a, interfaceC22878a, bArr));
    }

    public String toString() {
        return m41943g().toString();
    }
}
