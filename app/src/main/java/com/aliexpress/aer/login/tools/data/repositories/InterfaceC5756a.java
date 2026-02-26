package com.aliexpress.aer.login.tools.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.a */
/* loaded from: classes4.dex */
public interface InterfaceC5756a {

    /* renamed from: com.aliexpress.aer.login.tools.data.repositories.a$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.a$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23629a extends a {

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.a$a$a$a, reason: collision with other inner class name */
            public static final class C23630a extends AbstractC23629a {

                /* renamed from: a */
                public final String f19778a;

                public C23630a(String str) {
                    super(null);
                    this.f19778a = str;
                }

                /* renamed from: a */
                public final String m23236a() {
                    return this.f19778a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23630a) && Intrinsics.areEqual(this.f19778a, ((C23630a) obj).f19778a);
                }

                public int hashCode() {
                    String str = this.f19778a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "InvalidPassword(message=" + this.f19778a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.a$a$a$b */
            public static final class b extends AbstractC23629a {

                /* renamed from: a */
                public final String f19779a;

                public b(String str) {
                    super(null);
                    this.f19779a = str;
                }

                /* renamed from: a */
                public final String m23237a() {
                    return this.f19779a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19779a, ((b) obj).f19779a);
                }

                public int hashCode() {
                    String str = this.f19779a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19779a + ")";
                }
            }

            public /* synthetic */ AbstractC23629a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC23629a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.a$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19780a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 958113632;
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
    Object mo23225a(String str, String str2, Continuation continuation);
}
