package org.jetbrains.kotlin.konan.util;

import com.taobao.accs.AccsClientConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader;
import org.jetbrains.kotlin.konan.properties.PropertiesKt;
import org.jetbrains.kotlin.konan.util.DependencySource;

@Metadata(m57990d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a0\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018*\u00060\u0006j\u0002`\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0019H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001c\u0010\u0004\u001a\u00020\u0005*\u00060\u0006j\u0002`\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0018\u0010\n\u001a\u00020\u0001*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u001c\u0010\n\u001a\u00020\u0001*\u00060\u0006j\u0002`\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e\"\u001c\u0010\u000f\u001a\u00020\u0010*\u00060\u0006j\u0002`\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u001c\u0010\u0013\u001a\u00020\u0014*\u00060\u0006j\u0002`\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, m57991d2 = {"REMOTE_INTERNAL", "", "REMOTE_PUBLIC", "REMOTE_PUBLIC_SUBDIRECTORY", "airplaneMode", "", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "getAirplaneMode", "(Ljava/util/Properties;)Z", "dependenciesUrl", "Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;", "getDependenciesUrl", "(Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;)Ljava/lang/String;", "(Ljava/util/Properties;)Ljava/lang/String;", "downloadingAttemptIntervalMs", "", "getDownloadingAttemptIntervalMs", "(Ljava/util/Properties;)J", "downloadingAttempts", "", "getDownloadingAttempts", "(Ljava/util/Properties;)I", "findCandidates", "", "", "Lorg/jetbrains/kotlin/konan/util/DependencySource;", "dependencies", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDependencyProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DependencyProcessor.kt\norg/jetbrains/kotlin/konan/util/DependencyProcessorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n1563#2:351\n1634#2,2:352\n1374#2:354\n1460#2,2:355\n1563#2:357\n1634#2,3:358\n1462#2,3:361\n1636#2:364\n*S KotlinDebug\n*F\n+ 1 DependencyProcessor.kt\norg/jetbrains/kotlin/konan/util/DependencyProcessorKt\n*L\n48#1:351\n48#1:352,2\n49#1:354\n49#1:355,2\n54#1:357\n54#1:358,3\n49#1:361,3\n48#1:364\n*E\n"})
/* loaded from: classes6.dex */
public final class DependencyProcessorKt {

    @NotNull
    private static final String REMOTE_INTERNAL = "remote:internal";

    @NotNull
    private static final String REMOTE_PUBLIC = "remote:public";

    @NotNull
    private static final String REMOTE_PUBLIC_SUBDIRECTORY = "remote:public:";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, List<DependencySource>> findCandidates(Properties properties, List<String> list) {
        List listListOf;
        DependencySource local;
        DependencySource dependencySource;
        List<String> listPropertyList$default = PropertiesKt.propertyList$default(properties, "dependencyProfiles", null, false, 6, null);
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (String str : list2) {
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : listPropertyList$default) {
                List listPropertyList$default2 = PropertiesKt.propertyList$default(properties, str + '.' + str2, null, false, 6, null);
                if (Intrinsics.areEqual(str2, AccsClientConfig.DEFAULT_CONFIGTAG) && listPropertyList$default2.isEmpty()) {
                    listListOf = CollectionsKt.listOf(new DependencySource.Remote.Public(null, 1, null));
                } else {
                    List<String> list3 = listPropertyList$default2;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (String str3 : list3) {
                        if (Intrinsics.areEqual(str3, REMOTE_PUBLIC)) {
                            dependencySource = new DependencySource.Remote.Public(null, 1, null);
                        } else {
                            if (StringsKt.startsWith$default(str3, REMOTE_PUBLIC_SUBDIRECTORY, false, 2, (Object) null)) {
                                local = new DependencySource.Remote.Public(StringsKt.removePrefix(str3, (CharSequence) REMOTE_PUBLIC_SUBDIRECTORY));
                            } else if (Intrinsics.areEqual(str3, REMOTE_INTERNAL)) {
                                dependencySource = DependencySource.Remote.Internal.INSTANCE;
                            } else {
                                local = new DependencySource.Local(new File(str3));
                            }
                            dependencySource = local;
                        }
                        arrayList3.add(dependencySource);
                    }
                    listListOf = arrayList3;
                }
                CollectionsKt.addAll(arrayList2, listListOf);
            }
            arrayList.add(TuplesKt.m57998to(str, arrayList2));
        }
        return MapsKt.toMap(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getAirplaneMode(Properties properties) {
        String property = properties.getProperty("airplaneMode");
        if (property != null) {
            return Boolean.parseBoolean(property);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDependenciesUrl(Properties properties) {
        String property = properties.getProperty("dependenciesUrl");
        if (property != null) {
            return property;
        }
        throw new IllegalStateException("No such property in konan.properties: dependenciesUrl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getDownloadingAttemptIntervalMs(Properties properties) {
        String property = properties.getProperty("downloadingAttemptPauseMs");
        return property != null ? Long.parseLong(property) : DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getDownloadingAttempts(Properties properties) {
        String property = properties.getProperty("downloadingAttempts");
        if (property != null) {
            return Integer.parseInt(property);
        }
        return 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDependenciesUrl(KonanPropertiesLoader konanPropertiesLoader) {
        return getDependenciesUrl(konanPropertiesLoader.getProperties());
    }
}
