package fe0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: fe0.c */
/* loaded from: classes3.dex */
public final class C14476c {

    /* renamed from: a */
    public final String f42825a;

    public C14476c(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.f42825a = uuid;
    }

    /* renamed from: a */
    public final String m50960a() {
        return this.f42825a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14476c) && Intrinsics.areEqual(this.f42825a, ((C14476c) obj).f42825a);
    }

    public int hashCode() {
        return this.f42825a.hashCode();
    }

    public String toString() {
        return "WidgetId(uuid=" + this.f42825a + ")";
    }
}
