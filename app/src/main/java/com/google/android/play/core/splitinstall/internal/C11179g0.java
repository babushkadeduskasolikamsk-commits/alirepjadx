package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Field;

/* renamed from: com.google.android.play.core.splitinstall.internal.g0 */
/* loaded from: classes5.dex */
public class C11179g0 {

    /* renamed from: a */
    public final Object f34874a;

    /* renamed from: b */
    public final Field f34875b;

    /* renamed from: c */
    public final Class f34876c;

    public C11179g0(Object obj, Field field, Class cls) {
        this.f34874a = obj;
        this.f34875b = field;
        this.f34876c = cls;
    }

    /* renamed from: a */
    public final Object m40465a() {
        try {
            return this.f34876c.cast(this.f34875b.get(this.f34874a));
        } catch (Exception e11) {
            throw new zzbl(String.format("Failed to get value of field %s of type %s on object of type %s", this.f34875b.getName(), this.f34874a.getClass().getName(), this.f34876c.getName()), e11);
        }
    }

    /* renamed from: b */
    public final Field m40466b() {
        return this.f34875b;
    }

    /* renamed from: c */
    public final void m40467c(Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            this.f34875b.set(this.f34874a, obj);
        } catch (Exception e11) {
            throw new zzbl(String.format("Failed to set value of field %s of type %s on object of type %s", this.f34875b.getName(), this.f34874a.getClass().getName(), this.f34876c.getName()), e11);
        }
    }
}
