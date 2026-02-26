package ru.aliexpress.mixer.experimental;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: ru.aliexpress.mixer.experimental.j */
/* loaded from: classes3.dex */
public final class C20932j {

    /* renamed from: a */
    public final boolean f62082a;

    public C20932j(boolean z11) {
        this.f62082a = z11;
    }

    /* renamed from: a */
    public final boolean m67057a() {
        return this.f62082a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20932j) && this.f62082a == ((C20932j) obj).f62082a;
    }

    public int hashCode() {
        return AbstractC2394o.m11299a(this.f62082a);
    }

    public String toString() {
        return "WidgetCreateParams(isFirstTemplate=" + this.f62082a + ")";
    }

    public /* synthetic */ C20932j(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11);
    }
}
