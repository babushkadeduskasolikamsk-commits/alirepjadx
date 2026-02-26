package com.aliexpress.aer.login.data.repositories;

import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.aliexpress.aer.login.data.models.TokenDataResult;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.y */
/* loaded from: classes4.dex */
public interface InterfaceC5710y {

    /* renamed from: com.aliexpress.aer.login.data.repositories.y$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23605a extends a {

            /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$a$a, reason: collision with other inner class name */
            public static final class C23606a extends AbstractC23605a {

                /* renamed from: a */
                public final String f19516a;

                public C23606a(String str) {
                    super(null);
                    this.f19516a = str;
                }

                /* renamed from: a */
                public String m23015a() {
                    return this.f19516a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23606a) && Intrinsics.areEqual(this.f19516a, ((C23606a) obj).f19516a);
                }

                public int hashCode() {
                    String str = this.f19516a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "RubbishAccount(restoredLink=" + this.f19516a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$a$b */
            public static final class b extends AbstractC23605a {

                /* renamed from: a */
                public final String f19517a;

                public b(String str) {
                    super(null);
                    this.f19517a = str;
                }

                /* renamed from: a */
                public String m23016a() {
                    return this.f19517a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19517a, ((b) obj).f19517a);
                }

                public int hashCode() {
                    String str = this.f19517a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "StolenAccount(restoredLink=" + this.f19517a + ")";
                }
            }

            public /* synthetic */ AbstractC23605a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC23605a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$b */
        public static abstract class b extends a {

            /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$b$a, reason: collision with other inner class name */
            public static final class C23607a extends b {

                /* renamed from: a */
                public final int f19518a;

                /* renamed from: b */
                public final String f19519b;

                public C23607a(int i11, String str) {
                    super(null);
                    this.f19518a = i11;
                    this.f19519b = str;
                }

                /* renamed from: a */
                public int m23017a() {
                    return this.f19518a;
                }

                /* renamed from: b */
                public String m23018b() {
                    return this.f19519b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C23607a)) {
                        return false;
                    }
                    C23607a c23607a = (C23607a) obj;
                    return this.f19518a == c23607a.f19518a && Intrinsics.areEqual(this.f19519b, c23607a.f19519b);
                }

                public int hashCode() {
                    int i11 = this.f19518a * 31;
                    String str = this.f19519b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "InvalidSnsToken(code=" + this.f19518a + ", message=" + this.f19519b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$b$b, reason: collision with other inner class name */
            public static final class C23608b extends b {

                /* renamed from: a */
                public final int f19520a;

                /* renamed from: b */
                public final String f19521b;

                public C23608b(int i11, String str) {
                    super(null);
                    this.f19520a = i11;
                    this.f19521b = str;
                }

                /* renamed from: a */
                public int m23019a() {
                    return this.f19520a;
                }

                /* renamed from: b */
                public String m23020b() {
                    return this.f19521b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C23608b)) {
                        return false;
                    }
                    C23608b c23608b = (C23608b) obj;
                    return this.f19520a == c23608b.f19520a && Intrinsics.areEqual(this.f19521b, c23608b.f19521b);
                }

                public int hashCode() {
                    int i11 = this.f19520a * 31;
                    String str = this.f19521b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "InvalidSnsUserId(code=" + this.f19520a + ", message=" + this.f19521b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$b$c */
            public static final class c extends b {

                /* renamed from: a */
                public final int f19522a;

                /* renamed from: b */
                public final String f19523b;

                public /* synthetic */ c(int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i12 & 1) != 0 ? -1 : i11, (i12 & 2) != 0 ? null : str);
                }

                /* renamed from: a */
                public int m23021a() {
                    return this.f19522a;
                }

                /* renamed from: b */
                public String m23022b() {
                    return this.f19523b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return this.f19522a == cVar.f19522a && Intrinsics.areEqual(this.f19523b, cVar.f19523b);
                }

                public int hashCode() {
                    int i11 = this.f19522a * 31;
                    String str = this.f19523b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "NotAerAccount(code=" + this.f19522a + ", message=" + this.f19523b + ")";
                }

