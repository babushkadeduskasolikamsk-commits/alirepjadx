package com.aliexpress.aer.delivery.address.domain;

import androidx.paging.AbstractC2394o;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.domain.h */
/* loaded from: classes4.dex */
public final class C5388h {

    /* renamed from: a */
    public final List f18580a = CollectionsKt.listOf((Object[]) new a[]{new a("Armenia", "Армения", "AM", false), new a("Azerbaijan", "Азербайджан", "AZ", false), new a("Belarus", "Беларусь", "BY", false), new a("Georgia", "Грузия", "GE", false), new a("Kyrgyzstan", "Кыргызстан", "KG", false), new a("Kazakhstan", "Казахстан", "KZ", false), new a("Moldova", "Молдова", "MD", false), new a("Russian Federation", "Россия", "RU", true), new a("Turkmenistan", "Туркменистан", "TM", false), new a("Tajikistan", "Таджикистан", "TJ", false), new a("Uzbekistan", "Узбекистан", "UZ", true)});

    /* renamed from: com.aliexpress.aer.delivery.address.domain.h$a */
    public static final class a {

        /* renamed from: a */
        public final String f18581a;

        /* renamed from: b */
        public final String f18582b;

        /* renamed from: c */
        public final String f18583c;

        /* renamed from: d */
        public final boolean f18584d;

        public a(String countryEn, String countryRu, String code, boolean z11) {
            Intrinsics.checkNotNullParameter(countryEn, "countryEn");
            Intrinsics.checkNotNullParameter(countryRu, "countryRu");
            Intrinsics.checkNotNullParameter(code, "code");
            this.f18581a = countryEn;
            this.f18582b = countryRu;
            this.f18583c = code;
            this.f18584d = z11;
        }

        /* renamed from: a */
        public final String m21809a() {
            return this.f18583c;
        }

        /* renamed from: b */
        public final String m21810b() {
            return this.f18581a;
        }

        /* renamed from: c */
        public final String m21811c() {
            return this.f18582b;
        }

        /* renamed from: d */
        public final boolean m21812d() {
            return this.f18584d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f18581a, aVar.f18581a) && Intrinsics.areEqual(this.f18582b, aVar.f18582b) && Intrinsics.areEqual(this.f18583c, aVar.f18583c) && this.f18584d == aVar.f18584d;
        }

        public int hashCode() {
            return (((((this.f18581a.hashCode() * 31) + this.f18582b.hashCode()) * 31) + this.f18583c.hashCode()) * 31) + AbstractC2394o.m11299a(this.f18584d);
        }

        public String toString() {
            return "Country(countryEn=" + this.f18581a + ", countryRu=" + this.f18582b + ", code=" + this.f18583c + ", hasCompleteAddressData=" + this.f18584d + ")";
        }
    }

    /* renamed from: a */
    public final String m21806a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        a aVarM21807b = m21807b(name);
        if (aVarM21807b != null) {
            return aVarM21807b.m21809a();
        }
        return null;
    }

    /* renamed from: b */
    public final a m21807b(String str) {
        Object next;
        Iterator it = this.f18580a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            a aVar = (a) next;
            if (Intrinsics.areEqual(aVar.m21810b(), str) || Intrinsics.areEqual(aVar.m21811c(), str)) {
                break;
            }
        }
        return (a) next;
    }

    /* renamed from: c */
    public final boolean m21808c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        a aVarM21807b = m21807b(name);
        if (aVarM21807b != null) {
            return aVarM21807b.m21812d();
        }
        return false;
    }
}
