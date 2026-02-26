package com.google.firebase.components;

/* loaded from: classes.dex */
public final class Qualified {

    /* renamed from: a */
    public final Class f36053a;

    /* renamed from: b */
    public final Class f36054b;

    public @interface Unqualified {
    }

    public Qualified(Class cls, Class cls2) {
        this.f36053a = cls;
        this.f36054b = cls2;
    }

    /* renamed from: a */
    public static Qualified m42953a(Class cls, Class cls2) {
        return new Qualified(cls, cls2);
    }

    /* renamed from: b */
    public static Qualified m42954b(Class cls) {
        return new Qualified(Unqualified.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Qualified.class != obj.getClass()) {
            return false;
        }
        Qualified qualified = (Qualified) obj;
        if (this.f36054b.equals(qualified.f36054b)) {
            return this.f36053a.equals(qualified.f36053a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f36054b.hashCode() * 31) + this.f36053a.hashCode();
    }

    public String toString() {
        if (this.f36053a == Unqualified.class) {
            return this.f36054b.getName();
        }
        return "@" + this.f36053a.getName() + " " + this.f36054b.getName();
    }
}
