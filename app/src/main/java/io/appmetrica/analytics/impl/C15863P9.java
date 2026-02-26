package io.appmetrica.analytics.impl;

import android.os.Parcel;
import android.os.Parcelable;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.P9 */
/* loaded from: classes6.dex */
public final class C15863P9 implements Parcelable {

    @NotNull
    public static final C15839O9 CREATOR = new C15839O9();

    /* renamed from: a */
    public final Boolean f46659a;

    /* renamed from: b */
    public final IdentifierStatus f46660b;

    /* renamed from: c */
    public final String f46661c;

    public C15863P9(Boolean bool, IdentifierStatus identifierStatus, String str) {
        this.f46659a = bool;
        this.f46660b = identifierStatus;
        this.f46661c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15863P9)) {
            return false;
        }
        C15863P9 c15863p9 = (C15863P9) obj;
        return Intrinsics.areEqual(this.f46659a, c15863p9.f46659a) && this.f46660b == c15863p9.f46660b && Intrinsics.areEqual(this.f46661c, c15863p9.f46661c);
    }

    public final int hashCode() {
        Boolean bool = this.f46659a;
        int iHashCode = (this.f46660b.hashCode() + ((bool == null ? 0 : bool.hashCode()) * 31)) * 31;
        String str = this.f46661c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "FeaturesInternal(sslPinning=" + this.f46659a + ", status=" + this.f46660b + ", errorExplanation=" + this.f46661c + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeValue(this.f46659a);
        parcel.writeString(this.f46660b.getValue());
        parcel.writeString(this.f46661c);
    }

    public C15863P9() {
        this(null, IdentifierStatus.UNKNOWN, null);
    }
}
