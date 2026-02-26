package org.jetbrains.kotlin.konan.target;

import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.konan.target.SubTargetProvider;

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\b\u0016\u0018\u0000 )2\u00020\u0001:\u0001)B\u001b\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tB\u0005¢\u0006\u0002\u0010\nJ\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\rJ\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001cJ\u000e\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001cJ\u0012\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001cJ\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0(R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u0012R\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016¨\u0006*"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/HostManager;", "", "subTargetProvider", "Lorg/jetbrains/kotlin/konan/target/SubTargetProvider;", "experimental", "", "(Lorg/jetbrains/kotlin/konan/target/SubTargetProvider;Z)V", "distribution", "Lorg/jetbrains/kotlin/konan/target/Distribution;", "(Lorg/jetbrains/kotlin/konan/target/Distribution;Z)V", "()V", "appleTargets", "", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "commonTargets", "enabled", "", "getEnabled", "()Ljava/util/List;", "enabledByHost", "", "getEnabledByHost", "()Ljava/util/Map;", "targetValues", "getTargetValues", "targetValues$delegate", "Lkotlin/Lazy;", "targets", "", "getTargets", "isEnabled", "target", "known", "name", "targetByName", "targetManager", "Lorg/jetbrains/kotlin/konan/target/TargetManager;", "userRequest", "toKonanTargets", "names", "", "Companion", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nHostManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HostManager.kt\norg/jetbrains/kotlin/konan/target/HostManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n1208#2,2:211\n1236#2,4:213\n1563#2:217\n1634#2,3:218\n*S KotlinDebug\n*F\n+ 1 HostManager.kt\norg/jetbrains/kotlin/konan/target/HostManager\n*L\n31#1:211,2\n31#1:213,4\n34#1:217\n34#1:218,3\n*E\n"})
/* loaded from: classes6.dex */
public class HostManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final List<String> defaultJvmArgs;

    @NotNull
    private static final KonanTarget host;
    private static final boolean hostIsLinux;
    private static final boolean hostIsMac;
    private static final boolean hostIsMingw;

    @NotNull
    private static final Map<Pair<String, String>, KonanTarget> hostMapping;

    @NotNull
    private static final List<String> regularJvmArgs;

    @NotNull
    private static final Map<String, String> targetAliasResolutions;

    @NotNull
    private static final Lazy<Map<String, List<String>>> targetAliases$delegate;

    @NotNull
    private final Set<KonanTarget> appleTargets;

    @NotNull
    private final Set<KonanTarget> commonTargets;

    @NotNull
    private final Map<KonanTarget, Set<KonanTarget>> enabledByHost;

    /* renamed from: targetValues$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy targetValues;

    @NotNull
    private final Map<String, KonanTarget> targets;

    @Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010(\u001a\u00020\u0005J\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0006\u0010*\u001a\u00020\u0005J\b\u0010+\u001a\u00020\u0005H\u0007J\b\u0010,\u001a\u00020\u0005H\u0007J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010.\u001a\u00020\u0005J\b\u0010/\u001a\u00020\u0005H\u0007J\u000e\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005J\b\u00102\u001a\u00020\u0005H\u0007R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR&\u0010\u0014\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0016\u0012\u0004\u0012\u00020\t0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"¨\u00063"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/HostManager$Companion;", "", "()V", "defaultJvmArgs", "", "", "getDefaultJvmArgs", "()Ljava/util/List;", Constants.KEY_HOST, "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getHost", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "hostIsLinux", "", "getHostIsLinux", "()Z", "hostIsMac", "getHostIsMac", "hostIsMingw", "getHostIsMingw", "hostMapping", "", "Lkotlin/Pair;", "hostName", "getHostName$annotations", "getHostName", "()Ljava/lang/String;", "jniHostPlatformIncludeDir", "getJniHostPlatformIncludeDir", "regularJvmArgs", "getRegularJvmArgs", "targetAliasResolutions", "targetAliases", "getTargetAliases", "()Ljava/util/Map;", "targetAliases$delegate", "Lkotlin/Lazy;", "determineHost", Constants.KEY_OS_VERSION, "arch", "hostArch", "hostArchOrNull", "hostOs", "host_arch", "host_os", "listAliases", "target", "platformName", "resolveAlias", "request", "simpleOsName", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nHostManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HostManager.kt\norg/jetbrains/kotlin/konan/target/HostManager$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n295#2,2:211\n*S KotlinDebug\n*F\n+ 1 HostManager.kt\norg/jetbrains/kotlin/konan/target/HostManager$Companion\n*L\n163#1:211,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final KonanTarget determineHost(String os2, String arch) throws TargetSupportException {
            Object next;
            KonanTarget konanTarget = (KonanTarget) HostManager.hostMapping.get(TuplesKt.m57998to(os2, arch));
            if (konanTarget != null) {
                return konanTarget;
            }
            Iterator it = HostManager.hostMapping.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((Pair) ((Map.Entry) next).getKey()).getFirst(), os2)) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                return (KonanTarget) entry.getValue();
            }
            throw new TargetSupportException("Unknown host target: " + os2 + ' ' + arch, null, 2, null);
        }

        @JvmStatic
        public static /* synthetic */ void getHostName$annotations() {
        }

        private final Map<String, List<String>> getTargetAliases() {
            return (Map) HostManager.targetAliases$delegate.getValue();
        }

        @NotNull
        public final List<String> getDefaultJvmArgs() {
            return HostManager.defaultJvmArgs;
        }

        @NotNull
        public final KonanTarget getHost() {
            return HostManager.host;
        }

        public final boolean getHostIsLinux() {
            return HostManager.hostIsLinux;
        }

        public final boolean getHostIsMac() {
            return HostManager.hostIsMac;
        }

        public final boolean getHostIsMingw() {
            return HostManager.hostIsMingw;
        }

        @NotNull
        public final String getHostName() {
            return getHost().getName();
        }

        @NotNull
        public final String getJniHostPlatformIncludeDir() throws TargetSupportException {
            KonanTarget host = getHost();
            if (Intrinsics.areEqual(host, KonanTarget.MACOS_X64.INSTANCE) ? true : Intrinsics.areEqual(host, KonanTarget.MACOS_ARM64.INSTANCE)) {
                return "darwin";
            }
            if (Intrinsics.areEqual(host, KonanTarget.LINUX_X64.INSTANCE)) {
                return "linux";
            }
            if (Intrinsics.areEqual(host, KonanTarget.MINGW_X64.INSTANCE)) {
                return "win32";
            }
            throw new TargetSupportException("Unknown host: " + getHost() + '.', null, 2, null);
        }

        @NotNull
        public final List<String> getRegularJvmArgs() {
            return HostManager.regularJvmArgs;
        }

        @NotNull
        public final String hostArch() throws TargetSupportException {
            String strHostArchOrNull = hostArchOrNull();
            if (strHostArchOrNull != null) {
                return strHostArchOrNull;
            }
            throw new TargetSupportException("Unknown hardware platform: " + System.getProperty("os.arch"), null, 2, null);
        }

        @Nullable
        public final String hostArchOrNull() {
            String property = System.getProperty("os.arch");
            if (property == null) {
                return null;
            }
            switch (property.hashCode()) {
                case -1221096139:
                    if (property.equals("aarch64")) {
                        return "aarch64";
                    }
                    return null;
                case -806050265:
                    if (property.equals("x86_64")) {
                        return "x86_64";
                    }
                    return null;
                case 92926582:
                    if (property.equals("amd64")) {
                        return "x86_64";
                    }
                    return null;
                case 93084186:
                    if (property.equals("arm64")) {
                        return "aarch64";
                    }
                    return null;
                default:
                    return null;
            }
        }

        @NotNull
        public final String hostOs() throws TargetSupportException {
            String javaOsName = System.getProperty("os.name");
            if (Intrinsics.areEqual(javaOsName, "Mac OS X")) {
                return "osx";
            }
            if (Intrinsics.areEqual(javaOsName, "Linux")) {
                return "linux";
            }
            Intrinsics.checkNotNullExpressionValue(javaOsName, "javaOsName");
            if (StringsKt.startsWith$default(javaOsName, "Windows", false, 2, (Object) null)) {
                return "windows";
            }
            throw new TargetSupportException("Unknown operating system: " + javaOsName, null, 2, null);
        }

        @Deprecated(message = "Use `hostArch` instead", replaceWith = @ReplaceWith(expression = "HostManager.hostArch()", imports = {}))
        @NotNull
        public final String host_arch() {
            return hostArch();
        }

        @Deprecated(message = "Use `hostOs` instead", replaceWith = @ReplaceWith(expression = "HostManager.hostOs()", imports = {}))
        @NotNull
        public final String host_os() {
            return hostOs();
        }

        @NotNull
        public final List<String> listAliases(@NotNull String target) {
            Intrinsics.checkNotNullParameter(target, "target");
            List<String> list = getTargetAliases().get(target);
            return list == null ? CollectionsKt.emptyList() : list;
        }

        @JvmStatic
        @NotNull
        public final String platformName() throws TargetSupportException {
            String strHostOs = hostOs();
            String strHostArch = hostArch();
            if (Intrinsics.areEqual(strHostOs, "osx")) {
                return "macos-" + strHostArch;
            }
            return strHostOs + '-' + strHostArch;
        }

        @NotNull
        public final String resolveAlias(@NotNull String request) {
            Intrinsics.checkNotNullParameter(request, "request");
            String str = (String) HostManager.targetAliasResolutions.get(request);
            return str == null ? request : str;
        }

        @JvmStatic
        @NotNull
        public final String simpleOsName() throws TargetSupportException {
            String strHostOs = hostOs();
            return Intrinsics.areEqual(strHostOs, "osx") ? "macos" : strHostOs;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        hostMapping = MapsKt.mapOf(TuplesKt.m57998to(new Pair("osx", "x86_64"), KonanTarget.MACOS_X64.INSTANCE), TuplesKt.m57998to(new Pair("osx", "aarch64"), KonanTarget.MACOS_ARM64.INSTANCE), TuplesKt.m57998to(new Pair("linux", "x86_64"), KonanTarget.LINUX_X64.INSTANCE), TuplesKt.m57998to(new Pair("windows", "x86_64"), KonanTarget.MINGW_X64.INSTANCE));
        KonanTarget konanTargetDetermineHost = companion.determineHost(companion.hostOs(), companion.hostArchOrNull());
        host = konanTargetDetermineHost;
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"-XX:TieredStopAtLevel=1", "-ea", "-Dfile.encoding=UTF-8"});
        defaultJvmArgs = listListOf;
        regularJvmArgs = CollectionsKt.plus((Collection<? extends String>) listListOf, "-Xmx3G");
        hostIsMac = konanTargetDetermineHost.getFamily() == Family.OSX;
        hostIsLinux = konanTargetDetermineHost.getFamily() == Family.LINUX;
        hostIsMingw = konanTargetDetermineHost.getFamily() == Family.MINGW;
        targetAliasResolutions = MapsKt.mapOf(TuplesKt.m57998to("linux", "linux_x64"), TuplesKt.m57998to("macbook", "macos_x64"), TuplesKt.m57998to("macos", "macos_x64"), TuplesKt.m57998to("imac", "macos_x64"), TuplesKt.m57998to("raspberrypi", "linux_arm32_hfp"), TuplesKt.m57998to("iphone32", "ios_arm32"), TuplesKt.m57998to("iphone", "ios_arm64"), TuplesKt.m57998to("ipad", "ios_arm64"), TuplesKt.m57998to("ios", "ios_arm64"), TuplesKt.m57998to("iphone_sim", "ios_x64"), TuplesKt.m57998to("mingw", "mingw_x64"));
        targetAliases$delegate = LazyKt.lazy(new Function0<Map<String, List<String>>>() { // from class: org.jetbrains.kotlin.konan.target.HostManager$Companion$targetAliases$2
            @Override // kotlin.jvm.functions.Function0
            public final Map<String, List<String>> invoke() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : HostManager.targetAliasResolutions.entrySet()) {
                    Object value = entry.getValue();
                    Object arrayList = linkedHashMap.get(value);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(value, arrayList);
                    }
                    ((List) arrayList).add(entry.getKey());
                }
                return linkedHashMap;
            }
        });
    }

    public HostManager() {
        this.targetValues = LazyKt.lazy(new Function0<List<? extends KonanTarget>>() { // from class: org.jetbrains.kotlin.konan.target.HostManager$targetValues$2
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends KonanTarget> invoke() {
                return CollectionsKt.toList(KonanTarget.INSTANCE.getPredefinedTargets().values());
            }
        });
        List<KonanTarget> targetValues = getTargetValues();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(targetValues, 10)), 16));
        for (Object obj : targetValues) {
            linkedHashMap.put(((KonanTarget) obj).getVisibleName(), obj);
        }
        this.targets = linkedHashMap;
        KonanTarget.LINUX_X64 linux_x64 = KonanTarget.LINUX_X64.INSTANCE;
        KonanTarget.MINGW_X64 mingw_x64 = KonanTarget.MINGW_X64.INSTANCE;
        Set<KonanTarget> of2 = SetsKt.setOf((Object[]) new KonanTarget[]{linux_x64, KonanTarget.LINUX_ARM32_HFP.INSTANCE, KonanTarget.LINUX_ARM64.INSTANCE, mingw_x64, KonanTarget.ANDROID_X86.INSTANCE, KonanTarget.ANDROID_X64.INSTANCE, KonanTarget.ANDROID_ARM32.INSTANCE, KonanTarget.ANDROID_ARM64.INSTANCE});
        this.commonTargets = of2;
        KonanTarget.MACOS_X64 macos_x64 = KonanTarget.MACOS_X64.INSTANCE;
        KonanTarget.MACOS_ARM64 macos_arm64 = KonanTarget.MACOS_ARM64.INSTANCE;
        Set<KonanTarget> of3 = SetsKt.setOf((Object[]) new KonanTarget[]{macos_x64, macos_arm64, KonanTarget.IOS_ARM64.INSTANCE, KonanTarget.IOS_X64.INSTANCE, KonanTarget.IOS_SIMULATOR_ARM64.INSTANCE, KonanTarget.WATCHOS_ARM32.INSTANCE, KonanTarget.WATCHOS_ARM64.INSTANCE, KonanTarget.WATCHOS_X64.INSTANCE, KonanTarget.WATCHOS_SIMULATOR_ARM64.INSTANCE, KonanTarget.WATCHOS_DEVICE_ARM64.INSTANCE, KonanTarget.TVOS_ARM64.INSTANCE, KonanTarget.TVOS_X64.INSTANCE, KonanTarget.TVOS_SIMULATOR_ARM64.INSTANCE});
        this.appleTargets = of3;
        this.enabledByHost = MapsKt.mapOf(TuplesKt.m57998to(linux_x64, of2), TuplesKt.m57998to(mingw_x64, of2), TuplesKt.m57998to(macos_x64, SetsKt.plus((Set) of2, (Iterable) of3)), TuplesKt.m57998to(macos_arm64, SetsKt.plus((Set) of2, (Iterable) of3)));
    }

    @NotNull
    public static final String getHostName() {
        return INSTANCE.getHostName();
    }

    @JvmStatic
    @NotNull
    public static final String platformName() {
        return INSTANCE.platformName();
    }

    @JvmStatic
    @NotNull
    public static final String simpleOsName() {
        return INSTANCE.simpleOsName();
    }

    public static /* synthetic */ TargetManager targetManager$default(HostManager hostManager, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: targetManager");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        return hostManager.targetManager(str);
    }

    @NotNull
    public final List<KonanTarget> getEnabled() throws TargetSupportException {
        List<KonanTarget> list;
        Map<KonanTarget, Set<KonanTarget>> map = this.enabledByHost;
        KonanTarget konanTarget = host;
        Set<KonanTarget> set = map.get(konanTarget);
        if (set != null && (list = CollectionsKt.toList(set)) != null) {
            return list;
        }
        throw new TargetSupportException("Unknown host platform: " + konanTarget, null, 2, null);
    }

    @NotNull
    public final Map<KonanTarget, Set<KonanTarget>> getEnabledByHost() {
        return this.enabledByHost;
    }

    @NotNull
    public final List<KonanTarget> getTargetValues() {
        return (List) this.targetValues.getValue();
    }

    @NotNull
    public final Map<String, KonanTarget> getTargets() {
        return this.targets;
    }

    public final boolean isEnabled(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return getEnabled().contains(target);
    }

    @NotNull
    public final String known(@NotNull String name) throws TargetSupportException {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.targets.get(name) != null) {
            return name;
        }
        throw new TargetSupportException("Unknown target: " + name + ". Use -list_targets to see the list of available targets", null, 2, null);
    }

    @NotNull
    public final KonanTarget targetByName(@NotNull String name) throws TargetSupportException {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, Constants.KEY_HOST)) {
            return host;
        }
        KonanTarget konanTarget = this.targets.get(INSTANCE.resolveAlias(name));
        if (konanTarget != null) {
            return konanTarget;
        }
        throw new TargetSupportException("Unknown target name: " + name, null, 2, null);
    }

    @NotNull
    public final TargetManager targetManager(@Nullable String userRequest) {
        return new TargetManagerImpl(userRequest, this);
    }

    @NotNull
    public final List<KonanTarget> toKonanTargets(@NotNull Iterable<String> names) {
        Intrinsics.checkNotNullParameter(names, "names");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(names, 10));
        for (String str : names) {
            arrayList.add(Intrinsics.areEqual(str, Constants.KEY_HOST) ? host : (KonanTarget) MapsKt.getValue(this.targets, known(INSTANCE.resolveAlias(str))));
        }
        return arrayList;
    }

    public /* synthetic */ HostManager(SubTargetProvider subTargetProvider, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? SubTargetProvider.NoSubTargets.INSTANCE : subTargetProvider, (i11 & 2) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Kept for binary compatibility of Gradle plugins")
    public /* synthetic */ HostManager(SubTargetProvider subTargetProvider, boolean z11) {
        this();
        Intrinsics.checkNotNullParameter(subTargetProvider, "subTargetProvider");
    }

    public /* synthetic */ HostManager(Distribution distribution, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(distribution, (i11 & 2) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Kept for binary compatibility of Gradle plugins")
    public /* synthetic */ HostManager(Distribution distribution, boolean z11) {
        this();
        Intrinsics.checkNotNullParameter(distribution, "distribution");
    }
}
