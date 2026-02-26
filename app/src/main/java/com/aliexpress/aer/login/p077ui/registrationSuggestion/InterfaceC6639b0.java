package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.b0 */
/* loaded from: classes4.dex */
public interface InterfaceC6639b0 extends InterfaceC5308f, InterfaceC5310h {

    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.b0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.b0$a$a, reason: collision with other inner class name */
        public static final class C23653a extends a {

            /* renamed from: a */
            public static final C23653a f21384a = new C23653a();

            public C23653a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23653a);
            }

            public int hashCode() {
                return 1510268478;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.b0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f21385a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1484699634;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.b0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f21386a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -719120711;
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

    /* renamed from: a */
    Function1 mo25653a();

    /* renamed from: b */
    Function1 mo25654b();

    a getScreenState();

    /* renamed from: t1 */
    void mo25655t1(a aVar);
}
