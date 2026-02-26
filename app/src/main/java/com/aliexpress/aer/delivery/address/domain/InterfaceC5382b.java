package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.Location;
import com.aliexpress.aer.delivery.address.domain.model.PartialAddress;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.domain.b */
/* loaded from: classes4.dex */
public interface InterfaceC5382b {

    /* renamed from: com.aliexpress.aer.delivery.address.domain.b$a */
    public interface a {

        /* renamed from: com.aliexpress.aer.delivery.address.domain.b$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23554a implements a {

            /* renamed from: a */
            public final String f18561a;

            /* renamed from: com.aliexpress.aer.delivery.address.domain.b$a$a$a, reason: collision with other inner class name */
            public static final class C23555a extends AbstractC23554a {

                /* renamed from: b */
                public static final C23555a f18562b = new C23555a();

                public C23555a() {
                    super(null, 1, 0 == true ? 1 : 0);
                }
            }

            /* renamed from: com.aliexpress.aer.delivery.address.domain.b$a$a$b */
            public static final class b extends AbstractC23554a {

                /* renamed from: b */
                public static final b f18563b = new b();

                public b() {
                    super(null, 1, 0 == true ? 1 : 0);
                }
            }

            /* renamed from: com.aliexpress.aer.delivery.address.domain.b$a$a$c */
            public static final class c extends AbstractC23554a {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(String message) {
                    super(message, null);
                    Intrinsics.checkNotNullParameter(message, "message");
                }
            }

            public /* synthetic */ AbstractC23554a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public final String m21799a() {
                return this.f18561a;
            }

            public AbstractC23554a(String str) {
                this.f18561a = str;
            }

            public /* synthetic */ AbstractC23554a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str, null);
            }
        }

        /* renamed from: com.aliexpress.aer.delivery.address.domain.b$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public final PartialAddress f18564a;

            public b(PartialAddress data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f18564a = data;
            }

            /* renamed from: a */
            public final PartialAddress m21800a() {
                return this.f18564a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f18564a, ((b) obj).f18564a);
            }

            public int hashCode() {
                return this.f18564a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f18564a + ")";
            }
        }
    }

    /* renamed from: a */
    Object mo21739a(String str, String str2, String str3, Location location, Continuation continuation);
}
