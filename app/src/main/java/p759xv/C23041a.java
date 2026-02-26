package p759xv;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.p125uc.webview.export.extension.UCCore;
import p198ew.AbstractC14305a;
import p198ew.AbstractC14307c;
import p687vv.C22591b;

/* renamed from: xv.a */
/* loaded from: classes4.dex */
public class C23041a {

    /* renamed from: a */
    public Context f68403a;

    /* renamed from: b */
    public C22591b f68404b;

    public C23041a(Context context, C22591b c22591b) {
        this.f68403a = context;
        this.f68404b = c22591b;
    }

    /* renamed from: a */
    public boolean m72962a(Authorization.Request request, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || request == null || this.f68403a == null || !request.checkArgs()) {
            return false;
        }
        AbstractC14307c.m50457b(request);
        Bundle bundle = new Bundle();
        request.toBundle(bundle);
        bundle.putString("_bytedance_params_client_key", this.f68404b.f67188a);
        bundle.putString("_bytedance_params_type_caller_package", this.f68403a.getPackageName());
        bundle.putString("__bytedance_base_caller_version", "1");
        if (TextUtils.isEmpty(request.callerLocalEntry)) {
            bundle.putString("_bytedance_params_from_entry", AbstractC14305a.m50452a(this.f68403a.getPackageName(), str3));
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, AbstractC14305a.m50452a(str, str2)));
        intent.putExtras(bundle);
        if (this.f68403a instanceof Application) {
            intent.addFlags(268435456);
        }
        intent.addFlags(32768);
        intent.addFlags(67108864);
        intent.addFlags(UCCore.VERIFY_POLICY_PAK_QUICK);
        try {
            this.f68403a.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public boolean m72963b(Class cls, Authorization.Request request) {
        if (request == null || this.f68403a == null || !request.checkArgs()) {
            return false;
        }
        AbstractC14307c.m50457b(request);
        Bundle bundle = new Bundle();
        request.toBundle(bundle);
        bundle.putString("_bytedance_params_client_key", this.f68404b.f67188a);
        bundle.putString("_bytedance_params_type_caller_package", this.f68403a.getPackageName());
        bundle.putString("__bytedance_base_caller_version", "1");
        Intent intent = new Intent(this.f68403a, (Class<?>) cls);
        intent.putExtras(bundle);
        if (this.f68403a instanceof Application) {
            intent.addFlags(268435456);
        }
        intent.addFlags(32768);
        intent.addFlags(67108864);
        intent.addFlags(UCCore.VERIFY_POLICY_PAK_QUICK);
        try {
            this.f68403a.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
