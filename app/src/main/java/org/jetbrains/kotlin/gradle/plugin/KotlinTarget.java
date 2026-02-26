package org.jetbrains.kotlin.gradle.plugin;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.gradle.api.Named;
import org.gradle.api.NamedDomainObjectContainer;
import org.gradle.api.attributes.AttributeContainer;
import org.gradle.api.attributes.HasAttributes;
import org.gradle.api.component.SoftwareComponent;
import org.gradle.api.publish.maven.MavenPublication;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.gradle.DeprecatedTargetPresetApiKt;
import org.jetbrains.kotlin.gradle.dsl.KotlinCommonOptions;
import org.jetbrains.kotlin.gradle.dsl.KotlinGradlePluginDsl;
import org.jetbrains.kotlin.tooling.core.HasMutableExtras;

@KotlinGradlePluginDsl
@Metadata(m57990d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004J\u0016\u00107\u001a\u0002082\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:H\u0016J!\u00107\u001a\u0002082\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u0002080<¢\u0006\u0002\b=H\u0016J\b\u0010>\u001a\u00020\u0006H\u0016J\u0016\u0010?\u001a\u0002082\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0:H&J!\u0010?\u001a\u0002082\u0017\u0010@\u001a\u0013\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u0002080<¢\u0006\u0002\b=H\u0016J\u0012\u0010B\u001a\u0002082\b\b\u0002\u0010C\u001a\u00020'H&R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR$\u0010\u000b\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\r0\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00068&X§\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0012\u0010\u001d\u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R$\u0010!\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0000\u0018\u00010\"8gX¦\u0004¢\u0006\f\u0012\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0012\u0010*\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\bR \u0010,\u001a\b\u0012\u0004\u0012\u00020-0\f8&X§\u0004¢\u0006\f\u0012\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u0011R\u0012\u00100\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\bR\u0012\u00102\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\bR\u001a\u00104\u001a\u00020'8&X§\u0004¢\u0006\f\u0012\u0004\b5\u0010\u001b\u001a\u0004\b6\u0010)¨\u0006D"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinTarget;", "Lorg/gradle/api/Named;", "Lorg/gradle/api/attributes/HasAttributes;", "Lorg/jetbrains/kotlin/gradle/plugin/HasProject;", "Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;", "apiElementsConfigurationName", "", "getApiElementsConfigurationName", "()Ljava/lang/String;", "artifactsTaskName", "getArtifactsTaskName", "compilations", "Lorg/gradle/api/NamedDomainObjectContainer;", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinCompilation;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptionsDeprecated;", "getCompilations", "()Lorg/gradle/api/NamedDomainObjectContainer;", "components", "", "Lorg/gradle/api/component/SoftwareComponent;", "getComponents", "()Ljava/util/Set;", "disambiguationClassifier", "getDisambiguationClassifier", "overrideDisambiguationClassifierOnIdeImport", "getOverrideDisambiguationClassifierOnIdeImport$annotations", "()V", "getOverrideDisambiguationClassifierOnIdeImport", "platformType", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinPlatformType;", "getPlatformType", "()Lorg/jetbrains/kotlin/gradle/plugin/KotlinPlatformType;", "preset", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinTargetPreset;", "getPreset$annotations", "getPreset", "()Lorg/jetbrains/kotlin/gradle/plugin/KotlinTargetPreset;", "publishable", "", "getPublishable", "()Z", "runtimeElementsConfigurationName", "getRuntimeElementsConfigurationName", "sourceSets", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinSourceSet;", "getSourceSets$annotations", "getSourceSets", "sourcesElementsConfigurationName", "getSourcesElementsConfigurationName", "targetName", "getTargetName", "useDisambiguationClassifierAsSourceSetNamePrefix", "getUseDisambiguationClassifierAsSourceSetNamePrefix$annotations", "getUseDisambiguationClassifierAsSourceSetNamePrefix", "attributes", "", "configure", "Lorg/gradle/api/Action;", "Lorg/gradle/api/attributes/AttributeContainer;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "getName", "mavenPublication", "action", "Lorg/gradle/api/publish/maven/MavenPublication;", "withSourcesJar", "publish", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinTarget extends Named, HasAttributes, HasProject, HasMutableExtras {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static void attributes(@NotNull KotlinTarget kotlinTarget, @NotNull Function1<? super AttributeContainer, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            AttributeContainer attributes = kotlinTarget.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "attributes");
            configure.invoke(attributes);
        }

        @Nullable
        public static String getDisambiguationClassifier(@NotNull KotlinTarget kotlinTarget) {
            return kotlinTarget.getTargetName();
        }

        @NotNull
        public static String getName(@NotNull KotlinTarget kotlinTarget) {
            return kotlinTarget.getTargetName();
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Scheduled for removal with Kotlin 2.2")
        public static /* synthetic */ void getOverrideDisambiguationClassifierOnIdeImport$annotations() {
        }

        public static /* synthetic */ void getPreset$annotations() {
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Accessing 'sourceSets' container on the Kotlin target level DSL is deprecated. Consider configuring 'sourceSets' on the Kotlin extension level.")
        public static /* synthetic */ void getSourceSets$annotations() {
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Scheduled for removal with Kotlin 2.2")
        public static /* synthetic */ void getUseDisambiguationClassifierAsSourceSetNamePrefix$annotations() {
        }

        public static void mavenPublication(@NotNull KotlinTarget kotlinTarget, @NotNull final Function1<? super MavenPublication, Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            kotlinTarget.mavenPublication(new Action() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinTarget.mavenPublication.1
                public final void execute(MavenPublication it) {
                    Function1<MavenPublication, Unit> function1 = action;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    function1.invoke(it);
                }
            });
        }

        public static /* synthetic */ void withSourcesJar$default(KotlinTarget kotlinTarget, boolean z11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withSourcesJar");
            }
            if ((i11 & 1) != 0) {
                z11 = true;
            }
            kotlinTarget.withSourcesJar(z11);
        }

        public static void attributes(@NotNull KotlinTarget kotlinTarget, @NotNull final Action<AttributeContainer> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            kotlinTarget.attributes((Function1<? super AttributeContainer, Unit>) new Function1<AttributeContainer, Unit>() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinTarget.attributes.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AttributeContainer attributeContainer) {
                    invoke2(attributeContainer);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(AttributeContainer attributes) {
                    Intrinsics.checkNotNullParameter(attributes, "$this$attributes");
                    configure.execute(attributes);
                }
            });
        }
    }

    void attributes(@NotNull Function1<? super AttributeContainer, Unit> configure);

    void attributes(@NotNull Action<AttributeContainer> configure);

    @NotNull
    String getApiElementsConfigurationName();

    @NotNull
    String getArtifactsTaskName();

    @NotNull
    NamedDomainObjectContainer<? extends KotlinCompilation<KotlinCommonOptions>> getCompilations();

    @NotNull
    Set<SoftwareComponent> getComponents();

    @Nullable
    String getDisambiguationClassifier();

    @NotNull
    String getName();

    @Nullable
    String getOverrideDisambiguationClassifierOnIdeImport();

    @NotNull
    KotlinPlatformType getPlatformType();

    @Deprecated(level = DeprecationLevel.ERROR, message = DeprecatedTargetPresetApiKt.PRESETS_API_IS_DEPRECATED_MESSAGE)
    @Nullable
    KotlinTargetPreset<? extends KotlinTarget> getPreset();

    boolean getPublishable();

    @NotNull
    String getRuntimeElementsConfigurationName();

    @NotNull
    NamedDomainObjectContainer<KotlinSourceSet> getSourceSets();

    @NotNull
    String getSourcesElementsConfigurationName();

    @NotNull
    String getTargetName();

    boolean getUseDisambiguationClassifierAsSourceSetNamePrefix();

    void mavenPublication(@NotNull Function1<? super MavenPublication, Unit> action);

    void mavenPublication(@NotNull Action<MavenPublication> action);

    void withSourcesJar(boolean publish);
}
