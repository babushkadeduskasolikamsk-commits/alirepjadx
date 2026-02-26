package p565rt;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import at.AbstractC3086a;
import at.AbstractC3087b;
import at.AbstractC3088c;
import at.AbstractC3089d;
import com.aliexpress.module.share.p086ui.AECodeTipsActivity;
import com.aliexpress.service.app.AbstractC8160a;

/* renamed from: rt.a */
/* loaded from: classes4.dex */
public class DialogC20869a extends Dialog {

    /* renamed from: a */
    public Activity f61814a;

    /* renamed from: b */
    public ImageView f61815b;

    /* renamed from: c */
    public Button f61816c;

    /* renamed from: rt.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC20869a.this.dismiss();
        }
    }

    /* renamed from: rt.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC20869a.this.dismiss();
        }
    }

    public DialogC20869a(Context context, Activity activity) {
        super(context, AbstractC3089d.f11273a);
        this.f61814a = activity;
    }

    /* renamed from: a */
    public final void m66761a() {
        try {
            Activity activity = this.f61814a;
            if (!(activity instanceof AECodeTipsActivity) || activity.isFinishing()) {
                return;
            }
            this.f61814a.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m66761a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC3087b.f11255a);
        ((TextView) findViewById(AbstractC3086a.f11247k)).setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11264b));
        ((TextView) findViewById(AbstractC3086a.f11252p)).setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11268f));
        ((TextView) findViewById(AbstractC3086a.f11248l)).setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11265c));
        ((TextView) findViewById(AbstractC3086a.f11253q)).setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11269g));
        ((TextView) findViewById(AbstractC3086a.f11249m)).setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11266d));
        setCancelable(false);
        ImageView imageView = (ImageView) findViewById(AbstractC3086a.f11242f);
        this.f61815b = imageView;
        imageView.setOnClickListener(new a());
        Button button = (Button) findViewById(AbstractC3086a.f11237a);
        this.f61816c = button;
        button.setOnClickListener(new b());
        this.f61816c.setText(AbstractC8160a.m30717b().getString(AbstractC3088c.f11267e));
    }
}
