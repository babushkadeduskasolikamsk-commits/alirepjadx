package okhttp3.tls.internal.der;

import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* loaded from: classes6.dex */
public final class Adapters$sequence$codec$1 implements BasicDerAdapter.InterfaceC19749a {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC19757g[] f58210a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f58211b;

    /* renamed from: c */
    public final /* synthetic */ Function1 f58212c;

    public Adapters$sequence$codec$1(InterfaceC19757g[] interfaceC19757gArr, Function1 function1, Function1 function12) {
        this.f58210a = interfaceC19757gArr;
        this.f58211b = function1;
        this.f58212c = function12;
    }

    @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
    /* renamed from: a */
    public Object mo63402a(final C19759i reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return reader.m63507y(new Function0<Object>() { // from class: okhttp3.tls.internal.der.Adapters$sequence$codec$1$decode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws ProtocolException {
                ArrayList arrayList = new ArrayList();
                while (true) {
                    int size = arrayList.size();
                    InterfaceC19757g[] interfaceC19757gArr = this.this$0.f58210a;
                    if (size >= interfaceC19757gArr.length) {
                        break;
                    }
                    arrayList.add(interfaceC19757gArr[arrayList.size()].mo63397c(reader));
                }
                if (!reader.m63494l()) {
                    return this.this$0.f58211b.invoke(arrayList);
                }
                throw new ProtocolException("unexpected " + reader.m63495m() + " at " + reader);
            }
        });
    }

    @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
    /* renamed from: b */
    public void mo63403b(final C19760j writer, Object obj) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        final List list = (List) this.f58212c.invoke(obj);
        writer.m63513e(new Function0<Unit>() { // from class: okhttp3.tls.internal.der.Adapters$sequence$codec$1$encode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    InterfaceC19757g interfaceC19757g = this.this$0.f58210a[i11];
                    if (interfaceC19757g == null) {
                        throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.DerAdapter<kotlin.Any?>");
                    }
                    interfaceC19757g.mo63395a(writer, list.get(i11));
                }
            }
        });
    }
}
