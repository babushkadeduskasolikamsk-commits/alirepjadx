package p315j$.util.concurrent;

import com.p125uc.webview.export.extension.UCCore;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.sun.misc.C16907a;

/* loaded from: classes2.dex */
public class ConcurrentHashMap<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable, ConcurrentMap<K, V> {

    /* renamed from: g */
    public static final int f49775g = Runtime.getRuntime().availableProcessors();

    /* renamed from: h */
    public static final C16907a f49776h;

    /* renamed from: i */
    public static final long f49777i;

    /* renamed from: j */
    public static final long f49778j;

    /* renamed from: k */
    public static final long f49779k;

    /* renamed from: l */
    public static final long f49780l;

    /* renamed from: m */
    public static final long f49781m;

    /* renamed from: n */
    public static final int f49782n;

    /* renamed from: o */
    public static final int f49783o;
    private static final ObjectStreamField[] serialPersistentFields;
    private static final long serialVersionUID = 7249069246763182397L;

    /* renamed from: a */
    public volatile transient C17064l[] f49784a;

    /* renamed from: b */
    public volatile transient C17064l[] f49785b;
    private volatile transient long baseCount;

    /* renamed from: c */
    public volatile transient C17055c[] f49786c;
    private volatile transient int cellsBusy;

    /* renamed from: d */
    public transient C17061i f49787d;

    /* renamed from: e */
    public transient C17071s f49788e;

    /* renamed from: f */
    public transient C17057e f49789f;
    private volatile transient int sizeCtl;
    private volatile transient int transferIndex;

    /* renamed from: i */
    public static final int m56288i(int i11) {
        return (i11 ^ (i11 >>> 16)) & Integer.MAX_VALUE;
    }

    static {
        Class cls = Integer.TYPE;
        serialPersistentFields = new ObjectStreamField[]{new ObjectStreamField("segments", C17066n[].class), new ObjectStreamField("segmentMask", cls), new ObjectStreamField("segmentShift", cls)};
        C16907a c16907a = C16907a.f49383b;
        f49776h = c16907a;
        f49777i = c16907a.m55977h(ConcurrentHashMap.class, "sizeCtl");
        f49778j = c16907a.m55977h(ConcurrentHashMap.class, "transferIndex");
        f49779k = c16907a.m55977h(ConcurrentHashMap.class, "baseCount");
        f49780l = c16907a.m55977h(ConcurrentHashMap.class, "cellsBusy");
        f49781m = c16907a.m55977h(C17055c.class, "value");
        f49782n = c16907a.m55971a(C17064l[].class);
        int iM55972b = c16907a.m55972b(C17064l[].class);
        if (((iM55972b - 1) & iM55972b) != 0) {
            throw new ExceptionInInitializerError("array index scale not a power of two");
        }
        f49783o = 31 - Integer.numberOfLeadingZeros(iM55972b);
    }

    /* renamed from: l */
    public static final int m56290l(int i11) {
        int iNumberOfLeadingZeros = (-1) >>> Integer.numberOfLeadingZeros(i11 - 1);
        if (iNumberOfLeadingZeros < 0) {
            return 1;
        }
        return iNumberOfLeadingZeros >= 1073741824 ? UCCore.VERIFY_POLICY_QUICK : iNumberOfLeadingZeros + 1;
    }

