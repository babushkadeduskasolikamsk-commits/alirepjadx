package p565rt;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import at.AbstractC3086a;
import at.AbstractC3087b;
import at.AbstractC3088c;
import at.AbstractC3089d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.share.p086ui.AECodeTipsActivity;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;

/* renamed from: rt.b */
/* loaded from: classes4.dex */
public class DialogC20870b extends Dialog {

    /* renamed from: a */
    public Activity f61819a;

    /* renamed from: b */
    public String f61820b;

    /* renamed from: c */
    public TextView f61821c;

    /* renamed from: d */
    public String f61822d;

    /* renamed from: e */
    public Button f61823e;

    /* renamed from: f */
    public ImageView f61824f;

    /* renamed from: g */
    public final String f61825g;

    /* renamed from: rt.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackUtil.onUserClick("Page_extendAEcode", "Button_view");
            Nav.m30740h(DialogC20870b.this.f61819a).m30750D(DialogC20870b.this.f61822d);
            DialogC20870b.this.dismiss();
        }
    }

    /* renamed from: rt.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackUtil.onUserClick("Page_extendAEcode", "Button_Close");
            DialogC20870b.this.dismiss();
        }
    }

    public DialogC20870b(Context context, Activity activity, String str, String str2) {
        super(context, AbstractC3089d.f11273a);
        this.f61825g = "Page_extendAEcode";
        this.f61819a = activity;
        this.f61820b = str;
        this.f61822d = str2;
    }

    /* renamed from: c */
    public final void m66764c() {
        try {
            Activity activity = this.f61819a;
            if (!(activity instanceof AECodeTipsActivity) || activity.isFinishing()) {
                return;
            }
            this.f61819a.finish();
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public void m66765d(String str, String str2) {
        m66766e(str, str2);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m66764c();
    }

    /* renamed from: e */
    public final void m66766e(String str, String str2) {
        this.f61820b = str;
        this.f61822d = str2;
        if (TextUtils.isEmpty(str)) {
            this.f61821c.setVisibility(8);
        } else {
            this.f61821c.setVisibility(0);
            this.f61821c.setText(this.f61820b);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC3087b.f11256b);
        setCancelable(false);
        this.f61821c = (TextView) findViewById(AbstractC3086a.f11250n);
        ((TextView) findViewById(AbstractC3086a.f11254r)).setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11270h));
        Button button = (Button) findViewById(AbstractC3086a.f11238b);
        this.f61823e = button;
        button.setOnClickListener(new a());
        this.f61823e.setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11271i));
        m66766e(this.f61820b, this.f61822d);
        ImageView imageView = (ImageView) findViewById(AbstractC3086a.f11242f);
        this.f61824f = imageView;
        imageView.setOnClickListener(new b());
        TrackUtil.commitExposureEvent("Page_extendAEcode", "Exposure_AEcode", new HashMap());
    }
}
