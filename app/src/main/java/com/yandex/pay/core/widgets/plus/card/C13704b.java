package com.yandex.pay.core.widgets.plus.card;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.core.widgets.plus.card.b */
/* loaded from: classes4.dex */
public final class C13704b {

    /* renamed from: c */
    public static final a f40868c = new a(null);

    /* renamed from: d */
    public static final C13704b f40869d = new C13704b(false, C13703a.f40858e.m48750a());

    /* renamed from: a */
    public final boolean f40870a;

    /* renamed from: b */
    public final C13703a f40871b;

    /* renamed from: com.yandex.pay.core.widgets.plus.card.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13704b m48754a() {
            return C13704b.f40869d;
        }

        public a() {
        }
    }

    public C13704b(boolean z11, C13703a info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.f40870a = z11;
        this.f40871b = info;
    }

    /* renamed from: b */
    public final C13703a m48753b() {
        return this.f40871b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13704b)) {
            return false;
        }
        C13704b c13704b = (C13704b) obj;
        return this.f40870a == c13704b.f40870a && Intrinsics.areEqual(this.f40871b, c13704b.f40871b);
    }

    public int hashCode() {
        return (AbstractC2394o.m11299a(this.f40870a) * 31) + this.f40871b.hashCode();
    }

    public String toString() {
        return "PlusCardStateView(isSelected=" + this.f40870a + ", info=" + this.f40871b + ")";
    }
}
