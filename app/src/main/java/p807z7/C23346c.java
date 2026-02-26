package p807z7;

import android.text.TextUtils;
import com.aliexpress.imagestrategy.util.AEImageUrlStrategy;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.taobao.accs.AccsClientConfig;
import java.util.HashMap;
import okhttp3.InterfaceC19693e;
import p211f8.C14453b;
import p670v7.InterfaceC22420a;
import tr.C21920c;

/* renamed from: z7.c */
/* loaded from: classes4.dex */
public class C23346c implements ModelLoader {

    /* renamed from: a */
    public final InterfaceC19693e.a f69497a;

    /* renamed from: b */
    public AEImageUrlStrategy f69498b;

    /* renamed from: c */
    public C21920c.a f69499c = C21920c.m69988l(AccsClientConfig.DEFAULT_CONFIGTAG);

    /* renamed from: d */
    public HashMap f69500d = new HashMap();

    /* renamed from: e */
    public ModelCache f69501e;

    public C23346c(InterfaceC19693e.a aVar, AEImageUrlStrategy aEImageUrlStrategy, ModelCache modelCache) {
        this.f69497a = aVar;
        this.f69498b = aEImageUrlStrategy;
        this.f69501e = modelCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bumptech.glide.load.model.ModelLoader.LoadData buildLoadData(p807z7.C23347d r18, int r19, int r20, p197ev.C14301e r21) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p807z7.C23346c.buildLoadData(z7.d, int, int, ev.e):com.bumptech.glide.load.model.ModelLoader$LoadData");
    }

    /* renamed from: b */
    public final C21920c.a m73872b(C23347d c23347d) {
        C14453b c14453b;
        C21920c.a aVar = this.f69499c;
        if (c23347d != null && (c14453b = c23347d.f69506a) != null && !TextUtils.isEmpty(c14453b.f42773m)) {
            String str = c23347d.f69506a.f42774n;
            if ("ProductDetailActivity".equals(str) || "AffProductDetailActivity".equals(str)) {
                return m73873c("detail");
            }
            if ("ProductListActivity".equals(str)) {
                return m73873c("search");
            }
            if ("MainActivity".equals(str)) {
                return m73873c("home");
            }
        }
        return aVar;
    }

    /* renamed from: c */
    public final C21920c.a m73873c(String str) {
        C21920c.a aVar = (C21920c.a) this.f69500d.get(str);
        if (aVar != null) {
            return aVar;
        }
        C21920c.a aVarM69988l = C21920c.m69988l(str);
        this.f69500d.put(str, aVarM69988l);
        return aVarM69988l;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean handles(C23347d c23347d) {
        return true;
    }

    /* renamed from: z7.c$a */
    public static class a implements ModelLoaderFactory {

        /* renamed from: a */
        public InterfaceC19693e.a f69502a;

        /* renamed from: b */
        public InterfaceC22420a f69503b;

        /* renamed from: c */
        public AEImageUrlStrategy f69504c;

        /* renamed from: d */
        public ModelCache f69505d;

        public a(InterfaceC22420a interfaceC22420a, AEImageUrlStrategy aEImageUrlStrategy, ModelCache modelCache) {
            this.f69503b = interfaceC22420a;
            this.f69504c = aEImageUrlStrategy;
            this.f69505d = modelCache;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory) {
            InterfaceC22420a interfaceC22420a;
            if (this.f69502a == null && (interfaceC22420a = this.f69503b) != null) {
                this.f69502a = (InterfaceC19693e.a) interfaceC22420a.mo29856a();
            }
            return new C23346c(this.f69502a, this.f69504c, this.f69505d);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }
    }
}
