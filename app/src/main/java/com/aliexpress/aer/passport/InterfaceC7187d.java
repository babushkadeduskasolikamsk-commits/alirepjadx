package com.aliexpress.aer.passport;

import androidx.paging.AbstractC2394o;
import kotlin.coroutines.Continuation;

/* renamed from: com.aliexpress.aer.passport.d */
/* loaded from: classes4.dex */
public interface InterfaceC7187d {

    /* renamed from: com.aliexpress.aer.passport.d$a */
    public interface a {

        /* renamed from: com.aliexpress.aer.passport.d$a$a, reason: collision with other inner class name */
        public static final class C23662a implements a {

            /* renamed from: a */
            public static final C23662a f22597a = new C23662a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23662a);
            }

            public int hashCode() {
                return -1916319077;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.passport.d$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public final boolean f22598a;

            public b(boolean z11) {
                this.f22598a = z11;
            }

            /* renamed from: a */
            public final boolean m27396a() {
                return this.f22598a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f22598a == ((b) obj).f22598a;
            }

            public int hashCode() {
                return AbstractC2394o.m11299a(this.f22598a);
            }

            public String toString() {
                return "Success(isPassportExist=" + this.f22598a + ")";
            }
        }
    }

    /* renamed from: a */
    Object mo27391a(Continuation continuation);
}
