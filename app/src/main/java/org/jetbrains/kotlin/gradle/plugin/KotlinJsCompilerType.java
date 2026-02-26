package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType;", "", "(Ljava/lang/String;I)V", "LEGACY", "IR", "BOTH", "Companion", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public enum KotlinJsCompilerType {
    LEGACY,
    IR,
    BOTH;


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String jsCompilerProperty = "kotlin.js.compiler";

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType$Companion;", "", "()V", "jsCompilerProperty", "", "byArgument", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType;", "argument", "byArgumentOrNull", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nKotlinJsCompilerType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinJsCompilerType.kt\norg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,67:1\n1310#2,2:68\n*S KotlinDebug\n*F\n+ 1 KotlinJsCompilerType.kt\norg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType$Companion\n*L\n38#1:68,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KotlinJsCompilerType byArgument(@NotNull String argument) {
            Intrinsics.checkNotNullParameter(argument, "argument");
            KotlinJsCompilerType kotlinJsCompilerTypeByArgumentOrNull = byArgumentOrNull(argument);
            if (kotlinJsCompilerTypeByArgumentOrNull != null) {
                return kotlinJsCompilerTypeByArgumentOrNull;
            }
            throw new IllegalArgumentException("Unable to find " + argument + " setting. Use [" + CollectionsKt.joinToString$default(ArraysKt.toList(KotlinJsCompilerType.values()), null, null, null, 0, null, null, 63, null) + ']');
        }

        @Nullable
        public final KotlinJsCompilerType byArgumentOrNull(@NotNull String argument) {
            Intrinsics.checkNotNullParameter(argument, "argument");
            for (KotlinJsCompilerType kotlinJsCompilerType : KotlinJsCompilerType.values()) {
                if (StringsKt.equals(kotlinJsCompilerType.name(), argument, true)) {
                    return kotlinJsCompilerType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }
}
