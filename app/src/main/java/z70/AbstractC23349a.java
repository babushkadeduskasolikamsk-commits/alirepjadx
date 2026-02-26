package z70;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.yandex.pay.core.network.common.Header;
import com.yandex.pay.core.network.common.RestMethod;
import com.yandex.pay.core.network.exceptions.NetworkException;
import h70.AbstractC15054b;
import h70.C15053a;
import java.io.IOException;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import l70.InterfaceC18884a;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;

/* renamed from: z70.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23349a {

    /* renamed from: c */
    public static final a f69512c = new a(null);

    /* renamed from: d */
    public static final AbstractC19771z f69513d = AbstractC19771z.a.m63680i(AbstractC19771z.Companion, "", null, 1, null);

    /* renamed from: a */
    public final InterfaceC18884a f69514a;

    /* renamed from: b */
    public final C19769x f69515b;

    /* renamed from: z70.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: z70.a$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f69516a;

        static {
            int[] iArr = new int[RestMethod.values().length];
            try {
                iArr[RestMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RestMethod.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RestMethod.POST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RestMethod.PUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f69516a = iArr;
        }
    }

    /* renamed from: z70.a$c */
    public static final class c implements InterfaceC19694f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f69517a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC15054b f69518b;

        public c(InterfaceC18443m interfaceC18443m, AbstractC15054b abstractC15054b) {
            this.f69517a = interfaceC18443m;
            this.f69518b = abstractC15054b;
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: a */
        public void mo15947a(InterfaceC19693e call, IOException e11) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e11, "e");
            InterfaceC18443m interfaceC18443m = this.f69517a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new NetworkException.OkHttpCommonException(this.f69518b.mo15060d(), null, null, 4, null))));
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: b */
        public void mo15948b(InterfaceC19693e call, C19687a0 response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            this.f69517a.resumeWith(Result.m74317constructorimpl(response));
        }
    }

    /* renamed from: z70.a$d */
    public static final class d implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19693e f69519a;

        public d(InterfaceC19693e interfaceC19693e) {
            this.f69519a = interfaceC19693e;
        }

        /* renamed from: a */
        public final void m73895a(Throwable th2) {
            try {
                this.f69519a.cancel();
            } catch (Throwable unused) {
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m73895a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    public AbstractC23349a(InterfaceC18884a serializer, C19769x client) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(client, "client");
        this.f69514a = serializer;
        this.f69515b = client;
    }

    /* renamed from: f */
    public final C19729s.a m73890f(C19729s.a aVar, Map map) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            Intrinsics.checkNotNull(obj);
            aVar.m63271b(str, (String) obj);
        }
        return aVar;
    }

    /* renamed from: g */
    public final C19730t.a m73891g(C19730t.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.m63320e((String) entry.getKey(), (String) entry.getValue());
        }
        return aVar;
    }

    /* renamed from: h */
    public abstract String mo48780h();

    /* renamed from: i */
    public final String m73892i(C19687a0 c19687a0) {
        String strM62866j = c19687a0.m62866j(Header.RequestId.getValue(), null);
        return strM62866j == null ? "" : strM62866j;
    }

    /* renamed from: j */
    public final Object m73893j(AbstractC15054b abstractC15054b, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        InterfaceC19693e interfaceC19693eMo62955a = this.f69515b.mo62955a(m73894k(abstractC15054b));
        FirebasePerfOkHttpClient.enqueue(interfaceC19693eMo62955a, new c(c18451o, abstractC15054b));
        c18451o.mo59129l(new d(interfaceC19693eMo62955a));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: k */
    public final C19770y m73894k(AbstractC15054b abstractC15054b) {
        AbstractC19771z abstractC19771zM52600a;
        C15053a c15053aMo52603a = abstractC15054b.mo15059c().mo52603a(abstractC15054b.mo49522f(), this.f69514a);
        C19729s c19729sM63276g = m73890f(new C19729s.a().m63271b(Header.FormId.getValue(), ""), abstractC15054b.mo15057a()).m63276g();
        int i11 = b.f69516a[abstractC15054b.mo15058b().ordinal()];
        if (i11 == 1 || i11 == 2) {
            abstractC19771zM52600a = null;
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            abstractC19771zM52600a = c15053aMo52603a.m52600a();
            if (abstractC19771zM52600a == null) {
                abstractC19771zM52600a = f69513d;
            }
        }
        return new C19770y.a().m63679m(m73891g(C19730t.f58162l.m63354d(mo48780h()).m63300k().m63316a(abstractC15054b.mo15061e()), c15053aMo52603a.m52601b()).m63321f()).m63672f(c19729sM63276g).m63673g(abstractC15054b.mo15058b().getValue(), abstractC19771zM52600a).m63668b();
    }
}
