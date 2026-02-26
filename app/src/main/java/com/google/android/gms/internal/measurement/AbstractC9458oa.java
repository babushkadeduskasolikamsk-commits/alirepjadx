package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.measurement.oa */
/* loaded from: classes5.dex */
public abstract class AbstractC9458oa extends AbstractC9356i9 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected C9342hc zzc = C9342hc.m35001a();

    /* renamed from: A */
    public static final boolean m35324A(AbstractC9458oa abstractC9458oa, boolean z11) {
        byte bByteValue = ((Byte) abstractC9458oa.mo34707B(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo35372d = C9544tb.m35607a().m35608b(abstractC9458oa.getClass()).mo35372d(abstractC9458oa);
        if (z11) {
            abstractC9458oa.mo34707B(2, true != zMo35372d ? null : abstractC9458oa, null);
        }
        return zMo35372d;
    }

    /* renamed from: r */
    public static AbstractC9458oa m35325r(Class cls) throws ClassNotFoundException {
        Map map = zzd;
        AbstractC9458oa abstractC9458oa = (AbstractC9458oa) map.get(cls);
        if (abstractC9458oa == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC9458oa = (AbstractC9458oa) map.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (abstractC9458oa != null) {
            return abstractC9458oa;
        }
        AbstractC9458oa abstractC9458oa2 = (AbstractC9458oa) ((AbstractC9458oa) AbstractC9443nc.m35244h(cls)).mo34707B(6, null, null);
        if (abstractC9458oa2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC9458oa2);
        return abstractC9458oa2;
    }

    /* renamed from: s */
    public static void m35326s(Class cls, AbstractC9458oa abstractC9458oa) {
        abstractC9458oa.m35337k();
        zzd.put(cls, abstractC9458oa);
    }

    /* renamed from: t */
    public static Object m35327t(InterfaceC9408lb interfaceC9408lb, String str, Object[] objArr) {
        return new C9577vb(interfaceC9408lb, str, objArr);
    }

    /* renamed from: u */
    public static Object m35328u(Method method, Object obj, Object... objArr) {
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

    /* renamed from: v */
    public static InterfaceC9526sa m35329v() {
        return C9475pa.m35398d();
    }

    /* renamed from: w */
    public static InterfaceC9543ta m35330w() {
        return C9640za.m36243d();
    }

    /* renamed from: x */
    public static InterfaceC9543ta m35331x(InterfaceC9543ta interfaceC9543ta) {
        int size = interfaceC9543ta.size();
        return interfaceC9543ta.mo35401F0(size + size);
    }

    /* renamed from: y */
    public static InterfaceC9560ua m35332y() {
        return C9561ub.m35638d();
    }

    /* renamed from: z */
    public static InterfaceC9560ua m35333z(InterfaceC9560ua interfaceC9560ua) {
        int size = interfaceC9560ua.size();
        return interfaceC9560ua.mo35401F0(size + size);
    }

    /* renamed from: B */
    public abstract Object mo34707B(int i11, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC9408lb
    /* renamed from: a */
    public final int mo35147a() {
        if (m35336j()) {
            int iM35334h = m35334h(null);
            if (iM35334h >= 0) {
                return iM35334h;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM35334h).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iM35334h);
            throw new IllegalStateException(sb2.toString());
        }
        int i11 = this.zzb & Integer.MAX_VALUE;
        if (i11 != Integer.MAX_VALUE) {
            return i11;
        }
        int iM35334h2 = m35334h(null);
        if (iM35334h2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iM35334h2;
            return iM35334h2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iM35334h2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iM35334h2);
        throw new IllegalStateException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9408lb
    /* renamed from: c */
    public final /* synthetic */ InterfaceC9391kb mo35148c() {
        return (AbstractC9424ma) mo34707B(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9408lb
    /* renamed from: d */
    public final void mo35149d(AbstractC9607x9 abstractC9607x9) {
        C9544tb.m35607a().m35608b(getClass()).mo35374f(this, C9623y9.m36193L(abstractC9607x9));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9425mb
    /* renamed from: e */
    public final /* synthetic */ InterfaceC9408lb mo35212e() {
        return (AbstractC9458oa) mo34707B(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C9544tb.m35607a().m35608b(getClass()).mo35376h(this, (AbstractC9458oa) obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9356i9
    /* renamed from: f */
    public final int mo35037f(InterfaceC9593wb interfaceC9593wb) {
        if (m35336j()) {
            int iMo35369a = interfaceC9593wb.mo35369a(this);
            if (iMo35369a >= 0) {
                return iMo35369a;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo35369a).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iMo35369a);
            throw new IllegalStateException(sb2.toString());
        }
        int i11 = this.zzb & Integer.MAX_VALUE;
        if (i11 != Integer.MAX_VALUE) {
            return i11;
        }
        int iMo35369a2 = interfaceC9593wb.mo35369a(this);
        if (iMo35369a2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iMo35369a2;
            return iMo35369a2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iMo35369a2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iMo35369a2);
        throw new IllegalStateException(sb3.toString());
    }

    /* renamed from: h */
    public final int m35334h(InterfaceC9593wb interfaceC9593wb) {
        return C9544tb.m35607a().m35608b(getClass()).mo35369a(this);
    }

    public final int hashCode() {
        if (m35336j()) {
            return m35339m();
        }
        int i11 = this.zza;
        if (i11 != 0) {
            return i11;
        }
        int iM35339m = m35339m();
        this.zza = iM35339m;
        return iM35339m;
    }

    /* renamed from: i */
    public final boolean m35335i() {
        return m35324A(this, true);
    }

    /* renamed from: j */
    public final boolean m35336j() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: k */
    public final void m35337k() {
        this.zzb &= Integer.MAX_VALUE;
    }

    /* renamed from: l */
    public final AbstractC9458oa m35338l() {
        return (AbstractC9458oa) mo34707B(4, null, null);
    }

    /* renamed from: m */
    public final int m35339m() {
        return C9544tb.m35607a().m35608b(getClass()).mo35370b(this);
    }

    /* renamed from: n */
    public final void m35340n() {
        C9544tb.m35607a().m35608b(getClass()).mo35373e(this);
        m35337k();
    }

    /* renamed from: o */
    public final AbstractC9424ma m35341o() {
        return (AbstractC9424ma) mo34707B(5, null, null);
    }

    /* renamed from: p */
    public final AbstractC9424ma m35342p() {
        AbstractC9424ma abstractC9424ma = (AbstractC9424ma) mo34707B(5, null, null);
        abstractC9424ma.m35210s(this);
        return abstractC9424ma;
    }

    /* renamed from: q */
    public final void m35343q(int i11) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final String toString() {
        return AbstractC9442nb.m35228a(this, super.toString());
    }
}
