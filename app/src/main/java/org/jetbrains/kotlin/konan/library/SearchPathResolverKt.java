package org.jetbrains.kotlin.konan.library;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.target.Distribution;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.util.DummyLogger;
import org.jetbrains.kotlin.util.Logger;

@Metadata(m57990d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a>\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u000e"}, m57991d2 = {"defaultResolver", "Lorg/jetbrains/kotlin/konan/library/SearchPathResolverWithTarget;", "Lorg/jetbrains/kotlin/konan/library/KonanLibrary;", "directLibs", "", "", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "distribution", "Lorg/jetbrains/kotlin/konan/target/Distribution;", "logger", "Lorg/jetbrains/kotlin/util/Logger;", "skipCurrentDir", "", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class SearchPathResolverKt {
    @NotNull
    public static final SearchPathResolverWithTarget<KonanLibrary> defaultResolver(@NotNull List<String> directLibs, @NotNull KonanTarget target, @NotNull Distribution distribution, @NotNull Logger logger, boolean z11) {
        Intrinsics.checkNotNullParameter(directLibs, "directLibs");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(distribution, "distribution");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new KonanLibraryProperResolver(directLibs, target, distribution.getKlib(), z11, logger);
    }

    public static /* synthetic */ SearchPathResolverWithTarget defaultResolver$default(List list, KonanTarget konanTarget, Distribution distribution, Logger logger, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            logger = DummyLogger.INSTANCE;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return defaultResolver(list, konanTarget, distribution, logger, z11);
    }
}
