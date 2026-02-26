package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20427l;
import va0.AbstractC22443a;
import va0.InterfaceC22463r;

/* renamed from: kotlinx.serialization.json.internal.e0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18678e0 {
    /* renamed from: a */
    public static final void m60141a(AbstractC22443a json, InterfaceC18713w writer, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        new C18700p0(writer, json, WriteMode.OBJ, new InterfaceC22463r[WriteMode.getEntries().size()]).mo60126o(serializer, obj);
    }
}
