package com.aliexpress.aer.login.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.c */
/* loaded from: classes4.dex */
public interface InterfaceC5673c {

    /* renamed from: com.aliexpress.aer.login.data.repositories.c$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.c$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23570a extends a {
            public /* synthetic */ AbstractC23570a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public abstract String mo22888a();

            /* renamed from: com.aliexpress.aer.login.data.repositories.c$a$a$a, reason: collision with other inner class name */
            public static final class C23571a extends AbstractC23570a {

                /* renamed from: a */
                public final Integer f19367a;

                /* renamed from: b */
                public final String f19368b;

                public /* synthetic */ C23571a(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? null : str);
                }

                @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5673c.a.AbstractC23570a
                /* renamed from: a */
                public String mo22888a() {
                    return this.f19368b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C23571a)) {
                        return false;
                    }
                    C23571a c23571a = (C23571a) obj;
                    return Intrinsics.areEqual(this.f19367a, c23571a.f19367a) && Intrinsics.areEqual(this.f19368b, c23571a.f19368b);
                }

                public int hashCode() {
                    Integer num = this.f19367a;
                    int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                    String str = this.f19368b;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "Undefined(code=" + this.f19367a + ", codeInfo=" + this.f19368b + ")";
                }

                public C23571a(Integer num, String str) {
                    super(null);
                    this.f19367a = num;
                    this.f19368b = str;
                }
            }

            public AbstractC23570a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.c$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f19371a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 1702621663;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.c$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final Integer f19369a;

            /* renamed from: b */
            public final String f19370b;

            public /* synthetic */ b(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? null : str);
            }

            /* renamed from: a */
            public final String m22889a() {
                return this.f19370b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f19369a, bVar.f19369a) && Intrinsics.areEqual(this.f19370b, bVar.f19370b);
            }

            public int hashCode() {
                Integer num = this.f19369a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19370b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "RequestFailed(code=" + this.f19369a + ", codeInfo=" + this.f19370b + ")";
            }

            public b(Integer num, String str) {
                super(null);
                this.f19369a = num;
                this.f19370b = str;
            }
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22826a(String str, Continuation continuation);
}
