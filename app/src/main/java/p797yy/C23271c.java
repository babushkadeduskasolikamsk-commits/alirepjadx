package p797yy;

/* renamed from: yy.c */
/* loaded from: classes.dex */
public final class C23271c {

    /* renamed from: a */
    public final String f69282a;

    public C23271c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f69282a = str;
    }

    /* renamed from: b */
    public static C23271c m73650b(String str) {
        return new C23271c(str);
    }

    /* renamed from: a */
    public String m73651a() {
        return this.f69282a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23271c) {
            return this.f69282a.equals(((C23271c) obj).f69282a);
        }
        return false;
    }

    public int hashCode() {
        return this.f69282a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f69282a + "\"}";
    }
}
