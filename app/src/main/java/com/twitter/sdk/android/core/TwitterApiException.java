package com.twitter.sdk.android.core;

import android.text.TextUtils;
import com.google.gson.C12364d;
import com.google.gson.JsonSyntaxException;
import com.twitter.sdk.android.core.models.ApiError;
import com.twitter.sdk.android.core.models.ApiErrors;
import com.twitter.sdk.android.core.models.SafeListAdapter;
import com.twitter.sdk.android.core.models.SafeMapAdapter;
import retrofit2.C20800u;

/* loaded from: classes5.dex */
public class TwitterApiException extends TwitterException {
    public static final int DEFAULT_ERROR_CODE = 0;
    private final ApiError apiError;
    private final int code;
    private final C20800u response;
    private final C13057v twitterRateLimit;

    public TwitterApiException(C20800u c20800u) {
        this(c20800u, readApiError(c20800u), readApiRateLimit(c20800u), c20800u.m66601b());
    }

    public static String createExceptionMessage(int i11) {
        return "HTTP request failed, Status: " + i11;
    }

    public static ApiError parseApiError(String str) {
        try {
            ApiErrors apiErrors = (ApiErrors) new C12364d().m44621f(new SafeListAdapter()).m44621f(new SafeMapAdapter()).m44618c().m44585n(str, ApiErrors.class);
            if (apiErrors.errors.isEmpty()) {
                return null;
            }
            return apiErrors.errors.get(0);
        } catch (JsonSyntaxException e11) {
            C13051p.m46776g().mo46669e("Twitter", "Invalid json: " + str, e11);
            return null;
        }
    }

    public static ApiError readApiError(C20800u c20800u) {
        try {
            String strM63801U = c20800u.m66602d().mo29881j().mo63775A().clone().m63801U();
            if (TextUtils.isEmpty(strM63801U)) {
                return null;
            }
            return parseApiError(strM63801U);
        } catch (Exception e11) {
            C13051p.m46776g().mo46669e("Twitter", "Unexpected response", e11);
            return null;
        }
    }

    public static C13057v readApiRateLimit(C20800u c20800u) {
        return new C13057v(c20800u.m66603e());
    }

    public int getErrorCode() {
        ApiError apiError = this.apiError;
        if (apiError == null) {
            return 0;
        }
        return apiError.code;
    }

    public String getErrorMessage() {
        ApiError apiError = this.apiError;
        if (apiError == null) {
            return null;
        }
        return apiError.message;
    }

    public C20800u getResponse() {
        return this.response;
    }

    public int getStatusCode() {
        return this.code;
    }

    public C13057v getTwitterRateLimit() {
        return this.twitterRateLimit;
    }

    public TwitterApiException(C20800u c20800u, ApiError apiError, C13057v c13057v, int i11) {
        super(createExceptionMessage(i11));
        this.apiError = apiError;
        this.twitterRateLimit = c13057v;
        this.code = i11;
        this.response = c20800u;
    }
}
