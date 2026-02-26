package com.aliexpress.aer.login.data.repositories;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.w */
/* loaded from: classes4.dex */
public abstract class AbstractC5708w {

    /* renamed from: com.aliexpress.aer.login.data.repositories.w$a */
    public static final class a extends AbstractC5708w {

        /* renamed from: a */
        public final Integer f19502a;

        /* renamed from: b */
        public final String f19503b;

        public /* synthetic */ a(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
        }

        /* renamed from: a */
        public final Integer m23009a() {
            return this.f19502a;
        }

        /* renamed from: b */
        public final String m23010b() {
            return this.f19503b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f19502a, aVar.f19502a) && Intrinsics.areEqual(this.f19503b, aVar.f19503b);
        }

        public int hashCode() {
            Integer num = this.f19502a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.f19503b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "BusinessError(code=" + this.f19502a + ", message=" + this.f19503b + ")";
        }

        public a(Integer num, String str) {
            super(null);
            this.f19502a = num;
            this.f19503b = str;
        }
    }

    /* renamed from: com.aliexpress.aer.login.data.repositories.w$b */
    public static final class b extends AbstractC5708w {

        /* renamed from: a */
        public static final b f19504a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 1269750964;
        }

        public String toString() {
            return "NeedNewJvRegistration";
        }
    }

    /* renamed from: com.aliexpress.aer.login.data.repositories.w$c */
    public static final class c extends AbstractC5708w {

        /* renamed from: a */
        public final String f19505a;

        public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f19505a, ((c) obj).f19505a);
        }

        public int hashCode() {
            String str = this.f19505a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "NextAction(message=" + this.f19505a + ")";
        }

        public c(String str) {
            super(null);
            this.f19505a = str;
        }
    }

    /* renamed from: com.aliexpress.aer.login.data.repositories.w$d */
    public static final class d extends AbstractC5708w {

        /* renamed from: a */
        public static final d f19506a = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 1738551599;
        }

        public String toString() {
            return "NoResultError";
        }
    }

    /* renamed from: com.aliexpress.aer.login.data.repositories.w$e */
    public static final class e extends AbstractC5708w {

        /* renamed from: a */
        public final String f19507a;

        public /* synthetic */ e(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.areEqual(this.f19507a, ((e) obj).f19507a);
        }

        public int hashCode() {
            String str = this.f19507a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "NotAerAccount(message=" + this.f19507a + ")";
        }

        public e(String str) {
            super(null);
            this.f19507a = str;
        }
    }

    /* renamed from: com.aliexpress.aer.login.data.repositories.w$f */
    public static final class f extends AbstractC5708w {

        /* renamed from: a */
        public final Integer f19508a;

        /* renamed from: b */
        public final String f19509b;

        public /* synthetic */ f(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
        }

        /* renamed from: a */
        public final Integer m23011a() {
            return this.f19508a;
        }

        /* renamed from: b */
        public final String m23012b() {
            return this.f19509b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f19508a, fVar.f19508a) && Intrinsics.areEqual(this.f19509b, fVar.f19509b);
        }

        public int hashCode() {
            Integer num = this.f19508a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.f19509b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "ServerError(code=" + this.f19508a + ", message=" + this.f19509b + ")";
        }

        public f(Integer num, String str) {
            super(null);
            this.f19508a = num;
            this.f19509b = str;
        }
    }

    public /* synthetic */ AbstractC5708w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC5708w() {
    }
}
