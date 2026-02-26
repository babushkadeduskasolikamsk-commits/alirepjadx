package p431nh;

import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.aer.performance.network.PerformanceMetricsRequestError;

/* renamed from: nh.a */
/* loaded from: classes.dex */
public final class C19464a {

    /* renamed from: a */
    public static final C19464a f57074a = new C19464a();

    /* renamed from: a */
    public final void m62400a(Response response, String url) {
        PerformanceMetricsRequestError.ErrorType errorType;
        Intrinsics.checkNotNullParameter(response, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (response.getResult() instanceof Result.Error) {
            Result result = response.getResult();
            Intrinsics.checkNotNull(result, "null cannot be cast to non-null type com.aliexpress.aer.core.network.pojo.Result.Error");
            Result.Error error = (Result.Error) result;
            if (Intrinsics.areEqual(error, Result.Error.DeserializationError.INSTANCE)) {
                errorType = PerformanceMetricsRequestError.ErrorType.DESERIALIZATION;
            } else if (Intrinsics.areEqual(error, Result.Error.NotSuccessful.INSTANCE)) {
                errorType = PerformanceMetricsRequestError.ErrorType.HTTP;
            } else if (error instanceof Result.Error.HasErrorObject) {
                errorType = PerformanceMetricsRequestError.ErrorType.MIXER;
            } else {
                if (!(error instanceof Result.Error.SomethingWentWrong)) {
                    if (!(error instanceof Result.Error.ReadError)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
                errorType = PerformanceMetricsRequestError.ErrorType.UNEXPECTED;
            }
            PerformanceMetricsRequestError.f61858a.m66818a(url, errorType);
        }
    }
}
