package androidx.privacysandbox.ads.adservices.topics;

import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p315j$.util.Objects;

/* renamed from: androidx.privacysandbox.ads.adservices.topics.e */
/* loaded from: classes3.dex */
public final class C2515e {

    /* renamed from: a */
    public final List f8950a;

    /* renamed from: b */
    public final List f8951b;

    public C2515e(List topics, List encryptedTopics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        Intrinsics.checkNotNullParameter(encryptedTopics, "encryptedTopics");
        this.f8950a = topics;
        this.f8951b = encryptedTopics;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2515e)) {
            return false;
        }
        C2515e c2515e = (C2515e) obj;
        return this.f8950a.size() == c2515e.f8950a.size() && this.f8951b.size() == c2515e.f8951b.size() && Intrinsics.areEqual(new HashSet(this.f8950a), new HashSet(c2515e.f8950a)) && Intrinsics.areEqual(new HashSet(this.f8951b), new HashSet(c2515e.f8951b));
    }

    public int hashCode() {
        return Objects.hash(this.f8950a, this.f8951b);
    }

    public String toString() {
        return "GetTopicsResponse: Topics=" + this.f8950a + ", EncryptedTopics=" + this.f8951b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2515e(List topics) {
        this(topics, CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(topics, "topics");
    }
}
