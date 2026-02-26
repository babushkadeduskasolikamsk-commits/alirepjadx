package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p301ik.InterfaceC15413h;

/* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0 */
/* loaded from: classes4.dex */
public interface InterfaceC6500l0 extends InterfaceC15413h {

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0$a$a, reason: collision with other inner class name */
        public static final class C23651a extends a {

            /* renamed from: a */
            public static final C23651a f21162a = new C23651a();

            public C23651a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23651a);
            }

            public int hashCode() {
                return 814098665;
            }

            public String toString() {
                return "ClientError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final String f21163a;

            public b(String str) {
                super(null);
                this.f21163a = str;
            }

            /* renamed from: a */
            public final String m25375a() {
                return this.f21163a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f21163a, ((b) obj).f21163a);
            }

            public int hashCode() {
                String str = this.f21163a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "ServerError(errorMessage=" + this.f21163a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0$b */
    public static abstract class b {

        /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0$b$a */
        public static final class a extends b {

            /* renamed from: a */
            public static final a f21164a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return 630962552;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0$b$b, reason: collision with other inner class name */
        public static final class C23652b extends b {

            /* renamed from: a */
            public static final C23652b f21165a = new C23652b();

            public C23652b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23652b);
            }

            public int hashCode() {
                return -1714705236;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.l0$b$c */
        public static final class c extends b {

            /* renamed from: a */
            public static final c f21166a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 376441715;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: J1 */
    void mo25256J1(a aVar);

    /* renamed from: a */
    Function1 mo25260a();

    /* renamed from: a0 */
    a mo25261a0();

    /* renamed from: b */
    Function1 mo25262b();

    b getScreenState();

    /* renamed from: l0 */
    void mo25263l0(b bVar);

    /* renamed from: n */
    void mo25264n(List list);

    /* renamed from: v */
    List mo25265v();

    /* renamed from: v1 */
    Function1 mo25266v1();
}
