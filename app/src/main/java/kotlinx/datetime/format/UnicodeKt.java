package kotlinx.datetime.format;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlinx.datetime.format.InterfaceC18578f0;
import kotlinx.datetime.format.InterfaceC18587k;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class UnicodeKt {

    /* renamed from: a */
    public static final List f53908a = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) CollectionsKt.listOf((Object[]) new Character[]{'[', ']', '\''}));

    /* renamed from: h */
    public static final void m59615h(InterfaceC18587k interfaceC18587k, String pattern) {
        Intrinsics.checkNotNullParameter(interfaceC18587k, "<this>");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        m59616i(interfaceC18587k, InterfaceC18578f0.f53919a.m59698a(pattern));
    }

    /* renamed from: i */
    public static final void m59616i(InterfaceC18587k interfaceC18587k, final InterfaceC18578f0 interfaceC18578f0) {
        if (interfaceC18578f0 instanceof InterfaceC18578f0.e) {
            interfaceC18587k.mo59765n(((InterfaceC18578f0.e) interfaceC18578f0).m59730a());
            return;
        }
        if (interfaceC18578f0 instanceof InterfaceC18578f0.d) {
            Iterator it = ((InterfaceC18578f0.d) interfaceC18578f0).m59729a().iterator();
            while (it.hasNext()) {
                m59616i(interfaceC18587k, (InterfaceC18578f0) it.next());
            }
            return;
        }
        if (interfaceC18578f0 instanceof InterfaceC18578f0.c) {
            AbstractC18589l.m59792a(interfaceC18587k, new Function1[]{new Function1<InterfaceC18587k, Unit>() { // from class: kotlinx.datetime.format.UnicodeKt$byUnicodePattern$rec$2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k alternativeParsing) {
                    Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k interfaceC18587k2) {
                    invoke2(interfaceC18587k2);
                    return Unit.INSTANCE;
                }
            }}, new Function1<InterfaceC18587k, Unit>() { // from class: kotlinx.datetime.format.UnicodeKt$byUnicodePattern$rec$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k interfaceC18587k2) {
                    invoke2(interfaceC18587k2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k alternativeParsing) {
                    Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                    UnicodeKt.m59616i(alternativeParsing, ((InterfaceC18578f0.c) interfaceC18578f0).m59728a());
                }
            });
            return;
        }
        if (interfaceC18578f0 instanceof InterfaceC18578f0.b) {
            InterfaceC18578f0.b bVar = (InterfaceC18578f0.b) interfaceC18578f0;
            if (bVar instanceof InterfaceC18578f0.b.c) {
                if (interfaceC18587k instanceof InterfaceC18587k.d) {
                    ((InterfaceC18578f0.b.c) interfaceC18578f0).mo59719c((InterfaceC18587k.d) interfaceC18587k);
                    return;
                }
                throw new IllegalArgumentException(("A time-based directive " + interfaceC18578f0 + " was used in a format builder that doesn't support time components").toString());
            }
            if (bVar instanceof InterfaceC18578f0.b.a) {
                if (interfaceC18587k instanceof InterfaceC18587k.a) {
                    ((InterfaceC18578f0.b.a) interfaceC18578f0).mo59701c((InterfaceC18587k.a) interfaceC18587k);
                    return;
                }
                throw new IllegalArgumentException(("A date-based directive " + interfaceC18578f0 + " was used in a format builder that doesn't support date components").toString());
            }
            if (bVar instanceof InterfaceC18578f0.b.d) {
                if (interfaceC18587k instanceof InterfaceC18587k.c) {
                    ((InterfaceC18578f0.b.d) interfaceC18578f0).mo59725c((InterfaceC18587k.c) interfaceC18587k);
                    return;
                }
                throw new IllegalArgumentException(("A time-zone-based directive " + interfaceC18578f0 + " was used in a format builder that doesn't support time-zone components").toString());
            }
            if (!(bVar instanceof InterfaceC18578f0.b.AbstractC23783b)) {
                if (bVar instanceof C18580g0) {
                    throw new IllegalArgumentException("The meaning of the directive '" + interfaceC18578f0 + "' is unknown");
                }
                return;
            }
            if (interfaceC18587k instanceof InterfaceC18587k.e) {
                ((InterfaceC18578f0.b.AbstractC23783b) interfaceC18578f0).mo59714c((InterfaceC18587k.e) interfaceC18587k);
                return;
            }
            throw new IllegalArgumentException(("A UTC-offset-based directive " + interfaceC18578f0 + " was used in a format builder that doesn't support UTC offset components").toString());
        }
    }

    /* renamed from: j */
    public static final Void m59617j(InterfaceC18578f0.b bVar, String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("The directive '");
        sb2.append(bVar);
        sb2.append("' is locale-dependent, but locales are not supported in Kotlin");
        if (str != null) {
            str2 = ". " + str;
        } else {
            str2 = "";
        }
        sb2.append(str2);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: k */
    public static /* synthetic */ Void m59618k(InterfaceC18578f0.b bVar, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return m59617j(bVar, str);
    }

    /* renamed from: l */
    public static final InterfaceC18578f0 m59619l(char c11, int i11) {
        return c11 == 'G' ? new InterfaceC18578f0.b.a.f(i11) : c11 == 'y' ? new InterfaceC18578f0.b.a.s(i11) : c11 == 'Y' ? new InterfaceC18578f0.b.a.o(i11) : c11 == 'u' ? new InterfaceC18578f0.b.a.r(i11) : c11 == 'U' ? new InterfaceC18578f0.b.a.C23781a(i11) : c11 == 'r' ? new InterfaceC18578f0.b.a.k(i11) : c11 == 'Q' ? new InterfaceC18578f0.b.a.j(i11) : c11 == 'q' ? new InterfaceC18578f0.b.a.n(i11) : c11 == 'M' ? new InterfaceC18578f0.b.a.i(i11) : c11 == 'L' ? new InterfaceC18578f0.b.a.m(i11) : c11 == 'w' ? new InterfaceC18578f0.b.a.q(i11) : c11 == 'W' ? new InterfaceC18578f0.b.a.p(i11) : c11 == 'd' ? new InterfaceC18578f0.b.a.C23782b(i11) : c11 == 'D' ? new InterfaceC18578f0.b.a.e(i11) : c11 == 'F' ? new InterfaceC18578f0.b.a.d(i11) : c11 == 'g' ? new InterfaceC18578f0.b.a.h(i11) : c11 == 'E' ? new InterfaceC18578f0.b.a.c(i11) : c11 == 'e' ? new InterfaceC18578f0.b.a.g(i11) : c11 == 'c' ? new InterfaceC18578f0.b.a.l(i11) : c11 == 'a' ? new InterfaceC18578f0.b.c.C23785b(i11) : c11 == 'h' ? new InterfaceC18578f0.b.c.a(i11) : c11 == 'H' ? new InterfaceC18578f0.b.c.C23786c(i11) : c11 == 'm' ? new InterfaceC18578f0.b.c.d(i11) : c11 == 's' ? new InterfaceC18578f0.b.c.e.a(i11) : c11 == 'S' ? new InterfaceC18578f0.b.c.f.a(i11) : c11 == 'A' ? new InterfaceC18578f0.b.c.f.C23787b(i11) : c11 == 'n' ? new InterfaceC18578f0.b.c.f.d(i11) : c11 == 'N' ? new InterfaceC18578f0.b.c.f.C23788c(i11) : c11 == 'V' ? new InterfaceC18578f0.b.d.C23789b(i11) : c11 == 'v' ? new InterfaceC18578f0.b.d.a(i11) : c11 == 'z' ? new InterfaceC18578f0.b.d.c(i11) : c11 == 'O' ? new InterfaceC18578f0.b.AbstractC23783b.a(i11) : c11 == 'X' ? new InterfaceC18578f0.b.AbstractC23783b.C23784b(i11) : c11 == 'x' ? new InterfaceC18578f0.b.AbstractC23783b.c(i11) : c11 == 'Z' ? new InterfaceC18578f0.b.AbstractC23783b.d(i11) : new C18580g0(c11, i11);
    }

    /* renamed from: m */
    public static final Void m59620m(InterfaceC18578f0.b bVar) {
        throw new IllegalArgumentException("Unknown length " + bVar.mo59699a() + " for the " + bVar.mo59700b() + " directive");
    }

    /* renamed from: n */
    public static final Void m59621n(String str, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("kotlinx.datetime formatting does not support the ");
        sb2.append(str);
        sb2.append(" field. ");
        if (str2 != null) {
            str3 = str2 + ' ';
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append("Please report your use case to https://github.com/Kotlin/kotlinx-datetime/issues");
        throw new UnsupportedOperationException(sb2.toString());
    }

    /* renamed from: o */
    public static /* synthetic */ Void m59622o(String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return m59621n(str, str2);
    }

    /* renamed from: p */
    public static final Void m59623p(InterfaceC18578f0.b bVar, int i11) {
        throw new UnsupportedOperationException("Padding do " + i11 + " digits is not supported for the " + bVar.mo59700b() + " directive");
    }
}
