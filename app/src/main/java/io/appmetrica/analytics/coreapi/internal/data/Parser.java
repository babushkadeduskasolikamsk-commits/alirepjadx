package io.appmetrica.analytics.coreapi.internal.data;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00032\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\b"}, m57991d2 = {"Lio/appmetrica/analytics/coreapi/internal/data/Parser;", "IN", "OUT", "", "parse", Constants.MessagePayloadKeys.RAW_DATA, "(Ljava/lang/Object;)Ljava/lang/Object;", "parseOrNull", "core-api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public interface Parser<IN, OUT> {

    @Metadata(m57992k = 3, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        public static <IN, OUT> OUT parseOrNull(@NotNull Parser<? super IN, ? extends OUT> parser, IN in2) {
            OUT out;
            try {
                Result.Companion companion = Result.INSTANCE;
                out = (OUT) Result.m74317constructorimpl(parser.parse(in2));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                out = (OUT) Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(out)) {
                return null;
            }
            return out;
        }
    }

    @NotNull
    OUT parse(IN rawData);

    @Nullable
    OUT parseOrNull(IN rawData);
}
