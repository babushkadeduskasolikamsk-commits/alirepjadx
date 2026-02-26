package cl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: cl.a */
/* loaded from: classes4.dex */
public abstract class AbstractC3707a {

    /* renamed from: cl.a$a */
    public static final class a extends AbstractC3707a {

        /* renamed from: a */
        public static final a f12635a = new a();

        public a() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -1777841268;
        }

        public String toString() {
            return "EmptyCredential";
        }
    }

    /* renamed from: cl.a$b */
    public static final class b extends AbstractC3707a {

        /* renamed from: a */
        public final String f12636a;

        public b(String str) {
            super(null);
            this.f12636a = str;
        }

        /* renamed from: a */
        public final String m16009a() {
            return this.f12636a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f12636a, ((b) obj).f12636a);
        }

        public int hashCode() {
            String str = this.f12636a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "FromServer(message=" + this.f12636a + ")";
        }
    }

    /* renamed from: cl.a$c */
    public static final class c extends AbstractC3707a {

        /* renamed from: a */
        public static final c f12637a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 334891446;
        }

        public String toString() {
            return "InvalidCredential";
        }
    }

    public /* synthetic */ AbstractC3707a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC3707a() {
    }
}
