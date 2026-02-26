package com.google.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.protobuf.AbstractC12579v;
import com.google.protobuf.WireFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.protobuf.r */
/* loaded from: classes5.dex */
public final class C12571r {

    /* renamed from: d */
    public static final C12571r f37701d = new C12571r(true);

    /* renamed from: a */
    public final AbstractC12533b1 f37702a;

    /* renamed from: b */
    public boolean f37703b;

    /* renamed from: c */
    public boolean f37704c;

    /* renamed from: com.google.protobuf.r$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37705a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f37706b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f37706b = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37706b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37706b[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37706b[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37706b[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37706b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37706b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37706b[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37706b[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37706b[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f37706b[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f37706b[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f37706b[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f37706b[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f37706b[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f37706b[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f37706b[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f37706b[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f37705a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f37705a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f37705a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f37705a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f37705a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f37705a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f37705a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f37705a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f37705a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* renamed from: com.google.protobuf.r$b */
    public interface b extends Comparable {
        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    public C12571r() {
        this.f37702a = AbstractC12533b1.m45272q(16);
    }

    /* renamed from: b */
    public static int m45669b(WireFormat.FieldType fieldType, int i11, Object obj) {
        int iM44946P = CodedOutputStream.m44946P(i11);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iM44946P *= 2;
        }
        return iM44946P + m45670c(fieldType, obj);
    }

