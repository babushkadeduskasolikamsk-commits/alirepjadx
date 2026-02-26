package com.aliexpress.aer.change.data.repositories;

import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.change.data.repositories.a */
/* loaded from: classes4.dex */
public interface InterfaceC4634a {

    /* renamed from: com.aliexpress.aer.change.data.repositories.a$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.change.data.repositories.a$a$a, reason: collision with other inner class name */
        public static final class C23541a extends a {

            /* renamed from: a */
            public final String f16866a;

            public C23541a(String str) {
                super(null);
                this.f16866a = str;
            }

            /* renamed from: a */
            public final String m19484a() {
                return this.f16866a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23541a) && Intrinsics.areEqual(this.f16866a, ((C23541a) obj).f16866a);
            }

            public int hashCode() {
                String str = this.f16866a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "BusinessError(message=" + this.f16866a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.change.data.repositories.a$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final Exception f16867a;

            public b(Exception exc) {
                super(null);
                this.f16867a = exc;
            }

            /* renamed from: a */
            public final Exception m19485a() {
                return this.f16867a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f16867a, ((b) obj).f16867a);
            }

            public int hashCode() {
                Exception exc = this.f16867a;
                if (exc == null) {
                    return 0;
                }
                return exc.hashCode();
            }

            public String toString() {
                return "RequestFailed(exception=" + this.f16867a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.change.data.repositories.a$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final InitVerifyConfigResponse.Result f16868a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InitVerifyConfigResponse.Result result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.f16868a = result;
            }

            /* renamed from: a */
            public final InitVerifyConfigResponse.Result m19486a() {
                return this.f16868a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f16868a, ((c) obj).f16868a);
            }

            public int hashCode() {
                return this.f16868a.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f16868a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo19478a(Continuation continuation);
}
