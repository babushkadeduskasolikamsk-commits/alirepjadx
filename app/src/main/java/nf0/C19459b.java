package nf0;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: nf0.b */
/* loaded from: classes6.dex */
public final class C19459b implements Gsonable {
    private final int code;

    @NotNull
    private final String location;

    public C19459b(@NotNull String str, int i11) {
        this.location = str;
        this.code = i11;
    }

    /* renamed from: a */
    public final String m62395a() {
        return this.location;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19459b)) {
            return false;
        }
        C19459b c19459b = (C19459b) obj;
        return Intrinsics.areEqual(this.location, c19459b.location) && this.code == c19459b.code;
    }

    public final int hashCode() {
        return this.code + (this.location.hashCode() * 31);
    }

    public final String toString() {
        return "";
    }

    public C19459b() {
        this("", 0);
    }
}
