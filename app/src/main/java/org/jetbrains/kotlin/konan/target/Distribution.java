package org.jetbrains.kotlin.konan.target;

import androidx.paging.AbstractC2394o;
import com.aliexpress.module.share.service.ShareConstants;
import java.io.File;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.library.NativeLibraryConstantsKt;
import org.jetbrains.kotlin.konan.properties.PropertiesKt;
import org.jetbrains.kotlin.konan.target.Distribution;
import org.jetbrains.kotlin.konan.util.DependencyDirectories;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 O2\u00020\u0001:\u0002OPBI\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nB\u000f\b\u0002\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020@0$2\u0006\u0010A\u001a\u00020\u0003J\u000e\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DJ\u000e\u0010E\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DJ\u000e\u0010F\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DJ\u000e\u0010G\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DJ\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020@0$2\u0006\u0010A\u001a\u00020\u0003H\u0002J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020@0$2\u0006\u0010J\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u0003H\u0002J\u000e\u0010K\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DJ\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020@0$2\u0006\u0010A\u001a\u00020\u0003H\u0002J\b\u0010M\u001a\u00020NH\u0002R\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0013\u001a\n \u0014*\u0004\u0018\u00010\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u001a\u0010\u0010*\u0004\b\u0018\u0010\u0019R\u001b\u0010\u0002\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u001c\u0010\u0010*\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0010R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0010R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0010R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b.\u0010/*\u0004\b-\u0010\u0019R\u001f\u00100\u001a\u000601j\u0002`28FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0012\u001a\u0004\b3\u00104R)\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b7\u00108*\u0004\b6\u0010\u0019R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b:\u0010\u0010*\u0004\b9\u0010\u0019R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010;\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0010R\u0011\u0010=\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0010¨\u0006Q"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Distribution;", "Ljava/io/Serializable;", "konanHome", "", "onlyDefaultProfiles", "", "runtimeFileOverride", "propertyOverrides", "", "konanDataDir", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "serialized", "Lorg/jetbrains/kotlin/konan/target/Distribution$Serialized;", "(Lorg/jetbrains/kotlin/konan/target/Distribution$Serialized;)V", "compilerVersion", "getCompilerVersion", "()Ljava/lang/String;", "compilerVersion$delegate", "Lkotlin/Lazy;", "dependenciesDir", "kotlin.jvm.PlatformType", "getDependenciesDir", NativeLibraryConstantsKt.KONAN_DISTRIBUTION_KLIB_DIR, "getKlib", "getKonanDataDir$delegate", "(Lorg/jetbrains/kotlin/konan/target/Distribution;)Ljava/lang/Object;", "getKonanDataDir", "getKonanHome$delegate", "getKonanHome", "konanSubdir", "getKonanSubdir", "kotlinRuntimeForSwiftHome", "getKotlinRuntimeForSwiftHome", "kotlinRuntimeForSwiftModuleMap", "getKotlinRuntimeForSwiftModuleMap", "launcherFiles", "", "getLauncherFiles", "()Ljava/util/List;", "localKonanDir", "Ljava/io/File;", "getLocalKonanDir", "()Ljava/io/File;", "mainPropertyFileName", "getMainPropertyFileName", "getOnlyDefaultProfiles$delegate", "getOnlyDefaultProfiles", "()Z", "properties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "getProperties", "()Ljava/util/Properties;", "properties$delegate", "getPropertyOverrides$delegate", "getPropertyOverrides", "()Ljava/util/Map;", "getRuntimeFileOverride$delegate", "getRuntimeFileOverride", NativeLibraryConstantsKt.KONAN_STDLIB_NAME, "getStdlib", "stdlibDefaultComponent", "getStdlibDefaultComponent", "additionalPropertyFiles", "Lorg/jetbrains/kotlin/konan/file/File;", "genericName", "compilerInterface", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "defaultNatives", "platformDefs", "platformLibs", "preconfiguredPropertyFiles", "propertyFilesFromConfigDir", "configDir", "runtime", "userPropertyFiles", "writeReplace", "", "Companion", "Serialized", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class Distribution implements Serializable {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: compilerVersion$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy compilerVersion;
    private final String dependenciesDir;

    @NotNull
    private final String klib;

    @NotNull
    private final String konanSubdir;

    @NotNull
    private final String kotlinRuntimeForSwiftHome;

    @NotNull
    private final String kotlinRuntimeForSwiftModuleMap;

    @NotNull
    private final List<String> launcherFiles;

    @NotNull
    private final File localKonanDir;

    @NotNull
    private final String mainPropertyFileName;

    /* renamed from: properties$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy properties;

    @NotNull
    private final Serialized serialized;

    @NotNull
    private final String stdlib;

    @NotNull
    private final String stdlibDefaultComponent;

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\b"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Distribution$Companion;", "", "()V", "getBundleVersion", "", "konanHome", "getCompilerVersion", "propertyVersion", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String getBundleVersion(String konanHome) {
            if (!StringsKt.contains$default((CharSequence) konanHome, (CharSequence) ShareConstants.PARAMS_INVALID, false, 2, (Object) null)) {
                return null;
            }
            String strSubstring = konanHome.substring(StringsKt.lastIndexOf$default((CharSequence) konanHome, ShareConstants.PARAMS_INVALID, 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        @Nullable
        public final String getCompilerVersion(@Nullable String propertyVersion, @NotNull String konanHome) {
            Intrinsics.checkNotNullParameter(konanHome, "konanHome");
            return propertyVersion == null ? getBundleVersion(konanHome) : propertyVersion;
        }

        private Companion() {
        }
    }

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\b\u0018\u0000  2\u00020\u0001:\u0001 B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\b\u0010\u001e\u001a\u00020\u001bH\u0002J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Distribution$Serialized;", "Ljava/io/Serializable;", "konanHome", "", "onlyDefaultProfiles", "", "runtimeFileOverride", "propertyOverrides", "", "konanDataDir", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getKonanDataDir", "()Ljava/lang/String;", "getKonanHome", "getOnlyDefaultProfiles", "()Z", "getPropertyOverrides", "()Ljava/util/Map;", "getRuntimeFileOverride", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "readResolve", "toString", "Companion", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final /* data */ class Serialized implements Serializable {
        private static final long serialVersionUID = 0;

        @Nullable
        private final String konanDataDir;

        @NotNull
        private final String konanHome;
        private final boolean onlyDefaultProfiles;

        @Nullable
        private final Map<String, String> propertyOverrides;

        @Nullable
        private final String runtimeFileOverride;

        public Serialized(@NotNull String konanHome, boolean z11, @Nullable String str, @Nullable Map<String, String> map, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(konanHome, "konanHome");
            this.konanHome = konanHome;
            this.onlyDefaultProfiles = z11;
            this.runtimeFileOverride = str;
            this.propertyOverrides = map;
            this.konanDataDir = str2;
        }

        public static /* synthetic */ Serialized copy$default(Serialized serialized, String str, boolean z11, String str2, Map map, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = serialized.konanHome;
            }
            if ((i11 & 2) != 0) {
                z11 = serialized.onlyDefaultProfiles;
            }
            if ((i11 & 4) != 0) {
                str2 = serialized.runtimeFileOverride;
            }
            if ((i11 & 8) != 0) {
                map = serialized.propertyOverrides;
            }
            if ((i11 & 16) != 0) {
                str3 = serialized.konanDataDir;
            }
            String str4 = str3;
            String str5 = str2;
            return serialized.copy(str, z11, str5, map, str4);
        }

        private final Object readResolve() {
            return new Distribution(this, null);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getKonanHome() {
            return this.konanHome;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getOnlyDefaultProfiles() {
            return this.onlyDefaultProfiles;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getRuntimeFileOverride() {
            return this.runtimeFileOverride;
        }

        @Nullable
        public final Map<String, String> component4() {
            return this.propertyOverrides;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getKonanDataDir() {
            return this.konanDataDir;
        }

        @NotNull
        public final Serialized copy(@NotNull String konanHome, boolean onlyDefaultProfiles, @Nullable String runtimeFileOverride, @Nullable Map<String, String> propertyOverrides, @Nullable String konanDataDir) {
            Intrinsics.checkNotNullParameter(konanHome, "konanHome");
            return new Serialized(konanHome, onlyDefaultProfiles, runtimeFileOverride, propertyOverrides, konanDataDir);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Serialized)) {
                return false;
            }
            Serialized serialized = (Serialized) other;
            return Intrinsics.areEqual(this.konanHome, serialized.konanHome) && this.onlyDefaultProfiles == serialized.onlyDefaultProfiles && Intrinsics.areEqual(this.runtimeFileOverride, serialized.runtimeFileOverride) && Intrinsics.areEqual(this.propertyOverrides, serialized.propertyOverrides) && Intrinsics.areEqual(this.konanDataDir, serialized.konanDataDir);
        }

        @Nullable
        public final String getKonanDataDir() {
            return this.konanDataDir;
        }

        @NotNull
        public final String getKonanHome() {
            return this.konanHome;
        }

        public final boolean getOnlyDefaultProfiles() {
            return this.onlyDefaultProfiles;
        }

        @Nullable
        public final Map<String, String> getPropertyOverrides() {
            return this.propertyOverrides;
        }

        @Nullable
        public final String getRuntimeFileOverride() {
            return this.runtimeFileOverride;
        }

        public int hashCode() {
            int iHashCode = ((this.konanHome.hashCode() * 31) + AbstractC2394o.m11299a(this.onlyDefaultProfiles)) * 31;
            String str = this.runtimeFileOverride;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Map<String, String> map = this.propertyOverrides;
            int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            String str2 = this.konanDataDir;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Serialized(konanHome=" + this.konanHome + ", onlyDefaultProfiles=" + this.onlyDefaultProfiles + ", runtimeFileOverride=" + this.runtimeFileOverride + ", propertyOverrides=" + this.propertyOverrides + ", konanDataDir=" + this.konanDataDir + ')';
        }
    }

    public /* synthetic */ Distribution(Serialized serialized, DefaultConstructorMarker defaultConstructorMarker) {
        this(serialized);
    }

    private final String getKonanDataDir() {
        return this.serialized.getKonanDataDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getOnlyDefaultProfiles() {
        return this.serialized.getOnlyDefaultProfiles();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getPropertyOverrides() {
        return this.serialized.getPropertyOverrides();
    }

    private final String getRuntimeFileOverride() {
        return this.serialized.getRuntimeFileOverride();
    }

    private final List<org.jetbrains.kotlin.konan.file.File> preconfiguredPropertyFiles(String genericName) {
        return propertyFilesFromConfigDir(this.konanSubdir, genericName);
    }

    private final List<org.jetbrains.kotlin.konan.file.File> propertyFilesFromConfigDir(String configDir, String genericName) {
        org.jetbrains.kotlin.konan.file.File file = new org.jetbrains.kotlin.konan.file.File(configDir, "platforms/" + genericName);
        return file.isDirectory() ? file.getListFiles() : CollectionsKt.emptyList();
    }

    private final List<org.jetbrains.kotlin.konan.file.File> userPropertyFiles(String genericName) {
        String absolutePath = this.localKonanDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "localKonanDir.absolutePath");
        return propertyFilesFromConfigDir(absolutePath, genericName);
    }

    private final Object writeReplace() {
        return this.serialized;
    }

    @NotNull
    public final List<org.jetbrains.kotlin.konan.file.File> additionalPropertyFiles(@NotNull String genericName) {
        Intrinsics.checkNotNullParameter(genericName, "genericName");
        return CollectionsKt.plus((Collection) preconfiguredPropertyFiles(genericName), (Iterable) userPropertyFiles(genericName));
    }

    @NotNull
    public final String compilerInterface(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        String runtimeFileOverride = getRuntimeFileOverride();
        if (runtimeFileOverride != null) {
            return runtimeFileOverride;
        }
        return defaultNatives(target) + "/compiler_interface.bc";
    }

    @NotNull
    public final String defaultNatives(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return getKonanHome() + "/konan/targets/" + target.getVisibleName() + "/native";
    }

    @Nullable
    public final String getCompilerVersion() {
        return (String) this.compilerVersion.getValue();
    }

    public final String getDependenciesDir() {
        return this.dependenciesDir;
    }

    @NotNull
    public final String getKlib() {
        return this.klib;
    }

    @NotNull
    public final String getKonanHome() {
        return this.serialized.getKonanHome();
    }

    @NotNull
    public final String getKonanSubdir() {
        return this.konanSubdir;
    }

    @NotNull
    public final String getKotlinRuntimeForSwiftHome() {
        return this.kotlinRuntimeForSwiftHome;
    }

    @NotNull
    public final String getKotlinRuntimeForSwiftModuleMap() {
        return this.kotlinRuntimeForSwiftModuleMap;
    }

    @NotNull
    public final List<String> getLauncherFiles() {
        return this.launcherFiles;
    }

    @NotNull
    public final File getLocalKonanDir() {
        return this.localKonanDir;
    }

    @NotNull
    public final String getMainPropertyFileName() {
        return this.mainPropertyFileName;
    }

    @NotNull
    public final Properties getProperties() {
        return (Properties) this.properties.getValue();
    }

    @NotNull
    public final String getStdlib() {
        return this.stdlib;
    }

    @NotNull
    public final String getStdlibDefaultComponent() {
        return this.stdlibDefaultComponent;
    }

    @NotNull
    public final String platformDefs(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return getKonanHome() + "/konan/platformDef/" + target.getVisibleName();
    }

    @NotNull
    public final String platformLibs(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return this.klib + "/platform/" + target.getVisibleName();
    }

    @NotNull
    public final String runtime(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        String runtimeFileOverride = getRuntimeFileOverride();
        if (runtimeFileOverride != null) {
            return runtimeFileOverride;
        }
        return defaultNatives(target) + "/runtime.bc";
    }

    private Distribution(Serialized serialized) {
        this.serialized = serialized;
        DependencyDirectories dependencyDirectories = DependencyDirectories.INSTANCE;
        this.localKonanDir = dependencyDirectories.getLocalKonanDir(getKonanDataDir());
        String str = getKonanHome() + "/konan";
        this.konanSubdir = str;
        this.mainPropertyFileName = str + "/konan.properties";
        this.properties = LazyKt.lazy(new Function0<Properties>() { // from class: org.jetbrains.kotlin.konan.target.Distribution$properties$2
            {
                super(0);
            }

            private static final void invoke$loadPropertiesSafely(Properties properties, org.jetbrains.kotlin.konan.file.File file) {
                if (file.isFile()) {
                    properties.putAll(PropertiesKt.loadProperties(file));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public final Properties invoke() {
                Properties properties = new Properties();
                invoke$loadPropertiesSafely(properties, new org.jetbrains.kotlin.konan.file.File(this.this$0.getMainPropertyFileName()));
                if (this.this$0.getOnlyDefaultProfiles()) {
                    PropertiesKt.keepOnlyDefaultProfiles(properties);
                }
                Map propertyOverrides = this.this$0.getPropertyOverrides();
                if (propertyOverrides != null) {
                    properties.putAll(propertyOverrides);
                }
                return properties;
            }
        });
        this.compilerVersion = LazyKt.lazy(new Function0<String>() { // from class: org.jetbrains.kotlin.konan.target.Distribution$compilerVersion$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Distribution.Companion companion = Distribution.INSTANCE;
                Object obj = this.this$0.getProperties().get("compilerVersion");
                return companion.getCompilerVersion(obj != null ? obj.toString() : null, this.this$0.getKonanHome());
            }
        });
        String str2 = getKonanHome() + "/klib";
        this.klib = str2;
        String str3 = str2 + "/common/stdlib";
        this.stdlib = str3;
        this.stdlibDefaultComponent = str3 + "/default";
        String str4 = getKonanHome() + "/konan/swift_export/kotlin_runtime";
        this.kotlinRuntimeForSwiftHome = str4;
        this.kotlinRuntimeForSwiftModuleMap = str4 + "/module.modulemap";
        this.launcherFiles = CollectionsKt.listOf("launcher.bc");
        this.dependenciesDir = dependencyDirectories.getDependenciesRoot(getKonanDataDir()).getAbsolutePath();
    }

    public /* synthetic */ Distribution(String str, boolean z11, String str2, Map map, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : map, (i11 & 16) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Distribution(@NotNull String konanHome, boolean z11, @Nullable String str, @Nullable Map<String, String> map, @Nullable String str2) {
        this(new Serialized(konanHome, z11, str, map, str2));
        Intrinsics.checkNotNullParameter(konanHome, "konanHome");
    }
}
