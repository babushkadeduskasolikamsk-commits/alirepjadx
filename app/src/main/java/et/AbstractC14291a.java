package et;

import android.content.Context;
import com.aliexpress.module.share.service.IShareService;
import java.util.List;
import p140ct.C13834a;
import p140ct.C13839f;
import p548r9.AbstractC20694c;

/* renamed from: et.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14291a {

    /* renamed from: a */
    public IShareService f42216a = (IShareService) AbstractC20694c.getServiceInstance(IShareService.class);

    /* renamed from: a */
    public void m50437a(List list, Context context) {
        list.add(new C13834a(context));
        list.add(new C13839f(context));
        list.add(this.f42216a.getShareUnitFactory().buildMoreShareUnit(context));
    }

    /* renamed from: b */
    public abstract List mo50438b(Context context);
}
