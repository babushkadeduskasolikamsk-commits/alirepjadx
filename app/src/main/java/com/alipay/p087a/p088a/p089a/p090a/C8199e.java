package com.alipay.p087a.p088a.p089a.p090a;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* renamed from: com.alipay.a.a.a.a.e */
/* loaded from: classes4.dex */
public final class C8199e extends AbstractC8195a {

    /* renamed from: g */
    public InterfaceC8197c f25250g;

    public C8199e(InterfaceC8197c interfaceC8197c, Method method, int i11, String str, byte[] bArr, boolean z11) {
        super(method, i11, str, bArr, MimeType.FORM, z11);
        this.f25250g = interfaceC8197c;
    }

    @Override // com.alipay.p087a.p088a.p089a.p090a.InterfaceC8211q
    /* renamed from: a */
    public final Object mo30902a() {
        C8204j c8204j = new C8204j(this.f25250g.mo30897a());
        c8204j.f25272c = this.f25232b;
        c8204j.f25273d = this.f25235e;
        c8204j.f25276g = this.f25236f;
        c8204j.m30912c("id", String.valueOf(this.f25234d));
        c8204j.m30912c("operationType", this.f25233c);
        c8204j.m30912c("gzip", String.valueOf(this.f25250g.mo30900d()));
        c8204j.m30913d(new BasicHeader(CommonUrlParts.UUID, UUID.randomUUID().toString()));
        List list = this.f25250g.mo30899c().f25318b;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c8204j.m30913d((Header) it.next());
            }
        }
        Thread.currentThread().getId();
        c8204j.toString();
        try {
            AbstractC8210p abstractC8210p = (AbstractC8210p) this.f25250g.mo30898b().mo30910a(c8204j).get();
            if (abstractC8210p != null) {
                return abstractC8210p.m30933b();
            }
            throw new C8213s(9, "response is null");
        } catch (InterruptedException e11) {
            throw new C8213s(13, "", e11);
        } catch (CancellationException e12) {
            throw new C8213s(13, "", e12);
        } catch (ExecutionException e13) {
            Throwable cause = e13.getCause();
            if (cause == null || !(cause instanceof C8201g)) {
                throw new C8213s(9, "", e13);
            }
            C8201g c8201g = (C8201g) cause;
            int i11 = c8201g.f25256a;
            switch (i11) {
                case 1:
                    i11 = 2;
                    break;
                case 2:
                    i11 = 3;
                    break;
                case 3:
                    i11 = 4;
                    break;
                case 4:
                    i11 = 5;
                    break;
                case 5:
                    i11 = 6;
                    break;
                case 6:
                    i11 = 7;
                    break;
                case 7:
                    i11 = 8;
                    break;
                case 8:
                    i11 = 15;
                    break;
                case 9:
                    i11 = 16;
                    break;
            }
            throw new C8213s(Integer.valueOf(i11), c8201g.f25257b);
        }
    }
}
