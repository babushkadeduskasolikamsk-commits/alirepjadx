package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.q0 */
/* loaded from: classes4.dex */
public interface InterfaceC6335q0 extends InterfaceC6457p {

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.q0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.q0$a$a, reason: collision with other inner class name */
        public static final class C23650a extends a {

            /* renamed from: a */
            public static final C23650a f20883a = new C23650a();

            public C23650a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23650a);
            }

            public int hashCode() {
                return -1773600704;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.q0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f20884a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -1807589004;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.q0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f20885a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 283557947;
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

    /* renamed from: D */
    Function0 mo24689D();

    /* renamed from: E */
    AbstractC6327m1 mo24691E();

    /* renamed from: I1 */
    void mo24692I1(AbstractC6289a abstractC6289a);

    /* renamed from: L1 */
    void mo24694L1(LoginVerificationChannel loginVerificationChannel);

    /* renamed from: N */
    void mo24695N(a aVar);

    /* renamed from: O */
    int mo24697O();

    /* renamed from: P */
    void mo24699P(AbstractC6327m1 abstractC6327m1);

    /* renamed from: U */
    void mo24700U(List list);

    /* renamed from: c */
    Function1 mo24701c();

    /* renamed from: e */
    LoginVerificationChannel mo24702e();

    a getScreenState();

    /* renamed from: j */
    Function1 mo24703j();

    /* renamed from: n0 */
    void mo24704n0(int i11);

    /* renamed from: r */
    AbstractC6289a mo24705r();

    /* renamed from: u0 */
    List mo24706u0();

    /* renamed from: y */
    Function0 mo24707y();
}
