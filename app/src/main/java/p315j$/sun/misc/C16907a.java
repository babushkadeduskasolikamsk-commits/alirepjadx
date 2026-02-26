package p315j$.sun.misc;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import p315j$.util.concurrent.C17064l;
import p315j$.util.concurrent.C17069q;
import sun.misc.Unsafe;

/* renamed from: j$.sun.misc.a */
/* loaded from: classes2.dex */
public final class C16907a {

    /* renamed from: b */
    public static final C16907a f49383b;

    /* renamed from: a */
    public final Unsafe f49384a;

    static {
        Field fieldM55970g = m55970g();
        fieldM55970g.setAccessible(true);
        try {
            f49383b = new C16907a((Unsafe) fieldM55970g.get(null));
        } catch (IllegalAccessException e11) {
            throw new AssertionError("Couldn't get the Unsafe", e11);
        }
    }

    public C16907a(Unsafe unsafe) {
        this.f49384a = unsafe;
    }

    /* renamed from: g */
    public static Field m55970g() {
        try {
            return Unsafe.class.getDeclaredField("theUnsafe");
        } catch (NoSuchFieldException e11) {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && Unsafe.class.isAssignableFrom(field.getType())) {
                    return field;
                }
            }
            throw new AssertionError("Couldn't find the Unsafe", e11);
        }
    }

    /* renamed from: e */
    public final int m55975e(C17069q c17069q, long j11) {
        while (true) {
            int intVolatile = this.f49384a.getIntVolatile(c17069q, j11);
            C17069q c17069q2 = c17069q;
            long j12 = j11;
            if (this.f49384a.compareAndSwapInt(c17069q2, j12, intVolatile, intVolatile - 4)) {
                return intVolatile;
            }
            c17069q = c17069q2;
            j11 = j12;
        }
    }

    /* renamed from: i */
    public final long m55978i(Field field) {
        return this.f49384a.objectFieldOffset(field);
    }

    /* renamed from: h */
    public final long m55977h(Class cls, String str) {
        try {
            return m55978i(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e11) {
            throw new AssertionError("Cannot find field:", e11);
        }
    }

    /* renamed from: a */
    public final int m55971a(Class cls) {
        return this.f49384a.arrayBaseOffset(cls);
    }

    /* renamed from: b */
    public final int m55972b(Class cls) {
        return this.f49384a.arrayIndexScale(cls);
    }

    /* renamed from: f */
    public final Object m55976f(Object obj, long j11) {
        return this.f49384a.getObjectVolatile(obj, j11);
    }

    /* renamed from: j */
    public final void m55979j(Object obj, long j11, C17064l c17064l) {
        this.f49384a.putObjectVolatile(obj, j11, c17064l);
    }

    /* renamed from: c */
    public final boolean m55973c(Object obj, long j11, int i11, int i12) {
        return this.f49384a.compareAndSwapInt(obj, j11, i11, i12);
    }

    /* renamed from: d */
    public final boolean m55974d(Object obj, long j11, long j12, long j13) {
        return this.f49384a.compareAndSwapLong(obj, j11, j12, j13);
    }
}
