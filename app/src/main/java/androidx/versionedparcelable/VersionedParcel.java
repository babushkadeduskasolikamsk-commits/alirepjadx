package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.collection.C1377a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p288i4.InterfaceC15305c;

/* loaded from: classes3.dex */
public abstract class VersionedParcel {

    /* renamed from: a */
    public final C1377a f10274a;

    /* renamed from: b */
    public final C1377a f10275b;

    /* renamed from: c */
    public final C1377a f10276c;

    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th2) {
            super(th2);
        }
    }

    public VersionedParcel(C1377a c1377a, C1377a c1377a2, C1377a c1377a3) {
        this.f10274a = c1377a;
        this.f10275b = c1377a2;
        this.f10276c = c1377a3;
    }

    /* renamed from: A */
    public abstract void mo13383A(byte[] bArr);

    /* renamed from: B */
    public void m13384B(byte[] bArr, int i11) {
        mo13419w(i11);
        mo13383A(bArr);
    }

    /* renamed from: C */
    public abstract void mo13385C(CharSequence charSequence);

    /* renamed from: D */
    public void m13386D(CharSequence charSequence, int i11) {
        mo13419w(i11);
        mo13385C(charSequence);
    }

    /* renamed from: E */
    public abstract void mo13387E(int i11);

    /* renamed from: F */
    public void m13388F(int i11, int i12) {
        mo13419w(i12);
        mo13387E(i11);
    }

    /* renamed from: G */
    public abstract void mo13389G(Parcelable parcelable);

    /* renamed from: H */
    public void m13390H(Parcelable parcelable, int i11) {
        mo13419w(i11);
        mo13389G(parcelable);
    }

    /* renamed from: I */
    public abstract void mo13391I(String str);

    /* renamed from: J */
    public void m13392J(String str, int i11) {
        mo13419w(i11);
        mo13391I(str);
    }

    /* renamed from: K */
    public void m13393K(InterfaceC15305c interfaceC15305c, VersionedParcel versionedParcel) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            m13401e(interfaceC15305c.getClass()).invoke(null, interfaceC15305c, versionedParcel);
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e11);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e12);
        } catch (NoSuchMethodException e13) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e13);
        } catch (InvocationTargetException e14) {
            if (!(e14.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e14);
            }
            throw ((RuntimeException) e14.getCause());
        }
    }

    /* renamed from: L */
    public void m13394L(InterfaceC15305c interfaceC15305c) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (interfaceC15305c == null) {
            mo13391I(null);
            return;
        }
        m13396N(interfaceC15305c);
        VersionedParcel versionedParcelMo13398b = mo13398b();
        m13393K(interfaceC15305c, versionedParcelMo13398b);
        versionedParcelMo13398b.mo13397a();
    }

    /* renamed from: M */
    public void m13395M(InterfaceC15305c interfaceC15305c, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo13419w(i11);
        m13394L(interfaceC15305c);
    }

    /* renamed from: N */
    public final void m13396N(InterfaceC15305c interfaceC15305c) {
        try {
            mo13391I(m13399c(interfaceC15305c.getClass()).getName());
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException(interfaceC15305c.getClass().getSimpleName() + " does not have a Parcelizer", e11);
        }
    }

    /* renamed from: a */
    public abstract void mo13397a();

    /* renamed from: b */
    public abstract VersionedParcel mo13398b();

    /* renamed from: c */
    public final Class m13399c(Class cls) throws ClassNotFoundException {
        Class cls2 = (Class) this.f10276c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f10276c.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: d */
    public final Method m13400d(String str) throws NoSuchMethodException, SecurityException {
        Method method = (Method) this.f10274a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.f10274a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final Method m13401e(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method = (Method) this.f10275b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM13399c = m13399c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM13399c.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.f10275b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: f */
    public boolean m13402f() {
        return false;
    }

    /* renamed from: g */
    public abstract boolean mo13403g();

    /* renamed from: h */
    public boolean m13404h(boolean z11, int i11) {
        return !mo13409m(i11) ? z11 : mo13403g();
    }

    /* renamed from: i */
    public abstract byte[] mo13405i();

    /* renamed from: j */
    public byte[] m13406j(byte[] bArr, int i11) {
        return !mo13409m(i11) ? bArr : mo13405i();
    }

    /* renamed from: k */
    public abstract CharSequence mo13407k();

    /* renamed from: l */
    public CharSequence m13408l(CharSequence charSequence, int i11) {
        return !mo13409m(i11) ? charSequence : mo13407k();
    }

    /* renamed from: m */
    public abstract boolean mo13409m(int i11);

    /* renamed from: n */
    public InterfaceC15305c m13410n(String str, VersionedParcel versionedParcel) {
        try {
            return (InterfaceC15305c) m13400d(str).invoke(null, versionedParcel);
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e11);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e12);
        } catch (NoSuchMethodException e13) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e13);
        } catch (InvocationTargetException e14) {
            if (e14.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e14.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e14);
        }
    }

    /* renamed from: o */
    public abstract int mo13411o();

    /* renamed from: p */
    public int m13412p(int i11, int i12) {
        return !mo13409m(i12) ? i11 : mo13411o();
    }

    /* renamed from: q */
    public abstract Parcelable mo13413q();

    /* renamed from: r */
    public Parcelable m13414r(Parcelable parcelable, int i11) {
        return !mo13409m(i11) ? parcelable : mo13413q();
    }

    /* renamed from: s */
    public abstract String mo13415s();

    /* renamed from: t */
    public String m13416t(String str, int i11) {
        return !mo13409m(i11) ? str : mo13415s();
    }

    /* renamed from: u */
    public InterfaceC15305c m13417u() {
        String strMo13415s = mo13415s();
        if (strMo13415s == null) {
            return null;
        }
        return m13410n(strMo13415s, mo13398b());
    }

    /* renamed from: v */
    public InterfaceC15305c m13418v(InterfaceC15305c interfaceC15305c, int i11) {
        return !mo13409m(i11) ? interfaceC15305c : m13417u();
    }

    /* renamed from: w */
    public abstract void mo13419w(int i11);

    /* renamed from: x */
    public void m13420x(boolean z11, boolean z12) {
    }

    /* renamed from: y */
    public abstract void mo13421y(boolean z11);

    /* renamed from: z */
    public void m13422z(boolean z11, int i11) {
        mo13419w(i11);
        mo13421y(z11);
    }
}
