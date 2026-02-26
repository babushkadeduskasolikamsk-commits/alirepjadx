package ye;

import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ye.a */
/* loaded from: classes.dex */
public abstract class AbstractC23201a {
    /* renamed from: a */
    public static final void m73523a(Response response) throws Throwable {
        Throwable exc;
        Intrinsics.checkNotNullParameter(response, "<this>");
        String str = response.getRaw().getHeaders().get("X-Aer-Trace-Id");
        int networkCode = response.getRaw().getNetworkCode();
        Result result = response.getResult();
        if (result instanceof Result.Error.SomethingWentWrong) {
            exc = ((Result.Error.SomethingWentWrong) result).getReason();
        } else if (result instanceof Result.Error.ReadError) {
            exc = ((Result.Error.ReadError) result).getReason();
        } else if (result instanceof Result.Error.NotSuccessful) {
            exc = new Exception("Analytics request failed. Code = " + networkCode + " traceId = " + str);
        } else {
            exc = result instanceof Result.Error ? new Exception(result.getClass().getName()) : null;
        }
        if (exc != null) {
            throw exc;
        }
    }
}
