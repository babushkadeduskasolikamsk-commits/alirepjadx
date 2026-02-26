package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class RequestDataHolder {

    /* renamed from: a */
    private NetworkTask.Method f49116a = NetworkTask.Method.GET;

    /* renamed from: b */
    private final HashMap f49117b = new HashMap();

    /* renamed from: c */
    private byte[] f49118c = null;

    /* renamed from: d */
    private Long f49119d;

    /* renamed from: e */
    private Integer f49120e;

    public void applySendTime(long j11) {
        this.f49119d = Long.valueOf(j11);
        this.f49120e = Integer.valueOf(((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(TimeUnit.MILLISECONDS.toSeconds(j11) * 1000) / 1000);
    }

    @NonNull
    public Map<String, List<String>> getHeaders() {
        return this.f49117b;
    }

    @NonNull
    public NetworkTask.Method getMethod() {
        return this.f49116a;
    }

    @Nullable
    public byte[] getPostData() {
        return this.f49118c;
    }

    @Nullable
    public Long getSendTimestamp() {
        return this.f49119d;
    }

    @Nullable
    public Integer getSendTimezoneSec() {
        return this.f49120e;
    }

    public void setHeader(@NonNull String str, @NonNull String... strArr) {
        this.f49117b.put(str, Arrays.asList(strArr));
    }

    public void setPostData(@Nullable byte[] bArr) {
        this.f49116a = NetworkTask.Method.POST;
        this.f49118c = bArr;
    }
}
