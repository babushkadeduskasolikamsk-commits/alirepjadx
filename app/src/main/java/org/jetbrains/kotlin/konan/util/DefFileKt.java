package org.jetbrains.kotlin.konan.util;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p369io.FilesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.util.UtilKt;

@Metadata(m57990d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a>\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\fH\u0002\u001a\f\u0010\r\u001a\u00020\b*\u00020\bH\u0002\u001a\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0002¨\u0006\u0010"}, m57991d2 = {"DefFile", "Lorg/jetbrains/kotlin/konan/util/DefFile;", "file", "Ljava/io/File;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "parseDefFile", "Lkotlin/Triple;", "Ljava/util/Properties;", "", "", "substitutions", "", AgooConstants.MESSAGE_DUPLICATE, "getSpaceSeparated", "name", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDefFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefFile.kt\norg/jetbrains/kotlin/konan/util/DefFileKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1#2:201\n1573#3:202\n1604#3,4:203\n*S KotlinDebug\n*F\n+ 1 DefFile.kt\norg/jetbrains/kotlin/konan/util/DefFileKt\n*L\n178#1:202\n178#1:203,4\n*E\n"})
/* loaded from: classes6.dex */
public final class DefFileKt {
    @NotNull
    public static final DefFile DefFile(@Nullable File file, @NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return new DefFile(file, SubstitutionKt.defaultTargetSubstitutions(target));
    }

    private static final Properties duplicate(Properties properties) {
        Properties properties2 = new Properties();
        properties2.putAll(properties);
        return properties2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> getSpaceSeparated(Properties properties, String str) {
        List<String> spaceSeparatedArgs;
        String property = properties.getProperty(str);
        return (property == null || (spaceSeparatedArgs = UtilKt.parseSpaceSeparatedArgs(property)) == null) ? CollectionsKt.emptyList() : spaceSeparatedArgs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Triple<Properties, Properties, List<String>> parseDefFile(File file, Map<String, String> map) throws IOException {
        List listEmptyList;
        Properties properties = new Properties();
        if (file == null) {
            return new Triple<>(properties, new Properties(), CollectionsKt.emptyList());
        }
        List lines$default = FilesKt.readLines$default(file, null, 1, null);
        int iIndexOf = lines$default.indexOf("---");
        int i11 = 0;
        if (iIndexOf != -1) {
            List listSubList = lines$default.subList(0, iIndexOf);
            listEmptyList = lines$default.subList(iIndexOf + 1, lines$default.size());
            lines$default = listSubList;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        String strLineSeparator = System.lineSeparator();
        Intrinsics.checkNotNullExpressionValue(strLineSeparator, "lineSeparator()");
        List listSplit$default = StringsKt.split$default((CharSequence) CollectionsKt.joinToString$default(lines$default, strLineSeparator, null, null, 0, null, null, 62, null), new char[]{Typography.quote}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        for (Object obj : listSplit$default) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String strReplace = (String) obj;
            if (i11 % 2 != 0) {
                strReplace = new Regex("\\\\(?=.)").replace(strReplace, Regex.INSTANCE.escapeReplacement("\\\\"));
            }
            arrayList.add(strReplace);
            i11 = i12;
        }
        properties.load(new StringReader(CollectionsKt.joinToString$default(arrayList, "\"", null, null, 0, null, null, 62, null)));
        Properties propertiesDuplicate = duplicate(properties);
        SubstitutionKt.substitute(properties, map);
        return new Triple<>(properties, propertiesDuplicate, listEmptyList);
    }
}
