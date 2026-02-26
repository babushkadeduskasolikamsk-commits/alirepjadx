package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.target.KonanTarget;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinNativeLibraryConfig;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinNativeArtifactConfig;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "setTarget", "(Lorg/jetbrains/kotlin/konan/target/KonanTarget;)V", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinNativeLibraryConfig extends KotlinNativeArtifactConfig {
    @NotNull
    KonanTarget getTarget();

    void setTarget(@NotNull KonanTarget konanTarget);
}