    /* renamed from: c */
    public static int m45670c(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f37706b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.m44962k(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m44970s(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m44977z(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m44950T(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m44975x(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m44968q(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m44966o(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m44957f(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m44972u((InterfaceC12560l0) obj);
            case 10:
                return CodedOutputStream.m44933C((InterfaceC12560l0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.m44960i((ByteString) obj) : CodedOutputStream.m44945O((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.m44960i((ByteString) obj) : CodedOutputStream.m44958g((byte[]) obj);
            case 13:
                return CodedOutputStream.m44948R(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m44937G(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m44939I(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m44941K(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m44943M(((Long) obj).longValue());
            case 18:
                return obj instanceof AbstractC12579v.a ? CodedOutputStream.m44964m(((AbstractC12579v.a) obj).getNumber()) : CodedOutputStream.m44964m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: d */
    public static int m45671d(b bVar, Object obj) {
        WireFormat.FieldType liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return m45669b(liteType, number, obj);
        }
        List list = (List) obj;
        int iM45669b = 0;
        if (!bVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iM45669b += m45669b(liteType, number, it.next());
            }
            return iM45669b;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iM45669b += m45670c(liteType, it2.next());
        }
        return CodedOutputStream.m44946P(number) + iM45669b + CodedOutputStream.m44948R(iM45669b);
    }

    /* renamed from: i */
    public static int m45672i(WireFormat.FieldType fieldType, boolean z11) {
        if (z11) {
            return 2;
        }
        return fieldType.getWireType();
    }

    /* renamed from: l */
    public static boolean m45673l(Map.Entry entry) {
        AbstractC0272a.m854a(entry.getKey());
        throw null;
    }

    /* renamed from: m */
    public static boolean m45674m(WireFormat.FieldType fieldType, Object obj) {
        AbstractC12579v.m45707a(obj);
        switch (a.f37705a[fieldType.getJavaType().ordinal()]) {
            case 7:
                if ((obj instanceof ByteString) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof AbstractC12579v.a)) {
                }
                break;
            case 9:
                if (!(obj instanceof InterfaceC12560l0)) {
                }
                break;
        }
        return false;
    }

    /* renamed from: r */
    public static C12571r m45675r() {
        return new C12571r();
    }

    /* renamed from: u */
    public static void m45676u(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i11, Object obj) {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.m45019s0(i11, (InterfaceC12560l0) obj);
        } else {
            codedOutputStream.mo44992O0(i11, m45672i(fieldType, false));
            m45677v(codedOutputStream, fieldType, obj);
        }
    }

    /* renamed from: v */
    public static void m45677v(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (a.f37706b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.m45010j0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m45018r0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m45026z0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.mo44996S0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.mo45024x0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.mo45016p0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.mo45014n0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m45004d0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m45021u0((InterfaceC12560l0) obj);
                break;
            case 10:
                codedOutputStream.mo44979B0((InterfaceC12560l0) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.mo44991N0((String) obj);
                    break;
                } else {
                    codedOutputStream.mo45008h0((ByteString) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.m45005e0((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.mo45008h0((ByteString) obj);
                    break;
                }
            case 13:
                codedOutputStream.mo44994Q0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.m44983F0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m44985H0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m44987J0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.m44989L0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof AbstractC12579v.a)) {
                    codedOutputStream.m45012l0(((Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.m45012l0(((AbstractC12579v.a) obj).getNumber());
                    break;
                }
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C12571r clone() {
        C12571r c12571rM45675r = m45675r();
        for (int i11 = 0; i11 < this.f37702a.m45278k(); i11++) {
            Map.Entry entryM45277j = this.f37702a.m45277j(i11);
            AbstractC0272a.m854a(entryM45277j.getKey());
            c12571rM45675r.m45689s(null, entryM45277j.getValue());
        }
        for (Map.Entry entry : this.f37702a.m45280m()) {
            AbstractC0272a.m854a(entry.getKey());
            c12571rM45675r.m45689s(null, entry.getValue());
        }
        c12571rM45675r.f37704c = this.f37704c;
        return c12571rM45675r;
    }

    /* renamed from: e */
    public Iterator m45679e() {
        return this.f37704c ? new C12587z(this.f37702a.m45275h().iterator()) : this.f37702a.m45275h().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12571r) {
            return this.f37702a.equals(((C12571r) obj).f37702a);
        }
        return false;
    }

    /* renamed from: f */
    public int m45680f() {
        int iM45681g = 0;
        for (int i11 = 0; i11 < this.f37702a.m45278k(); i11++) {
            iM45681g += m45681g(this.f37702a.m45277j(i11));
        }
        Iterator it = this.f37702a.m45280m().iterator();
        while (it.hasNext()) {
            iM45681g += m45681g((Map.Entry) it.next());
        }
        return iM45681g;
    }

    /* renamed from: g */
    public final int m45681g(Map.Entry entry) {
        AbstractC0272a.m854a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* renamed from: h */
    public int m45682h() {
        int iM45671d = 0;
        for (int i11 = 0; i11 < this.f37702a.m45278k(); i11++) {
            Map.Entry entryM45277j = this.f37702a.m45277j(i11);
            AbstractC0272a.m854a(entryM45277j.getKey());
            iM45671d += m45671d(null, entryM45277j.getValue());
        }
        for (Map.Entry entry : this.f37702a.m45280m()) {
            AbstractC0272a.m854a(entry.getKey());
            iM45671d += m45671d(null, entry.getValue());
        }
        return iM45671d;
    }

    public int hashCode() {
        return this.f37702a.hashCode();
    }

    /* renamed from: j */
    public boolean m45683j() {
        return this.f37702a.isEmpty();
    }

    /* renamed from: k */
    public boolean m45684k() {
        for (int i11 = 0; i11 < this.f37702a.m45278k(); i11++) {
            if (!m45673l(this.f37702a.m45277j(i11))) {
                return false;
            }
        }
        Iterator it = this.f37702a.m45280m().iterator();
        while (it.hasNext()) {
            if (!m45673l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: n */
    public Iterator m45685n() {
        return this.f37704c ? new C12587z(this.f37702a.entrySet().iterator()) : this.f37702a.entrySet().iterator();
    }

    /* renamed from: o */
    public void m45686o() {
        if (this.f37703b) {
            return;
        }
        for (int i11 = 0; i11 < this.f37702a.m45278k(); i11++) {
            Map.Entry entryM45277j = this.f37702a.m45277j(i11);
            if (entryM45277j.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryM45277j.getValue()).m45046H();
            }
        }
        this.f37702a.mo45283p();
        this.f37703b = true;
    }

    /* renamed from: p */
    public void m45687p(C12571r c12571r) {
        for (int i11 = 0; i11 < c12571r.f37702a.m45278k(); i11++) {
            m45688q(c12571r.f37702a.m45277j(i11));
        }
        Iterator it = c12571r.f37702a.m45280m().iterator();
        while (it.hasNext()) {
            m45688q((Map.Entry) it.next());
        }
    }

    /* renamed from: q */
    public final void m45688q(Map.Entry entry) {
        AbstractC0272a.m854a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* renamed from: s */
    public void m45689s(b bVar, Object obj) {
        if (!bVar.isRepeated()) {
            m45690t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m45690t(bVar, it.next());
            }
            obj = arrayList;
        }
        this.f37702a.m45284r(bVar, obj);
    }

    /* renamed from: t */
    public final void m45690t(b bVar, Object obj) {
        if (!m45674m(bVar.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public C12571r(boolean z11) {
        this(AbstractC12533b1.m45272q(0));
        m45686o();
    }

    public C12571r(AbstractC12533b1 abstractC12533b1) {
        this.f37702a = abstractC12533b1;
        m45686o();
    }
}
