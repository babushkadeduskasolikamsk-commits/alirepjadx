package com.google.crypto.tink.shaded.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC11870e;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.crypto.tink.shaded.protobuf.n0 */
/* loaded from: classes5.dex */
public final class C11892n0 implements InterfaceC11912x0 {

    /* renamed from: a */
    public final InterfaceC11884j0 f35989a;

    /* renamed from: b */
    public final AbstractC11866c1 f35990b;

    /* renamed from: c */
    public final boolean f35991c;

    /* renamed from: d */
    public final AbstractC11895p f35992d;

    public C11892n0(AbstractC11866c1 abstractC11866c1, AbstractC11895p abstractC11895p, InterfaceC11884j0 interfaceC11884j0) {
        this.f35990b = abstractC11866c1;
        this.f35991c = abstractC11895p.mo42797e(interfaceC11884j0);
        this.f35992d = abstractC11895p;
        this.f35989a = interfaceC11884j0;
    }

    /* renamed from: k */
    private int m42785k(AbstractC11866c1 abstractC11866c1, Object obj) {
        return abstractC11866c1.mo42353i(abstractC11866c1.mo42351g(obj));
    }

    /* renamed from: l */
    private void m42786l(AbstractC11866c1 abstractC11866c1, AbstractC11895p abstractC11895p, Object obj, InterfaceC11910w0 interfaceC11910w0, C11893o c11893o) throws Throwable {
        AbstractC11866c1 abstractC11866c12;
        AbstractC11895p abstractC11895p2;
        InterfaceC11910w0 interfaceC11910w02;
        C11893o c11893o2;
        Object objMo42350f = abstractC11866c1.mo42350f(obj);
        AbstractC11901s abstractC11901sMo42796d = abstractC11895p.mo42796d(obj);
        while (interfaceC11910w0.mo42656A() != Integer.MAX_VALUE) {
            try {
                abstractC11866c12 = abstractC11866c1;
                abstractC11895p2 = abstractC11895p;
                interfaceC11910w02 = interfaceC11910w0;
                c11893o2 = c11893o;
            } catch (Throwable th2) {
                th = th2;
                abstractC11866c12 = abstractC11866c1;
            }
            try {
                if (!m42788n(interfaceC11910w02, c11893o2, abstractC11895p2, abstractC11901sMo42796d, abstractC11866c12, objMo42350f)) {
                    abstractC11866c12.mo42359o(obj, objMo42350f);
                    return;
                }
                interfaceC11910w0 = interfaceC11910w02;
                c11893o = c11893o2;
                abstractC11895p = abstractC11895p2;
                abstractC11866c1 = abstractC11866c12;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                abstractC11866c12.mo42359o(obj, objMo42350f);
                throw th4;
            }
        }
        abstractC11866c1.mo42359o(obj, objMo42350f);
    }

