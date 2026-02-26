package androidx.datastore.preferences.protobuf;

import android.support.v4.media.AbstractC0272a;
import androidx.datastore.preferences.protobuf.AbstractC1891e;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.q0 */
/* loaded from: classes3.dex */
public final class C1922q0 implements InterfaceC1881a1 {

    /* renamed from: a */
    public final InterfaceC1914m0 f6867a;

    /* renamed from: b */
    public final AbstractC1899g1 f6868b;

    /* renamed from: c */
    public final boolean f6869c;

    /* renamed from: d */
    public final AbstractC1919p f6870d;

    public C1922q0(AbstractC1899g1 abstractC1899g1, AbstractC1919p abstractC1919p, InterfaceC1914m0 interfaceC1914m0) {
        this.f6868b = abstractC1899g1;
        this.f6869c = abstractC1919p.mo8963e(interfaceC1914m0);
        this.f6870d = abstractC1919p;
        this.f6867a = interfaceC1914m0;
    }

    /* renamed from: k */
    private int m9038k(AbstractC1899g1 abstractC1899g1, Object obj) {
        return abstractC1899g1.mo8625i(abstractC1899g1.mo8623g(obj));
    }

    /* renamed from: l */
    private void m9039l(AbstractC1899g1 abstractC1899g1, AbstractC1919p abstractC1919p, Object obj, InterfaceC1940z0 interfaceC1940z0, C1917o c1917o) throws Throwable {
        AbstractC1899g1 abstractC1899g12;
        AbstractC1919p abstractC1919p2;
        InterfaceC1940z0 interfaceC1940z02;
        C1917o c1917o2;
        Object objMo8622f = abstractC1899g1.mo8622f(obj);
        C1925s c1925sMo8962d = abstractC1919p.mo8962d(obj);
        while (interfaceC1940z0.mo8780A() != Integer.MAX_VALUE) {
            try {
                abstractC1899g12 = abstractC1899g1;
                abstractC1919p2 = abstractC1919p;
                interfaceC1940z02 = interfaceC1940z0;
                c1917o2 = c1917o;
            } catch (Throwable th2) {
                th = th2;
                abstractC1899g12 = abstractC1899g1;
            }
            try {
                if (!m9041n(interfaceC1940z02, c1917o2, abstractC1919p2, c1925sMo8962d, abstractC1899g12, objMo8622f)) {
                    abstractC1899g12.mo8631o(obj, objMo8622f);
                    return;
                }
                interfaceC1940z0 = interfaceC1940z02;
                c1917o = c1917o2;
                abstractC1919p = abstractC1919p2;
                abstractC1899g1 = abstractC1899g12;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                abstractC1899g12.mo8631o(obj, objMo8622f);
                throw th4;
            }
        }
        abstractC1899g1.mo8631o(obj, objMo8622f);
    }

