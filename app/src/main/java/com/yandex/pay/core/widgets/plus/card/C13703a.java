package com.yandex.pay.core.widgets.plus.card;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s60.AbstractC21450d;

/* renamed from: com.yandex.pay.core.widgets.plus.card.a */
/* loaded from: classes4.dex */
public final class C13703a {

    /* renamed from: e */
    public static final c f40858e = new c(null);

    /* renamed from: f */
    public static final C13703a f40859f = new C13703a(new d(""), new e.a(PlusCardErrorType.OTHER), null, null, null, AbstractC21450d.f63553z);

    /* renamed from: a */
    public final d f40860a;

    /* renamed from: b */
    public final e f40861b;

    /* renamed from: c */
    public final String f40862c;

    /* renamed from: d */
    public final int f40863d;

    /* renamed from: com.yandex.pay.core.widgets.plus.card.a$a */
    public static final class a {
    }

    /* renamed from: com.yandex.pay.core.widgets.plus.card.a$b */
    public static final class b {
    }

    /* renamed from: com.yandex.pay.core.widgets.plus.card.a$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13703a m48750a() {
            return C13703a.f40859f;
        }

        public c() {
        }
    }

    /* renamed from: com.yandex.pay.core.widgets.plus.card.a$d */
    public static final class d {

        /* renamed from: a */
        public final String f40864a;

        public d(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f40864a = value;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.areEqual(this.f40864a, ((d) obj).f40864a);
        }

        public int hashCode() {
            return this.f40864a.hashCode();
        }

        public String toString() {
            return "Id(value=" + this.f40864a + ")";
        }
    }

    /* renamed from: com.yandex.pay.core.widgets.plus.card.a$e */
    public interface e {

        /* renamed from: com.yandex.pay.core.widgets.plus.card.a$e$a */
        public static final class a implements e {

            /* renamed from: a */
            public final PlusCardErrorType f40865a;

            public a(PlusCardErrorType errorType) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                this.f40865a = errorType;
            }

            /* renamed from: a */
            public final PlusCardErrorType m48751a() {
                return this.f40865a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && this.f40865a == ((a) obj).f40865a;
            }

            public int hashCode() {
                return this.f40865a.hashCode();
            }

            public String toString() {
                return "Error(errorType=" + this.f40865a + ")";
            }
        }

        /* renamed from: com.yandex.pay.core.widgets.plus.card.a$e$b */
        public static final class b implements e {

            /* renamed from: a */
            public static final b f40866a = new b();
        }

        /* renamed from: com.yandex.pay.core.widgets.plus.card.a$e$c */
        public static final class c implements e {

            /* renamed from: a */
            public static final c f40867a = new c();
        }
    }

    public C13703a(d dVar, e state, a aVar, b bVar, String str, int i11) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f40860a = dVar;
        this.f40861b = state;
        this.f40862c = str;
        this.f40863d = i11;
    }

    /* renamed from: b */
    public final d m48745b() {
        return this.f40860a;
    }

    /* renamed from: c */
    public final int m48746c() {
        return this.f40863d;
    }

    /* renamed from: d */
    public final b m48747d() {
        return null;
    }

    /* renamed from: e */
    public final String m48748e() {
        return this.f40862c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13703a)) {
            return false;
        }
        C13703a c13703a = (C13703a) obj;
        return Intrinsics.areEqual(this.f40860a, c13703a.f40860a) && Intrinsics.areEqual(this.f40861b, c13703a.f40861b) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f40862c, c13703a.f40862c) && this.f40863d == c13703a.f40863d;
    }

    /* renamed from: f */
    public final e m48749f() {
        return this.f40861b;
    }

    public int hashCode() {
        d dVar = this.f40860a;
        int iHashCode = (((dVar == null ? 0 : dVar.hashCode()) * 31) + this.f40861b.hashCode()) * 29791;
        String str = this.f40862c;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f40863d;
    }

    public String toString() {
        return "PlusCardInfo(cardId=" + this.f40860a + ", state=" + this.f40861b + ", cardAmount=" + ((Object) null) + ", cashback=" + ((Object) null) + ", logoUrl=" + this.f40862c + ", cardNetworkImageRes=" + this.f40863d + ")";
    }
}
