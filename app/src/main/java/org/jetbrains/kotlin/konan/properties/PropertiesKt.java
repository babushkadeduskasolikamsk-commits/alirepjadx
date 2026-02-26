package org.jetbrains.kotlin.konan.properties;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.accs.AccsClientConfig;
import java.io.BufferedReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.util.UtilKt;
import p238g3.AbstractC14711b;

@Metadata(m57990d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\t\u001a\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\"\u0010\u0005\u001a\u00020\u0006*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u001a\u000e\u0010\t\u001a\u00020\n*\u00060\u0001j\u0002`\u0002\u001a\u000e\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u000b\u001a2\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u001a$\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u001aB\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\r*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012\u001a4\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012\u001a.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\r*\u00020\u00042\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u00022\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0002\u001a\u0016\u0010\u0016\u001a\u00020\n*\u00020\u000b2\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u0002\u001a\u0016\u0010\u0017\u001a\u00020\n*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0018\u001a\u00020\u000b\u001a\u0014\u0010\b\u001a\u00020\u0004*\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004*\n\u0010\u001a\"\u00020\u00012\u00020\u0001¨\u0006\u001b"}, m57991d2 = {"loadProperties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "path", "", "hasProperty", "", ExperimentGroupDO.COLUMN_KEY, "suffix", "keepOnlyDefaultProfiles", "", "Lorg/jetbrains/kotlin/konan/file/File;", "propertyList", "", "escapeInQuotes", "propertyString", "resolvablePropertyList", "visitedProperties", "", "resolvablePropertyString", "resolveValue", "properties", "saveProperties", "saveToFile", "file", "suf", "Properties", "kotlin-util-io"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Properties.kt\norg/jetbrains/kotlin/konan/properties/PropertiesKt\n+ 2 File.kt\norg/jetbrains/kotlin/konan/file/FileKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 5 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,153:1\n212#2,13:154\n212#2,13:170\n827#3:167\n855#3,2:168\n1374#3:206\n1460#3,5:207\n1374#3:212\n1460#3,5:213\n1563#3:218\n1634#3,2:219\n1636#3:225\n108#4:183\n80#4,22:184\n389#5,4:221\n*S KotlinDebug\n*F\n+ 1 Properties.kt\norg/jetbrains/kotlin/konan/properties/PropertiesKt\n*L\n18#1:154,13\n44#1:170,13\n41#1:167\n41#1:168,2\n93#1:206\n93#1:207,5\n107#1:212\n107#1:213,5\n141#1:218\n141#1:219,2\n141#1:225\n59#1:183\n59#1:184,22\n144#1:221,4\n*E\n"})
/* loaded from: classes6.dex */
public final class PropertiesKt {
    public static final boolean hasProperty(@NotNull Properties properties, @NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return properties.getProperty(suffix(key, str)) != null;
    }

    public static /* synthetic */ boolean hasProperty$default(Properties properties, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return hasProperty(properties, str, str2);
    }

