package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.CainiaoAddress;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.domain.f */
/* loaded from: classes4.dex */
public interface InterfaceC5386f {

    /* renamed from: com.aliexpress.aer.delivery.address.domain.f$a */
    public interface a {

        /* renamed from: com.aliexpress.aer.delivery.address.domain.f$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23559a implements a {

            /* renamed from: a */
            public final String f18575a;

            /* renamed from: com.aliexpress.aer.delivery.address.domain.f$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23560a extends AbstractC23559a {

                /* renamed from: com.aliexpress.aer.delivery.address.domain.f$a$a$a$a, reason: collision with other inner class name */
                public static final class C23561a extends AbstractC23560a {

                    /* renamed from: b */
                    public static final C23561a f18576b = new C23561a();

                    public C23561a() {
                        super(null, 1, 0 == true ? 1 : 0);
                    }
                }

                public /* synthetic */ AbstractC23560a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23560a(String str) {
                    super(str, null);
                }

                public /* synthetic */ AbstractC23560a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str, null);
                }
            }

            /* renamed from: com.aliexpress.aer.delivery.address.domain.f$a$a$b */
            public static final class b extends AbstractC23559a {

                /* renamed from: b */
                public static final b f18577b = new b();

                public b() {
                    super(null, 1, 0 == true ? 1 : 0);
                }
            }

            /* renamed from: com.aliexpress.aer.delivery.address.domain.f$a$a$c */
            public static final class c extends AbstractC23559a {

                /* renamed from: b */
                public static final c f18578b = new c();

                public c() {
                    super(null, 1, 0 == true ? 1 : 0);
                }
            }

            public /* synthetic */ AbstractC23559a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23559a(String str) {
                this.f18575a = str;
            }

            public /* synthetic */ AbstractC23559a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str, null);
            }
        }

        /* renamed from: com.aliexpress.aer.delivery.address.domain.f$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public final CainiaoAddress f18579a;

            public b(CainiaoAddress data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f18579a = data;
            }

            /* renamed from: a */
            public final CainiaoAddress m21805a() {
                return this.f18579a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f18579a, ((b) obj).f18579a);
            }

            public int hashCode() {
                return this.f18579a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f18579a + ")";
            }
        }
    }

    /* renamed from: a */
    Object mo21741a(String str, String str2, Continuation continuation);
}
