package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6764k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.c0 */
/* loaded from: classes4.dex */
public interface InterfaceC5996c0 extends InterfaceC5971j, InterfaceC6764k {

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.c0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.c0$a$a, reason: collision with other inner class name */
        public static final class C23646a extends a {

            /* renamed from: a */
            public static final C23646a f20300a = new C23646a();

            public C23646a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23646a);
            }

            public int hashCode() {
                return -1113972807;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.c0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f20301a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 734627501;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.c0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f20302a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -1469192844;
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
    Function1 mo23991B();

    /* renamed from: S1 */
    void mo23995S1(a aVar);

    /* renamed from: c */
    Function4 mo23997c();

    /* renamed from: d */
    Function1 mo23998d();

    /* renamed from: g */
    Function0 mo23999g();

    a getScreenState();
}
