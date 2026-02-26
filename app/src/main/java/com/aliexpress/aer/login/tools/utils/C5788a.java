package com.aliexpress.aer.login.tools.utils;

import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.ResponseFactory;
import com.aliexpress.aer.core.network.shared.impl.response.MixerResponse;
import com.google.gson.reflect.TypeToken;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import p519qh.AbstractC20482e;

/* renamed from: com.aliexpress.aer.login.tools.utils.a */
/* loaded from: classes4.dex */
public final class C5788a {
    /* renamed from: a */
    public final MixerResponse m23346a(String str, Class cls) {
        try {
            return (MixerResponse) NetworkClientKt.f19856a.m44586o(str, TypeToken.m44862c(MixerResponse.class, cls).m44864e());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final boolean m23347b(MixerResponse mixerResponse) {
        return (mixerResponse != null ? mixerResponse.getData() : null) != null;
    }

    /* renamed from: c */
    public final boolean m23348c(MixerResponse mixerResponse) {
        return (mixerResponse != null ? mixerResponse.getError() : null) != null;
    }

    /* renamed from: d */
    public final Response m23349d(C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        return (mixerResponse != null ? mixerResponse.getError() : null) != null ? ResponseFactory.INSTANCE.withErrorObject(c19687a0, mixerResponse.getError(), str) : ResponseFactory.INSTANCE.notSuccessful(c19687a0, str);
    }

    /* renamed from: e */
    public final Response m23350e(Request request, C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        boolean zM65486c = AbstractC20482e.m65486c(request);
        if (zM65486c) {
            return m23354i(c19687a0, mixerResponse, str);
        }
        if (zM65486c) {
            throw new NoWhenBranchMatchedException();
        }
        return m23355j(c19687a0, mixerResponse, str);
    }

    /* renamed from: f */
    public final boolean m23351f(MixerResponse mixerResponse) {
        return (mixerResponse != null ? mixerResponse.getData() : null) == null;
    }

    /* renamed from: g */
    public final boolean m23352g(MixerResponse mixerResponse) {
        return mixerResponse == null;
    }

    /* renamed from: h */
    public final Response m23353h(Request request, C19687a0 response, String rawData) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        MixerResponse mixerResponseM23346a = m23346a(rawData, request.getResponseClass());
        boolean zM62851B0 = response.m62851B0();
        if (zM62851B0) {
            return m23350e(request, response, mixerResponseM23346a, rawData);
        }
        if (zM62851B0) {
            throw new NoWhenBranchMatchedException();
        }
        return m23349d(response, mixerResponseM23346a, rawData);
    }

    /* renamed from: i */
    public final Response m23354i(C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        if (m23352g(mixerResponse)) {
            return ResponseFactory.INSTANCE.deserializationError(c19687a0, str);
        }
        if (m23347b(mixerResponse)) {
            return ResponseFactory.INSTANCE.successWithData(c19687a0, mixerResponse != null ? mixerResponse.getData() : null, str);
        }
        if (m23348c(mixerResponse)) {
            return ResponseFactory.INSTANCE.withErrorObject(c19687a0, mixerResponse != null ? mixerResponse.getError() : null, str);
        }
        return m23351f(mixerResponse) ? ResponseFactory.INSTANCE.deserializationError(c19687a0, str) : ResponseFactory.INSTANCE.unexpectedResult(c19687a0, str);
    }

    /* renamed from: j */
    public final Response m23355j(C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        if (m23348c(mixerResponse)) {
            return ResponseFactory.INSTANCE.withErrorObject(c19687a0, mixerResponse != null ? mixerResponse.getError() : null, str);
        }
        return ResponseFactory.INSTANCE.successNoData(c19687a0, str);
    }
}
