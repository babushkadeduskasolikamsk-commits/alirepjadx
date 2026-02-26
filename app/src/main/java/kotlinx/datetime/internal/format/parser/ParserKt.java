package kotlinx.datetime.internal.format.parser;

import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class ParserKt {
    /* renamed from: b */
    public static final C18642l m59876b(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        C18642l c18642l = new C18642l(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                c18642l = m59877c((C18642l) listIterator.previous(), c18642l);
            }
        }
        return m59878d(c18642l, CollectionsKt.emptyList());
    }

    /* renamed from: c */
    public static final C18642l m59877c(C18642l c18642l, C18642l c18642l2) {
        if (c18642l.m59916a().isEmpty()) {
            return new C18642l(CollectionsKt.plus((Collection) c18642l.m59917b(), (Iterable) c18642l2.m59917b()), c18642l2.m59916a());
        }
        List listM59917b = c18642l.m59917b();
        List listM59916a = c18642l.m59916a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM59916a, 10));
        Iterator it = listM59916a.iterator();
        while (it.hasNext()) {
            arrayList.add(m59877c((C18642l) it.next(), c18642l2));
        }
        return new C18642l(listM59917b, arrayList);
    }

    /* renamed from: d */
    public static final C18642l m59878d(C18642l c18642l, List list) {
        List listListOf;
        ArrayList arrayList = new ArrayList();
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        List mutableList2 = null;
        for (InterfaceC18641k interfaceC18641k : c18642l.m59917b()) {
            if (interfaceC18641k instanceof NumberSpanParserOperation) {
                if (mutableList2 != null) {
                    mutableList2.addAll(((NumberSpanParserOperation) interfaceC18641k).m59873c());
                } else {
                    mutableList2 = CollectionsKt.toMutableList((Collection) ((NumberSpanParserOperation) interfaceC18641k).m59873c());
                }
            } else if (interfaceC18641k instanceof C18644n) {
                mutableList.add(interfaceC18641k);
            } else {
                if (mutableList2 != null) {
                    arrayList.add(new NumberSpanParserOperation(mutableList2));
                    mutableList2 = null;
                }
                arrayList.add(interfaceC18641k);
            }
        }
        List listM59916a = c18642l.m59916a();
        List arrayList2 = new ArrayList();
        Iterator it = listM59916a.iterator();
        while (it.hasNext()) {
            C18642l c18642lM59878d = m59878d((C18642l) it.next(), mutableList);
            if (c18642lM59878d.m59917b().isEmpty()) {
                List listM59916a2 = c18642lM59878d.m59916a();
                if (listM59916a2.isEmpty()) {
                    listM59916a2 = CollectionsKt.listOf(c18642lM59878d);
                }
                listListOf = listM59916a2;
            } else {
                listListOf = CollectionsKt.listOf(c18642lM59878d);
            }
            CollectionsKt.addAll(arrayList2, listListOf);
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = CollectionsKt.listOf(new C18642l(mutableList, CollectionsKt.emptyList()));
        }
        List list2 = arrayList2;
        if (mutableList2 == null) {
            return new C18642l(arrayList, list2);
        }
        List<C18642l> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                InterfaceC18641k interfaceC18641k2 = (InterfaceC18641k) CollectionsKt.firstOrNull(((C18642l) it2.next()).m59917b());
                if (interfaceC18641k2 != null && (interfaceC18641k2 instanceof NumberSpanParserOperation)) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (C18642l c18642l2 : list3) {
                        InterfaceC18641k interfaceC18641k3 = (InterfaceC18641k) CollectionsKt.firstOrNull(c18642l2.m59917b());
                        arrayList3.add(interfaceC18641k3 instanceof NumberSpanParserOperation ? new C18642l(CollectionsKt.plus((Collection) CollectionsKt.listOf(new NumberSpanParserOperation(CollectionsKt.plus((Collection) mutableList2, (Iterable) ((NumberSpanParserOperation) interfaceC18641k3).m59873c()))), (Iterable) CollectionsKt.drop(c18642l2.m59917b(), 1)), c18642l2.m59916a()) : interfaceC18641k3 == null ? new C18642l(CollectionsKt.listOf(new NumberSpanParserOperation(mutableList2)), c18642l2.m59916a()) : new C18642l(CollectionsKt.plus((Collection) CollectionsKt.listOf(new NumberSpanParserOperation(mutableList2)), (Iterable) c18642l2.m59917b()), c18642l2.m59916a()));
                    }
                    return new C18642l(arrayList, arrayList3);
                }
            }
        }
        arrayList.add(new NumberSpanParserOperation(mutableList2));
        return new C18642l(arrayList, list2);
    }

    /* renamed from: e */
    public static final String m59879e(List list) {
        if (list.size() != 1) {
            String string = ((StringBuilder) CollectionsKt___CollectionsKt.joinTo(list, new StringBuilder(list.size() * 33), (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 2) != 0 ? AVFSCacheConstants.COMMA_SEP : AVFSCacheConstants.COMMA_SEP, (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 4) != 0 ? "" : "Errors: ", (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 8) == 0 ? null : "", (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 16) != 0 ? -1 : 0, (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 32) != 0 ? "..." : null, (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 64) != 0 ? null : new Function1<C18638h, CharSequence>() { // from class: kotlinx.datetime.internal.format.parser.ParserKt$formatError$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull C18638h it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return "position " + it.m59905b() + ": '" + ((String) it.m59904a().invoke()) + '\'';
                }
            })).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "Position " + ((C18638h) list.get(0)).m59905b() + ": " + ((String) ((C18638h) list.get(0)).m59904a().invoke());
    }
}
