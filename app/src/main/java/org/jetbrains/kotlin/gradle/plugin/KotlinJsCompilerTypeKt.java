package org.jetbrains.kotlin.gradle.plugin;

import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0002H\u0007\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m57991d2 = {"lowerName", "", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType;", "getLowerName$annotations", "(Lorg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType;)V", "getLowerName", "(Lorg/jetbrains/kotlin/gradle/plugin/KotlinJsCompilerType;)Ljava/lang/String;", "removeJsCompilerSuffix", "compilerType", "kotlin-gradle-plugin-api_common"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KotlinJsCompilerTypeKt {
    @NotNull
    public static final String getLowerName(@NotNull KotlinJsCompilerType kotlinJsCompilerType) {
        Intrinsics.checkNotNullParameter(kotlinJsCompilerType, "<this>");
        String strName = kotlinJsCompilerType.name();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = strName.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Deprecated(message = "This method is planned to be removed")
    public static /* synthetic */ void getLowerName$annotations(KotlinJsCompilerType kotlinJsCompilerType) {
    }

    @Deprecated(message = "This method is planned to be removed")
    @NotNull
    public static final String removeJsCompilerSuffix(@NotNull String str, @NotNull KotlinJsCompilerType compilerType) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(compilerType, "compilerType");
        String strRemoveSuffix = StringsKt.removeSuffix(str, (CharSequence) getLowerName(compilerType));
        if (!Intrinsics.areEqual(str, strRemoveSuffix)) {
            return strRemoveSuffix;
        }
        String lowerName = getLowerName(compilerType);
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        return StringsKt.removeSuffix(str, (CharSequence) StringsKt.capitalize(lowerName, ENGLISH));
    }
}
