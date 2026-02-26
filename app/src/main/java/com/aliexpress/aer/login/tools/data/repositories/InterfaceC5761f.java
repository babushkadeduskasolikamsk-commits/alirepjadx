package com.aliexpress.aer.login.tools.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.f */
/* loaded from: classes.dex */
public interface InterfaceC5761f {

    /* renamed from: com.aliexpress.aer.login.tools.data.repositories.f$a */
    /* loaded from: classes4.dex */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.f$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23634a extends a {

            /* renamed from: a */
            public final String f19789a;

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.f$a$a$a, reason: collision with other inner class name */
            public static final class C23635a extends AbstractC23634a {

                /* renamed from: b */
                public final String f19790b;

                public C23635a(String str) {
                    super(str, null);
                    this.f19790b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23635a) && Intrinsics.areEqual(this.f19790b, ((C23635a) obj).f19790b);
                }

                public int hashCode() {
                    String str = this.f19790b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19790b + ")";
                }

                public /* synthetic */ C23635a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.f$a$a$b */
            public static final class b extends AbstractC23634a {

                /* renamed from: b */
                public final String f19791b;

                public b(String str) {
                    super(str, null);
                    this.f19791b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19791b, ((b) obj).f19791b);
                }

                public int hashCode() {
                    String str = this.f19791b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19791b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23634a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23634a(String str) {
                super(null);
                this.f19789a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.f$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19792a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1845241219;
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
    Object mo23224a(Continuation continuation);
}
