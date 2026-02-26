package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.l0 */
/* loaded from: classes4.dex */
public interface InterfaceC5920l0 extends InterfaceC5971j {

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.l0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.l0$a$a, reason: collision with other inner class name */
        public static final class C23643a extends a {

            /* renamed from: a */
            public static final C23643a f20150a = new C23643a();

            public C23643a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23643a);
            }

            public int hashCode() {
                return 509259840;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.l0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f20151a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1588072820;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.l0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f20152a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -615747525;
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

    /* renamed from: B */
    Function1 mo23780B();

    /* renamed from: a */
    Function1 mo23784a();

    /* renamed from: c0 */
    void mo23785c0(a aVar);

    /* renamed from: f */
    void mo23786f(String str);

    a getScreenState();

    /* renamed from: k */
    String mo23787k();
}