    public static final void keepOnlyDefaultProfiles(@NotNull Properties properties) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        String property = properties.getProperty("dependencyProfiles");
        if (Intrinsics.areEqual(property, "default alt")) {
            properties.setProperty("dependencyProfiles", AccsClientConfig.DEFAULT_CONFIGTAG);
            return;
        }
        throw new IllegalStateException(("unexpected dependencyProfiles value: expected 'default alt', got '" + property + '\'').toString());
    }

    @NotNull
    public static final Properties loadProperties(@NotNull File file) throws Exception {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Properties properties = new Properties();
        BufferedReader bufferedReader = file.bufferedReader();
        boolean z11 = false;
        try {
            try {
                properties.load(bufferedReader);
                Unit unit = Unit.INSTANCE;
                if (bufferedReader != null) {
                    AbstractC14711b.m51823a(bufferedReader);
                }
                return properties;
            } catch (Exception e11) {
                z11 = true;
                if (bufferedReader != null) {
                    try {
                        AbstractC14711b.m51823a(bufferedReader);
                    } catch (Exception unused) {
                    }
                }
                throw e11;
            }
        } catch (Throwable th2) {
            if (!z11 && bufferedReader != null) {
                AbstractC14711b.m51823a(bufferedReader);
            }
            throw th2;
        }
    }

    @NotNull
    public static final List<String> propertyList(@NotNull Properties properties, @NotNull String key, @Nullable String str, boolean z11) {
        String string;
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String property = properties.getProperty(suffix(key, str));
        if (property == null) {
            property = properties.getProperty(key);
        }
        if (property != null) {
            int length = property.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length) {
                boolean zIsWhitespace = CharsKt.isWhitespace(property.charAt(!z12 ? i11 : length));
                if (z12) {
                    if (!zIsWhitespace) {
                        break;
                    }
                    length--;
                } else if (zIsWhitespace) {
                    i11++;
                } else {
                    z12 = true;
                }
            }
            string = property.subSequence(i11, length + 1).toString();
        } else {
            string = null;
        }
        return (string == null || string.length() == 0) ? CollectionsKt.emptyList() : z11 ? UtilKt.parseSpaceSeparatedArgs(string) : new Regex("\\s+").split(string, 0);
    }

    public static /* synthetic */ List propertyList$default(Properties properties, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return propertyList(properties, str, str2, z11);
    }

    @Nullable
    public static final String propertyString(@NotNull Properties properties, @NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String property = properties.getProperty(suffix(key, str));
        return property == null ? properties.getProperty(key) : property;
    }

    public static /* synthetic */ String propertyString$default(Properties properties, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return propertyString(properties, str, str2);
    }

    @NotNull
    public static final List<String> resolvablePropertyList(@NotNull Properties properties, @NotNull String key, @Nullable String str, boolean z11, @NotNull Set<String> visitedProperties) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(visitedProperties, "visitedProperties");
        List<String> listPropertyList = propertyList(properties, key, str, z11);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listPropertyList.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, resolveValue((String) it.next(), properties, CollectionsKt.toMutableSet(visitedProperties)));
        }
        return arrayList;
    }

    public static /* synthetic */ List resolvablePropertyList$default(Properties properties, String str, String str2, boolean z11, Set set, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            set = new LinkedHashSet();
        }
        return resolvablePropertyList(properties, str, str2, z11, set);
    }

    @Nullable
    public static final String resolvablePropertyString(@NotNull Properties properties, @NotNull String key, @Nullable String str, @NotNull Set<String> visitedProperties) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(visitedProperties, "visitedProperties");
        String strPropertyString = propertyString(properties, key, str);
        if (strPropertyString == null || (listSplit$default = StringsKt.split$default((CharSequence) strPropertyString, new char[]{' '}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, resolveValue((String) it.next(), properties, visitedProperties));
        }
        return CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ String resolvablePropertyString$default(Properties properties, String str, String str2, Set set, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            set = new LinkedHashSet();
        }
        return resolvablePropertyString(properties, str, str2, set);
    }

    private static final List<String> resolveValue(String str, Properties properties, Set<String> set) {
        String string;
        String strSubstring;
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "$", false, 2, (Object) null)) {
            return CollectionsKt.listOf(str);
        }
        String strSubstringBefore = StringsKt.substringBefore(str, Typography.dollar, "");
        String strSubstringAfter$default = StringsKt.substringAfter$default(str, Typography.dollar, (String) null, 2, (Object) null);
        String strSubstringBefore$default = StringsKt.substringBefore$default(strSubstringAfter$default, '/', (String) null, 2, (Object) null);
        String strSubstringAfter = StringsKt.substringAfter(strSubstringAfter$default, '/', "");
        if (!set.add(strSubstringBefore$default)) {
            throw new IllegalStateException(("Circular dependency: " + CollectionsKt.joinToString$default(set, null, null, null, 0, null, null, 63, null)).toString());
        }
        List<String> listResolvablePropertyList$default = resolvablePropertyList$default(properties, strSubstringBefore$default, null, false, set, 6, null);
        if (listResolvablePropertyList$default.size() > 1) {
            if (strSubstringAfter.length() > 0) {
                throw new IllegalStateException(("Cannot append `/" + strSubstringAfter + "` to multiple values: " + CollectionsKt.joinToString$default(listResolvablePropertyList$default, null, null, null, 0, null, null, 63, null)).toString());
            }
            if (strSubstringBefore.length() <= 0) {
                return listResolvablePropertyList$default;
            }
            throw new IllegalStateException(("Cannot add prefix `" + strSubstringBefore + "` to multiple values: " + CollectionsKt.joinToString$default(listResolvablePropertyList$default, null, null, null, 0, null, null, 63, null)).toString());
        }
        List<String> list = listResolvablePropertyList$default;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str2 : list) {
            if (strSubstringAfter.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strSubstringBefore);
                int lastIndex = StringsKt.getLastIndex(str2);
                while (true) {
                    if (-1 >= lastIndex) {
                        strSubstring = "";
                        break;
                    }
                    if (str2.charAt(lastIndex) != '/') {
                        strSubstring = str2.substring(0, lastIndex + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        break;
                    }
                    lastIndex--;
                }
                sb2.append(strSubstring);
                sb2.append('/');
                sb2.append(strSubstringAfter);
                string = sb2.toString();
            } else {
                string = strSubstringBefore + str2;
            }
            arrayList.add(string);
        }
        return arrayList;
    }

    public static /* synthetic */ List resolveValue$default(String str, Properties properties, Set set, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            set = new LinkedHashSet();
        }
        return resolveValue(str, properties, set);
    }

    public static final void saveProperties(@NotNull File file, @NotNull Properties properties) throws Exception {
        boolean z11;
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(properties, "properties");
        StringWriter stringWriter = new StringWriter();
        properties.store(stringWriter, (String) null);
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringWriter().apply {\n …s, null)\n    }.toString()");
        String strLineSeparator = System.lineSeparator();
        Intrinsics.checkNotNullExpressionValue(strLineSeparator, "lineSeparator()");
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{strLineSeparator}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (true) {
            z11 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (str.length() != 0 && !StringsKt.startsWith$default(str, "#", false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        List listSorted = CollectionsKt.sorted(arrayList);
        OutputStream outputStream = file.outputStream();
        try {
            try {
                byte[] bytes = CollectionsKt.joinToString$default(listSorted, "\n", null, "\n", 0, null, null, 58, null).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                if (outputStream != null) {
                    AbstractC14711b.m51823a(outputStream);
                }
            } catch (Exception e11) {
                z11 = true;
                if (outputStream == null) {
                    throw e11;
                }
                try {
                    AbstractC14711b.m51823a(outputStream);
                    throw e11;
                } catch (Exception unused) {
                    throw e11;
                }
            }
        } finally {
        }
    }

    public static final void saveToFile(@NotNull Properties properties, @NotNull File file) throws Exception {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        saveProperties(file, properties);
    }

    @NotNull
    public static final String suffix(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str2 == null) {
            return str;
        }
        return str + '.' + str2;
    }

    @NotNull
    public static final Properties loadProperties(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return loadProperties(new File(path));
    }
}