    /* renamed from: c */
    public static Class m56286c(Object obj) {
        Type[] actualTypeArguments;
        if (!(obj instanceof Comparable)) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls != String.class) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces == null) {
                return null;
            }
            for (Type type : genericInterfaces) {
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    if (parameterizedType.getRawType() != Comparable.class || (actualTypeArguments = parameterizedType.getActualTypeArguments()) == null || actualTypeArguments.length != 1 || actualTypeArguments[0] != cls) {
                    }
                }
            }
            return null;
        }
        return cls;
    }

    /* renamed from: k */
    public static final C17064l m56289k(C17064l[] c17064lArr, int i11) {
        return (C17064l) f49776h.m55976f(c17064lArr, (i11 << f49783o) + f49782n);
    }

    /* renamed from: b */
    public static final boolean m56285b(C17064l[] c17064lArr, int i11, C17064l c17064l) {
        return AbstractC16906a.m55936S(f49776h.f49384a, c17064lArr, (i11 << f49783o) + f49782n, c17064l);
    }

    /* renamed from: h */
    public static final void m56287h(C17064l[] c17064lArr, int i11, C17064l c17064l) {
        f49776h.m55979j(c17064lArr, (i11 << f49783o) + f49782n, c17064l);
    }

    public ConcurrentHashMap() {
    }

    public ConcurrentHashMap(int i11) {
        this(i11, 0.75f, 1);
    }

    public ConcurrentHashMap(Map<? extends K, ? extends V> map) {
        this.sizeCtl = 16;
        putAll(map);
    }

    public ConcurrentHashMap(int i11, float f11, int i12) {
        if (f11 <= 0.0f || i11 < 0 || i12 <= 0) {
            throw new IllegalArgumentException();
        }
        long j11 = (long) (((i11 < i12 ? i12 : i11) / f11) + 1.0d);
        this.sizeCtl = j11 >= 1073741824 ? UCCore.VERIFY_POLICY_QUICK : m56290l((int) j11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long jM56297j = m56297j();
        if (jM56297j < 0) {
            return 0;
        }
        if (jM56297j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jM56297j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return m56297j() <= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int length;
        C17064l c17064lM56289k;
        Object obj2;
        int iM56288i = m56288i(obj.hashCode());
        C17064l[] c17064lArr = this.f49784a;
        if (c17064lArr == null || (length = c17064lArr.length) <= 0 || (c17064lM56289k = m56289k(c17064lArr, (length - 1) & iM56288i)) == null) {
            return null;
        }
        int i11 = c17064lM56289k.f49809a;
        if (i11 == iM56288i) {
            Object obj3 = c17064lM56289k.f49810b;
            if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                return (V) c17064lM56289k.f49811c;
            }
        } else if (i11 < 0) {
            C17064l c17064lMo56308a = c17064lM56289k.mo56308a(obj, iM56288i);
            if (c17064lMo56308a != null) {
                return (V) c17064lMo56308a.f49811c;
            }
            return null;
        }
        while (true) {
            c17064lM56289k = c17064lM56289k.f49812d;
            if (c17064lM56289k == null) {
                return null;
            }
            if (c17064lM56289k.f49809a == iM56288i && ((obj2 = c17064lM56289k.f49810b) == obj || (obj2 != null && obj.equals(obj2)))) {
                break;
            }
        }
        return (V) c17064lM56289k.f49811c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        obj.getClass();
        C17064l[] c17064lArr = this.f49784a;
        if (c17064lArr != null) {
            C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
            while (true) {
                C17064l c17064lM56309a = c17068p.m56309a();
                if (c17064lM56309a == null) {
                    break;
                }
                Object obj2 = c17064lM56309a.f49811c;
                if (obj2 == obj) {
                    return true;
                }
                if (obj2 != null && obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        return (V) m56295f(k11, v11, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x006a, code lost:
    
        r7 = r6.f49811c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006c, code lost:
    
        if (r11 != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006e, code lost:
    
        r6.f49811c = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a5, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m56295f(java.lang.Object r9, java.lang.Object r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.ConcurrentHashMap.m56295f(java.lang.Object, java.lang.Object, boolean):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m56300o(map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            m56295f(entry.getKey(), entry.getValue(), false);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        return (V) m56296g(obj, null, null);
    }

    /* renamed from: g */
    public final Object m56296g(Object obj, Object obj2, Object obj3) {
        int length;
        int i11;
        C17064l c17064lM56289k;
        boolean z11;
        Object obj4;
        C17070r c17070rM56318b;
        Object obj5;
        int iM56288i = m56288i(obj.hashCode());
        C17064l[] c17064lArrM56293d = this.f49784a;
        while (true) {
            if (c17064lArrM56293d == null || (length = c17064lArrM56293d.length) == 0 || (c17064lM56289k = m56289k(c17064lArrM56293d, (i11 = (length - 1) & iM56288i))) == null) {
                break;
            }
            int i12 = c17064lM56289k.f49809a;
            if (i12 == -1) {
                c17064lArrM56293d = m56293d(c17064lArrM56293d, c17064lM56289k);
            } else {
                synchronized (c17064lM56289k) {
                    try {
                        if (m56289k(c17064lArrM56293d, i11) == c17064lM56289k) {
                            z11 = true;
                            if (i12 >= 0) {
                                C17064l c17064l = null;
                                C17064l c17064l2 = c17064lM56289k;
                                while (true) {
                                    if (c17064l2.f49809a != iM56288i || ((obj5 = c17064l2.f49810b) != obj && (obj5 == null || !obj.equals(obj5)))) {
                                        C17064l c17064l3 = c17064l2.f49812d;
                                        if (c17064l3 == null) {
                                            break;
                                        }
                                        c17064l = c17064l2;
                                        c17064l2 = c17064l3;
                                    }
                                }
                                obj4 = c17064l2.f49811c;
                                if (obj3 != null && obj3 != obj4 && (obj4 == null || !obj3.equals(obj4))) {
                                    obj4 = null;
                                } else if (obj2 != null) {
                                    c17064l2.f49811c = obj2;
                                } else if (c17064l != null) {
                                    c17064l.f49812d = c17064l2.f49812d;
                                } else {
                                    m56287h(c17064lArrM56293d, i11, c17064l2.f49812d);
                                }
                            } else if (c17064lM56289k instanceof C17069q) {
                                C17069q c17069q = (C17069q) c17064lM56289k;
                                C17070r c17070r = c17069q.f49827e;
                                if (c17070r != null && (c17070rM56318b = c17070r.m56318b(iM56288i, obj, null)) != null) {
                                    obj4 = c17070rM56318b.f49811c;
                                    if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                        if (obj2 != null) {
                                            c17070rM56318b.f49811c = obj2;
                                        } else if (c17069q.m56317f(c17070rM56318b)) {
                                            m56287h(c17064lArrM56293d, i11, m56291p(c17069q.f49828f));
                                        }
                                    }
                                }
                                obj4 = null;
                            } else if (c17064lM56289k instanceof C17065m) {
                                throw new IllegalStateException("Recursive update");
                            }
                        }
                        z11 = false;
                        obj4 = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z11) {
                    if (obj4 != null) {
                        if (obj2 == null) {
                            m56292a(-1L, -1);
                        }
                        return obj4;
                    }
                }
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        C17064l c17064lM56289k;
        C17064l c17064l;
        C17064l[] c17064lArrM56293d = this.f49784a;
        long j11 = 0;
        loop0: while (true) {
            int i11 = 0;
            while (c17064lArrM56293d != null && i11 < c17064lArrM56293d.length) {
                c17064lM56289k = m56289k(c17064lArrM56293d, i11);
                if (c17064lM56289k == null) {
                    i11++;
                } else {
                    int i12 = c17064lM56289k.f49809a;
                    if (i12 == -1) {
                        break;
                    }
                    synchronized (c17064lM56289k) {
                        try {
                            if (m56289k(c17064lArrM56293d, i11) == c17064lM56289k) {
                                if (i12 >= 0) {
                                    c17064l = c17064lM56289k;
                                } else {
                                    c17064l = c17064lM56289k instanceof C17069q ? ((C17069q) c17064lM56289k).f49828f : null;
                                }
                                while (c17064l != null) {
                                    j11--;
                                    c17064l = c17064l.f49812d;
                                }
                                m56287h(c17064lArrM56293d, i11, null);
                                i11++;
                            }
                        } finally {
                        }
                    }
                }
            }
            c17064lArrM56293d = m56293d(c17064lArrM56293d, c17064lM56289k);
        }
        if (j11 != 0) {
            m56292a(j11, -1);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C17061i c17061i = this.f49787d;
        if (c17061i != null) {
            return c17061i;
        }
        C17061i c17061i2 = new C17061i(this);
        this.f49787d = c17061i2;
        return c17061i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        C17071s c17071s = this.f49788e;
        if (c17071s != null) {
            return c17071s;
        }
        C17071s c17071s2 = new C17071s(this);
        this.f49788e = c17071s2;
        return c17071s2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C17057e c17057e = this.f49789f;
        if (c17057e != null) {
            return c17057e;
        }
        C17057e c17057e2 = new C17057e(this);
        this.f49789f = c17057e2;
        return c17057e2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        C17064l[] c17064lArr = this.f49784a;
        int iHashCode = 0;
        if (c17064lArr != null) {
            C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
            while (true) {
                C17064l c17064lM56309a = c17068p.m56309a();
                if (c17064lM56309a == null) {
                    break;
                }
                iHashCode += c17064lM56309a.f49811c.hashCode() ^ c17064lM56309a.f49810b.hashCode();
            }
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        C17064l[] c17064lArr = this.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        C17068p c17068p = new C17068p(c17064lArr, length, 0, length);
        StringBuilder sb2 = new StringBuilder("{");
        C17064l c17064lM56309a = c17068p.m56309a();
        if (c17064lM56309a != null) {
            while (true) {
                Object obj = c17064lM56309a.f49810b;
                Object obj2 = c17064lM56309a.f49811c;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb2.append(obj);
                sb2.append('=');
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb2.append(obj2);
                c17064lM56309a = c17068p.m56309a();
                if (c17064lM56309a == null) {
                    break;
                }
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        V value;
        V v11;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        C17064l[] c17064lArr = this.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        C17068p c17068p = new C17068p(c17064lArr, length, 0, length);
        while (true) {
            C17064l c17064lM56309a = c17068p.m56309a();
            if (c17064lM56309a != null) {
                Object obj2 = c17064lM56309a.f49811c;
                Object obj3 = map.get(c17064lM56309a.f49810b);
                if (obj3 == null || (obj3 != obj2 && !obj3.equals(obj2))) {
                    break;
                }
            } else {
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    K key = entry.getKey();
                    if (key == null || (value = entry.getValue()) == null || (v11 = get(key)) == null || (value != v11 && !value.equals(v11))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        int i11 = 1;
        int i12 = 0;
        while (i11 < 16) {
            i12++;
            i11 <<= 1;
        }
        int i13 = 32 - i12;
        int i14 = i11 - 1;
        C17066n[] c17066nArr = new C17066n[16];
        for (int i15 = 0; i15 < 16; i15++) {
            c17066nArr[i15] = new C17066n();
        }
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("segments", c17066nArr);
        putFieldPutFields.put("segmentShift", i13);
        putFieldPutFields.put("segmentMask", i14);
        objectOutputStream.writeFields();
        C17064l[] c17064lArr = this.f49784a;
        if (c17064lArr != null) {
            C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
            while (true) {
                C17064l c17064lM56309a = c17068p.m56309a();
                if (c17064lM56309a == null) {
                    break;
                }
                objectOutputStream.writeObject(c17064lM56309a.f49810b);
                objectOutputStream.writeObject(c17064lM56309a.f49811c);
            }
        }
        objectOutputStream.writeObject(null);
        objectOutputStream.writeObject(null);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        long j11;
        long j12;
        Object obj;
        this.sizeCtl = -1;
        objectInputStream.defaultReadObject();
        long j13 = 0;
        long j14 = 0;
        C17064l c17064l = null;
        while (true) {
            Object object = objectInputStream.readObject();
            Object object2 = objectInputStream.readObject();
            j11 = 1;
            if (object == null || object2 == null) {
                break;
            }
            j14++;
            c17064l = new C17064l(m56288i(object.hashCode()), object, object2, c17064l);
        }
        if (j14 == 0) {
            this.sizeCtl = 0;
            return;
        }
        long j15 = (long) ((j14 / 0.75f) + 1.0d);
        int iM56290l = j15 >= 1073741824 ? UCCore.VERIFY_POLICY_QUICK : m56290l((int) j15);
        C17064l[] c17064lArr = new C17064l[iM56290l];
        int i11 = iM56290l - 1;
        while (c17064l != null) {
            C17064l c17064l2 = c17064l.f49812d;
            int i12 = c17064l.f49809a;
            int i13 = i12 & i11;
            C17064l c17064lM56289k = m56289k(c17064lArr, i13);
            boolean z11 = true;
            if (c17064lM56289k == null) {
                j12 = j11;
            } else {
                Object obj2 = c17064l.f49810b;
                if (c17064lM56289k.f49809a < 0) {
                    if (((C17069q) c17064lM56289k).m56316e(i12, obj2, c17064l.f49811c) == null) {
                        j13 += j11;
                    }
                    j12 = j11;
                } else {
                    j12 = j11;
                    int i14 = 0;
                    for (C17064l c17064l3 = c17064lM56289k; c17064l3 != null; c17064l3 = c17064l3.f49812d) {
                        if (c17064l3.f49809a == i12 && ((obj = c17064l3.f49810b) == obj2 || (obj != null && obj2.equals(obj)))) {
                            z11 = false;
                            break;
                        }
                        i14++;
                    }
                    if (z11 && i14 >= 8) {
                        j13 += j12;
                        c17064l.f49812d = c17064lM56289k;
                        C17064l c17064l4 = c17064l;
                        C17070r c17070r = null;
                        C17070r c17070r2 = null;
                        while (c17064l4 != null) {
                            C17070r c17070r3 = new C17070r(c17064l4.f49809a, c17064l4.f49810b, c17064l4.f49811c, null, null);
                            c17070r3.f49833h = c17070r2;
                            if (c17070r2 == null) {
                                c17070r = c17070r3;
                            } else {
                                c17070r2.f49812d = c17070r3;
                            }
                            c17064l4 = c17064l4.f49812d;
                            c17070r2 = c17070r3;
                        }
                        m56287h(c17064lArr, i13, new C17069q(c17070r));
                    }
                }
                z11 = false;
            }
            if (z11) {
                j13 += j12;
                c17064l.f49812d = c17064lM56289k;
                m56287h(c17064lArr, i13, c17064l);
            }
            c17064l = c17064l2;
            j11 = j12;
        }
        this.f49784a = c17064lArr;
        this.sizeCtl = iM56290l - (iM56290l >>> 2);
        this.baseCount = j13;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public V putIfAbsent(K k11, V v11) {
        return (V) m56295f(k11, v11, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public boolean remove(Object obj, Object obj2) {
        obj.getClass();
        return (obj2 == null || m56296g(obj, null, obj2) == null) ? false : true;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public boolean replace(K k11, V v11, V v12) {
        if (k11 == null || v11 == null || v12 == null) {
            throw null;
        }
        return m56296g(k11, v12, v11) != null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw null;
        }
        return m56296g(obj, obj2, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        V v11 = get(obj);
        return v11 == null ? obj2 : v11;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        C17064l[] c17064lArr = this.f49784a;
        if (c17064lArr == null) {
            return;
        }
        C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
        while (true) {
            C17064l c17064lM56309a = c17068p.m56309a();
            if (c17064lM56309a == null) {
                return;
            } else {
                biConsumer.accept(c17064lM56309a.f49810b, c17064lM56309a.f49811c);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public final void replaceAll(BiFunction biFunction) {
        biFunction.getClass();
        C17064l[] c17064lArr = this.f49784a;
        if (c17064lArr == null) {
            return;
        }
        C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
        while (true) {
            C17064l c17064lM56309a = c17068p.m56309a();
            if (c17064lM56309a == null) {
                return;
            }
            Object obj = c17064lM56309a.f49811c;
            Object obj2 = c17064lM56309a.f49810b;
            do {
                Object objApply = biFunction.apply(obj2, obj);
                objApply.getClass();
                if (m56296g(obj2, objApply, obj) == null) {
                    obj = get(obj2);
                }
            } while (obj != null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x008c, code lost:
    
        r5 = r5.f49811c;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object computeIfAbsent(java.lang.Object r12, java.util.function.Function r13) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.ConcurrentHashMap.computeIfAbsent(java.lang.Object, java.util.function.Function):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00aa, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object computeIfPresent(java.lang.Object r14, java.util.function.BiFunction r15) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto Lbd
            if (r15 == 0) goto Lbd
            int r1 = r14.hashCode()
            int r1 = m56288i(r1)
            j$.util.concurrent.l[] r2 = r13.f49784a
            r3 = 0
            r5 = r0
            r4 = 0
        L12:
            if (r2 == 0) goto Lb7
            int r6 = r2.length
            if (r6 != 0) goto L19
            goto Lb7
        L19:
            int r6 = r6 + (-1)
            r6 = r6 & r1
            j$.util.concurrent.l r7 = m56289k(r2, r6)
            if (r7 != 0) goto L24
            goto Lae
        L24:
            int r8 = r7.f49809a
            r9 = -1
            if (r8 != r9) goto L2e
            j$.util.concurrent.l[] r2 = r13.m56293d(r2, r7)
            goto L12
        L2e:
            monitor-enter(r7)
            j$.util.concurrent.l r10 = m56289k(r2, r6)     // Catch: java.lang.Throwable -> L4b
            if (r10 != r7) goto Lab
            if (r8 < 0) goto L70
            r4 = 1
            r10 = r0
            r8 = r7
        L3a:
            int r11 = r8.f49809a     // Catch: java.lang.Throwable -> L4b
            if (r11 != r1) goto L65
            java.lang.Object r11 = r8.f49810b     // Catch: java.lang.Throwable -> L4b
            if (r11 == r14) goto L4e
            if (r11 == 0) goto L65
            boolean r11 = r14.equals(r11)     // Catch: java.lang.Throwable -> L4b
            if (r11 == 0) goto L65
            goto L4e
        L4b:
            r14 = move-exception
            goto Lb5
        L4e:
            java.lang.Object r5 = r8.f49811c     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r5 = r15.apply(r14, r5)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L59
            r8.f49811c = r5     // Catch: java.lang.Throwable -> L4b
            goto Lab
        L59:
            j$.util.concurrent.l r3 = r8.f49812d     // Catch: java.lang.Throwable -> L4b
            if (r10 == 0) goto L60
            r10.f49812d = r3     // Catch: java.lang.Throwable -> L4b
            goto L63
        L60:
            m56287h(r2, r6, r3)     // Catch: java.lang.Throwable -> L4b
        L63:
            r3 = -1
            goto Lab
        L65:
            j$.util.concurrent.l r10 = r8.f49812d     // Catch: java.lang.Throwable -> L4b
            if (r10 != 0) goto L6a
            goto Lab
        L6a:
            int r4 = r4 + 1
            r12 = r10
            r10 = r8
            r8 = r12
            goto L3a
        L70:
            boolean r8 = r7 instanceof p315j$.util.concurrent.C17069q     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L9e
            r4 = r7
            j$.util.concurrent.q r4 = (p315j$.util.concurrent.C17069q) r4     // Catch: java.lang.Throwable -> L4b
            j$.util.concurrent.r r8 = r4.f49827e     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L9c
            j$.util.concurrent.r r8 = r8.m56318b(r1, r14, r0)     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L9c
            java.lang.Object r5 = r8.f49811c     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r5 = r15.apply(r14, r5)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L8c
            r8.f49811c = r5     // Catch: java.lang.Throwable -> L4b
            goto L9c
        L8c:
            boolean r3 = r4.m56317f(r8)     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L9b
            j$.util.concurrent.r r3 = r4.f49828f     // Catch: java.lang.Throwable -> L4b
            j$.util.concurrent.l r3 = m56291p(r3)     // Catch: java.lang.Throwable -> L4b
            m56287h(r2, r6, r3)     // Catch: java.lang.Throwable -> L4b
        L9b:
            r3 = -1
        L9c:
            r4 = 2
            goto Lab
        L9e:
            boolean r6 = r7 instanceof p315j$.util.concurrent.C17065m     // Catch: java.lang.Throwable -> L4b
            if (r6 != 0) goto La3
            goto Lab
        La3:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L4b
            java.lang.String r15 = "Recursive update"
            r14.<init>(r15)     // Catch: java.lang.Throwable -> L4b
            throw r14     // Catch: java.lang.Throwable -> L4b
        Lab:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            if (r4 == 0) goto L12
        Lae:
            if (r3 == 0) goto Lb4
            long r14 = (long) r3
            r13.m56292a(r14, r4)
        Lb4:
            return r5
        Lb5:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            throw r14
        Lb7:
            j$.util.concurrent.l[] r2 = r13.m56294e()
            goto L12
        Lbd:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.ConcurrentHashMap.computeIfPresent(java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        C17064l c17064l;
        Object obj2;
        if (obj == null || biFunction == null) {
            throw null;
        }
        int iM56288i = m56288i(obj.hashCode());
        C17064l[] c17064lArrM56294e = this.f49784a;
        int i11 = 0;
        Object objApply = null;
        int i12 = 0;
        while (true) {
            if (c17064lArrM56294e != null) {
                int length = c17064lArrM56294e.length;
                if (length != 0) {
                    int i13 = (length - 1) & iM56288i;
                    C17064l c17064lM56289k = m56289k(c17064lArrM56294e, i13);
                    if (c17064lM56289k == null) {
                        C17065m c17065m = new C17065m();
                        synchronized (c17065m) {
                            try {
                                if (m56285b(c17064lArrM56294e, i13, c17065m)) {
                                    try {
                                        objApply = biFunction.apply(obj, null);
                                        if (objApply != null) {
                                            c17064l = new C17064l(iM56288i, obj, objApply);
                                            i12 = 1;
                                        } else {
                                            c17064l = null;
                                        }
                                        m56287h(c17064lArrM56294e, i13, c17064l);
                                        i11 = 1;
                                    } catch (Throwable th2) {
                                        m56287h(c17064lArrM56294e, i13, null);
                                        throw th2;
                                    }
                                }
                            } finally {
                            }
                        }
                        if (i11 != 0) {
                        }
                    } else {
                        int i14 = c17064lM56289k.f49809a;
                        if (i14 == -1) {
                            c17064lArrM56294e = m56293d(c17064lArrM56294e, c17064lM56289k);
                        } else {
                            synchronized (c17064lM56289k) {
                                try {
                                    if (m56289k(c17064lArrM56294e, i13) == c17064lM56289k) {
                                        if (i14 >= 0) {
                                            C17064l c17064l2 = null;
                                            C17064l c17064l3 = c17064lM56289k;
                                            i11 = 1;
                                            while (true) {
                                                if (c17064l3.f49809a != iM56288i || ((obj2 = c17064l3.f49810b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                                                    C17064l c17064l4 = c17064l3.f49812d;
                                                    if (c17064l4 == null) {
                                                        Object objApply2 = biFunction.apply(obj, null);
                                                        if (objApply2 == null) {
                                                            objApply = objApply2;
                                                        } else {
                                                            if (c17064l3.f49812d != null) {
                                                                throw new IllegalStateException("Recursive update");
                                                            }
                                                            c17064l3.f49812d = new C17064l(iM56288i, obj, objApply2);
                                                            objApply = objApply2;
                                                            i12 = 1;
                                                        }
                                                    } else {
                                                        i11++;
                                                        c17064l2 = c17064l3;
                                                        c17064l3 = c17064l4;
                                                    }
                                                }
                                            }
                                            Object objApply3 = biFunction.apply(obj, c17064l3.f49811c);
                                            if (objApply3 != null) {
                                                c17064l3.f49811c = objApply3;
                                                objApply = objApply3;
                                            } else {
                                                C17064l c17064l5 = c17064l3.f49812d;
                                                if (c17064l2 != null) {
                                                    c17064l2.f49812d = c17064l5;
                                                } else {
                                                    m56287h(c17064lArrM56294e, i13, c17064l5);
                                                }
                                                objApply = objApply3;
                                                i12 = -1;
                                            }
                                        } else if (c17064lM56289k instanceof C17069q) {
                                            C17069q c17069q = (C17069q) c17064lM56289k;
                                            C17070r c17070r = c17069q.f49827e;
                                            C17070r c17070rM56318b = c17070r != null ? c17070r.m56318b(iM56288i, obj, null) : null;
                                            Object objApply4 = biFunction.apply(obj, c17070rM56318b == null ? null : c17070rM56318b.f49811c);
                                            if (objApply4 != null) {
                                                if (c17070rM56318b != null) {
                                                    c17070rM56318b.f49811c = objApply4;
                                                } else {
                                                    c17069q.m56316e(iM56288i, obj, objApply4);
                                                    i12 = 1;
                                                }
                                            } else if (c17070rM56318b != null) {
                                                if (c17069q.m56317f(c17070rM56318b)) {
                                                    m56287h(c17064lArrM56294e, i13, m56291p(c17069q.f49828f));
                                                }
                                                i12 = -1;
                                            }
                                            objApply = objApply4;
                                            i11 = 1;
                                        } else if (c17064lM56289k instanceof C17065m) {
                                            throw new IllegalStateException("Recursive update");
                                        }
                                    }
                                } finally {
                                }
                            }
                            if (i11 != 0) {
                                if (i11 >= 8) {
                                    m56299n(c17064lArrM56294e, i13);
                                }
                            }
                        }
                    }
                }
            }
            c17064lArrM56294e = m56294e();
        }
        if (i12 != 0) {
            m56292a(i12, i11);
        }
        return objApply;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00dd, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object merge(java.lang.Object r18, java.lang.Object r19, java.util.function.BiFunction r20) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.ConcurrentHashMap.merge(java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    public boolean contains(Object obj) {
        return containsValue(obj);
    }

    public Enumeration<K> keys() {
        C17064l[] c17064lArr = this.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        return new C17060h(c17064lArr, length, length, this, 0);
    }

    public Enumeration<V> elements() {
        C17064l[] c17064lArr = this.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        return new C17060h(c17064lArr, length, length, this, 1);
    }

    /* renamed from: e */
    public final C17064l[] m56294e() {
        while (true) {
            C17064l[] c17064lArr = this.f49784a;
            if (c17064lArr != null && c17064lArr.length != 0) {
                return c17064lArr;
            }
            int i11 = this.sizeCtl;
            if (i11 < 0) {
                Thread.yield();
            } else if (f49776h.m55973c(this, f49777i, i11, -1)) {
                try {
                    C17064l[] c17064lArr2 = this.f49784a;
                    if (c17064lArr2 == null || c17064lArr2.length == 0) {
                        int i12 = i11 > 0 ? i11 : 16;
                        C17064l[] c17064lArr3 = new C17064l[i12];
                        this.f49784a = c17064lArr3;
                        i11 = i12 - (i12 >>> 2);
                        c17064lArr2 = c17064lArr3;
                    }
                    this.sizeCtl = i11;
                    return c17064lArr2;
                } catch (Throwable th2) {
                    this.sizeCtl = i11;
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x013f, code lost:
    
        if (r1.f49786c != r6) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0141, code lost:
    
        r1.f49786c = (p315j$.util.concurrent.C17055c[]) java.util.Arrays.copyOf(r6, r7 << 1);
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m56292a(long r25, int r27) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.ConcurrentHashMap.m56292a(long, int):void");
    }

    /* renamed from: d */
    public final C17064l[] m56293d(C17064l[] c17064lArr, C17064l c17064l) {
        int i11;
        if (c17064l instanceof C17059g) {
            C17064l[] c17064lArr2 = ((C17059g) c17064l).f49802e;
            int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(c17064lArr.length) | 32768;
            while (c17064lArr2 == this.f49785b && this.f49784a == c17064lArr && (i11 = this.sizeCtl) < 0 && (i11 >>> 16) == iNumberOfLeadingZeros && i11 != iNumberOfLeadingZeros + 1 && i11 != 65535 + iNumberOfLeadingZeros && this.transferIndex > 0) {
                if (f49776h.m55973c(this, f49777i, i11, i11 + 1)) {
                    m56298m(c17064lArr, c17064lArr2);
                    break;
                }
            }
            return c17064lArr2;
        }
        return this.f49784a;
    }

    /* renamed from: o */
    public final void m56300o(int i11) {
        int length;
        int iM56290l = i11 >= 536870912 ? UCCore.VERIFY_POLICY_QUICK : m56290l(i11 + (i11 >>> 1) + 1);
        while (true) {
            int i12 = this.sizeCtl;
            if (i12 < 0) {
                break;
            }
            C17064l[] c17064lArr = this.f49784a;
            if (c17064lArr == null || (length = c17064lArr.length) == 0) {
                int i13 = i12 > iM56290l ? i12 : iM56290l;
                if (f49776h.m55973c(this, f49777i, i12, -1)) {
                    try {
                        if (this.f49784a == c17064lArr) {
                            this.f49784a = new C17064l[i13];
                            i12 = i13 - (i13 >>> 2);
                        }
                    } finally {
                        this.sizeCtl = i12;
                    }
                } else {
                    continue;
                }
            } else if (iM56290l <= i12 || length >= 1073741824) {
                break;
            } else if (c17064lArr == this.f49784a) {
                if (f49776h.m55973c(this, f49777i, i12, ((Integer.numberOfLeadingZeros(length) | 32768) << 16) + 2)) {
                    m56298m(c17064lArr, null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r10v9, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r5v5, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r8v13, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r8v8, types: [j$.util.concurrent.l] */
    /* renamed from: m */
    public final void m56298m(C17064l[] c17064lArr, C17064l[] c17064lArr2) {
        C17064l[] c17064lArr3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        C17064l c17069q;
        C17064l c17069q2;
        C17070r c17064l;
        int i17;
        ConcurrentHashMap<K, V> concurrentHashMap = this;
        int length = c17064lArr.length;
        int i18 = f49775g;
        int i19 = i18 > 1 ? (length >>> 3) / i18 : length;
        int i21 = i19 < 16 ? 16 : i19;
        if (c17064lArr2 == null) {
            try {
                C17064l[] c17064lArr4 = new C17064l[length << 1];
                concurrentHashMap.f49785b = c17064lArr4;
                concurrentHashMap.transferIndex = length;
                c17064lArr3 = c17064lArr4;
            } catch (Throwable unused) {
                concurrentHashMap.sizeCtl = Integer.MAX_VALUE;
                return;
            }
        } else {
            c17064lArr3 = c17064lArr2;
        }
        int length2 = c17064lArr3.length;
        C17059g c17059g = new C17059g(c17064lArr3);
        int i22 = 0;
        int i23 = 0;
        boolean zM56285b = true;
        boolean z11 = false;
        while (true) {
            if (zM56285b) {
                int i24 = i22 - 1;
                if (i24 >= i23 || z11) {
                    i23 = i23;
                    i22 = i24;
                    zM56285b = false;
                } else {
                    int i25 = concurrentHashMap.transferIndex;
                    if (i25 <= 0) {
                        i22 = -1;
                    } else {
                        C16907a c16907a = f49776h;
                        int i26 = i23;
                        long j11 = f49778j;
                        if (i25 > i21) {
                            i12 = i26;
                            i13 = i25 - i21;
                            i11 = i24;
                        } else {
                            i11 = i24;
                            i12 = i26;
                            i13 = 0;
                        }
                        boolean zM55973c = c16907a.m55973c(concurrentHashMap, j11, i25, i13);
                        i23 = i13;
                        if (zM55973c) {
                            i22 = i25 - 1;
                        } else {
                            i23 = i12;
                            i22 = i11;
                        }
                    }
                    zM56285b = false;
                }
            } else {
                int i27 = i23;
                C17070r c17064l2 = null;
                if (i22 < 0 || i22 >= length || (i16 = i22 + length) >= length2) {
                    i14 = length;
                    i15 = i21;
                    if (z11) {
                        concurrentHashMap.f49785b = null;
                        concurrentHashMap.f49784a = c17064lArr3;
                        concurrentHashMap.sizeCtl = (i14 << 1) - (i14 >>> 1);
                        return;
                    }
                    int i28 = i22;
                    C16907a c16907a2 = f49776h;
                    long j12 = f49777i;
                    int i29 = concurrentHashMap.sizeCtl;
                    if (!c16907a2.m55973c(concurrentHashMap, j12, i29, i29 - 1)) {
                        i22 = i28;
                    } else {
                        if (i29 - 2 != ((Integer.numberOfLeadingZeros(i14) | 32768) << 16)) {
                            return;
                        }
                        i22 = i14;
                        zM56285b = true;
                        z11 = true;
                    }
                } else {
                    ?? M56289k = m56289k(c17064lArr, i22);
                    if (M56289k == 0) {
                        zM56285b = m56285b(c17064lArr, i22, c17059g);
                        i14 = length;
                        i15 = i21;
                    } else {
                        int i31 = M56289k.f49809a;
                        if (i31 == -1) {
                            i14 = length;
                            i15 = i21;
                            zM56285b = true;
                        } else {
                            synchronized (M56289k) {
                                try {
                                    if (m56289k(c17064lArr, i22) == M56289k) {
                                        if (i31 >= 0) {
                                            int i32 = i31 & length;
                                            C17070r c17070r = M56289k;
                                            for (C17070r c17070r2 = M56289k.f49812d; c17070r2 != null; c17070r2 = c17070r2.f49812d) {
                                                int i33 = c17070r2.f49809a & length;
                                                if (i33 != i32) {
                                                    c17070r = c17070r2;
                                                    i32 = i33;
                                                }
                                            }
                                            if (i32 == 0) {
                                                c17064l = null;
                                                c17064l2 = c17070r;
                                            } else {
                                                c17064l = c17070r;
                                            }
                                            C17064l c17064l3 = M56289k;
                                            while (c17064l3 != c17070r) {
                                                int i34 = c17064l3.f49809a;
                                                Object obj = c17064l3.f49810b;
                                                int i35 = length;
                                                Object obj2 = c17064l3.f49811c;
                                                if ((i34 & i35) == 0) {
                                                    i17 = i21;
                                                    c17064l2 = new C17064l(i34, obj, obj2, c17064l2);
                                                } else {
                                                    i17 = i21;
                                                    c17064l = new C17064l(i34, obj, obj2, c17064l);
                                                }
                                                c17064l3 = c17064l3.f49812d;
                                                length = i35;
                                                i21 = i17;
                                            }
                                            i14 = length;
                                            i15 = i21;
                                            m56287h(c17064lArr3, i22, c17064l2);
                                            m56287h(c17064lArr3, i16, c17064l);
                                            m56287h(c17064lArr, i22, c17059g);
                                        } else {
                                            i14 = length;
                                            i15 = i21;
                                            if (M56289k instanceof C17069q) {
                                                C17069q c17069q3 = (C17069q) M56289k;
                                                C17070r c17070r3 = null;
                                                C17070r c17070r4 = null;
                                                C17064l c17064l4 = c17069q3.f49828f;
                                                int i36 = 0;
                                                int i37 = 0;
                                                C17070r c17070r5 = null;
                                                while (c17064l4 != null) {
                                                    C17069q c17069q4 = c17069q3;
                                                    int i38 = c17064l4.f49809a;
                                                    C17070r c17070r6 = new C17070r(i38, c17064l4.f49810b, c17064l4.f49811c, null, null);
                                                    if ((i38 & i14) == 0) {
                                                        c17070r6.f49833h = c17070r4;
                                                        if (c17070r4 == null) {
                                                            c17064l2 = c17070r6;
                                                        } else {
                                                            c17070r4.f49812d = c17070r6;
                                                        }
                                                        i36++;
                                                        c17070r4 = c17070r6;
                                                    } else {
                                                        c17070r6.f49833h = c17070r3;
                                                        if (c17070r3 == null) {
                                                            c17070r5 = c17070r6;
                                                        } else {
                                                            c17070r3.f49812d = c17070r6;
                                                        }
                                                        i37++;
                                                        c17070r3 = c17070r6;
                                                    }
                                                    c17064l4 = c17064l4.f49812d;
                                                    c17069q3 = c17069q4;
                                                }
                                                C17069q c17069q5 = c17069q3;
                                                if (i36 <= 6) {
                                                    c17069q = m56291p(c17064l2);
                                                } else {
                                                    c17069q = i37 != 0 ? new C17069q(c17064l2) : c17069q5;
                                                }
                                                if (i37 <= 6) {
                                                    c17069q2 = m56291p(c17070r5);
                                                } else {
                                                    c17069q2 = i36 != 0 ? new C17069q(c17070r5) : c17069q5;
                                                }
                                                m56287h(c17064lArr3, i22, c17069q);
                                                m56287h(c17064lArr3, i16, c17069q2);
                                                m56287h(c17064lArr, i22, c17059g);
                                            }
                                        }
                                        zM56285b = true;
                                    } else {
                                        i14 = length;
                                        i15 = i21;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                concurrentHashMap = this;
                i23 = i27;
                length = i14;
                i21 = i15;
            }
        }
    }

    /* renamed from: j */
    public final long m56297j() {
        C17055c[] c17055cArr = this.f49786c;
        long j11 = this.baseCount;
        if (c17055cArr != null) {
            for (C17055c c17055c : c17055cArr) {
                if (c17055c != null) {
                    j11 += c17055c.value;
                }
            }
        }
        return j11;
    }

    /* renamed from: n */
    public final void m56299n(C17064l[] c17064lArr, int i11) {
        int length = c17064lArr.length;
        if (length < 64) {
            m56300o(length << 1);
            return;
        }
        C17064l c17064lM56289k = m56289k(c17064lArr, i11);
        if (c17064lM56289k == null || c17064lM56289k.f49809a < 0) {
            return;
        }
        synchronized (c17064lM56289k) {
            try {
                if (m56289k(c17064lArr, i11) == c17064lM56289k) {
                    C17070r c17070r = null;
                    C17070r c17070r2 = null;
                    C17064l c17064l = c17064lM56289k;
                    while (c17064l != null) {
                        C17070r c17070r3 = new C17070r(c17064l.f49809a, c17064l.f49810b, c17064l.f49811c, null, null);
                        c17070r3.f49833h = c17070r2;
                        if (c17070r2 == null) {
                            c17070r = c17070r3;
                        } else {
                            c17070r2.f49812d = c17070r3;
                        }
                        c17064l = c17064l.f49812d;
                        c17070r2 = c17070r3;
                    }
                    m56287h(c17064lArr, i11, new C17069q(c17070r));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.l] */
    /* renamed from: p */
    public static C17064l m56291p(C17070r c17070r) {
        C17064l c17064l = null;
        C17064l c17064l2 = null;
        for (C17070r c17070r2 = c17070r; c17070r2 != null; c17070r2 = c17070r2.f49812d) {
            C17064l c17064l3 = new C17064l(c17070r2.f49809a, c17070r2.f49810b, c17070r2.f49811c);
            if (c17064l2 == null) {
                c17064l = c17064l3;
            } else {
                c17064l2.f49812d = c17064l3;
            }
            c17064l2 = c17064l3;
        }
        return c17064l;
    }
}
