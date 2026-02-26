package org.jetbrains.kotlin.konan.properties;

import com.taobao.accs.common.Constants;
import java.util.List;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.konan.target.TargetManagerKt;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a$\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a \u0010\b\u001a\u0004\u0018\u00010\u0002*\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007\u001a(\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007\u001a$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007\u001a \u0010\r\u001a\u0004\u0018\u00010\u0002*\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000e"}, m57991d2 = {"hostList", "", "", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "name", Constants.KEY_HOST, "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "hostString", "hostTargetList", "target", "hostTargetString", "targetList", "targetString", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class TargetPropertiesKt {
    @NotNull
    public static final List<String> hostList(@NotNull Properties properties, @NotNull String name, @NotNull KonanTarget host) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(host, "host");
        return PropertiesKt.resolvablePropertyList$default(properties, name, host.getName(), false, null, 12, null);
    }

    @Nullable
    public static final String hostString(@NotNull Properties properties, @NotNull String name, @NotNull KonanTarget host) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(host, "host");
        return PropertiesKt.resolvablePropertyString$default(properties, name, host.getName(), null, 4, null);
    }

    @NotNull
    public static final List<String> hostTargetList(@NotNull Properties properties, @NotNull String name, @NotNull KonanTarget target, @NotNull KonanTarget host) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(host, "host");
        return PropertiesKt.resolvablePropertyList$default(properties, name, TargetManagerKt.hostTargetSuffix(host, target), false, null, 12, null);
    }

    @Nullable
    public static final String hostTargetString(@NotNull Properties properties, @NotNull String name, @NotNull KonanTarget target, @NotNull KonanTarget host) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(host, "host");
        return PropertiesKt.resolvablePropertyString$default(properties, name, TargetManagerKt.hostTargetSuffix(host, target), null, 4, null);
    }

    @NotNull
    public static final List<String> targetList(@NotNull Properties properties, @NotNull String name, @NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        return PropertiesKt.resolvablePropertyList$default(properties, name, target.getName(), false, null, 12, null);
    }

    @Nullable
    public static final String targetString(@NotNull Properties properties, @NotNull String name, @NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        return PropertiesKt.resolvablePropertyString$default(properties, name, target.getName(), null, 4, null);
    }
}
