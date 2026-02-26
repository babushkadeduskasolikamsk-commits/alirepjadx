package com.google.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.protobuf.AbstractC12540e;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.protobuf.p0 */
/* loaded from: classes5.dex */
public final class C12568p0 implements InterfaceC12586y0 {

    /* renamed from: a */
    public final InterfaceC12560l0 f37695a;

    /* renamed from: b */
    public final AbstractC12542e1 f37696b;

    /* renamed from: c */
    public final boolean f37697c;

    /* renamed from: d */
    public final AbstractC12565o f37698d;

    public C12568p0(AbstractC12542e1 abstractC12542e1, AbstractC12565o abstractC12565o, InterfaceC12560l0 interfaceC12560l0) {
        this.f37696b = abstractC12542e1;
        this.f37697c = abstractC12565o.mo45587d(interfaceC12560l0);
        this.f37698d = abstractC12565o;
        this.f37695a = interfaceC12560l0;
    }

    /* renamed from: j */
    private int m45662j(AbstractC12542e1 abstractC12542e1, Object obj) {
        return abstractC12542e1.mo45368f(abstractC12542e1.mo45366d(obj));
    }

    /* renamed from: k */
    public static C12568p0 m45663k(AbstractC12542e1 abstractC12542e1, AbstractC12565o abstractC12565o, InterfaceC12560l0 interfaceC12560l0) {
        return new C12568p0(abstractC12542e1, abstractC12565o, interfaceC12560l0);
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: a */
    public void mo45625a(Object obj, Object obj2) {
        AbstractC12530a1.m45217F(this.f37696b, obj, obj2);
        if (this.f37697c) {
            AbstractC12530a1.m45215D(this.f37698d, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: b */
    public void mo45627b(Object obj) {
        this.f37696b.mo45369g(obj);
        this.f37698d.mo45588e(obj);
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: c */
    public final boolean mo45629c(Object obj) {
        return this.f37698d.mo45585b(obj).m45684k();
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: d */
    public int mo45631d(Object obj) {
        int iM45662j = m45662j(this.f37696b, obj);
        return this.f37697c ? iM45662j + this.f37698d.mo45585b(obj).m45680f() : iM45662j;
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: e */
    public Object mo45633e() {
        InterfaceC12560l0 interfaceC12560l0 = this.f37695a;
        return interfaceC12560l0 instanceof GeneratedMessageLite ? ((GeneratedMessageLite) interfaceC12560l0).m45049N() : interfaceC12560l0.newBuilderForType().mo45066i();
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: f */
    public int mo45635f(Object obj) {
        int iHashCode = this.f37696b.mo45366d(obj).hashCode();
        return this.f37697c ? (iHashCode * 53) + this.f37698d.mo45585b(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: g */
    public boolean mo45637g(Object obj, Object obj2) {
        if (!this.f37696b.mo45366d(obj).equals(this.f37696b.mo45366d(obj2))) {
            return false;
        }
        if (this.f37697c) {
            return this.f37698d.mo45585b(obj).equals(this.f37698d.mo45585b(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: h */
    public void mo45639h(Object obj, Writer writer) {
        Iterator itM45685n = this.f37698d.mo45585b(obj).m45685n();
        if (itM45685n.hasNext()) {
            AbstractC0272a.m854a(((Map.Entry) itM45685n.next()).getKey());
            throw null;
        }
        m45664l(this.f37696b, obj, writer);
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: i */
    public void mo45640i(Object obj, byte[] bArr, int i11, int i12, AbstractC12540e.a aVar) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        if (generatedMessageLite.unknownFields == C12545f1.m45381c()) {
            generatedMessageLite.unknownFields = C12545f1.m45385k();
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    /* renamed from: l */
    public final void m45664l(AbstractC12542e1 abstractC12542e1, Object obj, Writer writer) {
        abstractC12542e1.mo45373k(abstractC12542e1.mo45366d(obj), writer);
    }
}
