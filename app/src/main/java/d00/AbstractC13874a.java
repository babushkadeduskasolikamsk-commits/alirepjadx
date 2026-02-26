package d00;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

/* renamed from: d00.a */
/* loaded from: classes5.dex */
public abstract class AbstractC13874a {
    /* renamed from: a */
    public static ApiException m49189a(Status status) {
        return status.m34014x0() ? new ResolvableApiException(status) : new ApiException(status);
    }
}
