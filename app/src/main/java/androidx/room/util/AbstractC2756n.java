package androidx.room.util;

import androidx.room.util.TableInfo;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: androidx.room.util.n */
/* loaded from: classes3.dex */
public abstract class AbstractC2756n {

    /* renamed from: androidx.room.util.n$a */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((TableInfo.C2739a) obj).f9897a, ((TableInfo.C2739a) obj2).f9897a);
        }
    }

    /* renamed from: androidx.room.util.n$b */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((TableInfo.C2742d) obj).f9910a, ((TableInfo.C2742d) obj2).f9910a);
        }
    }

    /* renamed from: a */
    public static final boolean m13053a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            int i14 = i13 + 1;
            if (i13 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i12++;
            } else if (cCharAt == ')' && i12 - 1 == 0 && i13 != str.length() - 1) {
                return false;
            }
            i11++;
            i13 = i14;
        }
        return i12 == 0;
    }

    /* renamed from: b */
    public static final boolean m13054b(String current, String str) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.areEqual(current, str)) {
            return true;
        }
        if (!m13053a(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return Intrinsics.areEqual(StringsKt.trim((CharSequence) strSubstring).toString(), str);
    }

    /* renamed from: c */
    public static final boolean m13055c(TableInfo.C2739a c2739a, Object obj) {
        Intrinsics.checkNotNullParameter(c2739a, "<this>");
        if (c2739a == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo.C2739a)) {
            return false;
        }
        TableInfo.C2739a c2739a2 = (TableInfo.C2739a) obj;
        if (c2739a.m13010a() != c2739a2.m13010a() || !Intrinsics.areEqual(c2739a.f9897a, c2739a2.f9897a) || c2739a.f9899c != c2739a2.f9899c) {
            return false;
        }
        String str = c2739a.f9901e;
        String str2 = c2739a2.f9901e;
        if (c2739a.f9902f == 1 && c2739a2.f9902f == 2 && str != null && !m13054b(str, str2)) {
            return false;
        }
        if (c2739a.f9902f == 2 && c2739a2.f9902f == 1 && str2 != null && !m13054b(str2, str)) {
            return false;
        }
        int i11 = c2739a.f9902f;
        return (i11 == 0 || i11 != c2739a2.f9902f || (str == null ? str2 == null : m13054b(str, str2))) && c2739a.f9903g == c2739a2.f9903g;
    }

    /* renamed from: d */
    public static final boolean m13056d(TableInfo.C2741c c2741c, Object obj) {
        Intrinsics.checkNotNullParameter(c2741c, "<this>");
        if (c2741c == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo.C2741c)) {
            return false;
        }
        TableInfo.C2741c c2741c2 = (TableInfo.C2741c) obj;
        if (Intrinsics.areEqual(c2741c.f9904a, c2741c2.f9904a) && Intrinsics.areEqual(c2741c.f9905b, c2741c2.f9905b) && Intrinsics.areEqual(c2741c.f9906c, c2741c2.f9906c) && Intrinsics.areEqual(c2741c.f9907d, c2741c2.f9907d)) {
            return Intrinsics.areEqual(c2741c.f9908e, c2741c2.f9908e);
        }
        return false;
    }

    /* renamed from: e */
    public static final boolean m13057e(TableInfo.C2742d c2742d, Object obj) {
        Intrinsics.checkNotNullParameter(c2742d, "<this>");
        if (c2742d == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo.C2742d)) {
            return false;
        }
        TableInfo.C2742d c2742d2 = (TableInfo.C2742d) obj;
        if (c2742d.f9911b == c2742d2.f9911b && Intrinsics.areEqual(c2742d.f9912c, c2742d2.f9912c) && Intrinsics.areEqual(c2742d.f9913d, c2742d2.f9913d)) {
            return StringsKt.startsWith$default(c2742d.f9910a, "index_", false, 2, (Object) null) ? StringsKt.startsWith$default(c2742d2.f9910a, "index_", false, 2, (Object) null) : Intrinsics.areEqual(c2742d.f9910a, c2742d2.f9910a);
        }
        return false;
    }

    /* renamed from: f */
    public static final boolean m13058f(TableInfo tableInfo, Object obj) {
        Set set;
        Intrinsics.checkNotNullParameter(tableInfo, "<this>");
        if (tableInfo == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo2 = (TableInfo) obj;
        if (!Intrinsics.areEqual(tableInfo.f9892a, tableInfo2.f9892a) || !Intrinsics.areEqual(tableInfo.f9893b, tableInfo2.f9893b) || !Intrinsics.areEqual(tableInfo.f9894c, tableInfo2.f9894c)) {
            return false;
        }
        Set set2 = tableInfo.f9895d;
        if (set2 == null || (set = tableInfo2.f9895d) == null) {
            return true;
        }
        return Intrinsics.areEqual(set2, set);
    }

    /* renamed from: g */
    public static final String m13059g(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return StringsKt.prependIndent$default(CollectionsKt.joinToString$default(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    /* renamed from: h */
    public static final int m13060h(TableInfo.C2739a c2739a) {
        Intrinsics.checkNotNullParameter(c2739a, "<this>");
        return (((((c2739a.f9897a.hashCode() * 31) + c2739a.f9903g) * 31) + (c2739a.f9899c ? 1231 : 1237)) * 31) + c2739a.f9900d;
    }

    /* renamed from: i */
    public static final int m13061i(TableInfo.C2741c c2741c) {
        Intrinsics.checkNotNullParameter(c2741c, "<this>");
        return (((((((c2741c.f9904a.hashCode() * 31) + c2741c.f9905b.hashCode()) * 31) + c2741c.f9906c.hashCode()) * 31) + c2741c.f9907d.hashCode()) * 31) + c2741c.f9908e.hashCode();
    }

    /* renamed from: j */
    public static final int m13062j(TableInfo.C2742d c2742d) {
        Intrinsics.checkNotNullParameter(c2742d, "<this>");
        return ((((((StringsKt.startsWith$default(c2742d.f9910a, "index_", false, 2, (Object) null) ? -1184239155 : c2742d.f9910a.hashCode()) * 31) + (c2742d.f9911b ? 1 : 0)) * 31) + c2742d.f9912c.hashCode()) * 31) + c2742d.f9913d.hashCode();
    }

    /* renamed from: k */
    public static final int m13063k(TableInfo tableInfo) {
        Intrinsics.checkNotNullParameter(tableInfo, "<this>");
        return (((tableInfo.f9892a.hashCode() * 31) + tableInfo.f9893b.hashCode()) * 31) + tableInfo.f9894c.hashCode();
    }

    /* renamed from: l */
    public static final void m13064l(Collection collection) {
        StringsKt.prependIndent$default(CollectionsKt.joinToString$default(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        StringsKt.prependIndent$default(" }", null, 1, null);
    }

    /* renamed from: m */
    public static final void m13065m(Collection collection) {
        StringsKt.prependIndent$default(CollectionsKt.joinToString$default(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        StringsKt.prependIndent$default("},", null, 1, null);
    }

    /* renamed from: n */
    public static final String m13066n(TableInfo.C2739a c2739a) {
        Intrinsics.checkNotNullParameter(c2739a, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Column {\n            |   name = '");
        sb2.append(c2739a.f9897a);
        sb2.append("',\n            |   type = '");
        sb2.append(c2739a.f9898b);
        sb2.append("',\n            |   affinity = '");
        sb2.append(c2739a.f9903g);
        sb2.append("',\n            |   notNull = '");
        sb2.append(c2739a.f9899c);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(c2739a.f9900d);
        sb2.append("',\n            |   defaultValue = '");
        String str = c2739a.f9901e;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return StringsKt.prependIndent$default(StringsKt.trimMargin$default(sb2.toString(), null, 1, null), null, 1, null);
    }

    /* renamed from: o */
    public static final String m13067o(TableInfo.C2741c c2741c) {
        Intrinsics.checkNotNullParameter(c2741c, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sb2.append(c2741c.f9904a);
        sb2.append("',\n            |   onDelete = '");
        sb2.append(c2741c.f9905b);
        sb2.append("',\n            |   onUpdate = '");
        sb2.append(c2741c.f9906c);
        sb2.append("',\n            |   columnNames = {");
        m13065m(CollectionsKt.sorted(c2741c.f9907d));
        Unit unit = Unit.INSTANCE;
        sb2.append(unit);
        sb2.append("\n            |   referenceColumnNames = {");
        m13064l(CollectionsKt.sorted(c2741c.f9908e));
        sb2.append(unit);
        sb2.append("\n            |}\n        ");
        return StringsKt.prependIndent$default(StringsKt.trimMargin$default(sb2.toString(), null, 1, null), null, 1, null);
    }

    /* renamed from: p */
    public static final String m13068p(TableInfo.C2742d c2742d) {
        Intrinsics.checkNotNullParameter(c2742d, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Index {\n            |   name = '");
        sb2.append(c2742d.f9910a);
        sb2.append("',\n            |   unique = '");
        sb2.append(c2742d.f9911b);
        sb2.append("',\n            |   columns = {");
        m13065m(c2742d.f9912c);
        Unit unit = Unit.INSTANCE;
        sb2.append(unit);
        sb2.append("\n            |   orders = {");
        m13064l(c2742d.f9913d);
        sb2.append(unit);
        sb2.append("\n            |}\n        ");
        return StringsKt.prependIndent$default(StringsKt.trimMargin$default(sb2.toString(), null, 1, null), null, 1, null);
    }

    /* renamed from: q */
    public static final String m13069q(TableInfo tableInfo) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(tableInfo, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |TableInfo {\n            |    name = '");
        sb2.append(tableInfo.f9892a);
        sb2.append("',\n            |    columns = {");
        sb2.append(m13059g(CollectionsKt.sortedWith(tableInfo.f9893b.values(), new a())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(m13059g(tableInfo.f9894c));
        sb2.append("\n            |    indices = {");
        Set set = tableInfo.f9895d;
        if (set == null || (listEmptyList = CollectionsKt.sortedWith(set, new b())) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        sb2.append(m13059g(listEmptyList));
        sb2.append("\n            |}\n        ");
        return StringsKt.trimMargin$default(sb2.toString(), null, 1, null);
    }
}
