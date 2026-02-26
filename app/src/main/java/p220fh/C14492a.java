package p220fh;

import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.ResponseFactory;
import com.aliexpress.aer.core.network.shared.util.OnDeserializationException;
import com.google.gson.Gson;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import p519qh.AbstractC20482e;
import p744xg.InterfaceC22988d;
import s30.C21415i;

/* renamed from: fh.a */
/* loaded from: classes.dex */
public final class C14492a implements InterfaceC22988d {

    /* renamed from: a */
    public final Gson f42851a;

    public C14492a(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f42851a = gson;
    }

    @Override // p744xg.InterfaceC22988d
    /* renamed from: a */
    public Response mo50997a(Request request, C19687a0 response, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Object objM50998b = m50998b(str, request.getResponseClass());
        boolean zM62851B0 = response.m62851B0();
        if (zM62851B0) {
            return m51000d(request, response, objM50998b, str);
        }
        if (zM62851B0) {
            throw new NoWhenBranchMatchedException();
        }
        return m50999c(response, str);
    }

    /* renamed from: b */
    public final Object m50998b(String str, Class cls) {
        try {
            return this.f42851a.m44585n(str, cls);
        } catch (Exception e11) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new OnDeserializationException(e11), null, 2, null);
            return null;
        }
    }

    /* renamed from: c */
    public final Response m50999c(C19687a0 c19687a0, String str) {
        return ResponseFactory.INSTANCE.notSuccessful(c19687a0, str);
    }

    /* renamed from: d */
    public final Response m51000d(Request request, C19687a0 c19687a0, Object obj, String str) {
        boolean zM65486c = AbstractC20482e.m65486c(request);
        if (zM65486c) {
            return m51002f(c19687a0, obj, str);
        }
        if (zM65486c) {
            throw new NoWhenBranchMatchedException();
        }
        return m51003g(c19687a0, str);
    }

    /* renamed from: e */
    public final boolean m51001e(Object obj) {
        return obj != null;
    }

    /* renamed from: f */
    public final Response m51002f(C19687a0 c19687a0, Object obj, String str) {
        boolean zM51001e = m51001e(obj);
        if (zM51001e) {
            return ResponseFactory.INSTANCE.successWithData(c19687a0, obj, str);
        }
        if (zM51001e) {
            throw new NoWhenBranchMatchedException();
        }
        return ResponseFactory.INSTANCE.deserializationError(c19687a0, str);
    }

    /* renamed from: g */
    public final Response m51003g(C19687a0 c19687a0, String str) {
        return ResponseFactory.INSTANCE.successNoData(c19687a0, str);
    }
}
