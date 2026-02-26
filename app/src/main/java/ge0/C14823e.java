package ge0;

import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;

/* renamed from: ge0.e */
/* loaded from: classes3.dex */
public final class C14823e extends AbstractC14822d {

    /* renamed from: a */
    public final C20919c f43806a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14823e(C20919c data) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        this.f43806a = data;
    }

    /* renamed from: a */
    public final C20919c m52023a() {
        return this.f43806a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14823e) && Intrinsics.areEqual(this.f43806a, ((C14823e) obj).f43806a);
    }

    public int hashCode() {
        return this.f43806a.hashCode();
    }

    public String toString() {
        return "TemplateLoadingSuccess(data=" + this.f43806a + ")";
    }
}
