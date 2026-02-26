package ee0;

import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.data.models.AsyncType;

/* renamed from: ee0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC14226a {
    /* renamed from: a */
    public static final AsyncType m50288a(String str) {
        return Intrinsics.areEqual(str, "IMMEDIATELY") ? AsyncType.Immediately : Intrinsics.areEqual(str, "DISPLAYED") ? AsyncType.Displayed : AsyncType.Disabled;
    }
}
