package org.jetbrains.kotlin.gradle.plugin;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Internal;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007J\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u000fJ*\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H\u0002J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fH\u0007R(\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048EX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/CompilerPluginConfig;", "", "()V", "optionsByPluginId", "", "", "", "Lorg/jetbrains/kotlin/gradle/plugin/SubpluginOption;", "getOptionsByPluginId", "()Ljava/util/Map;", "addPluginArgument", "", "pluginId", "option", "allOptions", "", "", "computeForSubpluginId", "subpluginId", "subpluginOptions", "getAsTaskInputArgs", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nKotlinGradleSubplugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinGradleSubplugin.kt\norg/jetbrains/kotlin/gradle/plugin/CompilerPluginConfig\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n381#2,7:271\n381#2,7:284\n216#3,2:278\n1485#4:280\n1510#4,3:281\n1513#4,3:291\n1872#4,2:294\n1874#4:297\n1#5:296\n*S KotlinDebug\n*F\n+ 1 KotlinGradleSubplugin.kt\norg/jetbrains/kotlin/gradle/plugin/CompilerPluginConfig\n*L\n135#1:271,7\n154#1:284,7\n144#1:278,2\n154#1:280\n154#1:281,3\n154#1:291,3\n156#1:294,2\n156#1:297\n*E\n"})
/* loaded from: classes6.dex */
public class CompilerPluginConfig {

    @NotNull
    private final Map<String, List<SubpluginOption>> optionsByPluginId = new LinkedHashMap();

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FilesOptionKind.values().length];
            try {
                iArr[FilesOptionKind.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final Map<String, String> computeForSubpluginId(String subpluginId, List<? extends SubpluginOption> subpluginOptions) {
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : subpluginOptions) {
            String key = ((SubpluginOption) obj).getKey();
            Object arrayList = linkedHashMap2.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(key, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int i11 = 0;
            for (Object obj2 : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SubpluginOption subpluginOption = (SubpluginOption) obj2;
                if (list.size() > 1) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('.');
                    sb2.append(i11);
                    string = sb2.toString();
                } else {
                    string = "";
                }
                if (!(subpluginOption instanceof InternalSubpluginOption)) {
                    if (subpluginOption instanceof CompositeSubpluginOption) {
                        linkedHashMap.putAll(computeForSubpluginId(subpluginId + '.' + str + string, ((CompositeSubpluginOption) subpluginOption).getOriginalOptions()));
                    } else if (subpluginOption instanceof FilesSubpluginOption) {
                        if (WhenMappings.$EnumSwitchMapping$0[((FilesSubpluginOption) subpluginOption).getKind().ordinal()] != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Unit unit = Unit.INSTANCE;
                    } else {
                        linkedHashMap.put(subpluginId + '.' + subpluginOption.getKey() + string, subpluginOption.getValue());
                    }
                }
                i11 = i12;
            }
        }
        return linkedHashMap;
    }

    public final void addPluginArgument(@NotNull String pluginId, @NotNull SubpluginOption option) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(option, "option");
        Map<String, List<SubpluginOption>> map = this.optionsByPluginId;
        List<SubpluginOption> arrayList = map.get(pluginId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(pluginId, arrayList);
        }
        arrayList.add(option);
    }

    @NotNull
    public final Map<String, List<SubpluginOption>> allOptions() {
        return this.optionsByPluginId;
    }

    @Input
    @NotNull
    public final Map<String, String> getAsTaskInputArgs() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<SubpluginOption>> entry : this.optionsByPluginId.entrySet()) {
            linkedHashMap.putAll(computeForSubpluginId(entry.getKey(), entry.getValue()));
        }
        return linkedHashMap;
    }

    @Internal
    @NotNull
    public final Map<String, List<SubpluginOption>> getOptionsByPluginId() {
        return this.optionsByPluginId;
    }
}
