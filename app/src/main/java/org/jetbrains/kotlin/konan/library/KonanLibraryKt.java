package org.jetbrains.kotlin.konan.library;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.properties.PropertiesKt;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u001b\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"KLIB_PROPERTY_INCLUDED_HEADERS", "", "KLIB_PROPERTY_LINKED_OPTS", KonanLibraryKt.KLIB_PROPERTY_INCLUDED_HEADERS, "", "Lorg/jetbrains/kotlin/konan/library/KonanLibrary;", "getIncludedHeaders", "(Lorg/jetbrains/kotlin/konan/library/KonanLibrary;)Ljava/util/List;", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanLibraryKt {

    @NotNull
    public static final String KLIB_PROPERTY_INCLUDED_HEADERS = "includedHeaders";

    @NotNull
    public static final String KLIB_PROPERTY_LINKED_OPTS = "linkerOpts";

    @NotNull
    public static final List<String> getIncludedHeaders(@NotNull KonanLibrary konanLibrary) {
        Intrinsics.checkNotNullParameter(konanLibrary, "<this>");
        return PropertiesKt.propertyList$default(konanLibrary.getManifestProperties(), KLIB_PROPERTY_INCLUDED_HEADERS, null, true, 2, null);
    }
}
