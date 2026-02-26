package io.appmetrica.analytics.networktasks.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.networktasks.impl.C16809c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class FullUrlFormer<T> {

    /* renamed from: a */
    private List f49094a = new ArrayList();

    /* renamed from: b */
    private int f49095b = -1;

    /* renamed from: c */
    private String f49096c;

    /* renamed from: d */
    private final IParamsAppender f49097d;

    /* renamed from: e */
    private final ConfigProvider f49098e;

    public FullUrlFormer(@NonNull IParamsAppender<T> iParamsAppender, @NonNull ConfigProvider<T> configProvider) {
        this.f49097d = iParamsAppender;
        this.f49098e = configProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void buildAndSetFullHostUrl() {
        Uri.Builder builderBuildUpon = Uri.parse((String) this.f49094a.get(this.f49095b)).buildUpon();
        this.f49097d.appendParams(builderBuildUpon, this.f49098e.getConfig());
        this.f49096c = builderBuildUpon.build().toString();
    }

    @Nullable
    public List<String> getAllHosts() {
        return this.f49094a;
    }

    @Nullable
    public String getUrl() {
        return new C16809c(this.f49096c).f49068a;
    }

    public boolean hasMoreHosts() {
        return this.f49095b + 1 < this.f49094a.size();
    }

    public void incrementAttemptNumber() {
        this.f49095b++;
    }

    public void setHosts(@Nullable List<String> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f49094a = list;
    }
}
