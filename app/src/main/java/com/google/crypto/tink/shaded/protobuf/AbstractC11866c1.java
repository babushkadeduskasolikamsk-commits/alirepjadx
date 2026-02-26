package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.c1 */
/* loaded from: classes.dex */
public abstract class AbstractC11866c1 {
    /* renamed from: a */
    public abstract void mo42345a(Object obj, int i11, int i12);

    /* renamed from: b */
    public abstract void mo42346b(Object obj, int i11, long j11);

    /* renamed from: c */
    public abstract void mo42347c(Object obj, int i11, Object obj2);

    /* renamed from: d */
    public abstract void mo42348d(Object obj, int i11, ByteString byteString);

    /* renamed from: e */
    public abstract void mo42349e(Object obj, int i11, long j11);

    /* renamed from: f */
    public abstract Object mo42350f(Object obj);

    /* renamed from: g */
    public abstract Object mo42351g(Object obj);

    /* renamed from: h */
    public abstract int mo42352h(Object obj);

    /* renamed from: i */
    public abstract int mo42353i(Object obj);

    /* renamed from: j */
    public abstract void mo42354j(Object obj);

    /* renamed from: k */
    public abstract Object mo42355k(Object obj, Object obj2);

    /* renamed from: l */
    public final void m42356l(Object obj, InterfaceC11910w0 interfaceC11910w0) {
        while (interfaceC11910w0.mo42656A() != Integer.MAX_VALUE && m42357m(obj, interfaceC11910w0)) {
        }
    }

    /* renamed from: m */
    public final boolean m42357m(Object obj, InterfaceC11910w0 interfaceC11910w0) throws InvalidProtocolBufferException {
        int iMo42671a = interfaceC11910w0.mo42671a();
        int iM42267a = WireFormat.m42267a(iMo42671a);
        int iM42268b = WireFormat.m42268b(iMo42671a);
        if (iM42268b == 0) {
            mo42349e(obj, iM42267a, interfaceC11910w0.mo42663H());
            return true;
        }
        if (iM42268b == 1) {
            mo42346b(obj, iM42267a, interfaceC11910w0.mo42672b());
            return true;
        }
        if (iM42268b == 2) {
            mo42348d(obj, iM42267a, interfaceC11910w0.mo42685o());
            return true;
        }
        if (iM42268b != 3) {
            if (iM42268b == 4) {
                return false;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            mo42345a(obj, iM42267a, interfaceC11910w0.mo42691u());
            return true;
        }
        Object objMo42358n = mo42358n();
        int iM42269c = WireFormat.m42269c(iM42267a, 4);
        m42356l(objMo42358n, interfaceC11910w0);
        if (iM42269c != interfaceC11910w0.mo42671a()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        mo42347c(obj, iM42267a, mo42362r(objMo42358n));
        return true;
    }

    /* renamed from: n */
    public abstract Object mo42358n();

    /* renamed from: o */
    public abstract void mo42359o(Object obj, Object obj2);

    /* renamed from: p */
    public abstract void mo42360p(Object obj, Object obj2);

    /* renamed from: q */
    public abstract boolean mo42361q(InterfaceC11910w0 interfaceC11910w0);

    /* renamed from: r */
    public abstract Object mo42362r(Object obj);

    /* renamed from: s */
    public abstract void mo42363s(Object obj, Writer writer);

    /* renamed from: t */
    public abstract void mo42364t(Object obj, Writer writer);
}