    /* renamed from: m */
    public static C1922q0 m9040m(AbstractC1899g1 abstractC1899g1, AbstractC1919p abstractC1919p, InterfaceC1914m0 interfaceC1914m0) {
        return new C1922q0(abstractC1899g1, abstractC1919p, interfaceC1914m0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: a */
    public void mo8441a(Object obj, Object obj2) {
        AbstractC1887c1.m8464F(this.f6868b, obj, obj2);
        if (this.f6869c) {
            AbstractC1887c1.m8462D(this.f6870d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: b */
    public void mo8442b(Object obj) {
        this.f6868b.mo8626j(obj);
        this.f6870d.mo8964f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: c */
    public final boolean mo8443c(Object obj) {
        return this.f6870d.mo8961c(obj).m9062k();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: d */
    public int mo8444d(Object obj) {
        int iM9038k = m9038k(this.f6868b, obj);
        return this.f6869c ? iM9038k + this.f6870d.mo8961c(obj).m9058f() : iM9038k;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: e */
    public Object mo8445e() {
        InterfaceC1914m0 interfaceC1914m0 = this.f6867a;
        return interfaceC1914m0 instanceof GeneratedMessageLite ? ((GeneratedMessageLite) interfaceC1914m0).m8282I() : interfaceC1914m0.newBuilderForType().mo8303i();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: f */
    public int mo8446f(Object obj) {
        int iHashCode = this.f6868b.mo8623g(obj).hashCode();
        return this.f6869c ? (iHashCode * 53) + this.f6870d.mo8961c(obj).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: g */
    public boolean mo8447g(Object obj, Object obj2) {
        if (!this.f6868b.mo8623g(obj).equals(this.f6868b.mo8623g(obj2))) {
            return false;
        }
        if (this.f6869c) {
            return this.f6870d.mo8961c(obj).equals(this.f6870d.mo8961c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: h */
    public void mo8448h(Object obj, InterfaceC1940z0 interfaceC1940z0, C1917o c1917o) throws Throwable {
        m9039l(this.f6868b, this.f6870d, obj, interfaceC1940z0, c1917o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: i */
    public void mo8449i(Object obj, Writer writer) {
        Iterator itM9063n = this.f6870d.mo8961c(obj).m9063n();
        if (itM9063n.hasNext()) {
            AbstractC0272a.m854a(((Map.Entry) itM9063n.next()).getKey());
            throw null;
        }
        m9042o(this.f6868b, obj, writer);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: j */
    public void mo8450j(Object obj, byte[] bArr, int i11, int i12, AbstractC1891e.a aVar) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        if (generatedMessageLite.unknownFields == C1902h1.m8645c()) {
            generatedMessageLite.unknownFields = C1902h1.m8649k();
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    /* renamed from: n */
    public final boolean m9041n(InterfaceC1940z0 interfaceC1940z0, C1917o c1917o, AbstractC1919p abstractC1919p, C1925s c1925s, AbstractC1899g1 abstractC1899g1, Object obj) throws InvalidProtocolBufferException {
        int iMo8805a = interfaceC1940z0.mo8805a();
        int iMo8812h = 0;
        if (iMo8805a != WireFormat.f6699a) {
            if (WireFormat.m8386b(iMo8805a) != 2) {
                return interfaceC1940z0.mo8783D();
            }
            Object objMo8960b = abstractC1919p.mo8960b(c1917o, this.f6867a, WireFormat.m8385a(iMo8805a));
            if (objMo8960b == null) {
                return abstractC1899g1.m8629m(obj, interfaceC1940z0, 0);
            }
            abstractC1919p.mo8966h(interfaceC1940z0, objMo8960b, c1917o, c1925s);
            return true;
        }
        Object objMo8960b2 = null;
        ByteString byteStringMo8819o = null;
        while (interfaceC1940z0.mo8780A() != Integer.MAX_VALUE) {
            int iMo8805a2 = interfaceC1940z0.mo8805a();
            if (iMo8805a2 == WireFormat.f6701c) {
                iMo8812h = interfaceC1940z0.mo8812h();
                objMo8960b2 = abstractC1919p.mo8960b(c1917o, this.f6867a, iMo8812h);
            } else if (iMo8805a2 == WireFormat.f6702d) {
                if (objMo8960b2 != null) {
                    abstractC1919p.mo8966h(interfaceC1940z0, objMo8960b2, c1917o, c1925s);
                } else {
                    byteStringMo8819o = interfaceC1940z0.mo8819o();
                }
            } else if (!interfaceC1940z0.mo8783D()) {
                break;
            }
        }
        if (interfaceC1940z0.mo8805a() != WireFormat.f6700b) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (byteStringMo8819o != null) {
            if (objMo8960b2 != null) {
                abstractC1919p.mo8967i(byteStringMo8819o, objMo8960b2, c1917o, c1925s);
            } else {
                abstractC1899g1.mo8620d(obj, iMo8812h, byteStringMo8819o);
            }
        }
        return true;
    }

    /* renamed from: o */
    public final void m9042o(AbstractC1899g1 abstractC1899g1, Object obj, Writer writer) {
        abstractC1899g1.mo8635s(abstractC1899g1.mo8623g(obj), writer);
    }
}
