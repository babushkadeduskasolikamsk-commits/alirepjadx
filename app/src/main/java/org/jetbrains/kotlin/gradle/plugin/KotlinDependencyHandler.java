package org.jetbrains.kotlin.gradle.plugin;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.File;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.gradle.api.artifacts.Dependency;
import org.gradle.api.artifacts.ExternalModuleDependency;
import org.gradle.api.artifacts.ProjectDependency;
import org.gradle.api.logging.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&¢\u0006\u0002\u0010\nJ-\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000eH&J\u001e\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016J)\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&J8\u0010\u0011\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&¢\u0006\u0002\u0010\nJ-\u0010\u0011\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000eH&J\u001e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016J)\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H&J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000eH\u0017J \u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00040\u000bH\u0017J8\u0010\u001a\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&¢\u0006\u0002\u0010\nJ-\u0010\u001a\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000eH&J\u001e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016J)\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\u001a\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H&J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u0017J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H&J \u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u0017J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H&J \u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fH\u0017J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u0017J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H&J \u0010 \u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u0017J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H&J \u0010 \u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fH\u0017J\u0018\u0010!\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H&J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000eH\u0017J \u0010\"\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00040\u000bH\u0017J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0010H\u0016J\u001c\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00102\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0010H\u0016J\u001e\u0010#\u001a\u00020$2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e0'H&J8\u0010(\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&¢\u0006\u0002\u0010\nJ-\u0010(\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0012\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000eH&J\u001e\u0010(\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016J)\u0010(\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH&¨\u0006)"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinDependencyHandler;", "Lorg/jetbrains/kotlin/gradle/plugin/HasProject;", MtopJSBridge.MtopJSParam.API, "T", "Lorg/gradle/api/artifacts/Dependency;", "dependency", "configure", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lorg/gradle/api/artifacts/Dependency;Lkotlin/jvm/functions/Function1;)Lorg/gradle/api/artifacts/Dependency;", "Lorg/gradle/api/Action;", "(Lorg/gradle/api/artifacts/Dependency;Lorg/gradle/api/Action;)Lorg/gradle/api/artifacts/Dependency;", "dependencyNotation", "", "Lorg/gradle/api/artifacts/ExternalModuleDependency;", "", "compileOnly", "devNpm", "directory", "Ljava/io/File;", "name", "version", "enforcedPlatform", "notation", "configureAction", "implementation", "kotlin", "simpleModuleName", "npm", "generateExternals", "", "optionalNpm", "peerNpm", "platform", "project", "Lorg/gradle/api/artifacts/ProjectDependency;", "path", "configuration", "", "runtimeOnly", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinDependencyHandler extends HasProject {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static ExternalModuleDependency api(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String dependencyNotation, @NotNull final Action<ExternalModuleDependency> configure) {
            Intrinsics.checkNotNullParameter(dependencyNotation, "dependencyNotation");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return kotlinDependencyHandler.api(dependencyNotation, (Function1<? super ExternalModuleDependency, Unit>) new Function1<ExternalModuleDependency, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.api.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ExternalModuleDependency externalModuleDependency) {
                    invoke2(externalModuleDependency);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExternalModuleDependency api) {
                    Intrinsics.checkNotNullParameter(api, "$this$api");
                    configure.execute(api);
                }
            });
        }

        @NotNull
        public static ExternalModuleDependency compileOnly(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String dependencyNotation, @NotNull final Action<ExternalModuleDependency> configure) {
            Intrinsics.checkNotNullParameter(dependencyNotation, "dependencyNotation");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return kotlinDependencyHandler.compileOnly(dependencyNotation, (Function1<? super ExternalModuleDependency, Unit>) new Function1<ExternalModuleDependency, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.compileOnly.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ExternalModuleDependency externalModuleDependency) {
                    invoke2(externalModuleDependency);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExternalModuleDependency compileOnly) {
                    Intrinsics.checkNotNullParameter(compileOnly, "$this$compileOnly");
                    configure.execute(compileOnly);
                }
            });
        }

        @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.enforcedPlatform(notation)", imports = {}))
        @NotNull
        public static Dependency enforcedPlatform(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull Object notation) {
            Intrinsics.checkNotNullParameter(notation, "notation");
            Dependency dependencyEnforcedPlatform = kotlinDependencyHandler.getProject().getDependencies().enforcedPlatform(notation);
            Intrinsics.checkNotNullExpressionValue(dependencyEnforcedPlatform, "project.dependencies.enforcedPlatform(notation)");
            return dependencyEnforcedPlatform;
        }

        @NotNull
        public static ExternalModuleDependency implementation(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String dependencyNotation, @NotNull final Action<ExternalModuleDependency> configure) {
            Intrinsics.checkNotNullParameter(dependencyNotation, "dependencyNotation");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return kotlinDependencyHandler.implementation(dependencyNotation, (Function1<? super ExternalModuleDependency, Unit>) new Function1<ExternalModuleDependency, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.implementation.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ExternalModuleDependency externalModuleDependency) {
                    invoke2(externalModuleDependency);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExternalModuleDependency implementation) {
                    Intrinsics.checkNotNullParameter(implementation, "$this$implementation");
                    configure.execute(implementation);
                }
            });
        }

        @NotNull
        public static ExternalModuleDependency kotlin(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String simpleModuleName) {
            Intrinsics.checkNotNullParameter(simpleModuleName, "simpleModuleName");
            return kotlinDependencyHandler.kotlin(simpleModuleName, null);
        }

        @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
        @NotNull
        public static Dependency npm(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String name, @NotNull String version, boolean z11) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(version, "version");
            Logger logger = kotlinDependencyHandler.getProject().getLogger();
            Intrinsics.checkNotNullExpressionValue(logger, "project.logger");
            HasKotlinDependenciesKt.warnNpmGenerateExternals(logger);
            return kotlinDependencyHandler.npm(name, version);
        }

        @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
        @NotNull
        public static Dependency optionalNpm(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String name, @NotNull String version, boolean z11) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(version, "version");
            Logger logger = kotlinDependencyHandler.getProject().getLogger();
            Intrinsics.checkNotNullExpressionValue(logger, "project.logger");
            HasKotlinDependenciesKt.warnNpmGenerateExternals(logger);
            return kotlinDependencyHandler.optionalNpm(name, version);
        }

        @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.platform(notation)", imports = {}))
        @NotNull
        public static Dependency platform(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull Object notation) {
            Intrinsics.checkNotNullParameter(notation, "notation");
            Dependency dependencyPlatform = kotlinDependencyHandler.getProject().getDependencies().platform(notation);
            Intrinsics.checkNotNullExpressionValue(dependencyPlatform, "project.dependencies.platform(notation)");
            return dependencyPlatform;
        }

        @NotNull
        public static ProjectDependency project(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String path, @Nullable String str) {
            Intrinsics.checkNotNullParameter(path, "path");
            return kotlinDependencyHandler.project(MapsKt.toMap(CollectionsKt.zip(CollectionsKt.listOf((Object[]) new String[]{"path", "configuration"}), CollectionsKt.listOfNotNull((Object[]) new String[]{path, str}))));
        }

        public static /* synthetic */ ProjectDependency project$default(KotlinDependencyHandler kotlinDependencyHandler, String str, String str2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: project");
            }
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            return kotlinDependencyHandler.project(str, str2);
        }

        @NotNull
        public static ExternalModuleDependency runtimeOnly(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String dependencyNotation, @NotNull final Action<ExternalModuleDependency> configure) {
            Intrinsics.checkNotNullParameter(dependencyNotation, "dependencyNotation");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return kotlinDependencyHandler.runtimeOnly(dependencyNotation, (Function1<? super ExternalModuleDependency, Unit>) new Function1<ExternalModuleDependency, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.runtimeOnly.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ExternalModuleDependency externalModuleDependency) {
                    invoke2(externalModuleDependency);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExternalModuleDependency runtimeOnly) {
                    Intrinsics.checkNotNullParameter(runtimeOnly, "$this$runtimeOnly");
                    configure.execute(runtimeOnly);
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static <T extends Dependency> T api(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull T dependency, @NotNull final Action<T> configure) {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return (T) kotlinDependencyHandler.api((KotlinDependencyHandler) dependency, (Function1<? super KotlinDependencyHandler, Unit>) new Function1<T, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.api.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke((Dependency) obj);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;)V */
                public final void invoke(Dependency api) {
                    Intrinsics.checkNotNullParameter(api, "$this$api");
                    configure.execute(api);
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static <T extends Dependency> T compileOnly(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull T dependency, @NotNull final Action<T> configure) {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return (T) kotlinDependencyHandler.compileOnly((KotlinDependencyHandler) dependency, (Function1<? super KotlinDependencyHandler, Unit>) new Function1<T, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.compileOnly.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke((Dependency) obj);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;)V */
                public final void invoke(Dependency compileOnly) {
                    Intrinsics.checkNotNullParameter(compileOnly, "$this$compileOnly");
                    configure.execute(compileOnly);
                }
            });
        }

        @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.enforcedPlatform(notation, configureAction)", imports = {}))
        @NotNull
        public static Dependency enforcedPlatform(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull Object notation, @NotNull Action<? super Dependency> configureAction) {
            Intrinsics.checkNotNullParameter(notation, "notation");
            Intrinsics.checkNotNullParameter(configureAction, "configureAction");
            Dependency dependencyEnforcedPlatform = kotlinDependencyHandler.getProject().getDependencies().enforcedPlatform(notation, configureAction);
            Intrinsics.checkNotNullExpressionValue(dependencyEnforcedPlatform, "project.dependencies.enf…otation, configureAction)");
            return dependencyEnforcedPlatform;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static <T extends Dependency> T implementation(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull T dependency, @NotNull final Action<T> configure) {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return (T) kotlinDependencyHandler.implementation((KotlinDependencyHandler) dependency, (Function1<? super KotlinDependencyHandler, Unit>) new Function1<T, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.implementation.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke((Dependency) obj);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;)V */
                public final void invoke(Dependency implementation) {
                    Intrinsics.checkNotNullParameter(implementation, "$this$implementation");
                    configure.execute(implementation);
                }
            });
        }

        @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.platform(notation, configureAction)", imports = {}))
        @NotNull
        public static Dependency platform(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull Object notation, @NotNull Action<? super Dependency> configureAction) {
            Intrinsics.checkNotNullParameter(notation, "notation");
            Intrinsics.checkNotNullParameter(configureAction, "configureAction");
            Dependency dependencyPlatform = kotlinDependencyHandler.getProject().getDependencies().platform(notation, configureAction);
            Intrinsics.checkNotNullExpressionValue(dependencyPlatform, "project.dependencies.pla…otation, configureAction)");
            return dependencyPlatform;
        }

        @NotNull
        public static ProjectDependency project(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return kotlinDependencyHandler.project(path, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static <T extends Dependency> T runtimeOnly(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull T dependency, @NotNull final Action<T> configure) {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            Intrinsics.checkNotNullParameter(configure, "configure");
            return (T) kotlinDependencyHandler.runtimeOnly((KotlinDependencyHandler) dependency, (Function1<? super KotlinDependencyHandler, Unit>) new Function1<T, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler.runtimeOnly.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke((Dependency) obj);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;)V */
                public final void invoke(Dependency runtimeOnly) {
                    Intrinsics.checkNotNullParameter(runtimeOnly, "$this$runtimeOnly");
                    configure.execute(runtimeOnly);
                }
            });
        }

        @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
        @NotNull
        public static Dependency npm(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String name, @NotNull File directory, boolean z11) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(directory, "directory");
            Logger logger = kotlinDependencyHandler.getProject().getLogger();
            Intrinsics.checkNotNullExpressionValue(logger, "project.logger");
            HasKotlinDependenciesKt.warnNpmGenerateExternals(logger);
            return kotlinDependencyHandler.npm(name, directory);
        }

        @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
        @NotNull
        public static Dependency optionalNpm(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull String name, @NotNull File directory, boolean z11) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(directory, "directory");
            Logger logger = kotlinDependencyHandler.getProject().getLogger();
            Intrinsics.checkNotNullExpressionValue(logger, "project.logger");
            HasKotlinDependenciesKt.warnNpmGenerateExternals(logger);
            return kotlinDependencyHandler.optionalNpm(name, directory);
        }

        @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
        @NotNull
        public static Dependency npm(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull File directory, boolean z11) {
            Intrinsics.checkNotNullParameter(directory, "directory");
            Logger logger = kotlinDependencyHandler.getProject().getLogger();
            Intrinsics.checkNotNullExpressionValue(logger, "project.logger");
            HasKotlinDependenciesKt.warnNpmGenerateExternals(logger);
            return kotlinDependencyHandler.npm(directory);
        }

        @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
        @NotNull
        public static Dependency optionalNpm(@NotNull KotlinDependencyHandler kotlinDependencyHandler, @NotNull File directory, boolean z11) {
            Intrinsics.checkNotNullParameter(directory, "directory");
            Logger logger = kotlinDependencyHandler.getProject().getLogger();
            Intrinsics.checkNotNullExpressionValue(logger, "project.logger");
            HasKotlinDependenciesKt.warnNpmGenerateExternals(logger);
            return kotlinDependencyHandler.optionalNpm(directory);
        }
    }

    @Nullable
    Dependency api(@NotNull Object dependencyNotation);

    @NotNull
    <T extends Dependency> T api(@NotNull T dependency, @NotNull Function1<? super T, Unit> configure);

    @NotNull
    <T extends Dependency> T api(@NotNull T dependency, @NotNull Action<T> configure);

    @NotNull
    ExternalModuleDependency api(@NotNull String dependencyNotation, @NotNull Function1<? super ExternalModuleDependency, Unit> configure);

    @NotNull
    ExternalModuleDependency api(@NotNull String dependencyNotation, @NotNull Action<ExternalModuleDependency> configure);

    @Nullable
    Dependency compileOnly(@NotNull Object dependencyNotation);

    @NotNull
    <T extends Dependency> T compileOnly(@NotNull T dependency, @NotNull Function1<? super T, Unit> configure);

    @NotNull
    <T extends Dependency> T compileOnly(@NotNull T dependency, @NotNull Action<T> configure);

    @NotNull
    ExternalModuleDependency compileOnly(@NotNull String dependencyNotation, @NotNull Function1<? super ExternalModuleDependency, Unit> configure);

    @NotNull
    ExternalModuleDependency compileOnly(@NotNull String dependencyNotation, @NotNull Action<ExternalModuleDependency> configure);

    @NotNull
    Dependency devNpm(@NotNull File directory);

    @NotNull
    Dependency devNpm(@NotNull String name, @NotNull File directory);

    @NotNull
    Dependency devNpm(@NotNull String name, @NotNull String version);

    @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.enforcedPlatform(notation)", imports = {}))
    @NotNull
    Dependency enforcedPlatform(@NotNull Object notation);

    @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.enforcedPlatform(notation, configureAction)", imports = {}))
    @NotNull
    Dependency enforcedPlatform(@NotNull Object notation, @NotNull Action<? super Dependency> configureAction);

    @Nullable
    Dependency implementation(@NotNull Object dependencyNotation);

    @NotNull
    <T extends Dependency> T implementation(@NotNull T dependency, @NotNull Function1<? super T, Unit> configure);

    @NotNull
    <T extends Dependency> T implementation(@NotNull T dependency, @NotNull Action<T> configure);

    @NotNull
    ExternalModuleDependency implementation(@NotNull String dependencyNotation, @NotNull Function1<? super ExternalModuleDependency, Unit> configure);

    @NotNull
    ExternalModuleDependency implementation(@NotNull String dependencyNotation, @NotNull Action<ExternalModuleDependency> configure);

    @NotNull
    ExternalModuleDependency kotlin(@NotNull String simpleModuleName);

    @NotNull
    ExternalModuleDependency kotlin(@NotNull String simpleModuleName, @Nullable String version);

    @NotNull
    Dependency npm(@NotNull File directory);

    @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
    @NotNull
    Dependency npm(@NotNull File directory, boolean generateExternals);

    @NotNull
    Dependency npm(@NotNull String name, @NotNull File directory);

    @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
    @NotNull
    Dependency npm(@NotNull String name, @NotNull File directory, boolean generateExternals);

    @NotNull
    Dependency npm(@NotNull String name, @NotNull String version);

    @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
    @NotNull
    Dependency npm(@NotNull String name, @NotNull String version, boolean generateExternals);

    @NotNull
    Dependency optionalNpm(@NotNull File directory);

    @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
    @NotNull
    Dependency optionalNpm(@NotNull File directory, boolean generateExternals);

    @NotNull
    Dependency optionalNpm(@NotNull String name, @NotNull File directory);

    @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
    @NotNull
    Dependency optionalNpm(@NotNull String name, @NotNull File directory, boolean generateExternals);

    @NotNull
    Dependency optionalNpm(@NotNull String name, @NotNull String version);

    @Deprecated(message = "Dukat integration is in redesigning process. Now it does not work.")
    @NotNull
    Dependency optionalNpm(@NotNull String name, @NotNull String version, boolean generateExternals);

    @NotNull
    Dependency peerNpm(@NotNull String name, @NotNull String version);

    @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.platform(notation)", imports = {}))
    @NotNull
    Dependency platform(@NotNull Object notation);

    @Deprecated(message = "Scheduled for removal in Kotlin 2.1. Check KT-58759", replaceWith = @ReplaceWith(expression = "project.dependencies.platform(notation, configureAction)", imports = {}))
    @NotNull
    Dependency platform(@NotNull Object notation, @NotNull Action<? super Dependency> configureAction);

    @NotNull
    ProjectDependency project(@NotNull String path);

    @NotNull
    ProjectDependency project(@NotNull String path, @Nullable String configuration);

    @NotNull
    ProjectDependency project(@NotNull Map<String, ? extends Object> notation);

    @Nullable
    Dependency runtimeOnly(@NotNull Object dependencyNotation);

    @NotNull
    <T extends Dependency> T runtimeOnly(@NotNull T dependency, @NotNull Function1<? super T, Unit> configure);

    @NotNull
    <T extends Dependency> T runtimeOnly(@NotNull T dependency, @NotNull Action<T> configure);

    @NotNull
    ExternalModuleDependency runtimeOnly(@NotNull String dependencyNotation, @NotNull Function1<? super ExternalModuleDependency, Unit> configure);

    @NotNull
    ExternalModuleDependency runtimeOnly(@NotNull String dependencyNotation, @NotNull Action<ExternalModuleDependency> configure);
}
