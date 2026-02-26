package org.jetbrains.kotlin.konan.target;

import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, m57991d2 = {"hostTargetSuffix", "", Constants.KEY_HOST, "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "target", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class TargetManagerKt {
    @NotNull
    public static final String hostTargetSuffix(@NotNull KonanTarget host, @NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(target, host)) {
            return host.getName();
        }
        return host.getName() + '-' + target.getName();
    }
}
