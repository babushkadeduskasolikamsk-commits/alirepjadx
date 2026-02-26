package org.jetbrains.kotlin.gradle.plugin.attributes;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.gradle.api.Named;
import org.gradle.api.attributes.Attribute;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/attributes/KlibPackaging;", "Lorg/gradle/api/Named;", "Companion", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@ExperimentalKotlinGradlePluginApi
/* loaded from: classes6.dex */
public interface KlibPackaging extends Named {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @JvmField
    public static final Attribute<KlibPackaging> ATTRIBUTE = Attribute.of("org.jetbrains.kotlin.klib.packaging", KlibPackaging.class);

    @JvmField
    @NotNull
    public static final String PACKED = "packed";

    @JvmField
    @NotNull
    public static final String NON_PACKED = "non-packed";

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R7\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001R\u0013\u0010\u0007\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\u0001R\u0013\u0010\t\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\n"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/attributes/KlibPackaging$Companion;", "", "()V", "ATTRIBUTE", "Lorg/gradle/api/attributes/Attribute;", "Lorg/jetbrains/kotlin/gradle/plugin/attributes/KlibPackaging;", "kotlin.jvm.PlatformType", "NON_PACKED", "", "PACKED", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
