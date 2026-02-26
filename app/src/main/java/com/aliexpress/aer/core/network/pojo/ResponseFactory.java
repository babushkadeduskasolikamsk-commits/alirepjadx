package com.aliexpress.aer.core.network.pojo;

import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.exceptions.NetworkUnexpectedCaseException;
import com.aliexpress.aer.core.network.pojo.Result;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\u0012\u001a\f\u0012\b\u0012\u0006\b\u0002\u0018\u00018\u00000\u0005\"\u0004\b\u0000\u0010\u00042\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\u0010\u000f\u001a\u0004\u0018\u00018\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013JY\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00162\b\u0010\u000f\u001a\u0004\u0018\u00018\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r¢\u0006\u0004\b\u0012\u0010\u0018J/\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00042\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r¢\u0006\u0004\b\u0019\u0010\u001bJ)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001d\u0010\u001aJI\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r¢\u0006\u0004\b\u001d\u0010\u001bJ)\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b \u0010\u001aJI\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r¢\u0006\u0004\b \u0010\u001bJ3\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\u0010!\u001a\u0004\u0018\u00010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b#\u0010\u0013J)\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\u0010\"\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010\u001aJ%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b9¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/ResponseFactory;", "", "<init>", "()V", "T", "Lcom/aliexpress/aer/core/network/pojo/Response;", "cancelled", "()Lcom/aliexpress/aer/core/network/pojo/Response;", "", "throwable", "somethingWentWrong", "(Ljava/lang/Throwable;)Lcom/aliexpress/aer/core/network/pojo/Response;", "Lokhttp3/a0;", "Lcom/aliexpress/aer/core/network/network/OkResponse;", "response", "data", "", Constants.MessagePayloadKeys.RAW_DATA, "successWithData", "(Lokhttp3/a0;Ljava/lang/Object;Ljava/lang/String;)Lcom/aliexpress/aer/core/network/pojo/Response;", "", "responseCode", "", "responseHeaders", "(ILjava/util/Map;Ljava/lang/Object;Ljava/lang/String;Lokhttp3/a0;)Lcom/aliexpress/aer/core/network/pojo/Response;", "successNoData", "(Lokhttp3/a0;Ljava/lang/String;)Lcom/aliexpress/aer/core/network/pojo/Response;", "(ILjava/util/Map;Ljava/lang/String;Lokhttp3/a0;)Lcom/aliexpress/aer/core/network/pojo/Response;", "", "deserializationError", "readError", "(Lokhttp3/a0;Ljava/lang/Throwable;)Lcom/aliexpress/aer/core/network/pojo/Response;", "notSuccessful", "error", "rawResponseData", "withErrorObject", "unexpectedResult", "(ILjava/lang/String;)Lcom/aliexpress/aer/core/network/pojo/Response;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class ResponseFactory {

    @NotNull
    public static final ResponseFactory INSTANCE = new ResponseFactory();

    private ResponseFactory() {
    }

    @NotNull
    public final <T> Response<T> cancelled() {
        return new Response<>(Result.Other.Cancelled.INSTANCE, new Raw(0, "", MapsKt.emptyMap(), null));
    }

    @NotNull
    public final Response deserializationError(@NotNull C19687a0 response, @Nullable String rawData) {
        Intrinsics.checkNotNullParameter(response, "response");
        return deserializationError(response.m62863g(), MapsKt.toMap(response.m62868n()), rawData, response);
    }

    @NotNull
    public final Response notSuccessful(@NotNull C19687a0 response, @Nullable String rawData) {
        Intrinsics.checkNotNullParameter(response, "response");
        return notSuccessful(response.m62863g(), MapsKt.toMap(response.m62868n()), rawData, response);
    }

    @NotNull
    public final Response readError(@NotNull C19687a0 response, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(response, "response");
        return new Response(new Result.Error.ReadError(throwable), new Raw(response.m62863g(), "", MapsKt.toMap(response.m62868n()), response));
    }

    @NotNull
    public final <T> Response<T> somethingWentWrong(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return new Response<>(new Result.Error.SomethingWentWrong(throwable), new Raw(0, "", MapsKt.emptyMap(), null));
    }

    @NotNull
    public final <T> Response<T> successNoData(@NotNull C19687a0 response, @Nullable String rawData) {
        Intrinsics.checkNotNullParameter(response, "response");
        return successNoData(response.m62863g(), MapsKt.toMap(response.m62868n()), rawData, response);
    }

    @NotNull
    public final <T> Response<T> successWithData(@NotNull C19687a0 response, @Nullable T data, @Nullable String rawData) {
        Intrinsics.checkNotNullParameter(response, "response");
        return successWithData(response.m62863g(), MapsKt.toMap(response.m62868n()), data, rawData, response);
    }

    @NotNull
    public final Response unexpectedResult(@NotNull C19687a0 response, @Nullable String rawResponseData) {
        Intrinsics.checkNotNullParameter(response, "response");
        NetworkUnexpectedCaseException networkUnexpectedCaseException = new NetworkUnexpectedCaseException(response + ", response: " + rawResponseData);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, networkUnexpectedCaseException, null, 2, null);
        Result.Error.SomethingWentWrong somethingWentWrong = new Result.Error.SomethingWentWrong(networkUnexpectedCaseException);
        int iM62863g = response.m62863g();
        if (rawResponseData == null) {
            rawResponseData = "";
        }
        return new Response(somethingWentWrong, new Raw(iM62863g, rawResponseData, MapsKt.emptyMap(), response));
    }

    @NotNull
    public final Response withErrorObject(@NotNull C19687a0 response, @Nullable Object error, @Nullable String rawResponseData) {
        Intrinsics.checkNotNullParameter(response, "response");
        Result.Error.HasErrorObject hasErrorObject = new Result.Error.HasErrorObject(error);
        int iM62863g = response.m62863g();
        if (rawResponseData == null) {
            rawResponseData = "";
        }
        return new Response(hasErrorObject, new Raw(iM62863g, rawResponseData, MapsKt.toMap(response.m62868n()), response));
    }

    @NotNull
    public final Response deserializationError(int responseCode, @NotNull Map<String, String> responseHeaders, @Nullable String rawData, @Nullable C19687a0 response) {
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        Result.Error.DeserializationError deserializationError = Result.Error.DeserializationError.INSTANCE;
        if (rawData == null) {
            rawData = "";
        }
        return new Response(deserializationError, new Raw(responseCode, rawData, responseHeaders, response));
    }

    @NotNull
    public final Response notSuccessful(int responseCode, @NotNull Map<String, String> responseHeaders, @Nullable String rawData, @Nullable C19687a0 response) {
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        Result.Error.NotSuccessful notSuccessful = Result.Error.NotSuccessful.INSTANCE;
        if (rawData == null) {
            rawData = "";
        }
        return new Response(notSuccessful, new Raw(responseCode, rawData, responseHeaders, response));
    }

    @NotNull
    public final <T> Response<T> successNoData(int responseCode, @NotNull Map<String, String> responseHeaders, @Nullable String rawData, @Nullable C19687a0 response) {
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        Result.Success success = new Result.Success(null);
        if (rawData == null) {
            rawData = "";
        }
        return new Response<>(success, new Raw(responseCode, rawData, responseHeaders, response));
    }

    @NotNull
    public final <T> Response<T> successWithData(int responseCode, @NotNull Map<String, String> responseHeaders, @Nullable T data, @Nullable String rawData, @Nullable C19687a0 response) {
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        Result.Success success = new Result.Success(data);
        if (rawData == null) {
            rawData = "";
        }
        return new Response<>(success, new Raw(responseCode, rawData, responseHeaders, response));
    }

    @NotNull
    public final Response unexpectedResult(int responseCode, @Nullable String rawResponseData) {
        NetworkUnexpectedCaseException networkUnexpectedCaseException = new NetworkUnexpectedCaseException("responseCode: " + responseCode + ", response: " + rawResponseData);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, networkUnexpectedCaseException, null, 2, null);
        Result.Error.SomethingWentWrong somethingWentWrong = new Result.Error.SomethingWentWrong(networkUnexpectedCaseException);
        if (rawResponseData == null) {
            rawResponseData = "";
        }
        return new Response(somethingWentWrong, new Raw(responseCode, rawResponseData, MapsKt.emptyMap(), null));
    }
}
