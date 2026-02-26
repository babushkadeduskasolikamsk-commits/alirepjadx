package androidx.datastore.preferences.protobuf;

import android.support.v4.media.AbstractC0272a;
import androidx.datastore.preferences.protobuf.AbstractC1933w;
import androidx.datastore.preferences.protobuf.WireFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.s */
/* loaded from: classes3.dex */
public final class C1925s {

    /* renamed from: d */
    public static final C1925s f6873d = new C1925s(true);

    /* renamed from: a */
    public final AbstractC1890d1 f6874a;

    /* renamed from: b */
    public boolean f6875b;

    /* renamed from: c */
    public boolean f6876c;

    /* renamed from: androidx.datastore.preferences.protobuf.s$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6877a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f6878b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f6878b = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6878b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6878b[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6878b[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6878b[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6878b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6878b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6878b[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6878b[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6878b[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6878b[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6878b[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6878b[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6878b[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6878b[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6878b[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6878b[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f6878b[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f6877a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f6877a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f6877a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f6877a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f6877a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f6877a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f6877a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f6877a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f6877a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.s$b */
    public interface b extends Comparable {
        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    public C1925s() {
        this.f6874a = AbstractC1890d1.m8525q();
    }

    /* renamed from: b */
    public static int m9047b(WireFormat.FieldType fieldType, int i11, Object obj) {
        int iM8165Q = CodedOutputStream.m8165Q(i11);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iM8165Q *= 2;
        }
        return iM8165Q + m9048c(fieldType, obj);
    }

