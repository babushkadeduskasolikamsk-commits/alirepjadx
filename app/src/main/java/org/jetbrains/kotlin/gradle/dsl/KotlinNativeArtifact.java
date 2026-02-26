package org.jetbrains.kotlin.gradle.dsl;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBuildType;

@Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR+\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8&X§\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinNativeArtifact;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinArtifact;", "binaryOptions", "", "", "getBinaryOptions", "()Ljava/util/Map;", "isStatic", "", "()Z", "kotlinOptionsFn", "Lkotlin/Function1;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonToolOptions;", "", "Lkotlin/ExtensionFunctionType;", "getKotlinOptionsFn$annotations", "()V", "getKotlinOptionsFn", "()Lkotlin/jvm/functions/Function1;", "linkerOptions", "", "getLinkerOptions", "()Ljava/util/List;", "modes", "", "Lorg/jetbrains/kotlin/gradle/plugin/mpp/NativeBuildType;", "getModes", "()Ljava/util/Set;", "toolOptionsConfigure", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonCompilerToolOptions;", "getToolOptionsConfigure", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinNativeArtifact extends KotlinArtifact {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @Deprecated(message = "Please migrate to toolOptionsConfigure DSL. More details are here: https://kotl.in/u1r8ln")
        public static /* synthetic */ void getKotlinOptionsFn$annotations() {
        }
    }

    @NotNull
    Map<String, String> getBinaryOptions();

    @NotNull
    Function1<KotlinCommonToolOptions, Unit> getKotlinOptionsFn();

    @NotNull
    List<String> getLinkerOptions();

    @NotNull
    Set<NativeBuildType> getModes();

    @NotNull
    Function1<KotlinCommonCompilerToolOptions, Unit> getToolOptionsConfigure();

    boolean isStatic();
}
