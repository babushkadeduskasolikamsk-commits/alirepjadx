package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.internal.format.parser.C18632b;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.NumberSpanParserOperation;
import kotlinx.datetime.internal.format.parser.PlainStringParserOperation;
import oa0.AbstractC19622h;
import pa0.C20117c;
import pa0.InterfaceC20119e;

/* renamed from: kotlinx.datetime.internal.format.j */
/* loaded from: classes6.dex */
public final class C18621j implements InterfaceC18647r {

    /* renamed from: a */
    public final String f54087a;

    public C18621j(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f54087a = string;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: a */
    public InterfaceC20119e mo59847a() {
        return new C20117c(this.f54087a);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: b */
    public C18642l mo59848b() {
        String strSubstring;
        List listBuild;
        if (this.f54087a.length() == 0) {
            listBuild = CollectionsKt.emptyList();
        } else {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            String strSubstring2 = "";
            if (AbstractC19622h.m62647b(this.f54087a.charAt(0))) {
                String strSubstring3 = this.f54087a;
                int length = strSubstring3.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    if (!AbstractC19622h.m62647b(strSubstring3.charAt(i11))) {
                        strSubstring3 = strSubstring3.substring(0, i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        break;
                    }
                    i11++;
                }
                listCreateListBuilder.add(new NumberSpanParserOperation(CollectionsKt.listOf(new C18632b(strSubstring3))));
                String str = this.f54087a;
                int length2 = str.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        strSubstring = "";
                        break;
                    }
                    if (!AbstractC19622h.m62647b(str.charAt(i12))) {
                        strSubstring = str.substring(i12);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        break;
                    }
                    i12++;
                }
            } else {
                strSubstring = this.f54087a;
            }
            if (strSubstring.length() > 0) {
                if (AbstractC19622h.m62647b(strSubstring.charAt(strSubstring.length() - 1))) {
                    int lastIndex = StringsKt.getLastIndex(strSubstring);
                    while (true) {
                        if (-1 >= lastIndex) {
                            break;
                        }
                        if (!AbstractC19622h.m62647b(strSubstring.charAt(lastIndex))) {
                            strSubstring2 = strSubstring.substring(0, lastIndex + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            break;
                        }
                        lastIndex--;
                    }
                    listCreateListBuilder.add(new PlainStringParserOperation(strSubstring2));
                    int lastIndex2 = StringsKt.getLastIndex(strSubstring);
                    while (true) {
                        if (-1 >= lastIndex2) {
                            break;
                        }
                        if (!AbstractC19622h.m62647b(strSubstring.charAt(lastIndex2))) {
                            strSubstring = strSubstring.substring(lastIndex2 + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            break;
                        }
                        lastIndex2--;
                    }
                    listCreateListBuilder.add(new NumberSpanParserOperation(CollectionsKt.listOf(new C18632b(strSubstring))));
                } else {
                    listCreateListBuilder.add(new PlainStringParserOperation(strSubstring));
                }
            }
            listBuild = CollectionsKt.build(listCreateListBuilder);
        }
        return new C18642l(listBuild, CollectionsKt.emptyList());
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18621j) && Intrinsics.areEqual(this.f54087a, ((C18621j) obj).f54087a);
    }

    public int hashCode() {
        return this.f54087a.hashCode();
    }

    public String toString() {
        return "ConstantFormatStructure(" + this.f54087a + ')';
    }
}
