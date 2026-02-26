package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.p077ui.social.InterfaceC6764k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.c2 */
/* loaded from: classes4.dex */
public interface InterfaceC6184c2 extends InterfaceC6263z0, InterfaceC6764k {

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.c2$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.c2$a$a, reason: collision with other inner class name */
        public static final class C23648a extends a {

            /* renamed from: a */
            public static final C23648a f20675a = new C23648a();

            public C23648a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23648a);
            }

            public int hashCode() {
                return 1329545070;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.c2$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f20676a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -391803614;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.c2$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f20677a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 1699343337;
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

    /* renamed from: R0 */
    void mo24522R0(a aVar);

    /* renamed from: c */
    Function2 mo24523c();

    /* renamed from: e1 */
    Function1 mo24524e1();

    a getScreenState();
}
