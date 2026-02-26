package com.yandex.pay.core.widgets;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.core.widgets.a */
/* loaded from: classes4.dex */
public final class C13688a {

    /* renamed from: c */
    public static final a f40796c = new a(null);

    /* renamed from: d */
    public static final C13688a f40797d = new C13688a(null, null);

    /* renamed from: a */
    public final Drawable f40798a;

    /* renamed from: b */
    public final String f40799b;

    /* renamed from: com.yandex.pay.core.widgets.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13688a m48671a() {
            return C13688a.f40797d;
        }

        public a() {
        }
    }

    public C13688a(Drawable drawable, String str) {
        this.f40798a = drawable;
        this.f40799b = str;
    }

    /* renamed from: b */
    public final Drawable m48669b() {
        return this.f40798a;
    }

    /* renamed from: c */
    public final String m48670c() {
        return this.f40799b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13688a)) {
            return false;
        }
        C13688a c13688a = (C13688a) obj;
        return Intrinsics.areEqual(this.f40798a, c13688a.f40798a) && Intrinsics.areEqual(this.f40799b, c13688a.f40799b);
    }

    public int hashCode() {
        Drawable drawable = this.f40798a;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        String str = this.f40799b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "AvatarStateView(avatar=" + this.f40798a + ", userName=" + this.f40799b + ")";
    }
}
