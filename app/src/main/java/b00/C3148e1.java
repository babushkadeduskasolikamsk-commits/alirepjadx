package b00;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.google.android.gms.common.Feature;
import d00.AbstractC13904k;

/* renamed from: b00.e1 */
/* loaded from: classes.dex */
public final class C3148e1 {

    /* renamed from: a */
    public final C3133b f11403a;

    /* renamed from: b */
    public final Feature f11404b;

    public /* synthetic */ C3148e1(C3133b c3133b, Feature feature, byte[] bArr) {
        this.f11403a = c3133b;
        this.f11404b = feature;
    }

    /* renamed from: a */
    public final /* synthetic */ C3133b m14666a() {
        return this.f11403a;
    }

    /* renamed from: b */
    public final /* synthetic */ Feature m14667b() {
        return this.f11404b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3148e1) {
            C3148e1 c3148e1 = (C3148e1) obj;
            if (AbstractC13904k.m49313a(this.f11403a, c3148e1.f11403a) && AbstractC13904k.m49313a(this.f11404b, c3148e1.f11404b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(this.f11403a, this.f11404b);
    }

    public final String toString() {
        return AbstractC13904k.m49315c(this).m49316a(ExperimentGroupDO.COLUMN_KEY, this.f11403a).m49316a("feature", this.f11404b).toString();
    }
}