    /* renamed from: m */
    public static C11892n0 m42787m(AbstractC11866c1 abstractC11866c1, AbstractC11895p abstractC11895p, InterfaceC11884j0 interfaceC11884j0) {
        return new C11892n0(abstractC11866c1, abstractC11895p, interfaceC11884j0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: a */
    public void mo42739a(Object obj, Object obj2) {
        AbstractC11916z0.m42855F(this.f35990b, obj, obj2);
        if (this.f35991c) {
            AbstractC11916z0.m42853D(this.f35992d, obj, obj2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: b */
    public void mo42741b(Object obj) {
        this.f35990b.mo42354j(obj);
        this.f35992d.mo42798f(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: c */
    public final boolean mo42743c(Object obj) {
        return this.f35992d.mo42795c(obj).m42813e();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: d */
    public int mo42745d(Object obj) {
        int iM42785k = m42785k(this.f35990b, obj);
        return this.f35991c ? iM42785k + this.f35992d.mo42795c(obj).m42810b() : iM42785k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: e */
    public Object mo42747e() {
        return this.f35989a.newBuilderForType().mo42180i();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: f */
    public int mo42749f(Object obj) {
        int iHashCode = this.f35990b.mo42351g(obj).hashCode();
        return this.f35991c ? (iHashCode * 53) + this.f35992d.mo42795c(obj).hashCode() : iHashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: g */
    public boolean mo42751g(Object obj, Object obj2) {
        if (!this.f35990b.mo42351g(obj).equals(this.f35990b.mo42351g(obj2))) {
            return false;
        }
        if (this.f35991c) {
            return this.f35992d.mo42795c(obj).equals(this.f35992d.mo42795c(obj2));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: h */
    public void mo42753h(Object obj, byte[] bArr, int i11, int i12, AbstractC11870e.a aVar) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        if (generatedMessageLite.unknownFields == C11869d1.m42370c()) {
            generatedMessageLite.unknownFields = C11869d1.m42374j();
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: i */
    public void mo42755i(Object obj, InterfaceC11910w0 interfaceC11910w0, C11893o c11893o) throws Throwable {
        m42786l(this.f35990b, this.f35992d, obj, interfaceC11910w0, c11893o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: j */
    public void mo42757j(Object obj, Writer writer) {
        Iterator itM42814f = this.f35992d.mo42795c(obj).m42814f();
        if (itM42814f.hasNext()) {
            AbstractC0272a.m854a(((Map.Entry) itM42814f.next()).getKey());
            throw null;
        }
        m42789o(this.f35990b, obj, writer);
    }

    /* renamed from: n */
    public final boolean m42788n(InterfaceC11910w0 interfaceC11910w0, C11893o c11893o, AbstractC11895p abstractC11895p, AbstractC11901s abstractC11901s, AbstractC11866c1 abstractC11866c1, Object obj) throws InvalidProtocolBufferException {
        int iMo42671a = interfaceC11910w0.mo42671a();
        if (iMo42671a != WireFormat.f35854a) {
            if (WireFormat.m42268b(iMo42671a) != 2) {
                return interfaceC11910w0.mo42659D();
            }
            Object objMo42794b = abstractC11895p.mo42794b(c11893o, this.f35989a, WireFormat.m42267a(iMo42671a));
            if (objMo42794b == null) {
                return abstractC11866c1.m42357m(obj, interfaceC11910w0);
            }
            abstractC11895p.mo42800h(interfaceC11910w0, objMo42794b, c11893o, abstractC11901s);
            return true;
        }
        Object objMo42794b2 = null;
        ByteString byteStringMo42685o = null;
        int iMo42678h = 0;
        while (interfaceC11910w0.mo42656A() != Integer.MAX_VALUE) {
            int iMo42671a2 = interfaceC11910w0.mo42671a();
            if (iMo42671a2 == WireFormat.f35856c) {
                iMo42678h = interfaceC11910w0.mo42678h();
                objMo42794b2 = abstractC11895p.mo42794b(c11893o, this.f35989a, iMo42678h);
            } else if (iMo42671a2 == WireFormat.f35857d) {
                if (objMo42794b2 != null) {
                    abstractC11895p.mo42800h(interfaceC11910w0, objMo42794b2, c11893o, abstractC11901s);
                } else {
                    byteStringMo42685o = interfaceC11910w0.mo42685o();
                }
            } else if (!interfaceC11910w0.mo42659D()) {
                break;
            }
        }
        if (interfaceC11910w0.mo42671a() != WireFormat.f35855b) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (byteStringMo42685o != null) {
            if (objMo42794b2 != null) {
                abstractC11895p.mo42801i(byteStringMo42685o, objMo42794b2, c11893o, abstractC11901s);
            } else {
                abstractC11866c1.mo42348d(obj, iMo42678h, byteStringMo42685o);
            }
        }
        return true;
    }

    /* renamed from: o */
    public final void m42789o(AbstractC11866c1 abstractC11866c1, Object obj, Writer writer) {
        abstractC11866c1.mo42363s(abstractC11866c1.mo42351g(obj), writer);
    }
}
