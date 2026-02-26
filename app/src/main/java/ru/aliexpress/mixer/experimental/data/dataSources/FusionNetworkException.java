package ru.aliexpress.mixer.experimental.data.dataSources;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/FusionNetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "", "message", "", "cause", "", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Throwable;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class FusionNetworkException extends Exception {

    @Nullable
    private final Integer code;

    public FusionNetworkException(@Nullable Integer num, @Nullable String str, @Nullable Throwable th2) {
        super(str, th2);
        this.code = num;
    }

    @Nullable
    public final Integer getCode() {
        return this.code;
    }
}
