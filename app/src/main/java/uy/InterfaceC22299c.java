package uy;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p005a1.AbstractC0051k;
import p796yx.AbstractC23267c;
import sx.C21644a;

/* renamed from: uy.c */
/* loaded from: classes.dex */
public interface InterfaceC22299c {

    /* renamed from: b */
    public static final a f66315b = a.f66316a;

    /* renamed from: uy.c$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f66316a = new a();

        /* renamed from: a */
        public final InterfaceC22299c m71156a(Object obj) {
            d dVarM71168a = d.f66323d.m71168a(obj);
            return dVarM71168a != null ? dVarM71168a : c.f66317a.m71158a(obj);
        }
    }

    /* renamed from: uy.c$b */
    /* loaded from: classes4.dex */
    public static final class b {
        /* renamed from: a */
        public static boolean m71157a(InterfaceC22299c interfaceC22299c) {
            return false;
        }
    }

    /* renamed from: uy.c$c */
    public interface c extends InterfaceC22299c {

        /* renamed from: a */
        public static final a f66317a = a.f66318a;

        /* renamed from: uy.c$c$a */
        public static final class a {

            /* renamed from: a */
            public static final /* synthetic */ a f66318a = new a();

            /* renamed from: a */
            public final c m71158a(Object obj) {
                if (obj instanceof Map) {
                    return C23848c.f66319e.m71166a((Map) obj);
                }
                return null;
            }
        }

        /* renamed from: uy.c$c$b */
        /* loaded from: classes4.dex */
        public static final class b {
            /* renamed from: a */
            public static boolean m71159a(c cVar) {
                return b.m71157a(cVar);
            }
        }

        /* renamed from: uy.c$c$c, reason: collision with other inner class name */
        public static final class C23848c implements c {

            /* renamed from: e */
            public static final a f66319e = new a(null);

            /* renamed from: f */
            public static final C21644a f66320f = C21644a.f64018a;

            /* renamed from: c */
            public final C22305i f66321c;

            /* renamed from: d */
            public final C22305i f66322d;

            /* renamed from: uy.c$c$c$a */
            /* loaded from: classes4.dex */
            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: b */
                public static final Object m71163b(Map map, String str) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        return AbstractC18807q.m60518m(obj);
                    }
                    return null;
                }

                /* renamed from: c */
                public static final C22305i m71164c(Map map, String str) {
                    Object objM71163b = m71163b(map, str);
                    Map map2 = objM71163b instanceof Map ? (Map) objM71163b : null;
                    if (map2 != null) {
                        C21644a unused = C23848c.f66320f;
                        Object objM71165d = m71165d(map2, "x");
                        Number number = objM71165d instanceof Number ? (Number) objM71165d : null;
                        if (number == null) {
                            return null;
                        }
                        C21644a unused2 = C23848c.f66320f;
                        Object objM71165d2 = m71165d(map2, "y");
                        Number number2 = objM71165d2 instanceof Number ? (Number) objM71165d2 : null;
                        if (number2 == null) {
                            return null;
                        }
                        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                        C21644a unused3 = C23848c.f66320f;
                        Long lM33477a = c8855a.m33477a(m71165d(map2, "color"));
                        if (lM33477a != null) {
                            return new C22305i(number.doubleValue(), number2.doubleValue(), lM33477a.longValue());
                        }
                    }
                    return null;
                }

                /* renamed from: d */
                public static final Object m71165d(Map map, String str) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        return AbstractC18807q.m60518m(obj);
                    }
                    return null;
                }

                /* renamed from: a */
                public final C23848c m71166a(Map data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Object objM71163b = m71163b(data, "type");
                    C21644a unused = C23848c.f66320f;
                    if (!Intrinsics.areEqual(objM71163b, "linear")) {
                        return null;
                    }
                    C21644a unused2 = C23848c.f66320f;
                    C22305i c22305iM71164c = m71164c(data, "start");
                    if (c22305iM71164c == null) {
                        return null;
                    }
                    C21644a unused3 = C23848c.f66320f;
                    C22305i c22305iM71164c2 = m71164c(data, "end");
                    if (c22305iM71164c2 == null) {
                        return null;
                    }
                    return new C23848c(c22305iM71164c, c22305iM71164c2);
                }

                public a() {
                }
            }

            public C23848c(C22305i start, C22305i end) {
                Intrinsics.checkNotNullParameter(start, "start");
                Intrinsics.checkNotNullParameter(end, "end");
                this.f66321c = start;
                this.f66322d = end;
            }

            @Override // uy.InterfaceC22299c
            /* renamed from: a */
            public long mo71154a() {
                return this.f66321c.m71188a();
            }

            @Override // uy.InterfaceC22299c
            /* renamed from: b */
            public boolean mo71155b() {
                return b.m71159a(this);
            }

            /* renamed from: d */
            public final C22305i m71161d() {
                return this.f66322d;
            }

            /* renamed from: e */
            public final C22305i m71162e() {
                return this.f66321c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23848c)) {
                    return false;
                }
                C23848c c23848c = (C23848c) obj;
                return Intrinsics.areEqual(this.f66321c, c23848c.f66321c) && Intrinsics.areEqual(this.f66322d, c23848c.f66322d);
            }

            public int hashCode() {
                return (this.f66321c.hashCode() * 31) + this.f66322d.hashCode();
            }

            public String toString() {
                return "Linear(start=" + this.f66321c + ", end=" + this.f66322d + ")";
            }
        }
    }

    /* renamed from: uy.c$d */
    public static final class d implements InterfaceC22299c {

        /* renamed from: d */
        public static final a f66323d = new a(null);

        /* renamed from: c */
        public final long f66324c;

        /* renamed from: uy.c$d$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final d m71168a(Object obj) {
                Long lValueOf = obj instanceof Long ? (Long) obj : obj instanceof String ? Long.valueOf(AbstractC23267c.m73639d((String) obj, 0L, 2, null)) : null;
                if (lValueOf != null) {
                    return new d(lValueOf.longValue());
                }
                return null;
            }

            public a() {
            }
        }

        public d(long j11) {
            this.f66324c = j11;
        }

        @Override // uy.InterfaceC22299c
        /* renamed from: a */
        public long mo71154a() {
            return this.f66324c;
        }

        @Override // uy.InterfaceC22299c
        /* renamed from: b */
        public boolean mo71155b() {
            return this.f66324c == 0;
        }

        /* renamed from: c */
        public final long m71167c() {
            return this.f66324c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f66324c == ((d) obj).f66324c;
        }

        public int hashCode() {
            return AbstractC0051k.m126a(this.f66324c);
        }

        public String toString() {
            return "Solid(color=" + this.f66324c + ")";
        }
    }

    /* renamed from: a */
    long mo71154a();

    /* renamed from: b */
    boolean mo71155b();
}
