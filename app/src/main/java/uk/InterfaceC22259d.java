package uk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uk.d */
/* loaded from: classes4.dex */
public interface InterfaceC22259d {

    /* renamed from: uk.d$a */
    public static abstract class a {

        /* renamed from: uk.d$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23841a extends a {

            /* renamed from: uk.d$a$a$a, reason: collision with other inner class name */
            public static final class C23842a extends AbstractC23841a {

                /* renamed from: a */
                public final String f65993a;

                public C23842a(String str) {
                    super(null);
                    this.f65993a = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23842a) && Intrinsics.areEqual(this.f65993a, ((C23842a) obj).f65993a);
                }

                public int hashCode() {
                    String str = this.f65993a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Business(message=" + this.f65993a + ")";
                }
            }

            /* renamed from: uk.d$a$a$b */
            public static final class b extends AbstractC23841a {

                /* renamed from: a */
                public final String f65994a;

                public b(String str) {
                    super(null);
                    this.f65994a = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f65994a, ((b) obj).f65994a);
                }

                public int hashCode() {
                    String str = this.f65994a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "RequestFailed(message=" + this.f65994a + ")";
                }
            }

            /* renamed from: uk.d$a$a$c */
            public static final class c extends AbstractC23841a {

                /* renamed from: a */
                public final String f65995a;

                public c(String str) {
                    super(null);
                    this.f65995a = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f65995a, ((c) obj).f65995a);
                }

                public int hashCode() {
                    String str = this.f65995a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f65995a + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23841a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC23841a() {
                super(null);
            }
        }

        /* renamed from: uk.d$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f65996a = new b();

            public b() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo19483a(String str, String str2, Continuation continuation);
}
