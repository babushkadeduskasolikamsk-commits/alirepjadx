package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.logging.Logger;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0004"}, m57991d2 = {"warnNpmGenerateExternals", "", "logger", "Lorg/gradle/api/logging/Logger;", "kotlin-gradle-plugin-api_common"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class HasKotlinDependenciesKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "Do not use in your build script")
    public static final void warnNpmGenerateExternals(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        logger.warn("\n==========\nPlease note, Dukat integration in Gradle plugin does not work now.\nIt is in redesigning process.\n==========\n");
    }
}
