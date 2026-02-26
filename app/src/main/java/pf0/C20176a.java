package pf0;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.mail.libverify.p586r0.InterfaceC21237b;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: pf0.a */
/* loaded from: classes6.dex */
public final class C20176a implements Gsonable {

    @InterfaceC21237b("name")
    @NotNull
    private final String applicationName;

    @InterfaceC21237b("hash")
    @NotNull
    private final String retrieverHash;

    public C20176a(@NotNull String str, @NotNull String str2) {
        this.applicationName = str;
        this.retrieverHash = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20176a)) {
            return false;
        }
        C20176a c20176a = (C20176a) obj;
        return Intrinsics.areEqual(this.applicationName, c20176a.applicationName) && Intrinsics.areEqual(this.retrieverHash, c20176a.retrieverHash);
    }

    public final int hashCode() {
        return this.retrieverHash.hashCode() + (this.applicationName.hashCode() * 31);
    }

    public final String toString() {
        return "";
    }
}
