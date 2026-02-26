package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.m0 */
/* loaded from: classes4.dex */
public interface InterfaceC6222m0 extends InterfaceC6263z0, InterfaceC5971j {

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.m0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.m0$a$a, reason: collision with other inner class name */
        public static final class C23649a extends a {

            /* renamed from: a */
            public static final C23649a f20712a = new C23649a();

            public C23649a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23649a);
            }

            public int hashCode() {
                return -776426862;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.m0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f20713a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -1301233850;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.m0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f20714a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 789913101;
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

    /* renamed from: C1 */
    Function2 mo24388C1();

    /* renamed from: T0 */
    Function1 mo24391T0();

    /* renamed from: X0 */
    void mo24392X0(a aVar);

    /* renamed from: c */
    Function1 mo24395c();

    a getScreenState();
}
