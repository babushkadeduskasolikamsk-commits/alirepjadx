package kotlinx.datetime.internal.format;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.ParserKt;
import pa0.C20115a;
import pa0.InterfaceC20119e;

/* renamed from: kotlinx.datetime.internal.format.h */
/* loaded from: classes6.dex */
public class C18619h implements InterfaceC18625n {

    /* renamed from: a */
    public final List f54085a;

    public C18619h(List formats) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.f54085a = formats;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: a */
    public InterfaceC20119e mo59847a() {
        List list = this.f54085a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC18647r) it.next()).mo59847a());
        }
        return arrayList.size() == 1 ? (InterfaceC20119e) CollectionsKt.single((List) arrayList) : new C20115a(arrayList);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: b */
    public C18642l mo59848b() {
        List list = this.f54085a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC18647r) it.next()).mo59848b());
        }
        return ParserKt.m59876b(arrayList);
    }

    /* renamed from: c */
    public final List m59865c() {
        return this.f54085a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18619h) && Intrinsics.areEqual(this.f54085a, ((C18619h) obj).f54085a);
    }

    public int hashCode() {
        return this.f54085a.hashCode();
    }

    public String toString() {
        return "ConcatenatedFormatStructure(" + CollectionsKt.joinToString$default(this.f54085a, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, null, 62, null) + ')';
    }
}
