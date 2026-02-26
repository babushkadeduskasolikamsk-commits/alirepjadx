package androidx.privacysandbox.ads.adservices.topics;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p315j$.util.Objects;

/* renamed from: androidx.privacysandbox.ads.adservices.topics.a */
/* loaded from: classes3.dex */
public final class C2511a {

    /* renamed from: a */
    public final byte[] f8946a;

    /* renamed from: b */
    public final String f8947b;

    /* renamed from: c */
    public final byte[] f8948c;

    public C2511a(byte[] encryptedTopic, String keyIdentifier, byte[] encapsulatedKey) {
        Intrinsics.checkNotNullParameter(encryptedTopic, "encryptedTopic");
        Intrinsics.checkNotNullParameter(keyIdentifier, "keyIdentifier");
        Intrinsics.checkNotNullParameter(encapsulatedKey, "encapsulatedKey");
        this.f8946a = encryptedTopic;
        this.f8947b = keyIdentifier;
        this.f8948c = encapsulatedKey;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2511a)) {
            return false;
        }
        C2511a c2511a = (C2511a) obj;
        return Arrays.equals(this.f8946a, c2511a.f8946a) && this.f8947b.contentEquals(c2511a.f8947b) && Arrays.equals(this.f8948c, c2511a.f8948c);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(this.f8946a)), this.f8947b, Integer.valueOf(Arrays.hashCode(this.f8948c)));
    }

    public String toString() {
        return "EncryptedTopic { " + ("EncryptedTopic=" + StringsKt.decodeToString(this.f8946a) + ", KeyIdentifier=" + this.f8947b + ", EncapsulatedKey=" + StringsKt.decodeToString(this.f8948c) + " }");
    }
}