                public c(int i11, String str) {
                    super(null);
                    this.f19522a = i11;
                    this.f19523b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$b$d */
            public static final class d extends b {

                /* renamed from: a */
                public final int f19524a;

                /* renamed from: b */
                public final String f19525b;

                /* renamed from: c */
                public final String f19526c;

                /* renamed from: d */
                public final List f19527d;

                public /* synthetic */ d(int i11, String str, String str2, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? null : list);
                }

                /* renamed from: a */
                public final List m23023a() {
                    return this.f19527d;
                }

                /* renamed from: b */
                public final String m23024b() {
                    return this.f19526c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof d)) {
                        return false;
                    }
                    d dVar = (d) obj;
                    return this.f19524a == dVar.f19524a && Intrinsics.areEqual(this.f19525b, dVar.f19525b) && Intrinsics.areEqual(this.f19526c, dVar.f19526c) && Intrinsics.areEqual(this.f19527d, dVar.f19527d);
                }

                public int hashCode() {
                    int i11 = this.f19524a * 31;
                    String str = this.f19525b;
                    int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.f19526c;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    List list = this.f19527d;
                    return iHashCode2 + (list != null ? list.hashCode() : 0);
                }

                public String toString() {
                    return "SnsBindRequired(code=" + this.f19524a + ", message=" + this.f19525b + ", flowSessionId=" + this.f19526c + ", accounts=" + this.f19527d + ")";
                }

                public d(int i11, String str, String str2, List list) {
                    super(null);
                    this.f19524a = i11;
                    this.f19525b = str;
                    this.f19526c = str2;
                    this.f19527d = list;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$b$e */
            public static final class e extends b {

                /* renamed from: a */
                public final int f19528a;

                /* renamed from: b */
                public final String f19529b;

                public e(int i11, String str) {
                    super(null);
                    this.f19528a = i11;
                    this.f19529b = str;
                }

                /* renamed from: a */
                public int m23025a() {
                    return this.f19528a;
                }

                /* renamed from: b */
                public String m23026b() {
                    return this.f19529b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof e)) {
                        return false;
                    }
                    e eVar = (e) obj;
                    return this.f19528a == eVar.f19528a && Intrinsics.areEqual(this.f19529b, eVar.f19529b);
                }

                public int hashCode() {
                    int i11 = this.f19528a * 31;
                    String str = this.f19529b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "UndefinedError(code=" + this.f19528a + ", message=" + this.f19529b + ")";
                }
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public b() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f19530a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -1728602355;
            }

            public String toString() {
                return "NextAction";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public static final d f19531a = new d();

            public d() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof d);
            }

            public int hashCode() {
                return -2027933466;
            }

            public String toString() {
                return "NoResultError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$e */
        public static final class e extends a {

            /* renamed from: a */
            public static final e f19532a = new e();

            public e() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof e);
            }

            public int hashCode() {
                return 1338731485;
            }

            public String toString() {
                return "ProcessError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$f */
        public static final class f extends a {

            /* renamed from: a */
            public final Integer f19533a;

            /* renamed from: b */
            public final String f19534b;

            public f(Integer num, String str) {
                super(null);
                this.f19533a = num;
                this.f19534b = str;
            }

            /* renamed from: a */
            public final Integer m23027a() {
                return this.f19533a;
            }

            /* renamed from: b */
            public final String m23028b() {
                return this.f19534b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return Intrinsics.areEqual(this.f19533a, fVar.f19533a) && Intrinsics.areEqual(this.f19534b, fVar.f19534b);
            }

            public int hashCode() {
                Integer num = this.f19533a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19534b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "ServerError(code=" + this.f19533a + ", message=" + this.f19534b + ")";
            }

            public /* synthetic */ f(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.y$a$g */
        public static final class g extends a {

            /* renamed from: a */
            public final TokenDataResult.Result f19535a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(TokenDataResult.Result result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.f19535a = result;
            }

            /* renamed from: a */
            public final TokenDataResult.Result m23029a() {
                return this.f19535a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && Intrinsics.areEqual(this.f19535a, ((g) obj).f19535a);
            }

            public int hashCode() {
                return this.f19535a.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f19535a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22856a(BaseSnsUserInfo baseSnsUserInfo, String str, Continuation continuation);

    /* renamed from: b */
    Object mo22857b(Continuation continuation);

    /* renamed from: c */
    Object mo22858c(Continuation continuation);

    /* renamed from: d */
    Object mo22859d(String str, Continuation continuation);

    /* renamed from: e */
    Object mo22860e(Continuation continuation);

    /* renamed from: f */
    Object mo22861f(long j11, Continuation continuation);

    /* renamed from: g */
    Object mo22862g(Continuation continuation);
}
