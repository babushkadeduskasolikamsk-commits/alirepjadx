package kotlinx.coroutines.channels;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.channels.j */
/* loaded from: classes3.dex */
public final class C18213j {

    /* renamed from: b */
    public static final b f53365b = new b(null);

    /* renamed from: c */
    public static final c f53366c = new c();

    /* renamed from: a */
    public final Object f53367a;

    /* renamed from: kotlinx.coroutines.channels.j$a */
    public static final class a extends c {

        /* renamed from: a */
        public final Throwable f53368a;

        public a(Throwable th2) {
            this.f53368a = th2;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(this.f53368a, ((a) obj).f53368a);
        }

        public int hashCode() {
            Throwable th2 = this.f53368a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // kotlinx.coroutines.channels.C18213j.c
        public String toString() {
            return "Closed(" + this.f53368a + ')';
        }
    }

    /* renamed from: kotlinx.coroutines.channels.j$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Object m58557a(Throwable th2) {
            return C18213j.m58548c(new a(th2));
        }

        /* renamed from: b */
        public final Object m58558b() {
            return C18213j.m58548c(C18213j.f53366c);
        }

        /* renamed from: c */
        public final Object m58559c(Object obj) {
            return C18213j.m58548c(obj);
        }

        public b() {
        }
    }

    /* renamed from: kotlinx.coroutines.channels.j$c */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    public /* synthetic */ C18213j(Object obj) {
        this.f53367a = obj;
    }

    /* renamed from: b */
    public static final /* synthetic */ C18213j m58547b(Object obj) {
        return new C18213j(obj);
    }

    /* renamed from: c */
    public static Object m58548c(Object obj) {
        return obj;
    }

    /* renamed from: d */
    public static boolean m58549d(Object obj, Object obj2) {
        return (obj2 instanceof C18213j) && Intrinsics.areEqual(obj, ((C18213j) obj2).m58556k());
    }

    /* renamed from: e */
    public static final Throwable m58550e(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f53368a;
        }
        return null;
    }

    /* renamed from: f */
    public static final Object m58551f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    /* renamed from: g */
    public static int m58552g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: h */
    public static final boolean m58553h(Object obj) {
        return obj instanceof a;
    }

    /* renamed from: i */
    public static final boolean m58554i(Object obj) {
        return !(obj instanceof c);
    }

    /* renamed from: j */
    public static String m58555j(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m58549d(this.f53367a, obj);
    }

    public int hashCode() {
        return m58552g(this.f53367a);
    }

    /* renamed from: k */
    public final /* synthetic */ Object m58556k() {
        return this.f53367a;
    }

    public String toString() {
        return m58555j(this.f53367a);
    }
}
