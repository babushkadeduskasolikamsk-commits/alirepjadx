package com.aliexpress.module.share.p086ui;

import android.app.Application;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.ImageView;
import androidx.appcompat.app.ActionBar;
import at.AbstractC3086a;
import at.AbstractC3087b;
import bt.AbstractC3450b;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.app.AbstractC8160a;
import p326j9.AbstractC17461k;

/* loaded from: classes4.dex */
public class AEQRCodeActivity extends AEBasicActivity {

    /* renamed from: p0 */
    public ImageView f24860p0;

    /* renamed from: q0 */
    public String f24861q0;

    /* renamed from: r0 */
    public String f24862r0;

    /* renamed from: s0 */
    public int f24863s0;

    /* renamed from: J2 */
    public final void m30333J2() {
        this.f24863s0 = getResources().getDisplayMetrics().widthPixels / 3;
        Bitmap bitmapM15339b = null;
        for (int i11 = 0; i11 < 2 && bitmapM15339b == null; i11++) {
            try {
                String str = this.f24861q0;
                int i12 = this.f24863s0;
                bitmapM15339b = AbstractC3450b.m15339b(str, i12, i12);
            } catch (Exception e11) {
                e11.printStackTrace();
                AbstractC17461k.m57052i("AEQRCodeActivity", "handleCreateBitmap exception:" + e11.toString());
            } catch (OutOfMemoryError e12) {
                ((Application) AbstractC8160a.m30717b()).onLowMemory();
                AbstractC17461k.m57052i("AEQRCodeActivity", "handleCreateBitmap oom:" + e12.toString());
            }
        }
        if (bitmapM15339b != null) {
            this.f24860p0.setImageBitmap(bitmapM15339b);
        } else {
            AbstractC17461k.m57052i("AEQRCodeActivity", "handleCreateBitmap bitmap is null: finish");
            finish();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "Page_AE_QR_CODE_DISPLAY";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC3087b.f11262h);
        this.f24860p0 = (ImageView) findViewById(AbstractC3086a.f11243g);
        this.f24861q0 = getIntent().getStringExtra("source_url");
        this.f24862r0 = getIntent().getStringExtra("source_title");
        if (TextUtils.isEmpty(this.f24861q0)) {
            finish();
            return;
        }
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null && !TextUtils.isEmpty(this.f24862r0)) {
            actionBarM1334T1.mo1300z(this.f24862r0);
        }
        m30333J2();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
