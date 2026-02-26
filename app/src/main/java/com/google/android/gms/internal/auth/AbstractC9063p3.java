package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.auth.p3 */
/* loaded from: classes5.dex */
public abstract class AbstractC9063p3 {

    /* renamed from: a */
    public final Unsafe f28700a;

    public AbstractC9063p3(Unsafe unsafe) {
        this.f28700a = unsafe;
    }

    /* renamed from: a */
    public abstract double mo34460a(Object obj, long j11);

    /* renamed from: b */
    public abstract float mo34461b(Object obj, long j11);

    /* renamed from: c */
    public abstract void mo34462c(Object obj, long j11, boolean z11);

    /* renamed from: d */
    public abstract void mo34463d(Object obj, long j11, double d11);

    /* renamed from: e */
    public abstract void mo34464e(Object obj, long j11, float f11);

    /* renamed from: f */
    public abstract boolean mo34465f(Object obj, long j11);

    /* renamed from: g */
    public final int m34480g(Class cls) {
        return this.f28700a.arrayBaseOffset(cls);
    }

    /* renamed from: h */
    public final int m34481h(Class cls) {
        return this.f28700a.arrayIndexScale(cls);
    }

    /* renamed from: i */
    public final int m34482i(Object obj, long j11) {
        return this.f28700a.getInt(obj, j11);
    }

    /* renamed from: j */
    public final long m34483j(Object obj, long j11) {
        return this.f28700a.getLong(obj, j11);
    }

    /* renamed from: k */
    public final long m34484k(Field field) {
        return this.f28700a.objectFieldOffset(field);
    }

    /* renamed from: l */
    public final Object m34485l(Object obj, long j11) {
        return this.f28700a.getObject(obj, j11);
    }

    /* renamed from: m */
    public final void m34486m(Object obj, long j11, int i11) {
        this.f28700a.putInt(obj, j11, i11);
    }

    /* renamed from: n */
    public final void m34487n(Object obj, long j11, long j12) {
        this.f28700a.putLong(obj, j11, j12);
    }

    /* renamed from: o */
    public final void m34488o(Object obj, long j11, Object obj2) {
        this.f28700a.putObject(obj, j11, obj2);
    }
}
