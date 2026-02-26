package com.p117my.tracker.recsys;

import android.os.Handler;
import com.p117my.tracker.obfuscated.C12650d;
import com.p117my.tracker.recsys.OfferRequest;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class OfferRequestBuilder {

    /* renamed from: a */
    private final String f38469a;

    /* renamed from: e */
    private OfferRequest.OnCompleteListener f38473e;

    /* renamed from: b */
    private final List<String> f38470b = new ArrayList();

    /* renamed from: c */
    private String f38471c = null;

    /* renamed from: d */
    private Boolean f38472d = null;

    /* renamed from: f */
    private Handler f38474f = C12650d.f37947a;

    private OfferRequestBuilder(String str) {
        this.f38469a = str;
    }

    public static OfferRequestBuilder newBuilder(String str) {
        return new OfferRequestBuilder(str);
    }

    public OfferRequest build() {
        return new OfferRequest(this.f38469a, this.f38470b, this.f38471c, this.f38472d, this.f38473e, this.f38474f);
    }

    public OfferRequestBuilder withData(String str) {
        this.f38471c = str;
        return this;
    }

    public OfferRequestBuilder withHandler(Handler handler) {
        this.f38474f = handler;
        return this;
    }

    public OfferRequestBuilder withPlacementIds(String... strArr) {
        if (!this.f38470b.isEmpty()) {
            this.f38470b.clear();
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (str != null && !this.f38470b.contains(str)) {
                    this.f38470b.add(str);
                }
            }
        }
        return this;
    }

    public OfferRequestBuilder withRequestListener(OfferRequest.OnCompleteListener onCompleteListener) {
        this.f38473e = onCompleteListener;
        return this;
    }

    public OfferRequestBuilder withReset(boolean z11) {
        this.f38472d = Boolean.valueOf(z11);
        return this;
    }
}
