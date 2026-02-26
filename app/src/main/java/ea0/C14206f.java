package ea0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ea0.f */
/* loaded from: classes3.dex */
public final class C14206f {

    /* renamed from: a */
    public static final C14206f f41980a = new C14206f();

    /* renamed from: a */
    public final void m50239a(C14207g accumulator, StringBuilder builder) {
        Intrinsics.checkNotNullParameter(accumulator, "accumulator");
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean z11 = true;
        for (Map.Entry entry : CollectionsKt.reversed(accumulator.m50240a().entrySet())) {
            if (z11) {
                z11 = false;
            } else {
                builder.append(AVFSCacheConstants.COMMA_SEP);
            }
            builder.append((String) entry.getKey());
            builder.append("=");
            builder.append(entry.getValue());
        }
    }
}
