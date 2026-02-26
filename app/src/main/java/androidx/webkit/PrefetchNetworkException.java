package androidx.webkit;

@Profile$ExperimentalUrlPrefetch
/* loaded from: classes3.dex */
public class PrefetchNetworkException extends PrefetchException {
    public static final int NO_HTTP_RESPONSE_STATUS_CODE = 0;
    public final int httpResponseStatusCode;

    public PrefetchNetworkException(String str) {
        this(str, 0);
    }

    public PrefetchNetworkException(String str, int i11) {
        super(str);
        this.httpResponseStatusCode = i11;
    }

    public PrefetchNetworkException(int i11) {
        this.httpResponseStatusCode = i11;
    }

    public PrefetchNetworkException() {
        this(0);
    }
}
