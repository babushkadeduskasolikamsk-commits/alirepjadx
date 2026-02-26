package com.aliexpress.module.share.p086ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.aliexpress.module.share.service.ShareConstants;
import p565rt.DialogC20869a;
import p565rt.DialogC20870b;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes4.dex */
public class AECodeTipsActivity extends CoreActivity {

    /* renamed from: D */
    public DialogC20869a f24858D;

    /* renamed from: E */
    public DialogC20870b f24859E;

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("type");
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
            return;
        }
        if (stringExtra.equals("copy_aecode_success")) {
            DialogC20869a dialogC20869a = new DialogC20869a(this, this);
            this.f24858D = dialogC20869a;
            dialogC20869a.show();
        } else {
            if (!stringExtra.equals("got_aecode")) {
                finish();
                return;
            }
            DialogC20870b dialogC20870b = new DialogC20870b(this, this, intent.getStringExtra(ShareConstants.SHARE_TITLE), intent.getStringExtra("url"));
            this.f24859E = dialogC20870b;
            dialogC20870b.show();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("type");
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
            return;
        }
        if (stringExtra.equals("copy_aecode_success")) {
            DialogC20869a dialogC20869a = new DialogC20869a(this, this);
            this.f24858D = dialogC20869a;
            dialogC20869a.show();
            return;
        }
        if (!stringExtra.equals("got_aecode")) {
            finish();
            return;
        }
        String stringExtra2 = intent.getStringExtra(ShareConstants.SHARE_TITLE);
        String stringExtra3 = intent.getStringExtra("url");
        DialogC20869a dialogC20869a2 = this.f24858D;
        if (dialogC20869a2 != null) {
            dialogC20869a2.hide();
        }
        DialogC20870b dialogC20870b = this.f24859E;
        if (dialogC20870b != null) {
            dialogC20870b.m66765d(stringExtra2, stringExtra3);
            return;
        }
        DialogC20870b dialogC20870b2 = new DialogC20870b(this, this, stringExtra2, stringExtra3);
        this.f24859E = dialogC20870b2;
        dialogC20870b2.show();
    }
}
