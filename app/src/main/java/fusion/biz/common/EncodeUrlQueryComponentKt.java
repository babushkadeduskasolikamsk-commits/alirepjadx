package fusion.biz.common;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public abstract class EncodeUrlQueryComponentKt {

    /* renamed from: a */
    public static final Set f42953a = SetsKt.setOf((Object[]) new Character[]{':', '/', '?', '#', '[', ']', '@', '!', Character.valueOf(Typography.dollar), Character.valueOf(Typography.amp), '\'', '(', ')', '*', ',', ';', '=', '-', '.', '_', '~', '+'});

    /* renamed from: b */
    public static final Set f42954b;

    /* renamed from: c */
    public static final Set f42955c;

    /* renamed from: d */
    public static final char[] f42956d;

    static {
        Set of2 = SetsKt.setOf((Object[]) new Character[]{'-', '.', '_', '~'});
        f42954b = of2;
        f42955c = CollectionsKt.toSet(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9')), (Iterable) of2));
        char[] charArray = "0123456789ABCDEF".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        f42956d = charArray;
    }

    /* renamed from: c */
    public static final String m51115c(String str) {
        return str == null ? "" : CollectionsKt.joinToString$default(m51117e(str).entrySet(), "&", null, null, 0, null, new Function1<Map.Entry<? extends String, ? extends String>, CharSequence>() { // from class: fusion.biz.common.EncodeUrlQueryComponentKt$encodeParams$1
            @NotNull
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final CharSequence invoke2(@NotNull Map.Entry<String, String> entry) {
                Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
                return entry.getKey() + "=" + EncodeUrlQueryComponentKt.m51119g(entry.getValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends String> entry) {
                return invoke2((Map.Entry<String, String>) entry);
            }
        }, 30, null);
    }

    /* renamed from: d */
    public static final byte[] m51116d(int i11) {
        return i11 <= 127 ? new byte[]{(byte) i11} : i11 <= 2047 ? new byte[]{(byte) (((i11 >> 6) & 31) | 192), (byte) ((i11 & 63) | 128)} : i11 <= 65535 ? new byte[]{(byte) (((i11 >> 12) & 15) | 224), (byte) (((i11 >> 6) & 63) | 128), (byte) ((i11 & 63) | 128)} : new byte[]{(byte) (((i11 >> 18) & 7) | 240), (byte) (((i11 >> 12) & 63) | 128), (byte) (((i11 >> 6) & 63) | 128), (byte) ((i11 & 63) | 128)};
    }

    /* renamed from: e */
    public static final Map m51117e(String str) {
        List<String> listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10)), 16));
        for (String str2 : listSplit$default) {
            Pair pairM57998to = TuplesKt.m57998to(StringsKt.substringBefore$default(str2, "=", (String) null, 2, (Object) null), StringsKt.substringAfter(str2, "=", ""));
            Pair pairM57998to2 = TuplesKt.m57998to((String) pairM57998to.component1(), (String) pairM57998to.component2());
            linkedHashMap.put(pairM57998to2.getFirst(), pairM57998to2.getSecond());
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public static final String m51118f(byte b11) {
        char[] cArr = f42956d;
        return StringsKt.concatToString(new char[]{'%', cArr[(b11 & 240) >>> 4], cArr[b11 & 15]});
    }

    /* renamed from: g */
    public static final String m51119g(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() * 3);
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (f42955c.contains(Character.valueOf(cCharAt))) {
                sb2.append(cCharAt);
                i11++;
            } else {
                boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                int iCharAt = cCharAt;
                if (zIsHighSurrogate) {
                    int i12 = i11 + 1;
                    iCharAt = cCharAt;
                    if (i12 < str.length()) {
                        iCharAt = cCharAt;
                        if (Character.isLowSurrogate(str.charAt(i12))) {
                            iCharAt = (((cCharAt - 55296) << 10) | (str.charAt(i12) - 56320)) + 65536;
                        }
                    }
                }
                i11 += iCharAt > 65535 ? 2 : 1;
                for (byte b11 : m51116d(iCharAt)) {
                    sb2.append(m51118f(b11));
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
