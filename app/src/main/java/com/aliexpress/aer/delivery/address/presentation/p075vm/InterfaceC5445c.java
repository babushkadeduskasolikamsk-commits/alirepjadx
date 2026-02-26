package com.aliexpress.aer.delivery.address.presentation.p075vm;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.c */
/* loaded from: classes4.dex */
public interface InterfaceC5445c {

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.c$a */
    public static final class a implements InterfaceC5445c {

        /* renamed from: a */
        public static final a f18704a = new a();
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.c$b */
    public static final class b implements InterfaceC5445c {

        /* renamed from: a */
        public final String f18705a;

        public b(String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            this.f18705a = link;
        }

        /* renamed from: a */
        public final String m22033a() {
            return this.f18705a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f18705a, ((b) obj).f18705a);
        }

        public int hashCode() {
            return this.f18705a.hashCode();
        }

        public String toString() {
            return "ToDeeplink(link=" + this.f18705a + ")";
        }
    }
}
