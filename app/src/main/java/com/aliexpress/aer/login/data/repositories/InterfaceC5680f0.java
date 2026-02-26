package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.PreCheckRequestBody;
import com.aliexpress.aer.login.data.models.PreCheckResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.f0 */
/* loaded from: classes4.dex */
public interface InterfaceC5680f0 {

    /* renamed from: com.aliexpress.aer.login.data.repositories.f0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.f0$a$a, reason: collision with other inner class name */
        public static final class C23576a extends a {

            /* renamed from: a */
            public final String f19404a;

            public C23576a(String str) {
                super(null);
                this.f19404a = str;
            }

            /* renamed from: a */
            public final String m22921a() {
                return this.f19404a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23576a) && Intrinsics.areEqual(this.f19404a, ((C23576a) obj).f19404a);
            }

            public int hashCode() {
                String str = this.f19404a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "BusinessError(message=" + this.f19404a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.f0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final Integer f19405a;

            /* renamed from: b */
            public final String f19406b;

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
                return Intrinsics.areEqual(this.f19405a, bVar.f19405a) && Intrinsics.areEqual(this.f19406b, bVar.f19406b);
            }

            public int hashCode() {
                Integer num = this.f19405a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19406b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "ServerError(code=" + this.f19405a + ", message=" + this.f19406b + ")";
            }

            public b(Integer num, String str) {
                super(null);
                this.f19405a = num;
                this.f19406b = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.f0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final PreCheckResponse.Result f19407a;

            public c(PreCheckResponse.Result result) {
                super(null);
                this.f19407a = result;
            }

            /* renamed from: a */
            public final PreCheckResponse.Result m22922a() {
                return this.f19407a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f19407a, ((c) obj).f19407a);
            }

            public int hashCode() {
                PreCheckResponse.Result result = this.f19407a;
                if (result == null) {
                    return 0;
                }
                return result.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f19407a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.f0$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final Integer f19408a;

            /* renamed from: b */
            public final String f19409b;

            public /* synthetic */ d(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.areEqual(this.f19408a, dVar.f19408a) && Intrinsics.areEqual(this.f19409b, dVar.f19409b);
            }

            public int hashCode() {
                Integer num = this.f19408a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19409b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "TechnicalError(code=" + this.f19408a + ", message=" + this.f19409b + ")";
            }

            public d(Integer num, String str) {
                super(null);
                this.f19408a = num;
                this.f19409b = str;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22872a(PreCheckRequestBody preCheckRequestBody, Continuation continuation);
}
