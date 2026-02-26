package com.google.android.gms.internal.auth;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.auth.u1 */
/* loaded from: classes5.dex */
public abstract class AbstractC9086u1 extends AbstractC9100x0 {
    private static final Map zzb = new ConcurrentHashMap();
    protected C9013g3 zzc = C9013g3.m34426a();

    /* renamed from: b */
    public static AbstractC9086u1 m34572b(Class cls) throws ClassNotFoundException {
        Map map = zzb;
        AbstractC9086u1 abstractC9086u1 = (AbstractC9086u1) map.get(cls);
        if (abstractC9086u1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC9086u1 = (AbstractC9086u1) map.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (abstractC9086u1 != null) {
            return abstractC9086u1;
        }
        AbstractC9086u1 abstractC9086u12 = (AbstractC9086u1) ((AbstractC9086u1) AbstractC9068q3.m34498e(cls)).mo34579j(6, null, null);
        if (abstractC9086u12 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC9086u12);
        return abstractC9086u12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r1 != false) goto L17;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.auth.AbstractC9086u1 m34573c(com.google.android.gms.internal.auth.AbstractC9086u1 r3, byte[] r4) throws com.google.android.gms.internal.auth.zzfa {
        /*
            int r0 = r4.length
            com.google.android.gms.internal.auth.n1 r1 = com.google.android.gms.internal.auth.C9051n1.f28672b
            r2 = 0
            com.google.android.gms.internal.auth.u1 r3 = m34578k(r3, r4, r2, r0, r1)
            if (r3 == 0) goto L44
            r4 = 1
            r0 = 0
            java.lang.Object r1 = r3.mo34579j(r4, r0, r0)
            java.lang.Byte r1 = (java.lang.Byte) r1
            byte r1 = r1.byteValue()
            if (r1 != r4) goto L19
            goto L44
        L19:
            if (r1 == 0) goto L37
            com.google.android.gms.internal.auth.y2 r1 = com.google.android.gms.internal.auth.C9107y2.m34605a()
            java.lang.Class r2 = r3.getClass()
            com.google.android.gms.internal.auth.b3 r1 = r1.m34606b(r2)
            boolean r1 = r1.mo34395g(r3)
            if (r4 == r1) goto L2f
            r4 = r0
            goto L30
        L2f:
            r4 = r3
        L30:
            r2 = 2
            r3.mo34579j(r2, r4, r0)
            if (r1 == 0) goto L37
            goto L44
        L37:
            com.google.android.gms.internal.auth.zzgx r4 = new com.google.android.gms.internal.auth.zzgx
            r4.<init>(r3)
            com.google.android.gms.internal.auth.zzfa r4 = r4.zza()
            r4.zze(r3)
            throw r4
        L44:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.AbstractC9086u1.m34573c(com.google.android.gms.internal.auth.u1, byte[]):com.google.android.gms.internal.auth.u1");
    }

    /* renamed from: e */
    public static InterfaceC9096w1 m34574e() {
        return C9112z2.m34613d();
    }

    /* renamed from: f */
    public static Object m34575f(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* renamed from: h */
    public static Object m34576h(InterfaceC9062p2 interfaceC9062p2, String str, Object[] objArr) {
        return new C8977a3(interfaceC9062p2, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", objArr);
    }

    /* renamed from: i */
    public static void m34577i(Class cls, AbstractC9086u1 abstractC9086u1) {
        zzb.put(cls, abstractC9086u1);
    }

    /* renamed from: k */
    public static AbstractC9086u1 m34578k(AbstractC9086u1 abstractC9086u1, byte[] bArr, int i11, int i12, C9051n1 c9051n1) throws zzfa {
        AbstractC9086u1 abstractC9086u12 = (AbstractC9086u1) abstractC9086u1.mo34579j(4, null, null);
        try {
            InterfaceC8983b3 interfaceC8983b3M34606b = C9107y2.m34605a().m34606b(abstractC9086u12.getClass());
            interfaceC8983b3M34606b.mo34393e(abstractC9086u12, bArr, 0, i12, new C8975a1(c9051n1));
            interfaceC8983b3M34606b.mo34389a(abstractC9086u12);
            if (abstractC9086u12.zza == 0) {
                return abstractC9086u12;
            }
            throw new RuntimeException();
        } catch (zzfa e11) {
            e11.zze(abstractC9086u12);
            throw e11;
        } catch (zzgx e12) {
            zzfa zzfaVarZza = e12.zza();
            zzfaVarZza.zze(abstractC9086u12);
            throw zzfaVarZza;
        } catch (IOException e13) {
            if (e13.getCause() instanceof zzfa) {
                throw ((zzfa) e13.getCause());
            }
            zzfa zzfaVar = new zzfa(e13);
            zzfaVar.zze(abstractC9086u12);
            throw zzfaVar;
        } catch (IndexOutOfBoundsException unused) {
            zzfa zzfaVarZzf = zzfa.zzf();
            zzfaVarZzf.zze(abstractC9086u12);
            throw zzfaVarZzf;
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9067q2
    /* renamed from: a */
    public final /* synthetic */ InterfaceC9062p2 mo34493a() {
        return (AbstractC9086u1) mo34579j(6, null, null);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9062p2
    /* renamed from: d */
    public final /* synthetic */ InterfaceC9057o2 mo34479d() {
        AbstractC9081t1 abstractC9081t1 = (AbstractC9081t1) mo34579j(5, null, null);
        abstractC9081t1.m34568f(this);
        return abstractC9081t1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C9107y2.m34605a().m34606b(getClass()).mo34391c(this, (AbstractC9086u1) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.zza;
        if (i11 != 0) {
            return i11;
        }
        int iMo34390b = C9107y2.m34605a().m34606b(getClass()).mo34390b(this);
        this.zza = iMo34390b;
        return iMo34390b;
    }

    /* renamed from: j */
    public abstract Object mo34579j(int i11, Object obj, Object obj2);

    public final String toString() {
        return AbstractC9072r2.m34520a(this, super.toString());
    }
}
