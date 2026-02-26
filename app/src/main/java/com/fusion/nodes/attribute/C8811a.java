package com.fusion.nodes.attribute;

/* renamed from: com.fusion.nodes.attribute.a */
/* loaded from: classes.dex */
public final class C8811a {

    /* renamed from: a */
    public final int f27324a;

    public /* synthetic */ C8811a(int i11) {
        this.f27324a = i11;
    }

    /* renamed from: a */
    public static final /* synthetic */ C8811a m33150a(int i11) {
        return new C8811a(i11);
    }

    /* renamed from: b */
    public static int m33151b(int i11) {
        return i11;
    }

    /* renamed from: c */
    public static boolean m33152c(int i11, Object obj) {
        return (obj instanceof C8811a) && i11 == ((C8811a) obj).m33156g();
    }

    /* renamed from: d */
    public static final boolean m33153d(int i11, int i12) {
        return i11 == i12;
    }

    /* renamed from: e */
    public static int m33154e(int i11) {
        return i11;
    }

    /* renamed from: f */
    public static String m33155f(int i11) {
        return "ArrayAdditionWatcherInfo(partGlobalFactoryId=" + i11 + ")";
    }

    public boolean equals(Object obj) {
        return m33152c(this.f27324a, obj);
    }

    /* renamed from: g */
    public final /* synthetic */ int m33156g() {
        return this.f27324a;
    }

    public int hashCode() {
        return m33154e(this.f27324a);
    }

    public String toString() {
        return m33155f(this.f27324a);
    }
}
