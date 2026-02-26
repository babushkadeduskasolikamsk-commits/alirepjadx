package org.jetbrains.kotlin.buildtools.api.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m57991d2 = {"KotlinCompilerVersion", "Lorg/jetbrains/kotlin/buildtools/api/internal/KotlinCompilerVersion;", "kotlinVersionString", "", "kotlin-build-tools-api"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KotlinCompilerVersionKt {
    @NotNull
    public static final KotlinCompilerVersion KotlinCompilerVersion(@NotNull String kotlinVersionString) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(kotlinVersionString, "kotlinVersionString");
        int iIntValue = 0;
        String str = (String) StringsKt.split$default((CharSequence) kotlinVersionString, new String[]{"-"}, false, 2, 2, (Object) null).get(0);
        String str2 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) kotlinVersionString, new String[]{"-"}, false, 2, 2, (Object) null), 1);
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default.get(0));
        String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
        Integer intOrNull3 = str3 != null ? StringsKt.toIntOrNull(str3) : null;
        if (intOrNull2 == null || intOrNull3 == null) {
            throw new IllegalArgumentException("Invalid Kotlin version: " + kotlinVersionString + " (Failed parsing major/minor version)");
        }
        int iIntValue2 = intOrNull2.intValue();
        int iIntValue3 = intOrNull3.intValue();
        String str4 = (String) CollectionsKt.getOrNull(listSplit$default, 2);
        if (str4 != null && (intOrNull = StringsKt.toIntOrNull(str4)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return new KotlinCompilerVersion(iIntValue2, iIntValue3, iIntValue, str2);
    }
}
