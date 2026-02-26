package p194eo;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: eo.c */
/* loaded from: classes4.dex */
public interface InterfaceC14278c {

    /* renamed from: eo.c$a */
    public static final class a implements InterfaceC14278c {

        /* renamed from: a */
        public static final a f42186a = new a();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 437066058;
        }

        public String toString() {
            return "ContactsFetchFailed";
        }
    }

    /* renamed from: eo.c$b */
    public static final class b implements InterfaceC14278c {

        /* renamed from: a */
        public static final b f42187a = new b();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -2027379708;
        }

        public String toString() {
            return "PermissionDenied";
        }
    }

    /* renamed from: eo.c$c */
    public static final class c implements InterfaceC14278c {

        /* renamed from: a */
        public final List f42188a;

        public c(List contacts) {
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            this.f42188a = contacts;
        }

        /* renamed from: a */
        public final List m50413a() {
            return this.f42188a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f42188a, ((c) obj).f42188a);
        }

        public int hashCode() {
            return this.f42188a.hashCode();
        }

        public String toString() {
            return "Success(contacts=" + this.f42188a + ")";
        }
    }
}
