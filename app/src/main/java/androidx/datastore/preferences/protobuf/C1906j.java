package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.WireFormat;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.j */
/* loaded from: classes3.dex */
public final class C1906j implements InterfaceC1940z0 {

    /* renamed from: a */
    public final AbstractC1903i f6807a;

    /* renamed from: b */
    public int f6808b;

    /* renamed from: c */
    public int f6809c;

    /* renamed from: d */
    public int f6810d = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6811a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f6811a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6811a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6811a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6811a[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6811a[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6811a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6811a[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6811a[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6811a[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6811a[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6811a[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6811a[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6811a[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6811a[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6811a[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6811a[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6811a[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C1906j(AbstractC1903i abstractC1903i) {
        AbstractC1903i abstractC1903i2 = (AbstractC1903i) AbstractC1933w.m9077b(abstractC1903i, "input");
        this.f6807a = abstractC1903i2;
        abstractC1903i2.f6763d = this;
    }

    /* renamed from: O */
    public static C1906j m8779O(AbstractC1903i abstractC1903i) {
        C1906j c1906j = abstractC1903i.f6763d;
        return c1906j != null ? c1906j : new C1906j(abstractC1903i);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: A */
    public int mo8780A() {
        int i11 = this.f6810d;
        if (i11 != 0) {
            this.f6808b = i11;
            this.f6810d = 0;
        } else {
            this.f6808b = this.f6807a.mo8676E();
        }
        int i12 = this.f6808b;
        if (i12 == 0 || i12 == this.f6809c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.m8385a(i12);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: B */
    public void mo8781B(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8800V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: C */
    public void mo8782C(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1927t)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 2) {
                int iMo8677F = this.f6807a.mo8677F();
                m8803Y(iMo8677F);
                int iMo8683e = this.f6807a.mo8683e() + iMo8677F;
                do {
                    list.add(Float.valueOf(this.f6807a.mo8693v()));
                } while (this.f6807a.mo8683e() < iMo8683e);
                return;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(this.f6807a.mo8693v()));
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E = this.f6807a.mo8676E();
                }
            } while (iMo8676E == this.f6808b);
            this.f6810d = iMo8676E;
            return;
        }
        AbstractC1927t abstractC1927t = (AbstractC1927t) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 2) {
            int iMo8677F2 = this.f6807a.mo8677F();
            m8803Y(iMo8677F2);
            int iMo8683e2 = this.f6807a.mo8683e() + iMo8677F2;
            do {
                abstractC1927t.m9069d(this.f6807a.mo8693v());
            } while (this.f6807a.mo8683e() < iMo8683e2);
            return;
        }
        if (iM8386b2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            abstractC1927t.m9069d(this.f6807a.mo8693v());
            if (this.f6807a.mo8684f()) {
                return;
            } else {
                iMo8676E2 = this.f6807a.mo8676E();
            }
        } while (iMo8676E2 == this.f6808b);
        this.f6810d = iMo8676E2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: D */
    public boolean mo8783D() {
        int i11;
        if (this.f6807a.mo8684f() || (i11 = this.f6808b) == this.f6809c) {
            return false;
        }
        return this.f6807a.mo8679H(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: E */
    public int mo8784E() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(5);
        return this.f6807a.mo8696y();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: F */
    public void mo8785F(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo8676E;
        if (WireFormat.m8386b(this.f6808b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(mo8819o());
            if (this.f6807a.mo8684f()) {
                return;
            } else {
                iMo8676E = this.f6807a.mo8676E();
            }
        } while (iMo8676E == this.f6808b);
        this.f6810d = iMo8676E;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: G */
    public void mo8786G(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1911l)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 1) {
                do {
                    list.add(Double.valueOf(this.f6807a.mo8689r()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8677F = this.f6807a.mo8677F();
            m8804Z(iMo8677F);
            int iMo8683e = this.f6807a.mo8683e() + iMo8677F;
            do {
                list.add(Double.valueOf(this.f6807a.mo8689r()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            return;
        }
        AbstractC1911l abstractC1911l = (AbstractC1911l) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 1) {
            do {
                abstractC1911l.m8946d(this.f6807a.mo8689r());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8677F2 = this.f6807a.mo8677F();
        m8804Z(iMo8677F2);
        int iMo8683e2 = this.f6807a.mo8683e() + iMo8677F2;
        do {
            abstractC1911l.m8946d(this.f6807a.mo8689r());
        } while (this.f6807a.mo8683e() < iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: H */
    public long mo8787H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8695x();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: I */
    public String mo8788I() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(2);
        return this.f6807a.mo8675D();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: J */
    public void mo8789J(Object obj, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) throws InvalidProtocolBufferException {
        m8802X(2);
        m8795Q(obj, interfaceC1881a1, c1917o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: K */
    public void mo8790K(List list, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo8676E;
        if (WireFormat.m8386b(this.f6808b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i11 = this.f6808b;
        do {
            list.add(m8798T(interfaceC1881a1, c1917o));
            if (this.f6807a.mo8684f() || this.f6810d != 0) {
                return;
            } else {
                iMo8676E = this.f6807a.mo8676E();
            }
        } while (iMo8676E == i11);
        this.f6810d = iMo8676E;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f6807a.mo8685n(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo8791L(java.util.Map r8, androidx.datastore.preferences.protobuf.C1898g0.a r9, androidx.datastore.preferences.protobuf.C1917o r10) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException {
        /*
            r7 = this;
            r0 = 2
            r7.m8802X(r0)
            androidx.datastore.preferences.protobuf.i r1 = r7.f6807a
            int r1 = r1.mo8677F()
            androidx.datastore.preferences.protobuf.i r2 = r7.f6807a
            int r1 = r2.mo8686o(r1)
            java.lang.Object r2 = r9.f6749b
            java.lang.Object r3 = r9.f6751d
        L14:
            int r4 = r7.mo8780A()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            androidx.datastore.preferences.protobuf.i r5 = r7.f6807a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.mo8684f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.mo8783D()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f6750c     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r5 = r9.f6751d     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r3 = r7.m8796R(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L49:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f6748a     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r5 = 0
            java.lang.Object r2 = r7.m8796R(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L51:
            boolean r4 = r7.mo8783D()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r8 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            androidx.datastore.preferences.protobuf.i r8 = r7.f6807a
            r8.mo8685n(r1)
            return
        L67:
            androidx.datastore.preferences.protobuf.i r9 = r7.f6807a
            r9.mo8685n(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1906j.mo8791L(java.util.Map, androidx.datastore.preferences.protobuf.g0$a, androidx.datastore.preferences.protobuf.o):void");
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: M */
    public void mo8792M(Object obj, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(3);
        m8794P(obj, interfaceC1881a1, c1917o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: N */
    public void mo8793N(List list, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo8676E;
        if (WireFormat.m8386b(this.f6808b) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i11 = this.f6808b;
        do {
            list.add(m8797S(interfaceC1881a1, c1917o));
            if (this.f6807a.mo8684f() || this.f6810d != 0) {
                return;
            } else {
                iMo8676E = this.f6807a.mo8676E();
            }
        } while (iMo8676E == i11);
        this.f6810d = iMo8676E;
    }

    /* renamed from: P */
    public final void m8794P(Object obj, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) {
        int i11 = this.f6809c;
        this.f6809c = WireFormat.m8387c(WireFormat.m8385a(this.f6808b), 4);
        try {
            interfaceC1881a1.mo8448h(obj, this, c1917o);
            if (this.f6808b == this.f6809c) {
            } else {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } finally {
            this.f6809c = i11;
        }
    }

    /* renamed from: Q */
    public final void m8795Q(Object obj, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) throws InvalidProtocolBufferException {
        int iMo8677F = this.f6807a.mo8677F();
        AbstractC1903i abstractC1903i = this.f6807a;
        if (abstractC1903i.f6760a >= abstractC1903i.f6761b) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iMo8686o = abstractC1903i.mo8686o(iMo8677F);
        this.f6807a.f6760a++;
        interfaceC1881a1.mo8448h(obj, this, c1917o);
        this.f6807a.mo8681a(0);
        r5.f6760a--;
        this.f6807a.mo8685n(iMo8686o);
    }

    /* renamed from: R */
    public final Object m8796R(WireFormat.FieldType fieldType, Class cls, C1917o c1917o) {
        switch (a.f6811a[fieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo8809e());
            case 2:
                return mo8819o();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(mo8815k());
            case 5:
                return Integer.valueOf(mo8825u());
            case 6:
                return Long.valueOf(mo8806b());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(mo8820p());
            case 9:
                return Long.valueOf(mo8787H());
            case 10:
                return m8799U(cls, c1917o);
            case 11:
                return Integer.valueOf(mo8784E());
            case 12:
                return Long.valueOf(mo8810f());
            case 13:
                return Integer.valueOf(mo8816l());
            case 14:
                return Long.valueOf(mo8829y());
            case 15:
                return mo8788I();
            case 16:
                return Integer.valueOf(mo8812h());
            case 17:
                return Long.valueOf(mo8823s());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* renamed from: S */
    public final Object m8797S(InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) {
        Object objMo8445e = interfaceC1881a1.mo8445e();
        m8794P(objMo8445e, interfaceC1881a1, c1917o);
        interfaceC1881a1.mo8442b(objMo8445e);
        return objMo8445e;
    }

    /* renamed from: T */
    public final Object m8798T(InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) throws InvalidProtocolBufferException {
        Object objMo8445e = interfaceC1881a1.mo8445e();
        m8795Q(objMo8445e, interfaceC1881a1, c1917o);
        interfaceC1881a1.mo8442b(objMo8445e);
        return objMo8445e;
    }

    /* renamed from: U */
    public Object m8799U(Class cls, C1917o c1917o) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(2);
        return m8798T(C1934w0.m9084a().m9086c(cls), c1917o);
    }

    /* renamed from: V */
    public void m8800V(List list, boolean z11) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iMo8676E;
        int iMo8676E2;
        if (WireFormat.m8386b(this.f6808b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        if (!(list instanceof InterfaceC1880a0) || z11) {
            do {
                list.add(z11 ? mo8788I() : mo8830z());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E = this.f6807a.mo8676E();
                }
            } while (iMo8676E == this.f6808b);
            this.f6810d = iMo8676E;
            return;
        }
        InterfaceC1880a0 interfaceC1880a0 = (InterfaceC1880a0) list;
        do {
            interfaceC1880a0.m8439f1(mo8819o());
            if (this.f6807a.mo8684f()) {
                return;
            } else {
                iMo8676E2 = this.f6807a.mo8676E();
            }
        } while (iMo8676E2 == this.f6808b);
        this.f6810d = iMo8676E2;
    }

    /* renamed from: W */
    public final void m8801W(int i11) throws InvalidProtocolBufferException {
        if (this.f6807a.mo8683e() != i11) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    /* renamed from: X */
    public final void m8802X(int i11) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.m8386b(this.f6808b) != i11) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    /* renamed from: Y */
    public final void m8803Y(int i11) throws InvalidProtocolBufferException {
        if ((i11 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    /* renamed from: Z */
    public final void m8804Z(int i11) throws InvalidProtocolBufferException {
        if ((i11 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: a */
    public int mo8805a() {
        return this.f6808b;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: b */
    public long mo8806b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(1);
        return this.f6807a.mo8692u();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: c */
    public void mo8807c(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1931v)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 2) {
                int iMo8677F = this.f6807a.mo8677F();
                m8803Y(iMo8677F);
                int iMo8683e = this.f6807a.mo8683e() + iMo8677F;
                do {
                    list.add(Integer.valueOf(this.f6807a.mo8696y()));
                } while (this.f6807a.mo8683e() < iMo8683e);
                return;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f6807a.mo8696y()));
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E = this.f6807a.mo8676E();
                }
            } while (iMo8676E == this.f6808b);
            this.f6810d = iMo8676E;
            return;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 2) {
            int iMo8677F2 = this.f6807a.mo8677F();
            m8803Y(iMo8677F2);
            int iMo8683e2 = this.f6807a.mo8683e() + iMo8677F2;
            do {
                abstractC1931v.m9075Z0(this.f6807a.mo8696y());
            } while (this.f6807a.mo8683e() < iMo8683e2);
            return;
        }
        if (iM8386b2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            abstractC1931v.m9075Z0(this.f6807a.mo8696y());
            if (this.f6807a.mo8684f()) {
                return;
            } else {
                iMo8676E2 = this.f6807a.mo8676E();
            }
        } while (iMo8676E2 == this.f6808b);
        this.f6810d = iMo8676E2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: d */
    public void mo8808d(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1892e0)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Long.valueOf(this.f6807a.mo8673B()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Long.valueOf(this.f6807a.mo8673B()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1892e0.m8589d(this.f6807a.mo8673B());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1892e0.m8589d(this.f6807a.mo8673B());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: e */
    public boolean mo8809e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8687p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: f */
    public long mo8810f() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(1);
        return this.f6807a.mo8697z();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: g */
    public void mo8811g(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1892e0)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Long.valueOf(this.f6807a.mo8678G()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Long.valueOf(this.f6807a.mo8678G()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1892e0.m8589d(this.f6807a.mo8678G());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1892e0.m8589d(this.f6807a.mo8678G());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: h */
    public int mo8812h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8677F();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: i */
    public void mo8813i(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1892e0)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Long.valueOf(this.f6807a.mo8695x()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Long.valueOf(this.f6807a.mo8695x()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1892e0.m8589d(this.f6807a.mo8695x());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1892e0.m8589d(this.f6807a.mo8695x());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: j */
    public void mo8814j(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1931v)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Integer.valueOf(this.f6807a.mo8690s()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Integer.valueOf(this.f6807a.mo8690s()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1931v.m9075Z0(this.f6807a.mo8690s());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1931v.m9075Z0(this.f6807a.mo8690s());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: k */
    public int mo8815k() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8690s();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: l */
    public int mo8816l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8672A();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: m */
    public void mo8817m(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1894f)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f6807a.mo8687p()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Boolean.valueOf(this.f6807a.mo8687p()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1894f abstractC1894f = (AbstractC1894f) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1894f.m8591d(this.f6807a.mo8687p());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1894f.m8591d(this.f6807a.mo8687p());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: n */
    public void mo8818n(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8800V(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: o */
    public ByteString mo8819o() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(2);
        return this.f6807a.mo8688q();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: p */
    public int mo8820p() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8694w();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: q */
    public void mo8821q(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1892e0)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 1) {
                do {
                    list.add(Long.valueOf(this.f6807a.mo8692u()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8677F = this.f6807a.mo8677F();
            m8804Z(iMo8677F);
            int iMo8683e = this.f6807a.mo8683e() + iMo8677F;
            do {
                list.add(Long.valueOf(this.f6807a.mo8692u()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            return;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 1) {
            do {
                abstractC1892e0.m8589d(this.f6807a.mo8692u());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8677F2 = this.f6807a.mo8677F();
        m8804Z(iMo8677F2);
        int iMo8683e2 = this.f6807a.mo8683e() + iMo8677F2;
        do {
            abstractC1892e0.m8589d(this.f6807a.mo8692u());
        } while (this.f6807a.mo8683e() < iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: r */
    public void mo8822r(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1931v)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Integer.valueOf(this.f6807a.mo8672A()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Integer.valueOf(this.f6807a.mo8672A()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1931v.m9075Z0(this.f6807a.mo8672A());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1931v.m9075Z0(this.f6807a.mo8672A());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(1);
        return this.f6807a.mo8689r();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(5);
        return this.f6807a.mo8693v();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: s */
    public long mo8823s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8678G();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: t */
    public void mo8824t(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1931v)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Integer.valueOf(this.f6807a.mo8677F()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Integer.valueOf(this.f6807a.mo8677F()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1931v.m9075Z0(this.f6807a.mo8677F());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1931v.m9075Z0(this.f6807a.mo8677F());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: u */
    public int mo8825u() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(5);
        return this.f6807a.mo8691t();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: v */
    public void mo8826v(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1892e0)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 1) {
                do {
                    list.add(Long.valueOf(this.f6807a.mo8697z()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8677F = this.f6807a.mo8677F();
            m8804Z(iMo8677F);
            int iMo8683e = this.f6807a.mo8683e() + iMo8677F;
            do {
                list.add(Long.valueOf(this.f6807a.mo8697z()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            return;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 1) {
            do {
                abstractC1892e0.m8589d(this.f6807a.mo8697z());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8677F2 = this.f6807a.mo8677F();
        m8804Z(iMo8677F2);
        int iMo8683e2 = this.f6807a.mo8683e() + iMo8677F2;
        do {
            abstractC1892e0.m8589d(this.f6807a.mo8697z());
        } while (this.f6807a.mo8683e() < iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: w */
    public void mo8827w(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1931v)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 0) {
                do {
                    list.add(Integer.valueOf(this.f6807a.mo8694w()));
                    if (this.f6807a.mo8684f()) {
                        return;
                    } else {
                        iMo8676E = this.f6807a.mo8676E();
                    }
                } while (iMo8676E == this.f6808b);
                this.f6810d = iMo8676E;
                return;
            }
            if (iM8386b != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iMo8683e = this.f6807a.mo8683e() + this.f6807a.mo8677F();
            do {
                list.add(Integer.valueOf(this.f6807a.mo8694w()));
            } while (this.f6807a.mo8683e() < iMo8683e);
            m8801W(iMo8683e);
            return;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 0) {
            do {
                abstractC1931v.m9075Z0(this.f6807a.mo8694w());
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E2 = this.f6807a.mo8676E();
                }
            } while (iMo8676E2 == this.f6808b);
            this.f6810d = iMo8676E2;
            return;
        }
        if (iM8386b2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iMo8683e2 = this.f6807a.mo8683e() + this.f6807a.mo8677F();
        do {
            abstractC1931v.m9075Z0(this.f6807a.mo8694w());
        } while (this.f6807a.mo8683e() < iMo8683e2);
        m8801W(iMo8683e2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: x */
    public void mo8828x(List list) throws InvalidProtocolBufferException {
        int iMo8676E;
        int iMo8676E2;
        if (!(list instanceof AbstractC1931v)) {
            int iM8386b = WireFormat.m8386b(this.f6808b);
            if (iM8386b == 2) {
                int iMo8677F = this.f6807a.mo8677F();
                m8803Y(iMo8677F);
                int iMo8683e = this.f6807a.mo8683e() + iMo8677F;
                do {
                    list.add(Integer.valueOf(this.f6807a.mo8691t()));
                } while (this.f6807a.mo8683e() < iMo8683e);
                return;
            }
            if (iM8386b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f6807a.mo8691t()));
                if (this.f6807a.mo8684f()) {
                    return;
                } else {
                    iMo8676E = this.f6807a.mo8676E();
                }
            } while (iMo8676E == this.f6808b);
            this.f6810d = iMo8676E;
            return;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8386b2 = WireFormat.m8386b(this.f6808b);
        if (iM8386b2 == 2) {
            int iMo8677F2 = this.f6807a.mo8677F();
            m8803Y(iMo8677F2);
            int iMo8683e2 = this.f6807a.mo8683e() + iMo8677F2;
            do {
                abstractC1931v.m9075Z0(this.f6807a.mo8691t());
            } while (this.f6807a.mo8683e() < iMo8683e2);
            return;
        }
        if (iM8386b2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            abstractC1931v.m9075Z0(this.f6807a.mo8691t());
            if (this.f6807a.mo8684f()) {
                return;
            } else {
                iMo8676E2 = this.f6807a.mo8676E();
            }
        } while (iMo8676E2 == this.f6808b);
        this.f6810d = iMo8676E2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: y */
    public long mo8829y() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(0);
        return this.f6807a.mo8673B();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1940z0
    /* renamed from: z */
    public String mo8830z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        m8802X(2);
        return this.f6807a.mo8674C();
    }
}
