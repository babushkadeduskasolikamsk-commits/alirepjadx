package com.aliexpress.aer.login.p077ui.social.again;

import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6764k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.social.again.d0 */
/* loaded from: classes4.dex */
public interface InterfaceC6721d0 extends InterfaceC6764k, InterfaceC5308f, InterfaceC6457p {

    /* renamed from: com.aliexpress.aer.login.ui.social.again.d0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.social.again.d0$a$a, reason: collision with other inner class name */
        public static final class C23654a extends a {

            /* renamed from: a */
            public static final C23654a f21535a = new C23654a();

            public C23654a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23654a);
            }

            public int hashCode() {
                return -165223790;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.social.again.d0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f21536a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1949366086;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.social.again.d0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f21537a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -254454259;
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

    /* renamed from: O0 */
    void mo25854O0(a aVar);

    /* renamed from: a */
    Function1 mo25855a();

    /* renamed from: f */
    void mo25856f(String str);

    a getScreenState();

    /* renamed from: k */
    String mo25857k();

    /* renamed from: m */
    Function0 mo25858m();
}
