package com.aliexpress.aer.login.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.h0 */
/* loaded from: classes4.dex */
public interface InterfaceC5684h0 {

    /* renamed from: com.aliexpress.aer.login.data.repositories.h0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.h0$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23582a extends a {

            /* renamed from: com.aliexpress.aer.login.data.repositories.h0$a$a$a, reason: collision with other inner class name */
            public static final class C23583a extends AbstractC23582a {

                /* renamed from: a */
                public final Integer f19421a;

                /* renamed from: b */
                public final String f19422b;

                public C23583a(Integer num, String str) {
                    super(null);
                    this.f19421a = num;
                    this.f19422b = str;
                }

                /* renamed from: a */
                public String m22930a() {
                    return this.f19422b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C23583a)) {
                        return false;
                    }
                    C23583a c23583a = (C23583a) obj;
                    return Intrinsics.areEqual(this.f19421a, c23583a.f19421a) && Intrinsics.areEqual(this.f19422b, c23583a.f19422b);
                }

                public int hashCode() {
                    Integer num = this.f19421a;
                    int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                    String str = this.f19422b;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "InvalidAccount(code=" + this.f19421a + ", message=" + this.f19422b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.h0$a$a$b */
            public static final class b extends AbstractC23582a {

                /* renamed from: a */
                public final Integer f19423a;

                /* renamed from: b */
                public final String f19424b;

                public /* synthetic */ b(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof b)) {
                        return false;
                    }
                    b bVar = (b) obj;
                    return Intrinsics.areEqual(this.f19423a, bVar.f19423a) && Intrinsics.areEqual(this.f19424b, bVar.f19424b);
                }

                public int hashCode() {
                    Integer num = this.f19423a;
                    int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                    String str = this.f19424b;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "Undefined(code=" + this.f19423a + ", message=" + this.f19424b + ")";
                }

                public b(Integer num, String str) {
                    super(null);
                    this.f19423a = num;
                    this.f19424b = str;
                }
            }

            public /* synthetic */ AbstractC23582a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC23582a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.h0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19425a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 213683031;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22874a(String str, Continuation continuation);
}
