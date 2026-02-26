package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.gradle.api.component.AdhocComponentWithVariants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0017J!\u0010\u0002\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0002\b\fH\u0017R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinPublishing;", "", "adhocSoftwareComponent", "Lorg/gradle/api/component/AdhocComponentWithVariants;", "getAdhocSoftwareComponent$annotations", "()V", "getAdhocSoftwareComponent", "()Lorg/gradle/api/component/AdhocComponentWithVariants;", "", "configure", "Lorg/gradle/api/Action;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@ExperimentalKotlinGradlePluginApi
/* loaded from: classes6.dex */
public interface KotlinPublishing {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @ExperimentalKotlinGradlePluginApi
        public static void adhocSoftwareComponent(@NotNull KotlinPublishing kotlinPublishing, @NotNull Function1<? super AdhocComponentWithVariants, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            configure.invoke(kotlinPublishing.getAdhocSoftwareComponent());
        }

        @ExperimentalKotlinGradlePluginApi
        public static /* synthetic */ void getAdhocSoftwareComponent$annotations() {
        }

        @ExperimentalKotlinGradlePluginApi
        public static void adhocSoftwareComponent(@NotNull KotlinPublishing kotlinPublishing, @NotNull Action<AdhocComponentWithVariants> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            configure.execute(kotlinPublishing.getAdhocSoftwareComponent());
        }
    }

    @ExperimentalKotlinGradlePluginApi
    void adhocSoftwareComponent(@NotNull Function1<? super AdhocComponentWithVariants, Unit> configure);

    @ExperimentalKotlinGradlePluginApi
    void adhocSoftwareComponent(@NotNull Action<AdhocComponentWithVariants> configure);

    @NotNull
    AdhocComponentWithVariants getAdhocSoftwareComponent();
}
