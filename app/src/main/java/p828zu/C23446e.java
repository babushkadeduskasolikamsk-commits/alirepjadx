package p828zu;

import com.alipay.p087a.p088a.p089a.p090a.C8213s;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;
import p025av.AbstractC3096f;
import p315j$.util.Objects;

/* renamed from: zu.e */
/* loaded from: classes.dex */
public final class C23446e extends AbstractC23443b {

    /* renamed from: c */
    public int f69870c;

    /* renamed from: d */
    public Object f69871d;

    public C23446e(int i11, String str, Object obj) {
        super(str, obj);
        this.f69870c = i11;
    }

    @Override // p828zu.InterfaceC23447f
    /* renamed from: a */
    public final void mo74194a(Object obj) {
        this.f69871d = obj;
    }

    @Override // p828zu.InterfaceC23447f
    /* renamed from: a */
    public final byte[] mo74195a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f69871d != null) {
                arrayList.add(new BasicNameValuePair("extParam", AbstractC3096f.m14457a(this.f69871d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f69868a));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f69870c);
            arrayList.add(new BasicNameValuePair("id", sb2.toString()));
            Objects.toString(this.f69869b);
            Object obj = this.f69869b;
            arrayList.add(new BasicNameValuePair("requestData", obj == null ? "[]" : AbstractC3096f.m14457a(obj)));
            return URLEncodedUtils.format(arrayList, OConstant.UTF_8).getBytes();
        } catch (Exception e11) {
            StringBuilder sb3 = new StringBuilder("request  =");
            sb3.append(this.f69869b);
            sb3.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb3.append(e11);
            throw new C8213s(9, sb3.toString() == null ? "" : e11.getMessage(), e11);
        }
    }
}
