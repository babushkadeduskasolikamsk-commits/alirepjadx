package com.fusion.json.identifiers;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.json.identifiers.a */
/* loaded from: classes4.dex */
public interface InterfaceC8787a {

    /* renamed from: com.fusion.json.identifiers.a$a */
    public static final class a implements InterfaceC8787a {

        /* renamed from: a */
        public static final a f27193a = new a();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -1551611957;
        }

        public String toString() {
            return "AnyValue";
        }
    }

    /* renamed from: com.fusion.json.identifiers.a$b */
    public static final class b implements InterfaceC8787a {

        /* renamed from: a */
        public final InterfaceC8787a f27194a;

        public b(InterfaceC8787a elementType) {
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            this.f27194a = elementType;
        }

        /* renamed from: a */
        public final InterfaceC8787a m32999a() {
            return this.f27194a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f27194a, ((b) obj).f27194a);
        }

        public int hashCode() {
            return this.f27194a.hashCode();
        }

        public String toString() {
            return "Array(elementType=" + this.f27194a + ")";
        }
    }

    /* renamed from: com.fusion.json.identifiers.a$c */
    public static final class c implements InterfaceC8787a {

        /* renamed from: a */
        public final InterfaceC8787a f27195a;

        public c(InterfaceC8787a elementType) {
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            this.f27195a = elementType;
        }

        /* renamed from: a */
        public final InterfaceC8787a m33000a() {
            return this.f27195a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f27195a, ((c) obj).f27195a);
        }

        public int hashCode() {
            return this.f27195a.hashCode();
        }

        public String toString() {
            return "Dictionary(elementType=" + this.f27195a + ")";
        }
    }

    /* renamed from: com.fusion.json.identifiers.a$d */
    public static final class d implements InterfaceC8787a {

        /* renamed from: a */
        public final byte f27196a;

        public d(byte b11) {
            this.f27196a = b11;
            if (b11 >= 0) {
                return;
            }
            throw new IllegalStateException(("elementType can not be less than zero. Received: " + ((int) b11)).toString());
        }

        /* renamed from: a */
        public final String m33001a(byte b11) {
            return b11 == 0 ? "int" : b11 == 4 ? "dimension" : b11 == 1 ? "double" : b11 == 2 ? "string" : b11 == 3 ? "boolean" : "unknown";
        }

        /* renamed from: b */
        public final byte m33002b() {
            return this.f27196a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f27196a == ((d) obj).f27196a;
        }

        public int hashCode() {
            return this.f27196a;
        }

        public String toString() {
            return "Primitive(elementType=" + m33001a(this.f27196a) + ")";
        }
    }

    /* renamed from: com.fusion.json.identifiers.a$e */
    public static final class e implements InterfaceC8787a {

        /* renamed from: a */
        public final String f27197a;

        public e(String typeName) {
            Intrinsics.checkNotNullParameter(typeName, "typeName");
            this.f27197a = typeName;
        }

        /* renamed from: a */
        public final String m33003a() {
            return this.f27197a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.areEqual(this.f27197a, ((e) obj).f27197a);
        }

        public int hashCode() {
            return this.f27197a.hashCode();
        }

        public String toString() {
            return "Struct(typeName=" + this.f27197a + ")";
        }
    }
}
