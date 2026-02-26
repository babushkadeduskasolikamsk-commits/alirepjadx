package ru.aliexpress.mixer.experimental;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mixer.experimental.k */
/* loaded from: classes3.dex */
public interface InterfaceC20933k {

    /* renamed from: a */
    public static final a f62083a = a.f62084a;

    /* renamed from: ru.aliexpress.mixer.experimental.k$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f62084a = new a();

        /* renamed from: a */
        public final InterfaceC20933k m67059a(String widgetId, String str) {
            Intrinsics.checkNotNullParameter(widgetId, "widgetId");
            return str != null ? new c(widgetId, str) : new b(widgetId);
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.k$b */
    public static final class b implements InterfaceC20933k {

        /* renamed from: b */
        public final String f62085b;

        public b(String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            this.f62085b = uuid;
        }

        @Override // ru.aliexpress.mixer.experimental.InterfaceC20933k
        /* renamed from: a */
        public String mo67058a() {
            return this.f62085b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f62085b, ((b) obj).f62085b);
        }

        public int hashCode() {
            return this.f62085b.hashCode();
        }

        public String toString() {
            return "Default(uuid=" + this.f62085b + ")";
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.k$c */
    /* loaded from: classes6.dex */
    public static final class c implements InterfaceC20933k {

        /* renamed from: b */
        public final String f62086b;

        /* renamed from: c */
        public final String f62087c;

        public c(String uuid, String id2) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f62086b = uuid;
            this.f62087c = id2;
        }

        @Override // ru.aliexpress.mixer.experimental.InterfaceC20933k
        /* renamed from: a */
        public String mo67058a() {
            return this.f62086b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f62086b, cVar.f62086b) && Intrinsics.areEqual(this.f62087c, cVar.f62087c);
        }

        public int hashCode() {
            return (this.f62086b.hashCode() * 31) + this.f62087c.hashCode();
        }

        public String toString() {
            return "Instance(uuid=" + this.f62086b + ", id=" + this.f62087c + ")";
        }
    }

    /* renamed from: a */
    String mo67058a();
}
