package com.aliexpress.aer.core.cookie;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.cookie.j */
/* loaded from: classes.dex */
public interface InterfaceC4860j {

    /* renamed from: com.aliexpress.aer.core.cookie.j$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.core.cookie.j$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23546a extends a {

            /* renamed from: com.aliexpress.aer.core.cookie.j$a$a$a, reason: collision with other inner class name */
            /* loaded from: classes4.dex */
            public static final class C23547a extends AbstractC23546a {

                /* renamed from: a */
                public final String f17352a;

                public C23547a(String str) {
                    super(null);
                    this.f17352a = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23547a) && Intrinsics.areEqual(this.f17352a, ((C23547a) obj).f17352a);
                }

                public int hashCode() {
                    String str = this.f17352a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Business(message=" + this.f17352a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.core.cookie.j$a$a$b */
            /* loaded from: classes4.dex */
            public static final class b extends AbstractC23546a {

                /* renamed from: a */
                public final String f17353a;

                public b(String str) {
                    super(null);
                    this.f17353a = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f17353a, ((b) obj).f17353a);
                }

                public int hashCode() {
                    String str = this.f17353a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "RequestFailed(message=" + this.f17353a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.core.cookie.j$a$a$c */
            public static final class c extends AbstractC23546a {

                /* renamed from: a */
                public static final c f17354a = new c();

                public c() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof c);
                }

                public int hashCode() {
                    return -335993512;
                }

                public String toString() {
                    return "Undefined";
                }
            }

            public /* synthetic */ AbstractC23546a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC23546a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.core.cookie.j$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final Map f17355a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Map domains) {
                super(null);
                Intrinsics.checkNotNullParameter(domains, "domains");
                this.f17355a = domains;
            }

            /* renamed from: a */
            public final Map m20257a() {
                return this.f17355a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f17355a, ((b) obj).f17355a);
            }

            public int hashCode() {
                return this.f17355a.hashCode();
            }

            public String toString() {
                return "Success(domains=" + this.f17355a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo20256a(Continuation continuation);
}
