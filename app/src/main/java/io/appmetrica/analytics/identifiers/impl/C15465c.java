package io.appmetrica.analytics.identifiers.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.identifiers.impl.c */
/* loaded from: classes5.dex */
public final class C15465c {

    /* renamed from: a */
    public final IdentifierStatus f45832a;

    /* renamed from: b */
    public final C15463a f45833b;

    /* renamed from: c */
    public final String f45834c;

    public C15465c(IdentifierStatus identifierStatus, C15463a c15463a, String str) {
        this.f45832a = identifierStatus;
        this.f45833b = c15463a;
        this.f45834c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15465c)) {
            return false;
        }
        C15465c c15465c = (C15465c) obj;
        return this.f45832a == c15465c.f45832a && Intrinsics.areEqual(this.f45833b, c15465c.f45833b) && Intrinsics.areEqual(this.f45834c, c15465c.f45834c);
    }

    public final int hashCode() {
        int iHashCode = this.f45832a.hashCode() * 31;
        C15463a c15463a = this.f45833b;
        int iHashCode2 = (iHashCode + (c15463a == null ? 0 : c15463a.hashCode())) * 31;
        String str = this.f45834c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AdvIdResult(status=" + this.f45832a + ", advIdInfo=" + this.f45833b + ", errorExplanation=" + this.f45834c + ')';
    }

    public /* synthetic */ C15465c(IdentifierStatus identifierStatus, C15463a c15463a, String str, int i11) {
        this(identifierStatus, (i11 & 2) != 0 ? null : c15463a, (i11 & 4) != 0 ? null : str);
    }
}
