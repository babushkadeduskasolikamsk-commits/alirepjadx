package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.p303io.Compressor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseParser;
import java.io.IOException;

/* loaded from: classes6.dex */
public class SendingDataTaskHelper {

    /* renamed from: a */
    private final RequestBodyEncrypter f49125a;

    /* renamed from: b */
    private final Compressor f49126b;

    /* renamed from: c */
    private final TimeProvider f49127c;

    /* renamed from: d */
    private final RequestDataHolder f49128d;

    /* renamed from: e */
    private final ResponseDataHolder f49129e;

    /* renamed from: f */
    private final NetworkResponseHandler f49130f;

    public SendingDataTaskHelper(@NonNull RequestBodyEncrypter requestBodyEncrypter, @NonNull Compressor compressor, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull NetworkResponseHandler<DefaultResponseParser.Response> networkResponseHandler) {
        this(requestBodyEncrypter, compressor, new SystemTimeProvider(), requestDataHolder, responseDataHolder, networkResponseHandler);
    }

    public boolean isResponseValid() {
        DefaultResponseParser.Response response = (DefaultResponseParser.Response) this.f49130f.handle(this.f49129e);
        return response != null && "accepted".equals(response.mStatus);
    }

    public void onPerformRequest() {
        this.f49128d.applySendTime(this.f49127c.currentTimeMillis());
    }

    public boolean prepareAndSetPostData(@NonNull byte[] bArr) {
        byte[] bArrEncrypt;
        try {
            byte[] bArrCompress = this.f49126b.compress(bArr);
            if (bArrCompress != null && (bArrEncrypt = this.f49125a.encrypt(bArrCompress)) != null) {
                this.f49128d.setPostData(bArrEncrypt);
                return true;
            }
        } catch (IOException unused) {
        }
        return false;
    }

    public SendingDataTaskHelper(@NonNull RequestBodyEncrypter requestBodyEncrypter, @NonNull Compressor compressor, @NonNull TimeProvider timeProvider, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull NetworkResponseHandler<DefaultResponseParser.Response> networkResponseHandler) {
        this.f49125a = requestBodyEncrypter;
        this.f49126b = compressor;
        this.f49127c = timeProvider;
        this.f49128d = requestDataHolder;
        this.f49129e = responseDataHolder;
        this.f49130f = networkResponseHandler;
    }
}
