package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import cl.AbstractC3707a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.i */
/* loaded from: classes4.dex */
public interface InterfaceC7009i {

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.i$a */
    public static final class a implements InterfaceC7009i {

        /* renamed from: a */
        public static final a f22065a = new a();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 274779850;
        }

        public String toString() {
            return "Error";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.i$b */
    public static final class b implements InterfaceC7009i {

        /* renamed from: a */
        public static final b f22066a = new b();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -408898178;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.i$c */
    public interface c extends InterfaceC7009i {

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.i$c$b */
        public static final class b implements c {

            /* renamed from: a */
            public static final b f22070a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -431392219;
            }

            public String toString() {
                return "Disabled";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.i$c$a */
        public static final class a implements c {

            /* renamed from: a */
            public final C23659a f22067a;

            /* renamed from: b */
            public final AbstractC3707a f22068b;

            /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.i$c$a$a, reason: collision with other inner class name */
            public static final class C23659a {

                /* renamed from: a */
                public final String f22069a;

                public C23659a(String str) {
                    this.f22069a = str;
                }

                /* renamed from: a */
                public final String m26724a() {
                    return this.f22069a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23659a) && Intrinsics.areEqual(this.f22069a, ((C23659a) obj).f22069a);
                }

                public int hashCode() {
                    String str = this.f22069a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "ToastError(message=" + this.f22069a + ")";
                }
            }

            public a(C23659a c23659a, AbstractC3707a abstractC3707a) {
                this.f22067a = c23659a;
                this.f22068b = abstractC3707a;
            }

            /* renamed from: a */
            public final AbstractC3707a m26722a() {
                return this.f22068b;
            }

            /* renamed from: b */
            public final C23659a m26723b() {
                return this.f22067a;
            }

            public /* synthetic */ a(C23659a c23659a, AbstractC3707a abstractC3707a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : c23659a, (i11 & 2) != 0 ? null : abstractC3707a);
            }
        }
    }
}
