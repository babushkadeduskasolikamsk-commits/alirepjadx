package com.aliexpress.aer.adultSettings.getAdultInfoHandler;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.a */
/* loaded from: classes4.dex */
public interface InterfaceC4574a {

    /* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a */
    public interface a {

        /* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$a, reason: collision with other inner class name */
        public static final class C23539a implements a {

            /* renamed from: a */
            public static final C23539a f16643a = new C23539a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23539a);
            }

            public int hashCode() {
                return -1772627183;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public final UserSettingsGetAdultInfoHandlerResponseData f16644a;

            public b(UserSettingsGetAdultInfoHandlerResponseData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f16644a = data;
            }

            /* renamed from: a */
            public final UserSettingsGetAdultInfoHandlerResponseData m19169a() {
                return this.f16644a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f16644a, ((b) obj).f16644a);
            }

            public int hashCode() {
                return this.f16644a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f16644a + ")";
            }
        }
    }

    /* renamed from: a */
    Object mo19166a(Continuation continuation);
}
