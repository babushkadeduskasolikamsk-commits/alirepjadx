package p676vh;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vh.h */
/* loaded from: classes.dex */
public final class C22507h {

    /* renamed from: a */
    public final Set f66835a;

    public C22507h(Set updatedKeys) {
        Intrinsics.checkNotNullParameter(updatedKeys, "updatedKeys");
        this.f66835a = updatedKeys;
    }

    /* renamed from: a */
    public final Set m71821a() {
        return this.f66835a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22507h) && Intrinsics.areEqual(this.f66835a, ((C22507h) obj).f66835a);
    }

    public int hashCode() {
        return this.f66835a.hashCode();
    }

    public String toString() {
        return "RemoteConfigUpdate(updatedKeys=" + this.f66835a + ")";
    }
}
