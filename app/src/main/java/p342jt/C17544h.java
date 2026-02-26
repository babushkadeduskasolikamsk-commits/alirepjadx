package p342jt;

import android.app.Activity;
import android.app.FragmentTransaction;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.pojo.GetAECodeResult;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.accs.common.Constants;
import gt.C14954a;
import java.util.HashMap;
import p166dt.InterfaceC14080c;
import p565rt.DialogFragmentC20871c;
import p607sp.AbstractC21585b;
import p754xq.AbstractC23033g;
import p789yp.InterfaceC23253b;

/* renamed from: jt.h */
/* loaded from: classes4.dex */
public class C17544h extends AbstractC23033g {

    /* renamed from: d */
    public InterfaceC14080c f50676d;

    /* renamed from: e */
    public DialogFragmentC20871c f50677e;

    public C17544h(InterfaceC23253b interfaceC23253b) {
        super(interfaceC23253b);
    }

    @Override // p754xq.AbstractC23033g
    /* renamed from: d */
    public void mo57296d(BusinessResult businessResult) {
        DialogFragmentC20871c dialogFragmentC20871c;
        if (!businessResult.isSuccessful() || businessResult.getData() == null) {
            if (90003 != businessResult.f25195id || (dialogFragmentC20871c = this.f50677e) == null) {
                return;
            }
            dialogFragmentC20871c.dismissAllowingStateLoss();
            return;
        }
        if (90003 == businessResult.f25195id) {
            DialogFragmentC20871c dialogFragmentC20871c2 = this.f50677e;
            if (dialogFragmentC20871c2 != null) {
                dialogFragmentC20871c2.dismissAllowingStateLoss();
            }
            GetAECodeResult getAECodeResult = (GetAECodeResult) businessResult.getData();
            if (this.f50676d == null || TextUtils.isEmpty(getAECodeResult.result)) {
                return;
            }
            this.f50676d.mo49750a(getAECodeResult.result);
        }
    }

    /* renamed from: f */
    public void m57297f(Activity activity, String str, String str2, String str3, InterfaceC14080c interfaceC14080c) {
        String snsNameByPkgId = ShareConstants.getSnsNameByPkgId(str3);
        this.f50677e = new DialogFragmentC20871c();
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(this.f50677e, "request-for-aecode");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.f50676d = interfaceC14080c;
        m72953b(90003, m57298g(str, snsNameByPkgId, str2));
    }

    /* renamed from: g */
    public final C14954a m57298g(String str, String str2, String str3) {
        C14954a c14954a = new C14954a();
        c14954a.m52330g(str);
        c14954a.m52332i(str2);
        HashMap map = new HashMap();
        map.put(Constants.KEY_PACKAGE_NAME, AbstractC21585b.b.m69235a());
        map.put("clientVersion", AbstractC21585b.b.m69236b());
        map.put("businessType", str3);
        c14954a.m52331h(JSON.toJSONString(map));
        return c14954a;
    }
}
