package org.jetbrains.kotlin.gradle.dsl;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.gradle.plugin.mpp.BitcodeEmbeddingMode;
import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBinaryTypesKt;
import org.jetbrains.kotlin.konan.target.KonanTarget;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\n\u001a\u00020\u00112\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0012\"\u00020\fH&¢\u0006\u0002\u0010\u0013R$\u0010\u0002\u001a\u0004\u0018\u00010\u00038&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinNativeFatFrameworkConfig;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinNativeArtifactConfig;", "embedBitcode", "Lorg/jetbrains/kotlin/gradle/plugin/mpp/BitcodeEmbeddingMode;", "getEmbedBitcode$annotations", "()V", "getEmbedBitcode", "()Lorg/jetbrains/kotlin/gradle/plugin/mpp/BitcodeEmbeddingMode;", "setEmbedBitcode", "(Lorg/jetbrains/kotlin/gradle/plugin/mpp/BitcodeEmbeddingMode;)V", "targets", "", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getTargets", "()Ljava/util/Set;", "setTargets", "(Ljava/util/Set;)V", "", "", "([Lorg/jetbrains/kotlin/konan/target/KonanTarget;)V", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinNativeFatFrameworkConfig extends KotlinNativeArtifactConfig {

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

    void setEmbedBitcode(@Nullable BitcodeEmbeddingMode bitcodeEmbeddingMode);

    void setTargets(@NotNull Set<? extends KonanTarget> set);

    void targets(@NotNull KonanTarget... targets);
}
