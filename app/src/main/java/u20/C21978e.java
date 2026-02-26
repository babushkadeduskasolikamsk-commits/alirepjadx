package u20;

import java.util.Map;

/* renamed from: u20.e */
/* loaded from: classes5.dex */
public final class C21978e extends AbstractC21982i {

    /* renamed from: b */
    public final Integer f65411b;

    /* renamed from: c */
    public final Map f65412c;

    public /* synthetic */ C21978e(Integer num, Map map, AbstractC21977d abstractC21977d) {
        this.f65411b = num;
        this.f65412c = map;
    }

    @Override // u20.AbstractC21982i
    /* renamed from: a */
    public final Integer mo70159a() {
        return this.f65411b;
    }

    @Override // u20.AbstractC21982i
    /* renamed from: b */
    public final Map mo70160b() {
        return this.f65412c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC21982i) {
            AbstractC21982i abstractC21982i = (AbstractC21982i) obj;
            Integer num = this.f65411b;
            if (num != null ? num.equals(abstractC21982i.mo70159a()) : abstractC21982i.mo70159a() == null) {
                if (this.f65412c.equals(abstractC21982i.mo70160b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f65411b;
        return (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f65412c.hashCode();
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.f65411b + ", splitInstallErrorCodeByModule=" + String.valueOf(this.f65412c) + "}";
    }
}
