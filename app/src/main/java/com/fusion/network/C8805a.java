package com.fusion.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import va0.AbstractC22443a;

/* renamed from: com.fusion.network.a */
/* loaded from: classes.dex */
public final class C8805a {

    /* renamed from: a */
    public final FusionNetworkRequest f27293a;

    /* renamed from: b */
    public final a f27294b;

    /* renamed from: com.fusion.network.a$a */
    public static abstract class a {

        /* renamed from: com.fusion.network.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C23689a extends a {

            /* renamed from: a */
            public static final C23689a f27295a = new C23689a();

            public C23689a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23689a);
            }

            public int hashCode() {
                return -1028623554;
            }

            public String toString() {
                return "Deserialization";
            }
        }

        /* renamed from: com.fusion.network.a$a$b */
        /* loaded from: classes4.dex */
        public static final class b extends a {

            /* renamed from: a */
            public final String f27296a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f27296a = reason;
            }

            /* renamed from: a */
            public final String m33104a() {
                return this.f27296a;
            }
        }

        /* renamed from: com.fusion.network.a$a$c */
        /* loaded from: classes4.dex */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f27297a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -1667265583;
            }

            public String toString() {
                return "NoInternetConnection";
            }
        }

        /* renamed from: com.fusion.network.a$a$d */
        /* loaded from: classes4.dex */
        public static final class d extends a {

            /* renamed from: a */
            public final String f27298a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.f27298a = reason;
            }

            /* renamed from: a */
            public final String m33105a() {
                return this.f27298a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f27298a, ((d) obj).f27298a);
            }

            public int hashCode() {
                return this.f27298a.hashCode();
            }

            public String toString() {
                return "Server(reason=" + this.f27298a + ")";
            }
        }

        /* renamed from: com.fusion.network.a$a$e */
        public static final class e extends a {

            /* renamed from: b */
            public static final C23690a f27299b = new C23690a(null);

            /* renamed from: a */
            public final Object f27300a;

            /* renamed from: com.fusion.network.a$a$e$a, reason: collision with other inner class name */
            public static final class C23690a {
                public /* synthetic */ C23690a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final e m33107a(String string) {
                    Intrinsics.checkNotNullParameter(string, "string");
                    return string.length() == 0 ? new e(null) : new e(AbstractC18807q.m60517l(AbstractC22443a.f66721d.m71661h(string)));
                }

                public C23690a() {
                }
            }

            public e(Object obj) {
                super(null);
                this.f27300a = obj;
            }

            /* renamed from: a */
            public final Object m33106a() {
                return this.f27300a;
            }
        }

        /* renamed from: com.fusion.network.a$a$f */
        /* loaded from: classes4.dex */
        public static final class f extends a {

            /* renamed from: a */
            public static final f f27301a = new f();

            public f() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof f);
            }

            public int hashCode() {
                return -1097351248;
            }

            public String toString() {
                return "UnexpectedResponseCode";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C8805a(FusionNetworkRequest request, a result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        this.f27293a = request;
        this.f27294b = result;
    }

    /* renamed from: a */
    public final a m33103a() {
        return this.f27294b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8805a)) {
            return false;
        }
        C8805a c8805a = (C8805a) obj;
        return Intrinsics.areEqual(this.f27293a, c8805a.f27293a) && Intrinsics.areEqual(this.f27294b, c8805a.f27294b);
    }

    public int hashCode() {
        return (this.f27293a.hashCode() * 31) + this.f27294b.hashCode();
    }

    public String toString() {
        return "FusionNetworkResponse(request=" + this.f27293a + ", result=" + this.f27294b + ")";
    }
}
