package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.Location;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d */
/* loaded from: classes4.dex */
public interface InterfaceC5468d {

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$a */
    public interface a extends InterfaceC5468d {

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$a$a, reason: collision with other inner class name */
        public static final class C23562a implements a {

            /* renamed from: a */
            public final long f18764a;

            /* renamed from: b */
            public final Throwable f18765b;

            public C23562a(long j11, Throwable e11) {
                Intrinsics.checkNotNullParameter(e11, "e");
                this.f18764a = j11;
                this.f18765b = e11;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23562a)) {
                    return false;
                }
                C23562a c23562a = (C23562a) obj;
                return this.f18764a == c23562a.f18764a && Intrinsics.areEqual(this.f18765b, c23562a.f18765b);
            }

            public int hashCode() {
                return (AbstractC0051k.m126a(this.f18764a) * 31) + this.f18765b.hashCode();
            }

            public String toString() {
                return "OfByIdRequest(id=" + this.f18764a + ", e=" + this.f18765b + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public final Location f18766a;

            /* renamed from: b */
            public final Throwable f18767b;

            public b(Location location, Throwable e11) {
                Intrinsics.checkNotNullParameter(location, "location");
                Intrinsics.checkNotNullParameter(e11, "e");
                this.f18766a = location;
                this.f18767b = e11;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f18766a, bVar.f18766a) && Intrinsics.areEqual(this.f18767b, bVar.f18767b);
            }

            public int hashCode() {
                return (this.f18766a.hashCode() * 31) + this.f18767b.hashCode();
            }

            public String toString() {
                return "OfByLocationRequest(location=" + this.f18766a + ", e=" + this.f18767b + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$b */
    public interface b extends InterfaceC5468d {

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$b$a */
        public static final class a implements b {

            /* renamed from: a */
            public final long f18768a;

            public a(long j11) {
                this.f18768a = j11;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && this.f18768a == ((a) obj).f18768a;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f18768a);
            }

            public String toString() {
                return "ById(id=" + this.f18768a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$b$b, reason: collision with other inner class name */
        public static final class C23563b implements b {

            /* renamed from: a */
            public final Location f18769a;

            public C23563b(Location location) {
                Intrinsics.checkNotNullParameter(location, "location");
                this.f18769a = location;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23563b) && Intrinsics.areEqual(this.f18769a, ((C23563b) obj).f18769a);
            }

            public int hashCode() {
                return this.f18769a.hashCode();
            }

            public String toString() {
                return "ByLocation(location=" + this.f18769a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$c */
    public static final class c implements InterfaceC5468d {

        /* renamed from: a */
        public final Address f18770a;

        public c(Address address) {
            Intrinsics.checkNotNullParameter(address, "address");
            this.f18770a = address;
        }

        /* renamed from: a */
        public final Address m22078a() {
            return this.f18770a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f18770a, ((c) obj).f18770a);
        }

        public int hashCode() {
            return this.f18770a.hashCode();
        }

        public String toString() {
            return "Presented(address=" + this.f18770a + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.d$d */
    public static final class d implements InterfaceC5468d {

        /* renamed from: a */
        public static final d f18771a = new d();
    }
}
