package org.jetbrains.kotlin.buildtools.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u001a\b\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007\u001a\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m57991d2 = {"MINIMAL_SUPPORTED_JDK_VERSION", "", "getJavaMajorVersion", "getJdkClassesClassLoader", "Ljava/lang/ClassLoader;", "isLegacyJavaVersion", "", "versionParts", "", "", "kotlin-build-tools-jdk-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class ClassLoaderUtilsKt {
    private static final int MINIMAL_SUPPORTED_JDK_VERSION = 8;

    private static final int getJavaMajorVersion() {
        try {
            String property = System.getProperty("java.version");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(\"java.version\")");
            List listSplit$default = StringsKt.split$default((CharSequence) property, new String[]{"."}, false, 0, 6, (Object) null);
            return isLegacyJavaVersion(listSplit$default) ? Integer.parseInt((String) listSplit$default.get(1)) : Integer.parseInt((String) listSplit$default.get(0));
        } catch (Exception unused) {
            return 8;
        }
    }

    @KotlinBuildToolsInternalJdkUtils
    @Nullable
    public static final ClassLoader getJdkClassesClassLoader() {
        if (getJavaMajorVersion() > 8) {
            return ClassLoader.getPlatformClassLoader();
        }
        return null;
    }

    private static final boolean isLegacyJavaVersion(List<String> list) {
        return Intrinsics.areEqual("1", list.get(0)) && list.size() > 1;
    }
}
