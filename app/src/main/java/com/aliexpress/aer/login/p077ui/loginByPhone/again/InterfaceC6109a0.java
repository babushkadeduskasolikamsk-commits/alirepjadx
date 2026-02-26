package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.a0 */
/* loaded from: classes4.dex */
public interface InterfaceC6109a0 extends InterfaceC5308f, InterfaceC6457p {

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.a0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.a0$a$a, reason: collision with other inner class name */
        public static final class C23647a extends a {

            /* renamed from: a */
            public static final C23647a f20503a = new C23647a();

            public C23647a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23647a);
            }

            public int hashCode() {
                return -453395072;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.a0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f20504a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -105328972;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.a0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f20505a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 1985817979;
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

    /* renamed from: R */
    void mo24261R(a aVar);

    /* renamed from: a */
    Function1 mo24262a();

    /* renamed from: f */
    void mo24263f(String str);

    a getScreenState();

    /* renamed from: k */
    String mo24264k();

    /* renamed from: m */
    Function0 mo24265m();

    /* renamed from: w0 */
    Function1 mo24266w0();
}
