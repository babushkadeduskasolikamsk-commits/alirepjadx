package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.network.internal.Response;
import io.appmetrica.analytics.networktasks.impl.C16807a;
import java.util.List;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes6.dex */
public class CacheControlHttpsConnectionPerformer {

    /* renamed from: a */
    private final C16807a f49085a;

    /* renamed from: b */
    private final SSLSocketFactory f49086b;

    public interface Client {
        @Nullable
        String getOldETag();

        void onError();

        void onNotModified();

        void onResponse(@NonNull String str, @NonNull byte[] bArr);
    }

    public CacheControlHttpsConnectionPerformer(@Nullable SSLSocketFactory sSLSocketFactory) {
        this(new C16807a(), sSLSocketFactory);
    }

    public void performConnection(@NonNull String str, @NonNull Client client) {
        Response responseM55676a;
        int code;
        String str2;
        try {
            C16807a c16807a = this.f49085a;
            String oldETag = client.getOldETag();
            SSLSocketFactory sSLSocketFactory = this.f49086b;
            c16807a.getClass();
            responseM55676a = C16807a.m55676a(oldETag, str, sSLSocketFactory);
            code = responseM55676a.getCode();
        } catch (Throwable unused) {
        }
        if (code != 200) {
            if (code != 304) {
                client.onError();
                return;
            } else {
                client.onNotModified();
                return;
            }
        }
        List list = (List) CollectionUtils.getFromMapIgnoreCase(responseM55676a.getHeaders(), "ETag");
        if (list == null || list.size() <= 0 || (str2 = (String) list.get(0)) == null) {
            str2 = "";
        }
        client.onResponse(str2, responseM55676a.getResponseData());
    }

    public CacheControlHttpsConnectionPerformer(C16807a c16807a, SSLSocketFactory sSLSocketFactory) {
        this.f49085a = c16807a;
        this.f49086b = sSLSocketFactory;
    }
}
