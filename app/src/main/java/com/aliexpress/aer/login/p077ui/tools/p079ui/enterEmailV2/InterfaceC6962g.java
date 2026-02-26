package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2;

import cl.AbstractC3707a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.g */
/* loaded from: classes4.dex */
public interface InterfaceC6962g {

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.g$a */
    public interface a extends InterfaceC6962g {

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.g$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public static final b f21967a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -206404379;
            }

            public String toString() {
                return "Disabled";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.g$a$a, reason: collision with other inner class name */
        public static final class C23656a implements a {

            /* renamed from: a */
            public final C23657a f21964a;

            /* renamed from: b */
            public final AbstractC3707a f21965b;

            /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.g$a$a$a, reason: collision with other inner class name */
            public static final class C23657a {

                /* renamed from: a */
                public final String f21966a;

                public C23657a(String str) {
                    this.f21966a = str;
                }

                /* renamed from: a */
                public final String m26573a() {
                    return this.f21966a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23657a) && Intrinsics.areEqual(this.f21966a, ((C23657a) obj).f21966a);
                }

                public int hashCode() {
                    String str = this.f21966a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "ToastError(message=" + this.f21966a + ")";
                }
            }

            public C23656a(C23657a c23657a, AbstractC3707a abstractC3707a) {
                this.f21964a = c23657a;
                this.f21965b = abstractC3707a;
            }

            /* renamed from: a */
            public final AbstractC3707a m26571a() {
                return this.f21965b;
            }

            /* renamed from: b */
            public final C23657a m26572b() {
                return this.f21964a;
            }

            public /* synthetic */ C23656a(C23657a c23657a, AbstractC3707a abstractC3707a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : c23657a, (i11 & 2) != 0 ? null : abstractC3707a);
            }
        }
    }
}
