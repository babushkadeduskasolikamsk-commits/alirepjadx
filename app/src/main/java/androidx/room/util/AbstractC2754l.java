package androidx.room.util;

import androidx.room.util.TableInfo;
import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.util.l */
/* loaded from: classes3.dex */
public abstract class AbstractC2754l {

    /* renamed from: a */
    public static final String[] f9918a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* renamed from: androidx.room.util.l$a */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    /* renamed from: androidx.room.util.l$b */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    /* renamed from: a */
    public static final int m13045a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "INT", false, 2, (Object) null)) {
            return 3;
        }
        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "CHAR", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "CLOB", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "TEXT", false, 2, (Object) null)) {
            return 2;
        }
        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "BLOB", false, 2, (Object) null)) {
            return 5;
        }
        return (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "REAL", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "FLOA", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "DOUB", false, 2, (Object) null)) ? 4 : 1;
    }

    /* renamed from: b */
    public static final Map m13046b(InterfaceC3283b interfaceC3283b, String str) throws Exception {
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("PRAGMA table_info(`" + str + "`)");
        try {
            if (!interfaceC3286eMo12822b2.mo12806X1()) {
                Map mapEmptyMap = MapsKt.emptyMap();
                AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
                return mapEmptyMap;
            }
            int iM13038a = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "name");
            int iM13038a2 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "type");
            int iM13038a3 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "notnull");
            int iM13038a4 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "pk");
            int iM13038a5 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "dflt_value");
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            do {
                String strMo12810y1 = interfaceC3286eMo12822b2.mo12810y1(iM13038a);
                mapCreateMapBuilder.put(strMo12810y1, new TableInfo.C2739a(strMo12810y1, interfaceC3286eMo12822b2.mo12810y1(iM13038a2), interfaceC3286eMo12822b2.getLong(iM13038a3) != 0, (int) interfaceC3286eMo12822b2.getLong(iM13038a4), interfaceC3286eMo12822b2.isNull(iM13038a5) ? null : interfaceC3286eMo12822b2.mo12810y1(iM13038a5), 2));
            } while (interfaceC3286eMo12822b2.mo12806X1());
            Map mapBuild = MapsKt.build(mapCreateMapBuilder);
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return mapBuild;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, th2);
                throw th3;
            }
        }
    }

    /* renamed from: c */
    public static final List m13047c(InterfaceC3286e interfaceC3286e) {
        int iM13038a = AbstractC2751i.m13038a(interfaceC3286e, "id");
        int iM13038a2 = AbstractC2751i.m13038a(interfaceC3286e, "seq");
        int iM13038a3 = AbstractC2751i.m13038a(interfaceC3286e, "from");
        int iM13038a4 = AbstractC2751i.m13038a(interfaceC3286e, "to");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        while (interfaceC3286e.mo12806X1()) {
            listCreateListBuilder.add(new C2747e((int) interfaceC3286e.getLong(iM13038a), (int) interfaceC3286e.getLong(iM13038a2), interfaceC3286e.mo12810y1(iM13038a3), interfaceC3286e.mo12810y1(iM13038a4)));
        }
        return CollectionsKt.sorted(CollectionsKt.build(listCreateListBuilder));
    }

    /* renamed from: d */
    public static final Set m13048d(InterfaceC3283b interfaceC3283b, String str) throws Exception {
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iM13038a = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "id");
            int iM13038a2 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "seq");
            int iM13038a3 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "table");
            int iM13038a4 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "on_delete");
            int iM13038a5 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "on_update");
            List listM13047c = m13047c(interfaceC3286eMo12822b2);
            interfaceC3286eMo12822b2.reset();
            Set setCreateSetBuilder = SetsKt.createSetBuilder();
            while (interfaceC3286eMo12822b2.mo12806X1()) {
                if (interfaceC3286eMo12822b2.getLong(iM13038a2) == 0) {
                    int i11 = (int) interfaceC3286eMo12822b2.getLong(iM13038a);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<C2747e> arrayList3 = new ArrayList();
                    for (Object obj : listM13047c) {
                        if (((C2747e) obj).m13029b() == i11) {
                            arrayList3.add(obj);
                        }
                    }
                    for (C2747e c2747e : arrayList3) {
                        arrayList.add(c2747e.getFrom());
                        arrayList2.add(c2747e.m13030c());
                    }
                    setCreateSetBuilder.add(new TableInfo.C2741c(interfaceC3286eMo12822b2.mo12810y1(iM13038a3), interfaceC3286eMo12822b2.mo12810y1(iM13038a4), interfaceC3286eMo12822b2.mo12810y1(iM13038a5), arrayList, arrayList2));
                }
            }
            Set setBuild = SetsKt.build(setCreateSetBuilder);
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return setBuild;
        } finally {
        }
    }

    /* renamed from: e */
    public static final TableInfo.C2742d m13049e(InterfaceC3283b interfaceC3283b, String str, boolean z11) throws Exception {
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iM13038a = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "seqno");
            int iM13038a2 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "cid");
            int iM13038a3 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "name");
            int iM13038a4 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, ShareConstants.SHARE_DESC);
            if (iM13038a != -1 && iM13038a2 != -1 && iM13038a3 != -1 && iM13038a4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (interfaceC3286eMo12822b2.mo12806X1()) {
                    if (((int) interfaceC3286eMo12822b2.getLong(iM13038a2)) >= 0) {
                        int i11 = (int) interfaceC3286eMo12822b2.getLong(iM13038a);
                        String strMo12810y1 = interfaceC3286eMo12822b2.mo12810y1(iM13038a3);
                        String str2 = interfaceC3286eMo12822b2.getLong(iM13038a4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i11), strMo12810y1);
                        linkedHashMap2.put(Integer.valueOf(i11), str2);
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List list = CollectionsKt.toList(arrayList);
                List listSortedWith2 = CollectionsKt.sortedWith(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
                Iterator it2 = listSortedWith2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                TableInfo.C2742d c2742d = new TableInfo.C2742d(str, z11, list, CollectionsKt.toList(arrayList2));
                AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
                return c2742d;
            }
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return null;
        } finally {
        }
    }

    /* renamed from: f */
    public static final Set m13050f(InterfaceC3283b interfaceC3283b, String str) throws Exception {
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2("PRAGMA index_list(`" + str + "`)");
        try {
            int iM13038a = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "name");
            int iM13038a2 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, AerWebViewHeaders.HEADER_KEY_ORIGIN);
            int iM13038a3 = AbstractC2751i.m13038a(interfaceC3286eMo12822b2, "unique");
            if (iM13038a != -1 && iM13038a2 != -1 && iM13038a3 != -1) {
                Set setCreateSetBuilder = SetsKt.createSetBuilder();
                while (interfaceC3286eMo12822b2.mo12806X1()) {
                    if (Intrinsics.areEqual("c", interfaceC3286eMo12822b2.mo12810y1(iM13038a2))) {
                        TableInfo.C2742d c2742dM13049e = m13049e(interfaceC3283b, interfaceC3286eMo12822b2.mo12810y1(iM13038a), interfaceC3286eMo12822b2.getLong(iM13038a3) == 1);
                        if (c2742dM13049e == null) {
                            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
                            return null;
                        }
                        setCreateSetBuilder.add(c2742dM13049e);
                    }
                }
                Set setBuild = SetsKt.build(setCreateSetBuilder);
                AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
                return setBuild;
            }
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return null;
        } finally {
        }
    }

    /* renamed from: g */
    public static final TableInfo m13051g(InterfaceC3283b connection, String tableName) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return new TableInfo(tableName, m13046b(connection, tableName), m13048d(connection, tableName), m13050f(connection, tableName));
    }
}
