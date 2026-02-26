package androidx.work;

import android.util.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.work.e */
/* loaded from: classes.dex */
public final class C2926e {

    /* renamed from: b */
    public static final String f10613b = AbstractC2995m.m14049i("Data");

    /* renamed from: c */
    public static final C2926e f10614c = new a().m13785a();

    /* renamed from: a */
    public Map f10615a;

    /* renamed from: androidx.work.e$a */
    public static final class a {

        /* renamed from: a */
        public Map f10616a = new HashMap();

        /* renamed from: a */
        public C2926e m13785a() throws Throwable {
            C2926e c2926e = new C2926e(this.f10616a);
            C2926e.m13779m(c2926e);
            return c2926e;
        }

        /* renamed from: b */
        public a m13786b(String str, Object obj) {
            if (obj == null) {
                this.f10616a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                this.f10616a.put(str, obj);
                return this;
            }
            if (cls == boolean[].class) {
                this.f10616a.put(str, C2926e.m13772a((boolean[]) obj));
                return this;
            }
            if (cls == byte[].class) {
                this.f10616a.put(str, C2926e.m13773b((byte[]) obj));
                return this;
            }
            if (cls == int[].class) {
                this.f10616a.put(str, C2926e.m13776e((int[]) obj));
                return this;
            }
            if (cls == long[].class) {
                this.f10616a.put(str, C2926e.m13777f((long[]) obj));
                return this;
            }
            if (cls == float[].class) {
                this.f10616a.put(str, C2926e.m13775d((float[]) obj));
                return this;
            }
            if (cls == double[].class) {
                this.f10616a.put(str, C2926e.m13774c((double[]) obj));
                return this;
            }
            throw new IllegalArgumentException("Key " + str + "has invalid type " + cls);
        }

        /* renamed from: c */
        public a m13787c(C2926e c2926e) {
            m13788d(c2926e.f10615a);
            return this;
        }

        /* renamed from: d */
        public a m13788d(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                m13786b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* renamed from: e */
        public a m13789e(String str, int i11) {
            this.f10616a.put(str, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: f */
        public a m13790f(String str, long j11) {
            this.f10616a.put(str, Long.valueOf(j11));
            return this;
        }

        /* renamed from: g */
        public a m13791g(String str, String str2) {
            this.f10616a.put(str, str2);
            return this;
        }
    }

    public C2926e(C2926e c2926e) {
        this.f10615a = new HashMap(c2926e.f10615a);
    }

    /* renamed from: a */
    public static Boolean[] m13772a(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i11 = 0; i11 < zArr.length; i11++) {
            boolArr[i11] = Boolean.valueOf(zArr[i11]);
        }
        return boolArr;
    }

    /* renamed from: b */
    public static Byte[] m13773b(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr2[i11] = Byte.valueOf(bArr[i11]);
        }
        return bArr2;
    }

    /* renamed from: c */
    public static Double[] m13774c(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i11 = 0; i11 < dArr.length; i11++) {
            dArr2[i11] = Double.valueOf(dArr[i11]);
        }
        return dArr2;
    }

