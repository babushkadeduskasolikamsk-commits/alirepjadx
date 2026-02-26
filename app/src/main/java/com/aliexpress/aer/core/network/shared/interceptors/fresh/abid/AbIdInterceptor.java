package com.aliexpress.aer.core.network.shared.interceptors.fresh.abid;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.shared.interceptors.common.MixerAbIdUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18384i;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19767v;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p315j$.util.Objects;
import p460og.C19661b;
import pg.InterfaceC20182a;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AbIdInterceptor extends AerInterceptor {

    @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/fresh/abid/AbIdInterceptor$AbIdRequestNoHeaderException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "message", "Lokhttp3/a0;", "Lcom/aliexpress/aer/core/network/network/OkResponse;", "abidResponse", "<init>", "(Ljava/lang/String;Lokhttp3/a0;)V", "Lokhttp3/a0;", "getAbidResponse", "()Lokhttp3/a0;", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class AbIdRequestNoHeaderException extends Exception {

        @Nullable
        private final C19687a0 abidResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbIdRequestNoHeaderException(@NotNull String message, @Nullable C19687a0 c19687a0) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
            this.abidResponse = c19687a0;
        }

        @Nullable
        public final C19687a0 getAbidResponse() {
            return this.abidResponse;
        }
    }

    /* renamed from: f */
    public final C19687a0 m21271f(C19770y c19770y) {
        return new C19687a0.a().m62888r(c19770y).m62872b(AbstractC19689b0.f57722b.m62897a("{}", C19767v.f58299g.m63552a(MimeType.JSON))).m62883m("AB_ID_NO_RESPONSE").m62886p(Protocol.HTTP_2).m62877g(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED).m62873c();
    }

    /* renamed from: g */
    public final String m21272g(Map map, String str) {
        String str2;
        Iterator it = map.entrySet().iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (StringsKt.equals((String) entry.getKey(), str, true)) {
                str2 = (String) entry.getValue();
            }
        } while (str2 == null);
        return str2;
    }

    /* renamed from: h */
    public final InterfaceC20182a m21273h() {
        return C19661b.f57648a.m62785d();
    }

    /* renamed from: i */
    public final void m21274i() {
        AbstractC18384i.m58950b(null, new AbIdInterceptor$requestAbId$1(this, null), 1, null);
    }

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (m21273h().mo64656b() == null) {
            try {
                MixerAbIdUtils mixerAbIdUtils = MixerAbIdUtils.f18055a;
                mixerAbIdUtils.m21202d().lock();
                if (mixerAbIdUtils.m21203e().mo64656b() == null) {
                    try {
                        m21274i();
                        Unit unit = Unit.INSTANCE;
                        mixerAbIdUtils.m21202d().unlock();
                    } finally {
                        mixerAbIdUtils.m21202d().unlock();
                    }
                }
            } catch (AbIdRequestNoHeaderException e11) {
                Objects.toString(chain.mo57731b().m63666l());
                C19687a0 abidResponse = e11.getAbidResponse();
                return abidResponse == null ? m21271f(chain.mo57731b()) : abidResponse;
            }
        }
        C19687a0 c19687a0Mo57730a = chain.mo57730a(chain.mo57731b());
        m21275j(c19687a0Mo57730a);
        return c19687a0Mo57730a;
    }

    /* renamed from: j */
    public final void m21275j(C19687a0 c19687a0) {
        String strM21272g = m21272g(MapsKt.toMap(c19687a0.m62868n()), "x-aer-abid");
        if (strM21272g != null) {
            m21273h().mo64655a(strM21272g);
            MixerAbIdUtils.f18055a.m21204h(strM21272g);
        }
    }

    /* renamed from: k */
    public final Void m21276k(Response response) throws AbIdRequestNoHeaderException {
        C19687a0 okResponse = response.getRaw().getOkResponse();
        AbIdRequestNoHeaderException abIdRequestNoHeaderException = new AbIdRequestNoHeaderException("Cancelled", okResponse != null ? m21279n(okResponse, response.getRaw().getBody()) : null);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, abIdRequestNoHeaderException, null, 2, null);
        throw abIdRequestNoHeaderException;
    }

    /* renamed from: l */
    public final Void m21277l(Response response) throws AbIdRequestNoHeaderException {
        String str = "Some error " + response.getResult();
        C19687a0 okResponse = response.getRaw().getOkResponse();
        AbIdRequestNoHeaderException abIdRequestNoHeaderException = new AbIdRequestNoHeaderException(str, okResponse != null ? m21279n(okResponse, response.getRaw().getBody()) : null);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, abIdRequestNoHeaderException, null, 2, null);
        throw abIdRequestNoHeaderException;
    }

    /* renamed from: m */
    public final Void m21278m(Response response) throws AbIdRequestNoHeaderException {
        C19687a0 c19687a0M21279n;
        C19687a0.a aVarM62852E;
        C19687a0.a aVarM62877g;
        C19687a0 okResponse = response.getRaw().getOkResponse();
        AbIdRequestNoHeaderException abIdRequestNoHeaderException = new AbIdRequestNoHeaderException("Response doesn't contain x-aer-abid header", (okResponse == null || (c19687a0M21279n = m21279n(okResponse, response.getRaw().getBody())) == null || (aVarM62852E = c19687a0M21279n.m62852E()) == null || (aVarM62877g = aVarM62852E.m62877g(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED)) == null) ? null : aVarM62877g.m62873c());
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, abIdRequestNoHeaderException, null, 2, null);
        throw abIdRequestNoHeaderException;
    }

    /* renamed from: n */
    public final C19687a0 m21279n(C19687a0 c19687a0, String str) {
        return c19687a0.m62852E().m62872b(AbstractC19689b0.f57722b.m62897a(str, C19767v.f58299g.m63552a(MimeType.JSON))).m62873c();
    }
}
