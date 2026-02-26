package com.aliexpress.aer.login.data.repositories;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.q */
/* loaded from: classes4.dex */
public abstract class AbstractC5701q {

    /* renamed from: com.aliexpress.aer.login.data.repositories.q$a */
    public static abstract class a extends AbstractC5701q {

        /* renamed from: a */
        public final String f19490a;

        /* renamed from: com.aliexpress.aer.login.data.repositories.q$a$a, reason: collision with other inner class name */
        public static final class C23601a extends a {

            /* renamed from: b */
            public final String f19491b;

            public C23601a(String str) {
                super(str, null);
                this.f19491b = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23601a) && Intrinsics.areEqual(this.f19491b, ((C23601a) obj).f19491b);
            }

            public int hashCode() {
                String str = this.f19491b;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Server(message=" + this.f19491b + ")";
            }

            public /* synthetic */ C23601a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str);
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.q$a$b */
        public static final class b extends a {

            /* renamed from: b */
            public final String f19492b;

            public b(String str) {
                super(str, null);
                this.f19492b = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19492b, ((b) obj).f19492b);
            }

            public int hashCode() {
                String str = this.f19492b;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Undefined(message=" + this.f19492b + ")";
            }

            public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str);
            }
        }

        public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public a(String str) {
            super(null);
            this.f19490a = str;
        }
    }

    /* renamed from: com.aliexpress.aer.login.data.repositories.q$b */
    public static final class b extends AbstractC5701q {

        /* renamed from: a */
        public final Map f19493a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Map translations) {
            super(null);
            Intrinsics.checkNotNullParameter(translations, "translations");
            this.f19493a = translations;
        }

        /* renamed from: a */
        public final Map m22992a() {
            return this.f19493a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f19493a, ((b) obj).f19493a);
        }

        public int hashCode() {
            return this.f19493a.hashCode();
        }

        public String toString() {
            return "Success(translations=" + this.f19493a + ")";
        }
    }

    public /* synthetic */ AbstractC5701q(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC5701q() {
    }
}
