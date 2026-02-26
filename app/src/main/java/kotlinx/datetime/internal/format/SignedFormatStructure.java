package kotlinx.datetime.internal.format;

import androidx.paging.AbstractC2394o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.ParserKt;
import kotlinx.datetime.internal.format.parser.SignParser;
import pa0.C20121g;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public final class SignedFormatStructure implements InterfaceC18647r {

    /* renamed from: a */
    public final InterfaceC18625n f54063a;

    /* renamed from: b */
    public final boolean f54064b;

    /* renamed from: c */
    public final Set f54065c;

    public SignedFormatStructure(InterfaceC18625n format, boolean z11) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.f54063a = format;
        this.f54064b = z11;
        List listM59869b = AbstractC18626o.m59869b(format);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM59869b.iterator();
        while (it.hasNext()) {
            InterfaceC18623l interfaceC18623lMo59867b = ((InterfaceC18622k) it.next()).mo59838c().mo59867b();
            if (interfaceC18623lMo59867b != null) {
                arrayList.add(interfaceC18623lMo59867b);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        this.f54065c = set;
        if (set.isEmpty()) {
            throw new IllegalArgumentException("Signed format must contain at least one field with a sign");
        }
    }

    /* renamed from: e */
    public static final boolean m59855e(SignedFormatStructure signedFormatStructure, Object obj) {
        boolean z11 = false;
        for (InterfaceC18623l interfaceC18623l : signedFormatStructure.f54065c) {
            if (Intrinsics.areEqual(interfaceC18623l.isNegative().mo59857a(obj), Boolean.TRUE)) {
                z11 = true;
            } else if (!interfaceC18623l.mo59601a(obj)) {
                return false;
            }
        }
        return z11;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: a */
    public InterfaceC20119e mo59847a() {
        return new C20121g(this.f54063a.mo59847a(), new SignedFormatStructure$formatter$1(this), this.f54064b);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: b */
    public C18642l mo59848b() {
        return ParserKt.m59876b(CollectionsKt.listOf((Object[]) new C18642l[]{new C18642l(CollectionsKt.listOf(new SignParser(new Function2<Object, Boolean, Unit>() { // from class: kotlinx.datetime.internal.format.SignedFormatStructure$parser$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object obj, Boolean bool) {
                invoke(obj, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Object obj, boolean z11) {
                for (InterfaceC18623l interfaceC18623l : this.this$0.f54065c) {
                    interfaceC18623l.isNegative().mo59844c(obj, Boolean.valueOf(z11 != Intrinsics.areEqual(interfaceC18623l.isNegative().mo59857a(obj), Boolean.TRUE)));
                }
            }
        }, this.f54064b, "sign for " + this.f54065c)), CollectionsKt.emptyList()), this.f54063a.mo59848b()}));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignedFormatStructure)) {
            return false;
        }
        SignedFormatStructure signedFormatStructure = (SignedFormatStructure) obj;
        return Intrinsics.areEqual(this.f54063a, signedFormatStructure.f54063a) && this.f54064b == signedFormatStructure.f54064b;
    }

    /* renamed from: f */
    public final InterfaceC18625n m59856f() {
        return this.f54063a;
    }

    public int hashCode() {
        return (this.f54063a.hashCode() * 31) + AbstractC2394o.m11299a(this.f54064b);
    }

    public String toString() {
        return "SignedFormatStructure(" + this.f54063a + ')';
    }
}
