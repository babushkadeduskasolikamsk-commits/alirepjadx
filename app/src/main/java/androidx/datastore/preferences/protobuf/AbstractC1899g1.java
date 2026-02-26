package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.g1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1899g1 {

    /* renamed from: a */
    public static volatile int f6752a = 100;

    /* renamed from: a */
    public abstract void mo8617a(Object obj, int i11, int i12);

    /* renamed from: b */
    public abstract void mo8618b(Object obj, int i11, long j11);

    /* renamed from: c */
    public abstract void mo8619c(Object obj, int i11, Object obj2);

    /* renamed from: d */
    public abstract void mo8620d(Object obj, int i11, ByteString byteString);

    /* renamed from: e */
    public abstract void mo8621e(Object obj, int i11, long j11);

    /* renamed from: f */
    public abstract Object mo8622f(Object obj);

    /* renamed from: g */
    public abstract Object mo8623g(Object obj);

    /* renamed from: h */
    public abstract int mo8624h(Object obj);

    /* renamed from: i */
    public abstract int mo8625i(Object obj);

    /* renamed from: j */
    public abstract void mo8626j(Object obj);

    /* renamed from: k */
    public abstract Object mo8627k(Object obj, Object obj2);

    /* renamed from: l */
    public final void m8628l(Object obj, InterfaceC1940z0 interfaceC1940z0, int i11) {
        while (interfaceC1940z0.mo8780A() != Integer.MAX_VALUE && m8629m(obj, interfaceC1940z0, i11)) {
        }
    }

    /* renamed from: m */
    public final boolean m8629m(Object obj, InterfaceC1940z0 interfaceC1940z0, int i11) throws InvalidProtocolBufferException {
        int iMo8805a = interfaceC1940z0.mo8805a();
        int iM8385a = WireFormat.m8385a(iMo8805a);
        int iM8386b = WireFormat.m8386b(iMo8805a);
        if (iM8386b == 0) {
            mo8621e(obj, iM8385a, interfaceC1940z0.mo8787H());
            return true;
        }
        if (iM8386b == 1) {
            mo8618b(obj, iM8385a, interfaceC1940z0.mo8806b());
            return true;
        }
        if (iM8386b == 2) {
            mo8620d(obj, iM8385a, interfaceC1940z0.mo8819o());
            return true;
        }
        if (iM8386b != 3) {
            if (iM8386b == 4) {
                return false;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            mo8617a(obj, iM8385a, interfaceC1940z0.mo8825u());
            return true;
        }
        Object objMo8630n = mo8630n();
        int iM8387c = WireFormat.m8387c(iM8385a, 4);
        int i12 = i11 + 1;
        if (i12 >= f6752a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        m8628l(objMo8630n, interfaceC1940z0, i12);
        if (iM8387c != interfaceC1940z0.mo8805a()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        mo8619c(obj, iM8385a, mo8634r(objMo8630n));
        return true;
    }

    /* renamed from: n */
    public abstract Object mo8630n();

    /* renamed from: o */
    public abstract void mo8631o(Object obj, Object obj2);

    /* renamed from: p */
    public abstract void mo8632p(Object obj, Object obj2);

    /* renamed from: q */
    public abstract boolean mo8633q(InterfaceC1940z0 interfaceC1940z0);

    /* renamed from: r */
    public abstract Object mo8634r(Object obj);

    /* renamed from: s */
    public abstract void mo8635s(Object obj, Writer writer);

    /* renamed from: t */
    public abstract void mo8636t(Object obj, Writer writer);
}
