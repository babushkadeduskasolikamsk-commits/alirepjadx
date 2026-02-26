package ph;

import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19692d;
import okhttp3.C19770y;
import p519qh.AbstractC20483f;
import p555rh.C20821e;

/* renamed from: ph.b */
/* loaded from: classes.dex */
public abstract class AbstractC20188b {

    /* renamed from: ph.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f59155a;

        static {
            int[] iArr = new int[Options.values().length];
            try {
                iArr[Options.NO_REDIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Options.SKIP_AUTHORIZATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Options.SKIP_RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Options.UNIQUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f59155a = iArr;
        }
    }

    /* renamed from: a */
    public static final C19770y.a m64660a(C19770y.a aVar, CachePolicy cachePolicy) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(cachePolicy, "cachePolicy");
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.ClientDefault.INSTANCE)) {
            return aVar;
        }
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.CacheOrFail.INSTANCE)) {
            return aVar.m63669c(C19692d.f57767o);
        }
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.IgnoreCache.INSTANCE)) {
            return aVar.m63669c(C19692d.f57766n);
        }
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.CacheOrLoad.INSTANCE)) {
            return aVar.m63669c(new C19692d.a().m62945c(12, TimeUnit.HOURS).m62943a());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public static final C19770y.a m64661b(C19770y.a aVar, Set options) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        Iterator it = options.iterator();
        while (it.hasNext()) {
            int i11 = a.f59155a[((Options) it.next()).ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    aVar.m63667a("skip-authorization", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                } else if (i11 == 3) {
                    aVar.m63667a("skipRetry", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                } else if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        return aVar;
    }

    /* renamed from: c */
    public static final C19770y.a m64662c(C19770y.a aVar, RetryPolicy retryPolicy) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        return aVar.m63676j(RetryPolicy.class, retryPolicy);
    }

    /* renamed from: d */
    public static final C19770y.a m64663d(C20821e context_receiver_0, C19770y.a aVar, Task task) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(context_receiver_0, "$context_receiver_0");
        Intrinsics.checkNotNullParameter(task, "task");
        if (task instanceof Task.Get) {
            return aVar.m63673g("GET", AbstractC20483f.m65487a(context_receiver_0, task));
        }
        if (task instanceof Task.Post) {
            return aVar.m63673g("POST", AbstractC20483f.m65487a(context_receiver_0, task));
        }
        if (task instanceof Task.Put) {
            return aVar.m63673g("PUT", AbstractC20483f.m65487a(context_receiver_0, task));
        }
        if (task instanceof Task.Patch) {
            return aVar.m63673g("PATCH", AbstractC20483f.m65487a(context_receiver_0, task));
        }
        if (task instanceof Task.Delete) {
            return aVar.m63673g("DELETE", AbstractC20483f.m65487a(context_receiver_0, task));
        }
        if (Intrinsics.areEqual(task, Task.Options.INSTANCE)) {
            return aVar.m63673g("OPTIONS", null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
