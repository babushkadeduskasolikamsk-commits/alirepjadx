package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Nl */
/* loaded from: classes6.dex */
public final class C15827Nl {

    /* renamed from: a */
    public final int f46608a;

    public C15827Nl(int i11) {
        this.f46608a = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C15827Nl) && this.f46608a == ((C15827Nl) obj).f46608a;
    }

    public final int hashCode() {
        return this.f46608a;
    }

    public final String toString() {
        return "StartupUpdateConfig(intervalSeconds=" + this.f46608a + ')';
    }
}
