package org.jetbrains.kotlin.gradle.dsl;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.gradle.plugin.mpp.BitcodeEmbeddingMode;
import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBinaryTypesKt;
import org.jetbrains.kotlin.konan.target.KonanTarget;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinNativeFatFramework;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinNativeArtifact;", "embedBitcode", "Lorg/jetbrains/kotlin/gradle/plugin/mpp/BitcodeEmbeddingMode;", "getEmbedBitcode$annotations", "()V", "getEmbedBitcode", "()Lorg/jetbrains/kotlin/gradle/plugin/mpp/BitcodeEmbeddingMode;", "targets", "", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getTargets", "()Ljava/util/Set;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinNativeFatFramework extends KotlinNativeArtifact {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @Deprecated(message = NativeBinaryTypesKt.BITCODE_EMBEDDING_DEPRECATION_MESSAGE)
        public static /* synthetic */ void getEmbedBitcode$annotations() {
        }
    }

    @Nullable
    BitcodeEmbeddingMode getEmbedBitcode();

    @NotNull
    Set<KonanTarget> getTargets();
}
