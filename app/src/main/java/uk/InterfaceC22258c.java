package uk;

import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.tools.dto.Credential;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uk.c */
/* loaded from: classes4.dex */
public interface InterfaceC22258c {

    /* renamed from: uk.c$a */
    public interface a {

        /* renamed from: uk.c$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23838a implements a {

            /* renamed from: a */
            public final String f65991a;

            /* renamed from: uk.c$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23839a extends AbstractC23838a {

                /* renamed from: uk.c$a$a$a$a, reason: collision with other inner class name */
                public static final class C23840a extends AbstractC23839a {
                    public C23840a(String str) {
                        super(str, null);
                    }
                }

                /* renamed from: uk.c$a$a$a$b */
                public static final class b extends AbstractC23839a {
                    public b(String str) {
                        super(str, null);
                    }
                }

                public /* synthetic */ AbstractC23839a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23839a(String str) {
                    super(str, null);
                }
            }

            /* renamed from: uk.c$a$a$b */
            public static final class b extends AbstractC23838a {
                public b(String str) {
                    super(str, null);
                }
            }

            /* renamed from: uk.c$a$a$c */
            public static final class c extends AbstractC23838a {
                public c(String str) {
                    super(str, null);
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23838a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public final String m70914a() {
                return this.f65991a;
            }

            public AbstractC23838a(String str) {
                this.f65991a = str;
            }
        }

        /* renamed from: uk.c$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public final RequestCodeResult f65992a;

            public b(RequestCodeResult response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.f65992a = response;
            }

            /* renamed from: a */
            public final RequestCodeResult m70915a() {
                return this.f65992a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f65992a, ((b) obj).f65992a);
            }

            public int hashCode() {
                return this.f65992a.hashCode();
            }

            public String toString() {
                return "Success(response=" + this.f65992a + ")";
            }
        }
    }

    /* renamed from: a */
    Object mo19405a(String str, Credential credential, Continuation continuation);
}
