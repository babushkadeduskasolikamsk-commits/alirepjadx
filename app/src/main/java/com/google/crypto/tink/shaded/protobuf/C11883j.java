package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC11868d0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.crypto.tink.shaded.protobuf.j */
/* loaded from: classes.dex */
public final class C11883j implements InterfaceC11910w0 {

    /* renamed from: a */
    public final AbstractC11881i f35963a;

    /* renamed from: b */
    public int f35964b;

    /* renamed from: c */
    public int f35965c;

    /* renamed from: d */
    public int f35966d = 0;

    public C11883j(AbstractC11881i abstractC11881i) {
        AbstractC11881i abstractC11881i2 = (AbstractC11881i) AbstractC11909w.m42833b(abstractC11881i, "input");
        this.f35963a = abstractC11881i2;
        abstractC11881i2.f35919d = this;
    }

    /* renamed from: O */
    public static C11883j m42649O(AbstractC11881i abstractC11881i) {
        C11883j c11883j = abstractC11881i.f35919d;
        return c11883j != null ? c11883j : new C11883j(abstractC11881i);
    }

    /* renamed from: P */
    private Object m42650P(InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) {
        int i11 = this.f35965c;
        this.f35965c = WireFormat.m42269c(WireFormat.m42267a(this.f35964b), 4);
        try {
            Object objMo42747e = interfaceC11912x0.mo42747e();
            interfaceC11912x0.mo42755i(objMo42747e, this, c11893o);
            interfaceC11912x0.mo42741b(objMo42747e);
            if (this.f35964b == this.f35965c) {
                return objMo42747e;
            }
            throw InvalidProtocolBufferException.parseFailure();
        } finally {
            this.f35965c = i11;
        }
    }

    /* renamed from: Q */
    private Object m42651Q(InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) throws InvalidProtocolBufferException {
        int iMo42562E = this.f35963a.mo42562E();
        AbstractC11881i abstractC11881i = this.f35963a;
        if (abstractC11881i.f35916a >= abstractC11881i.f35917b) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iMo42569n = abstractC11881i.mo42569n(iMo42562E);
        Object objMo42747e = interfaceC11912x0.mo42747e();
        this.f35963a.f35916a++;
        interfaceC11912x0.mo42755i(objMo42747e, this, c11893o);
        interfaceC11912x0.mo42741b(objMo42747e);
        this.f35963a.mo42565a(0);
        r5.f35916a--;
        this.f35963a.mo42568m(iMo42569n);
        return objMo42747e;
    }

