package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.CainiaoAddress;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.domain.e */
/* loaded from: classes4.dex */
public interface InterfaceC5385e {

    /* renamed from: com.aliexpress.aer.delivery.address.domain.e$a */
    public interface a {

        /* renamed from: com.aliexpress.aer.delivery.address.domain.e$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23556a implements a {

            /* renamed from: a */
            public final String f18570a;

            /* renamed from: com.aliexpress.aer.delivery.address.domain.e$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23557a extends AbstractC23556a {

                /* renamed from: com.aliexpress.aer.delivery.address.domain.e$a$a$a$a, reason: collision with other inner class name */
                public static final class C23558a extends AbstractC23557a {

                    /* renamed from: b */
                    public static final C23558a f18571b = new C23558a();

                    public C23558a() {
                        super(null, 1, 0 == true ? 1 : 0);
                    }
                }

                public /* synthetic */ AbstractC23557a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23557a(String str) {
                    super(str, null);
                }

                public /* synthetic */ AbstractC23557a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str, null);
                }
            }

            /* renamed from: com.aliexpress.aer.delivery.address.domain.e$a$a$b */
            public static final class b extends AbstractC23556a {

                /* renamed from: b */
                public static final b f18572b = new b();

                public b() {
                    super(null, 1, 0 == true ? 1 : 0);
                }
            }

            /* renamed from: com.aliexpress.aer.delivery.address.domain.e$a$a$c */
            public static final class c extends AbstractC23556a {

                /* renamed from: b */
                public static final c f18573b = new c();

                public c() {
                    super(null, 1, 0 == true ? 1 : 0);
                }
            }

            public /* synthetic */ AbstractC23556a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23556a(String str) {
                this.f18570a = str;
            }

            public /* synthetic */ AbstractC23556a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str, null);
            }
        }

        /* renamed from: com.aliexpress.aer.delivery.address.domain.e$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public final CainiaoAddress f18574a;

            public b(CainiaoAddress data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f18574a = data;
            }

            /* renamed from: a */
            public final CainiaoAddress m21804a() {
                return this.f18574a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f18574a, ((b) obj).f18574a);
            }

            public int hashCode() {
                return this.f18574a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f18574a + ")";
            }
        }
    }

    /* renamed from: a */
    Object mo21740a(String str, double d11, double d12, Continuation continuation);
}
