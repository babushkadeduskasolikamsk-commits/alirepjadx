package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1 */
/* loaded from: classes4.dex */
public interface InterfaceC5964g1 extends InterfaceC5310h, InterfaceC5308f {

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1$a$a, reason: collision with other inner class name */
        public static final class C23644a extends a {

            /* renamed from: a */
            public static final C23644a f20200a = new C23644a();

            public C23644a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23644a);
            }

            public int hashCode() {
                return 317395500;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f20201a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1890035808;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f20202a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -313784537;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1$b */
    public static abstract class b {

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1$b$a */
        public static final class a extends b {

            /* renamed from: a */
            public final String f20203a;

            public a(String str) {
                super(null);
                this.f20203a = str;
            }

            /* renamed from: a */
            public final String m23926a() {
                return this.f20203a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20203a, ((a) obj).f20203a);
            }

            public int hashCode() {
                String str = this.f20203a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f20203a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.g1$b$b, reason: collision with other inner class name */
        public static final class C23645b extends b {

            /* renamed from: a */
            public static final C23645b f20204a = new C23645b();

            public C23645b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23645b);
            }

            public int hashCode() {
                return -1806812045;
            }

            public String toString() {
                return "NoNetwork";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: P0 */
    void mo23623P0(a aVar);

    /* renamed from: a */
    Function1 mo23624a();

    /* renamed from: b */
    Function1 mo23625b();

    /* renamed from: g */
    Function0 mo23626g();

    a getScreenState();

    /* renamed from: i */
    Function1 mo23627i();
}
