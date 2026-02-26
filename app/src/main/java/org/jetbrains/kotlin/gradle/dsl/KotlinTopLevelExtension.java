package org.jetbrains.kotlin.gradle.dsl;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.gradle.api.Action;
import org.gradle.api.Named;
import org.gradle.api.NamedDomainObjectContainer;
import org.gradle.api.provider.Property;
import org.gradle.jvm.toolchain.JavaToolchainSpec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.buildtools.api.ExperimentalBuildToolsApi;
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi;
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSetContainer;

@Deprecated(message = "Replaced with 'KotlinBaseExtension'", replaceWith = @ReplaceWith(expression = "KotlinBaseExtension", imports = {}))
@KotlinGradlePluginDsl
@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H&J=\u0010\u0018\u001a\u00020\u0012\"\b\b\u0000\u0010\u0019*\u00020\u001a*\b\u0012\u0004\u0012\u0002H\u00190\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u0002H\u0019\u0012\u0004\u0012\u00020\u00120\u001e¢\u0006\u0002\b\u001fH'R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048&X§\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8f@&X§\u000e¢\u0006\u0012\u0012\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006 "}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinTopLevelExtension;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinTopLevelExtensionConfig;", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinSourceSetContainer;", "compilerVersion", "Lorg/gradle/api/provider/Property;", "", "getCompilerVersion$annotations", "()V", "getCompilerVersion", "()Lorg/gradle/api/provider/Property;", "kotlinDaemonJvmArgs", "", "getKotlinDaemonJvmArgs$annotations", "getKotlinDaemonJvmArgs", "()Ljava/util/List;", "setKotlinDaemonJvmArgs", "(Ljava/util/List;)V", "jvmToolchain", "", "jdkVersion", "", "action", "Lorg/gradle/api/Action;", "Lorg/gradle/jvm/toolchain/JavaToolchainSpec;", "invokeWhenCreated", "T", "Lorg/gradle/api/Named;", "Lorg/gradle/api/NamedDomainObjectContainer;", "name", "configure", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinTopLevelExtension extends KotlinTopLevelExtensionConfig, KotlinSourceSetContainer {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @ExperimentalBuildToolsApi
        @ExperimentalKotlinGradlePluginApi
        public static /* synthetic */ void getCompilerVersion$annotations() {
        }

        @ExperimentalKotlinGradlePluginApi
        public static /* synthetic */ void getKotlinDaemonJvmArgs$annotations() {
        }
    }

    @NotNull
    Property<String> getCompilerVersion();

    /* synthetic */ List getKotlinDaemonJvmArgs();

    @ExperimentalKotlinGradlePluginApi
    <T extends Named> void invokeWhenCreated(@NotNull NamedDomainObjectContainer<T> namedDomainObjectContainer, @NotNull String str, @NotNull Function1<? super T, Unit> function1);

    void jvmToolchain(int jdkVersion);

    void jvmToolchain(@NotNull Action<JavaToolchainSpec> action);

    void setKotlinDaemonJvmArgs(@NotNull List<String> list);
}
