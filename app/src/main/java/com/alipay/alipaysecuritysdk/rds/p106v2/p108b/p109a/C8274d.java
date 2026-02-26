package com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a;

import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.a.d */
/* loaded from: classes4.dex */
public final class C8274d extends AbstractC8277b {

    /* renamed from: a */
    private List<AbstractC8277b> f25435a;

    public C8274d() {
        this((byte) 0);
    }

    /* renamed from: a */
    public final void m31150a(AbstractC8277b abstractC8277b) {
        this.f25435a.add(abstractC8277b);
    }

    private C8274d(byte b11) {
        this.f25435a = new ArrayList();
    }

    /* renamed from: a */
    public final synchronized void m31151a(String str, boolean z11, double d11) {
        try {
            AbstractC8277b abstractC8277b = this.f25435a.get(r0.size() - 1);
            if (abstractC8277b instanceof C8271a) {
                ((C8271a) abstractC8277b).m31142b();
            } else if (abstractC8277b instanceof C8272b) {
                ((C8272b) abstractC8277b).m31145a(str);
            } else if (abstractC8277b instanceof C8273c) {
                ((C8273c) abstractC8277b).m31149b(z11);
            } else if (abstractC8277b instanceof C8276f) {
                ((C8276f) abstractC8277b).m31155a(d11);
            }
            this.f25435a.set(r3.size() - 1, abstractC8277b);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: a */
    public final /* synthetic */ Object mo31140a() {
        JSONArray jSONArray = new JSONArray();
        if (this.f25435a.size() > 15) {
            List<AbstractC8277b> list = this.f25435a;
            this.f25435a = list.subList(list.size() - 15, this.f25435a.size());
        }
        for (AbstractC8277b abstractC8277b : this.f25435a) {
            if (abstractC8277b != null) {
                jSONArray.put(abstractC8277b.mo31140a());
            }
        }
        return jSONArray;
    }
}