    /* renamed from: d */
    public static Float[] m13775d(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            fArr2[i11] = Float.valueOf(fArr[i11]);
        }
        return fArr2;
    }

    /* renamed from: e */
    public static Integer[] m13776e(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            numArr[i11] = Integer.valueOf(iArr[i11]);
        }
        return numArr;
    }

    /* renamed from: f */
    public static Long[] m13777f(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i11 = 0; i11 < jArr.length; i11++) {
            lArr[i11] = Long.valueOf(jArr[i11]);
        }
        return lArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0031 A[EXC_TOP_SPLITTER, PHI: r3
  0x0031: PHI (r3v8 java.io.ObjectInputStream) = (r3v7 java.io.ObjectInputStream), (r3v10 java.io.ObjectInputStream) binds: [B:31:0x0056, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.work.C2926e m13778g(byte[] r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Error in Data#fromByteArray: "
            int r1 = r7.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto L76
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            r2.<init>(r7)
            r7 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L46 java.lang.ClassNotFoundException -> L4a java.io.IOException -> L4f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L46 java.lang.ClassNotFoundException -> L4a java.io.IOException -> L4f
            int r7 = r3.readInt()     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
        L1b:
            if (r7 <= 0) goto L31
            java.lang.String r4 = r3.readUTF()     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
            java.lang.Object r5 = r3.readObject()     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
            r1.put(r4, r5)     // Catch: java.lang.Throwable -> L2b java.lang.ClassNotFoundException -> L2d java.io.IOException -> L2f
            int r7 = r7 + (-1)
            goto L1b
        L2b:
            r7 = move-exception
            goto L5f
        L2d:
            r7 = move-exception
            goto L51
        L2f:
            r7 = move-exception
            goto L51
        L31:
            r3.close()     // Catch: java.io.IOException -> L35
            goto L3b
        L35:
            r7 = move-exception
            java.lang.String r3 = androidx.work.C2926e.f10613b
            android.util.Log.e(r3, r0, r7)
        L3b:
            r2.close()     // Catch: java.io.IOException -> L3f
            goto L59
        L3f:
            r7 = move-exception
            java.lang.String r2 = androidx.work.C2926e.f10613b
            android.util.Log.e(r2, r0, r7)
            goto L59
        L46:
            r1 = move-exception
            r3 = r7
            r7 = r1
            goto L5f
        L4a:
            r3 = move-exception
        L4b:
            r6 = r3
            r3 = r7
            r7 = r6
            goto L51
        L4f:
            r3 = move-exception
            goto L4b
        L51:
            java.lang.String r4 = androidx.work.C2926e.f10613b     // Catch: java.lang.Throwable -> L2b
            android.util.Log.e(r4, r0, r7)     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L3b
            goto L31
        L59:
            androidx.work.e r7 = new androidx.work.e
            r7.<init>(r1)
            return r7
        L5f:
            if (r3 == 0) goto L6b
            r3.close()     // Catch: java.io.IOException -> L65
            goto L6b
        L65:
            r1 = move-exception
            java.lang.String r3 = androidx.work.C2926e.f10613b
            android.util.Log.e(r3, r0, r1)
        L6b:
            r2.close()     // Catch: java.io.IOException -> L6f
            goto L75
        L6f:
            r1 = move-exception
            java.lang.String r2 = androidx.work.C2926e.f10613b
            android.util.Log.e(r2, r0, r1)
        L75:
            throw r7
        L76:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.C2926e.m13778g(byte[]):androidx.work.e");
    }

    /* renamed from: m */
    public static byte[] m13779m(C2926e c2926e) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeInt(c2926e.m13784l());
                    for (Map.Entry entry : c2926e.f10615a.entrySet()) {
                        objectOutputStream2.writeUTF((String) entry.getKey());
                        objectOutputStream2.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e11) {
                        Log.e(f10613b, "Error in Data#toByteArray: ", e11);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e12) {
                        Log.e(f10613b, "Error in Data#toByteArray: ", e12);
                    }
                    if (byteArrayOutputStream.size() <= 10240) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                } catch (IOException e13) {
                    e = e13;
                    objectOutputStream = objectOutputStream2;
                    Log.e(f10613b, "Error in Data#toByteArray: ", e);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e14) {
                            Log.e(f10613b, "Error in Data#toByteArray: ", e14);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e15) {
                        Log.e(f10613b, "Error in Data#toByteArray: ", e15);
                    }
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e16) {
                            Log.e(f10613b, "Error in Data#toByteArray: ", e16);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e17) {
                        Log.e(f10613b, "Error in Data#toByteArray: ", e17);
                        throw th;
                    }
                }
            } catch (IOException e18) {
                e = e18;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2926e.class != obj.getClass()) {
            return false;
        }
        C2926e c2926e = (C2926e) obj;
        Set<String> setKeySet = this.f10615a.keySet();
        if (!setKeySet.equals(c2926e.f10615a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f10615a.get(str);
            Object obj3 = c2926e.f10615a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public int m13780h(String str, int i11) {
        Object obj = this.f10615a.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i11;
    }

    public int hashCode() {
        return this.f10615a.hashCode() * 31;
    }

    /* renamed from: i */
    public Map m13781i() {
        return Collections.unmodifiableMap(this.f10615a);
    }

    /* renamed from: j */
    public long m13782j(String str, long j11) {
        Object obj = this.f10615a.get(str);
        return obj instanceof Long ? ((Long) obj).longValue() : j11;
    }

    /* renamed from: k */
    public String m13783k(String str) {
        Object obj = this.f10615a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: l */
    public int m13784l() {
        return this.f10615a.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Data {");
        if (!this.f10615a.isEmpty()) {
            for (String str : this.f10615a.keySet()) {
                sb2.append(str);
                sb2.append(" : ");
                Object obj = this.f10615a.get(str);
                if (obj instanceof Object[]) {
                    sb2.append(Arrays.toString((Object[]) obj));
                } else {
                    sb2.append(obj);
                }
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append("}");
        return sb2.toString();
    }

    public C2926e(Map map) {
        this.f10615a = new HashMap(map);
    }
}
