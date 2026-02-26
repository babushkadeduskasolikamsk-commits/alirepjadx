package kotlinx.datetime.internal.format;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import pa0.InterfaceC20119e;

/* renamed from: kotlinx.datetime.internal.format.c */
/* loaded from: classes6.dex */
public final class C18614c implements InterfaceC18647r {

    /* renamed from: a */
    public final InterfaceC18625n f54077a;

    /* renamed from: b */
    public final List f54078b;

    public C18614c(InterfaceC18625n mainFormat, List formats) {
        Intrinsics.checkNotNullParameter(mainFormat, "mainFormat");
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.f54077a = mainFormat;
        this.f54078b = formats;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: a */
    public InterfaceC20119e mo59847a() {
        return this.f54077a.mo59847a();
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: b */
    public C18642l mo59848b() {
        List listEmptyList = CollectionsKt.emptyList();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(this.f54077a.mo59848b());
        Iterator it = this.f54078b.iterator();
        while (it.hasNext()) {
            listCreateListBuilder.add(((InterfaceC18625n) it.next()).mo59848b());
        }
        return new C18642l(listEmptyList, CollectionsKt.build(listCreateListBuilder));
    }

    /* renamed from: c */
    public final List m59860c() {
        return this.f54078b;
    }

    /* renamed from: d */
    public final InterfaceC18625n m59861d() {
        return this.f54077a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18614c)) {
            return false;
        }
        C18614c c18614c = (C18614c) obj;
        return Intrinsics.areEqual(this.f54077a, c18614c.f54077a) && Intrinsics.areEqual(this.f54078b, c18614c.f54078b);
    }

    public int hashCode() {
        return (this.f54077a.hashCode() * 31) + this.f54078b.hashCode();
    }

    public String toString() {
        return "AlternativesParsing(" + this.f54078b + ')';
    }
}
