package nf0;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: nf0.a */
/* loaded from: classes6.dex */
public final class C19458a implements Gsonable {

    @NotNull
    private final ArrayList<C19459b> redirects;

    public C19458a(@NotNull ArrayList<C19459b> arrayList) {
        this.redirects = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19458a) && Intrinsics.areEqual(this.redirects, ((C19458a) obj).redirects);
    }

    public final int hashCode() {
        return this.redirects.hashCode();
    }

    public final String toString() {
        return "";
    }

    public C19458a() {
        this(new ArrayList());
    }
}