    /* renamed from: S */
    private void m42652S(int i11) throws InvalidProtocolBufferException {
        if (this.f35963a.mo42566d() != i11) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    /* renamed from: T */
    private void m42653T(int i11) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.m42268b(this.f35964b) != i11) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    /* renamed from: U */
    private void m42654U(int i11) throws InvalidProtocolBufferException {
        if ((i11 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    /* renamed from: V */
    private void m42655V(int i11) throws InvalidProtocolBufferException {
        if ((i11 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: A */
    public int mo42656A() {
        int i11 = this.f35966d;
        if (i11 != 0) {
            this.f35964b = i11;
            this.f35966d = 0;
        } else {
            this.f35964b = this.f35963a.mo42561D();
        }
        int i12 = this.f35964b;
        if (i12 == 0 || i12 == this.f35965c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.m42267a(i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: B */
    public void mo42657B(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42670R(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: C */
    public void mo42658C(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11903t)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 2) {
                int iMo42562E = this.f35963a.mo42562E();
                m42654U(iMo42562E);
                int iMo42566d = this.f35963a.mo42566d() + iMo42562E;
                do {
                    list.add(Float.valueOf(this.f35963a.mo42576u()));
                } while (this.f35963a.mo42566d() < iMo42566d);
                return;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(this.f35963a.mo42576u()));
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D = this.f35963a.mo42561D();
                }
            } while (iMo42561D == this.f35964b);
            this.f35966d = iMo42561D;
            return;
        }
        AbstractC11903t abstractC11903t = (AbstractC11903t) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 2) {
            int iMo42562E2 = this.f35963a.mo42562E();
            m42654U(iMo42562E2);
            int iMo42566d2 = this.f35963a.mo42566d() + iMo42562E2;
            do {
                abstractC11903t.m42817d(this.f35963a.mo42576u());
            } while (this.f35963a.mo42566d() < iMo42566d2);
            return;
        }
        if (iM42268b2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            abstractC11903t.m42817d(this.f35963a.mo42576u());
            if (this.f35963a.mo42567e()) {
                return;
            } else {
                iMo42561D2 = this.f35963a.mo42561D();
            }
        } while (iMo42561D2 == this.f35964b);
        this.f35966d = iMo42561D2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: D */
    public boolean mo42659D() {
        int i11;
        if (this.f35963a.mo42567e() || (i11 = this.f35964b) == this.f35965c) {
            return false;
        }
        return this.f35963a.mo42564G(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: E */
    public int mo42660E() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(5);
        return this.f35963a.mo42579x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: F */
    public void mo42661F(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo42561D;
        if (WireFormat.m42268b(this.f35964b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(mo42685o());
            if (this.f35963a.mo42567e()) {
                return;
            } else {
                iMo42561D = this.f35963a.mo42561D();
            }
        } while (iMo42561D == this.f35964b);
        this.f35966d = iMo42561D;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: G */
    public void mo42662G(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11887l)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 1) {
                do {
                    list.add(Double.valueOf(this.f35963a.mo42572q()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42562E = this.f35963a.mo42562E();
            m42655V(iMo42562E);
            int iMo42566d = this.f35963a.mo42566d() + iMo42562E;
            do {
                list.add(Double.valueOf(this.f35963a.mo42572q()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            return;
        }
        AbstractC11887l abstractC11887l = (AbstractC11887l) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 1) {
            do {
                abstractC11887l.m42700d(this.f35963a.mo42572q());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42562E2 = this.f35963a.mo42562E();
        m42655V(iMo42562E2);
        int iMo42566d2 = this.f35963a.mo42566d() + iMo42562E2;
        do {
            abstractC11887l.m42700d(this.f35963a.mo42572q());
        } while (this.f35963a.mo42566d() < iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: H */
    public long mo42663H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42578w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: I */
    public String mo42664I() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(2);
        return this.f35963a.mo42560C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: J */
    public Object mo42665J(InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(3);
        return m42650P(interfaceC11912x0, c11893o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: K */
    public void mo42666K(Map map, AbstractC11868d0.a aVar, C11893o c11893o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(2);
        this.f35963a.mo42569n(this.f35963a.mo42562E());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: L */
    public void mo42667L(List list, InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo42561D;
        if (WireFormat.m42268b(this.f35964b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i11 = this.f35964b;
        do {
            list.add(m42651Q(interfaceC11912x0, c11893o));
            if (this.f35963a.mo42567e() || this.f35966d != 0) {
                return;
            } else {
                iMo42561D = this.f35963a.mo42561D();
            }
        } while (iMo42561D == i11);
        this.f35966d = iMo42561D;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: M */
    public Object mo42668M(InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(2);
        return m42651Q(interfaceC11912x0, c11893o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: N */
    public void mo42669N(List list, InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo42561D;
        if (WireFormat.m42268b(this.f35964b) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i11 = this.f35964b;
        do {
            list.add(m42650P(interfaceC11912x0, c11893o));
            if (this.f35963a.mo42567e() || this.f35966d != 0) {
                return;
            } else {
                iMo42561D = this.f35963a.mo42561D();
            }
        } while (iMo42561D == i11);
        this.f35966d = iMo42561D;
    }

    /* renamed from: R */
    public void m42670R(List list, boolean z11) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo42561D;
        int iMo42561D2;
        if (WireFormat.m42268b(this.f35964b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        if (!(list instanceof InterfaceC11915z) || z11) {
            do {
                list.add(z11 ? mo42664I() : mo42696z());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D = this.f35963a.mo42561D();
                }
            } while (iMo42561D == this.f35964b);
            this.f35966d = iMo42561D;
            return;
        }
        InterfaceC11915z interfaceC11915z = (InterfaceC11915z) list;
        do {
            interfaceC11915z.mo42453I1(mo42685o());
            if (this.f35963a.mo42567e()) {
                return;
            } else {
                iMo42561D2 = this.f35963a.mo42561D();
            }
        } while (iMo42561D2 == this.f35964b);
        this.f35966d = iMo42561D2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: a */
    public int mo42671a() {
        return this.f35964b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: b */
    public long mo42672b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(1);
        return this.f35963a.mo42575t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: c */
    public void mo42673c(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11907v)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 2) {
                int iMo42562E = this.f35963a.mo42562E();
                m42654U(iMo42562E);
                int iMo42566d = this.f35963a.mo42566d() + iMo42562E;
                do {
                    list.add(Integer.valueOf(this.f35963a.mo42579x()));
                } while (this.f35963a.mo42566d() < iMo42566d);
                return;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f35963a.mo42579x()));
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D = this.f35963a.mo42561D();
                }
            } while (iMo42561D == this.f35964b);
            this.f35966d = iMo42561D;
            return;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 2) {
            int iMo42562E2 = this.f35963a.mo42562E();
            m42654U(iMo42562E2);
            int iMo42566d2 = this.f35963a.mo42566d() + iMo42562E2;
            do {
                abstractC11907v.m42829Z0(this.f35963a.mo42579x());
            } while (this.f35963a.mo42566d() < iMo42566d2);
            return;
        }
        if (iM42268b2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            abstractC11907v.m42829Z0(this.f35963a.mo42579x());
            if (this.f35963a.mo42567e()) {
                return;
            } else {
                iMo42561D2 = this.f35963a.mo42561D();
            }
        } while (iMo42561D2 == this.f35964b);
        this.f35966d = iMo42561D2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: d */
    public void mo42674d(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11862b0)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Long.valueOf(this.f35963a.mo42558A()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Long.valueOf(this.f35963a.mo42558A()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11862b0.m42329d(this.f35963a.mo42558A());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11862b0.m42329d(this.f35963a.mo42558A());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: e */
    public boolean mo42675e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42570o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: f */
    public long mo42676f() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(1);
        return this.f35963a.mo42580y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: g */
    public void mo42677g(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11862b0)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Long.valueOf(this.f35963a.mo42563F()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Long.valueOf(this.f35963a.mo42563F()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11862b0.m42329d(this.f35963a.mo42563F());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11862b0.m42329d(this.f35963a.mo42563F());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: h */
    public int mo42678h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42562E();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: i */
    public void mo42679i(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11862b0)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Long.valueOf(this.f35963a.mo42578w()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Long.valueOf(this.f35963a.mo42578w()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11862b0.m42329d(this.f35963a.mo42578w());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11862b0.m42329d(this.f35963a.mo42578w());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: j */
    public void mo42680j(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11907v)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Integer.valueOf(this.f35963a.mo42573r()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Integer.valueOf(this.f35963a.mo42573r()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11907v.m42829Z0(this.f35963a.mo42573r());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11907v.m42829Z0(this.f35963a.mo42573r());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: k */
    public int mo42681k() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42573r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: l */
    public int mo42682l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42581z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: m */
    public void mo42683m(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11873f)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f35963a.mo42570o()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Boolean.valueOf(this.f35963a.mo42570o()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11873f abstractC11873f = (AbstractC11873f) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11873f.m42449d(this.f35963a.mo42570o());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11873f.m42449d(this.f35963a.mo42570o());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: n */
    public void mo42684n(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42670R(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: o */
    public ByteString mo42685o() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(2);
        return this.f35963a.mo42571p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: p */
    public int mo42686p() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42577v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: q */
    public void mo42687q(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11862b0)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 1) {
                do {
                    list.add(Long.valueOf(this.f35963a.mo42575t()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42562E = this.f35963a.mo42562E();
            m42655V(iMo42562E);
            int iMo42566d = this.f35963a.mo42566d() + iMo42562E;
            do {
                list.add(Long.valueOf(this.f35963a.mo42575t()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            return;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 1) {
            do {
                abstractC11862b0.m42329d(this.f35963a.mo42575t());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42562E2 = this.f35963a.mo42562E();
        m42655V(iMo42562E2);
        int iMo42566d2 = this.f35963a.mo42566d() + iMo42562E2;
        do {
            abstractC11862b0.m42329d(this.f35963a.mo42575t());
        } while (this.f35963a.mo42566d() < iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: r */
    public void mo42688r(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11907v)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Integer.valueOf(this.f35963a.mo42581z()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Integer.valueOf(this.f35963a.mo42581z()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11907v.m42829Z0(this.f35963a.mo42581z());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11907v.m42829Z0(this.f35963a.mo42581z());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(1);
        return this.f35963a.mo42572q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(5);
        return this.f35963a.mo42576u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: s */
    public long mo42689s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42563F();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: t */
    public void mo42690t(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11907v)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Integer.valueOf(this.f35963a.mo42562E()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Integer.valueOf(this.f35963a.mo42562E()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11907v.m42829Z0(this.f35963a.mo42562E());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11907v.m42829Z0(this.f35963a.mo42562E());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: u */
    public int mo42691u() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(5);
        return this.f35963a.mo42574s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: v */
    public void mo42692v(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11862b0)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 1) {
                do {
                    list.add(Long.valueOf(this.f35963a.mo42580y()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42562E = this.f35963a.mo42562E();
            m42655V(iMo42562E);
            int iMo42566d = this.f35963a.mo42566d() + iMo42562E;
            do {
                list.add(Long.valueOf(this.f35963a.mo42580y()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            return;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 1) {
            do {
                abstractC11862b0.m42329d(this.f35963a.mo42580y());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42562E2 = this.f35963a.mo42562E();
        m42655V(iMo42562E2);
        int iMo42566d2 = this.f35963a.mo42566d() + iMo42562E2;
        do {
            abstractC11862b0.m42329d(this.f35963a.mo42580y());
        } while (this.f35963a.mo42566d() < iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: w */
    public void mo42693w(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11907v)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 0) {
                do {
                    list.add(Integer.valueOf(this.f35963a.mo42577v()));
                    if (this.f35963a.mo42567e()) {
                        return;
                    } else {
                        iMo42561D = this.f35963a.mo42561D();
                    }
                } while (iMo42561D == this.f35964b);
                this.f35966d = iMo42561D;
                return;
            }
            if (iM42268b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo42566d = this.f35963a.mo42566d() + this.f35963a.mo42562E();
            do {
                list.add(Integer.valueOf(this.f35963a.mo42577v()));
            } while (this.f35963a.mo42566d() < iMo42566d);
            m42652S(iMo42566d);
            return;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 0) {
            do {
                abstractC11907v.m42829Z0(this.f35963a.mo42577v());
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D2 = this.f35963a.mo42561D();
                }
            } while (iMo42561D2 == this.f35964b);
            this.f35966d = iMo42561D2;
            return;
        }
        if (iM42268b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo42566d2 = this.f35963a.mo42566d() + this.f35963a.mo42562E();
        do {
            abstractC11907v.m42829Z0(this.f35963a.mo42577v());
        } while (this.f35963a.mo42566d() < iMo42566d2);
        m42652S(iMo42566d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: x */
    public void mo42694x(List list) throws InvalidProtocolBufferException {
        int iMo42561D;
        int iMo42561D2;
        if (!(list instanceof AbstractC11907v)) {
            int iM42268b = WireFormat.m42268b(this.f35964b);
            if (iM42268b == 2) {
                int iMo42562E = this.f35963a.mo42562E();
                m42654U(iMo42562E);
                int iMo42566d = this.f35963a.mo42566d() + iMo42562E;
                do {
                    list.add(Integer.valueOf(this.f35963a.mo42574s()));
                } while (this.f35963a.mo42566d() < iMo42566d);
                return;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f35963a.mo42574s()));
                if (this.f35963a.mo42567e()) {
                    return;
                } else {
                    iMo42561D = this.f35963a.mo42561D();
                }
            } while (iMo42561D == this.f35964b);
            this.f35966d = iMo42561D;
            return;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42268b2 = WireFormat.m42268b(this.f35964b);
        if (iM42268b2 == 2) {
            int iMo42562E2 = this.f35963a.mo42562E();
            m42654U(iMo42562E2);
            int iMo42566d2 = this.f35963a.mo42566d() + iMo42562E2;
            do {
                abstractC11907v.m42829Z0(this.f35963a.mo42574s());
            } while (this.f35963a.mo42566d() < iMo42566d2);
            return;
        }
        if (iM42268b2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            abstractC11907v.m42829Z0(this.f35963a.mo42574s());
            if (this.f35963a.mo42567e()) {
                return;
            } else {
                iMo42561D2 = this.f35963a.mo42561D();
            }
        } while (iMo42561D2 == this.f35964b);
        this.f35966d = iMo42561D2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: y */
    public long mo42695y() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(0);
        return this.f35963a.mo42558A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0
    /* renamed from: z */
    public String mo42696z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m42653T(2);
        return this.f35963a.mo42559B();
    }
}
