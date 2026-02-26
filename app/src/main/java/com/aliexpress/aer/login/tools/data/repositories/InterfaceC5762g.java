package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.models.ProcessIdRequestBody;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.data.models.ProcessStateResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.g */
/* loaded from: classes4.dex */
public interface InterfaceC5762g {

    /* renamed from: com.aliexpress.aer.login.tools.data.repositories.g$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.g$a$a, reason: collision with other inner class name */
        public static final class C23636a extends a {

            /* renamed from: a */
            public final int f19793a;

            /* renamed from: b */
            public final String f19794b;

            public C23636a(int i11, String str) {
                super(null);
                this.f19793a = i11;
                this.f19794b = str;
            }

            /* renamed from: a */
            public final int m23246a() {
                return this.f19793a;
            }

            /* renamed from: b */
            public final String m23247b() {
                return this.f19794b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23636a)) {
                    return false;
                }
                C23636a c23636a = (C23636a) obj;
                return this.f19793a == c23636a.f19793a && Intrinsics.areEqual(this.f19794b, c23636a.f19794b);
            }

            public int hashCode() {
                int i11 = this.f19793a * 31;
                String str = this.f19794b;
                return i11 + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "BusinessError(code=" + this.f19793a + ", message=" + this.f19794b + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.g$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final Integer f19795a;

            /* renamed from: b */
            public final String f19796b;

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
                return Intrinsics.areEqual(this.f19795a, bVar.f19795a) && Intrinsics.areEqual(this.f19796b, bVar.f19796b);
            }

            public int hashCode() {
                Integer num = this.f19795a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19796b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "ServerError(code=" + this.f19795a + ", message=" + this.f19796b + ")";
            }

            public b(Integer num, String str) {
                super(null);
                this.f19795a = num;
                this.f19796b = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.g$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final ProcessStateResponse.Result f19797a;

            public c(ProcessStateResponse.Result result) {
                super(null);
                this.f19797a = result;
            }

            /* renamed from: a */
            public final ProcessStateResponse.Result m23248a() {
                return this.f19797a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f19797a, ((c) obj).f19797a);
            }

            public int hashCode() {
                ProcessStateResponse.Result result = this.f19797a;
                if (result == null) {
                    return 0;
                }
                return result.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f19797a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.g$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final Integer f19798a;

            /* renamed from: b */
            public final String f19799b;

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
                return Intrinsics.areEqual(this.f19798a, dVar.f19798a) && Intrinsics.areEqual(this.f19799b, dVar.f19799b);
            }

            public int hashCode() {
                Integer num = this.f19798a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19799b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "TechnicalError(code=" + this.f19798a + ", message=" + this.f19799b + ")";
            }

            public d(Integer num, String str) {
                super(null);
                this.f19798a = num;
                this.f19799b = str;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo23227a(ProcessStateRequestBody processStateRequestBody, Continuation continuation);

    /* renamed from: b */
    Object mo23228b(ProcessIdRequestBody processIdRequestBody, Continuation continuation);

    /* renamed from: c */
    Object mo23229c(ProcessIdRequestBody processIdRequestBody, Continuation continuation);
}
