package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.GetAdSelectionDataOutcome;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: androidx.privacysandbox.ads.adservices.adselection.i */
/* loaded from: classes3.dex */
public final class C2464i {

    /* renamed from: a */
    public final long f8923a;

    /* renamed from: b */
    public final byte[] f8924b;

    public C2464i(long j11, byte[] bArr) {
        this.f8923a = j11;
        this.f8924b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2464i)) {
            return false;
        }
        C2464i c2464i = (C2464i) obj;
        return this.f8923a == c2464i.f8923a && Arrays.equals(this.f8924b, c2464i.f8924b);
    }

    public int hashCode() {
        int iM126a = AbstractC0051k.m126a(this.f8923a) * 31;
        byte[] bArr = this.f8924b;
        return iM126a + (bArr != null ? bArr.hashCode() : 0);
    }

    public String toString() {
        return "GetAdSelectionDataOutcome: adSelectionId=" + this.f8923a + ", adSelectionData=" + this.f8924b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2464i(GetAdSelectionDataOutcome response) {
        this(response.getAdSelectionId(), response.getAdSelectionData());
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
