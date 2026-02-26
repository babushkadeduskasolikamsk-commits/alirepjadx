package u20;

import java.util.Map;

/* renamed from: u20.b */
/* loaded from: classes5.dex */
public final class C21975b extends AbstractC21981h {

    /* renamed from: a */
    public Integer f65406a;

    /* renamed from: b */
    public Map f65407b;

    @Override // u20.AbstractC21981h
    /* renamed from: a */
    public final AbstractC21981h mo70150a(int i11) {
        this.f65406a = Integer.valueOf(i11);
        return this;
    }

    @Override // u20.AbstractC21981h
    /* renamed from: b */
    public final AbstractC21981h mo70151b(Map map) {
        if (map == null) {
            throw new NullPointerException("Null splitInstallErrorCodeByModule");
        }
        this.f65407b = map;
        return this;
    }

    @Override // u20.AbstractC21981h
    /* renamed from: c */
    public final AbstractC21982i mo70152c() {
        if (this.f65407b != null) {
            return new C21978e(this.f65406a, this.f65407b, null);
        }
        throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
    }

    @Override // u20.AbstractC21981h
    /* renamed from: d */
    public final Map mo70153d() {
        Map map = this.f65407b;
        if (map != null) {
            return map;
        }
        throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
    }
}
