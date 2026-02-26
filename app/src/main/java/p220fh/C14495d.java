package p220fh;

import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.ResponseFactory;
import com.aliexpress.aer.core.network.shared.impl.response.MixerResponse;
import com.aliexpress.aer.core.network.shared.util.OnDeserializationException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import p519qh.AbstractC20482e;
import p744xg.InterfaceC22988d;
import s30.C21415i;

/* renamed from: fh.d */
/* loaded from: classes.dex */
public final class C14495d implements InterfaceC22988d {

    /* renamed from: a */
    public final Gson f42854a;

    public C14495d(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f42854a = gson;
    }

    @Override // p744xg.InterfaceC22988d
    /* renamed from: a */
    public Response mo50997a(Request request, C19687a0 response, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        MixerResponse mixerResponseM51006b = m51006b(str, request.getResponseClass());
        boolean zM62851B0 = response.m62851B0();
        if (zM62851B0) {
            return m51010f(request, response, mixerResponseM51006b, str);
        }
        if (zM62851B0) {
            throw new NoWhenBranchMatchedException();
        }
        return m51009e(response, mixerResponseM51006b, str);
    }

    /* renamed from: b */
    public final MixerResponse m51006b(String str, Class cls) {
        try {
            return (MixerResponse) this.f42854a.m44586o(str, TypeToken.m44862c(MixerResponse.class, cls).m44864e());
        } catch (Exception e11) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new OnDeserializationException(e11), null, 2, null);
            return null;
        }
    }

    /* renamed from: c */
    public final boolean m51007c(MixerResponse mixerResponse) {
        return (mixerResponse != null ? mixerResponse.getData() : null) != null;
    }

    /* renamed from: d */
    public final boolean m51008d(MixerResponse mixerResponse) {
        return (mixerResponse != null ? mixerResponse.getError() : null) != null;
    }

    /* renamed from: e */
    public final Response m51009e(C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        return (mixerResponse != null ? mixerResponse.getError() : null) != null ? ResponseFactory.INSTANCE.withErrorObject(c19687a0, mixerResponse.getError(), str) : ResponseFactory.INSTANCE.notSuccessful(c19687a0, str);
    }

    /* renamed from: f */
    public final Response m51010f(Request request, C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        boolean zM65486c = AbstractC20482e.m65486c(request);
        if (zM65486c) {
            return m51013i(c19687a0, mixerResponse, str);
        }
        if (zM65486c) {
            throw new NoWhenBranchMatchedException();
        }
        return m51014j(c19687a0, mixerResponse, str);
    }

    /* renamed from: g */
    public final boolean m51011g(MixerResponse mixerResponse) {
        return (mixerResponse != null ? mixerResponse.getData() : null) == null;
    }

    /* renamed from: h */
    public final boolean m51012h(MixerResponse mixerResponse) {
        return mixerResponse == null;
    }

    /* renamed from: i */
    public final Response m51013i(C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        if (m51012h(mixerResponse)) {
            return ResponseFactory.INSTANCE.deserializationError(c19687a0, str);
        }
        if (m51007c(mixerResponse)) {
            return ResponseFactory.INSTANCE.successWithData(c19687a0, mixerResponse != null ? mixerResponse.getData() : null, str);
        }
        if (m51008d(mixerResponse)) {
            return ResponseFactory.INSTANCE.withErrorObject(c19687a0, mixerResponse != null ? mixerResponse.getError() : null, str);
        }
        return m51011g(mixerResponse) ? ResponseFactory.INSTANCE.deserializationError(c19687a0, str) : ResponseFactory.INSTANCE.unexpectedResult(c19687a0, str);
    }

    /* renamed from: j */
    public final Response m51014j(C19687a0 c19687a0, MixerResponse mixerResponse, String str) {
        if (m51008d(mixerResponse)) {
            return ResponseFactory.INSTANCE.withErrorObject(c19687a0, mixerResponse != null ? mixerResponse.getError() : null, str);
        }
        return ResponseFactory.INSTANCE.successNoData(c19687a0, str);
    }
}
