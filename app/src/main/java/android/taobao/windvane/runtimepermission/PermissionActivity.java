package android.taobao.windvane.runtimepermission;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.core.app.AbstractC1528b;
import com.alibaba.wireless.security.SecExceptionCode;
import p028b0.AbstractC3127a;

/* loaded from: classes3.dex */
public class PermissionActivity extends Activity implements AbstractC1528b.h {

    /* renamed from: android.taobao.windvane.runtimepermission.PermissionActivity$a */
    public class DialogInterfaceOnClickListenerC0399a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f1071a;

        public DialogInterfaceOnClickListenerC0399a(String[] strArr) {
            this.f1071a = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC1528b.m6729x(PermissionActivity.this, this.f1071a, 0);
            dialogInterface.dismiss();
        }
    }

    /* renamed from: a */
    public final void m1082a(String[] strArr, String str) {
        if (m1083b(strArr) && !TextUtils.isEmpty(str)) {
            new AlertDialog.Builder(this).setPositiveButton("我知道了", new DialogInterfaceOnClickListenerC0399a(strArr)).setMessage(str).setCancelable(false).show();
        } else {
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            AbstractC1528b.m6729x(this, strArr, 0);
        }
    }

    /* renamed from: b */
    public final boolean m1083b(String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                if (AbstractC1528b.m6731z(this, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 123) {
            AbstractC3127a.m14572c(i11, i12, intent);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        try {
            frameLayout.setAlpha(0.0f);
        } catch (Throwable unused) {
        }
        setContentView(frameLayout);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("permissions");
        String stringExtra = getIntent().getStringExtra("explain");
        if (stringArrayExtra == null || stringArrayExtra.length != 1 || !stringArrayExtra[0].equals("android.permission.SYSTEM_ALERT_WINDOW")) {
            m1082a(stringArrayExtra, stringExtra);
            return;
        }
        startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        return true;
    }

    @Override // android.app.Activity, androidx.core.app.AbstractC1528b.h
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        if (i11 == 0) {
            AbstractC3127a.m14573d(i11, strArr, iArr);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