    /* renamed from: c */
    public static int m9048c(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f6878b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.m8182k(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m8190s(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m8197z(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m8169U(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m8195x(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m8188q(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m8186o(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m8177f(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m8192u((InterfaceC1914m0) obj);
            case 10:
                return CodedOutputStream.m8151C((InterfaceC1914m0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.m8180i((ByteString) obj) : CodedOutputStream.m8164P((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.m8180i((ByteString) obj) : CodedOutputStream.m8178g((byte[]) obj);
            case 13:
                return CodedOutputStream.m8167S(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m8156H(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m8158J(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m8160L(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m8162N(((Long) obj).longValue());
            case 18:
                return obj instanceof AbstractC1933w.a ? CodedOutputStream.m8184m(((AbstractC1933w.a) obj).getNumber()) : CodedOutputStream.m8184m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: d */
    public static int m9049d(b bVar, Object obj) {
        WireFormat.FieldType liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return m9047b(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i11 = 0;
        if (!bVar.isPacked()) {
            int iM9047b = 0;
            while (i11 < size) {
                iM9047b += m9047b(liteType, number, list.get(i11));
                i11++;
            }
            return iM9047b;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM9048c = 0;
        while (i11 < size) {
            iM9048c += m9048c(liteType, list.get(i11));
            i11++;
        }
        return CodedOutputStream.m8165Q(number) + iM9048c + CodedOutputStream.m8167S(iM9048c);
    }

    /* renamed from: i */
    public static int m9050i(WireFormat.FieldType fieldType, boolean z11) {
        if (z11) {
            return 2;
        }
        return fieldType.getWireType();
    }

    /* renamed from: l */
    public static boolean m9051l(Map.Entry entry) {
        AbstractC0272a.m854a(entry.getKey());
        throw null;
    }

    /* renamed from: m */
    public static boolean m9052m(WireFormat.FieldType fieldType, Object obj) {
        AbstractC1933w.m9076a(obj);
        switch (a.f6877a[fieldType.getJavaType().ordinal()]) {
            case 7:
                if ((obj instanceof ByteString) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof AbstractC1933w.a)) {
                }
                break;
            case 9:
                if (!(obj instanceof InterfaceC1914m0)) {
                }
                break;
        }
        return false;
    }

    /* renamed from: r */
    public static C1925s m9053r() {
        return new C1925s();
    }

    /* renamed from: u */
    public static void m9054u(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i11, Object obj) {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.m8243v0(i11, (InterfaceC1914m0) obj);
        } else {
            codedOutputStream.mo8215R0(i11, m9050i(fieldType, false));
            m9055v(codedOutputStream, fieldType, obj);
        }
    }

    /* renamed from: v */
    public static void m9055v(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (a.f6878b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.m8234m0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m8242u0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m8200C0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.mo8219V0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.mo8198A0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.mo8240s0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.mo8238q0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m8228g0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m8245x0((InterfaceC1914m0) obj);
                break;
            case 10:
                codedOutputStream.mo8202E0((InterfaceC1914m0) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.mo8214Q0((String) obj);
                    break;
                } else {
                    codedOutputStream.mo8232k0((ByteString) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.m8229h0((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.mo8232k0((ByteString) obj);
                    break;
                }
            case 13:
                codedOutputStream.mo8217T0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.m8206I0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m8208K0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m8210M0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.m8212O0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof AbstractC1933w.a)) {
                    codedOutputStream.m8236o0(((Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.m8236o0(((AbstractC1933w.a) obj).getNumber());
                    break;
                }
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1925s clone() {
        C1925s c1925sM9053r = m9053r();
        int iM8531k = this.f6874a.m8531k();
        for (int i11 = 0; i11 < iM8531k; i11++) {
            Map.Entry entryM8530j = this.f6874a.m8530j(i11);
            AbstractC0272a.m854a(entryM8530j.getKey());
            c1925sM9053r.m9067s(null, entryM8530j.getValue());
        }
        for (Map.Entry entry : this.f6874a.m8533m()) {
            AbstractC0272a.m854a(entry.getKey());
            c1925sM9053r.m9067s(null, entry.getValue());
        }
        c1925sM9053r.f6876c = this.f6876c;
        return c1925sM9053r;
    }

    /* renamed from: e */
    public Iterator m9057e() {
        return m9061j() ? Collections.emptyIterator() : this.f6876c ? new C1939z(this.f6874a.m8528h().iterator()) : this.f6874a.m8528h().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1925s) {
            return this.f6874a.equals(((C1925s) obj).f6874a);
        }
        return false;
    }

    /* renamed from: f */
    public int m9058f() {
        int iM8531k = this.f6874a.m8531k();
        int iM9059g = 0;
        for (int i11 = 0; i11 < iM8531k; i11++) {
            iM9059g += m9059g(this.f6874a.m8530j(i11));
        }
        Iterator it = this.f6874a.m8533m().iterator();
        while (it.hasNext()) {
            iM9059g += m9059g((Map.Entry) it.next());
        }
        return iM9059g;
    }

    /* renamed from: g */
    public final int m9059g(Map.Entry entry) {
        AbstractC0272a.m854a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* renamed from: h */
    public int m9060h() {
        int iM8531k = this.f6874a.m8531k();
        int iM9049d = 0;
        for (int i11 = 0; i11 < iM8531k; i11++) {
            Map.Entry entryM8530j = this.f6874a.m8530j(i11);
            AbstractC0272a.m854a(entryM8530j.getKey());
            iM9049d += m9049d(null, entryM8530j.getValue());
        }
        for (Map.Entry entry : this.f6874a.m8533m()) {
            AbstractC0272a.m854a(entry.getKey());
            iM9049d += m9049d(null, entry.getValue());
        }
        return iM9049d;
    }

    public int hashCode() {
        return this.f6874a.hashCode();
    }

    /* renamed from: j */
    public boolean m9061j() {
        return this.f6874a.isEmpty();
    }

    /* renamed from: k */
    public boolean m9062k() {
        int iM8531k = this.f6874a.m8531k();
        for (int i11 = 0; i11 < iM8531k; i11++) {
            if (!m9051l(this.f6874a.m8530j(i11))) {
                return false;
            }
        }
        Iterator it = this.f6874a.m8533m().iterator();
        while (it.hasNext()) {
            if (!m9051l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: n */
    public Iterator m9063n() {
        return m9061j() ? Collections.emptyIterator() : this.f6876c ? new C1939z(this.f6874a.entrySet().iterator()) : this.f6874a.entrySet().iterator();
    }

    /* renamed from: o */
    public void m9064o() {
        if (this.f6875b) {
            return;
        }
        int iM8531k = this.f6874a.m8531k();
        for (int i11 = 0; i11 < iM8531k; i11++) {
            Map.Entry entryM8530j = this.f6874a.m8530j(i11);
            if (entryM8530j.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryM8530j.getValue()).m8279D();
            }
        }
        this.f6874a.mo8536p();
        this.f6875b = true;
    }

    /* renamed from: p */
    public void m9065p(C1925s c1925s) {
        int iM8531k = c1925s.f6874a.m8531k();
        for (int i11 = 0; i11 < iM8531k; i11++) {
            m9066q(c1925s.f6874a.m8530j(i11));
        }
        Iterator it = c1925s.f6874a.m8533m().iterator();
        while (it.hasNext()) {
            m9066q((Map.Entry) it.next());
        }
    }

    /* renamed from: q */
    public final void m9066q(Map.Entry entry) {
        AbstractC0272a.m854a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* renamed from: s */
    public void m9067s(b bVar, Object obj) {
        if (!bVar.isRepeated()) {
            m9068t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m9068t(bVar, it.next());
            }
            obj = arrayList;
        }
        this.f6874a.m8537r(bVar, obj);
    }

    /* renamed from: t */
    public final void m9068t(b bVar, Object obj) {
        if (!m9052m(bVar.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public C1925s(boolean z11) {
        this(AbstractC1890d1.m8525q());
        m9064o();
    }

    public C1925s(AbstractC1890d1 abstractC1890d1) {
        this.f6874a = abstractC1890d1;
        m9064o();
    }
}
