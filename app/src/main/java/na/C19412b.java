package na;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.p125uc.webview.export.cyclone.ErrorCode;
import java.text.DecimalFormat;
import na.ChoreographerFrameCallbackC19411a;
import p672v9.C22438a;

/* renamed from: na.b */
/* loaded from: classes4.dex */
public class C19412b {

    /* renamed from: n */
    public static C19412b f56941n;

    /* renamed from: a */
    public ChoreographerFrameCallbackC19411a f56942a;

    /* renamed from: c */
    public WindowManager f56944c;

    /* renamed from: d */
    public ViewGroup f56945d;

    /* renamed from: e */
    public TextView f56946e;

    /* renamed from: f */
    public WindowManager.LayoutParams f56947f;

    /* renamed from: g */
    public int f56948g;

    /* renamed from: h */
    public int f56949h;

    /* renamed from: i */
    public int f56950i;

    /* renamed from: j */
    public int f56951j;

    /* renamed from: l */
    public Context f56953l;

    /* renamed from: b */
    public boolean f56943b = false;

    /* renamed from: k */
    public final DecimalFormat f56952k = new DecimalFormat("#.0' fps'");

    /* renamed from: m */
    public boolean f56954m = true;

    /* renamed from: na.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C19412b.this.m62217o();
        }
    }

    /* renamed from: na.b$b */
    public class b implements ChoreographerFrameCallbackC19411a.a {
        public b() {
        }

        @Override // na.ChoreographerFrameCallbackC19411a.a
        /* renamed from: a */
        public void mo62200a(double d11) {
            if (C19412b.this.f56946e != null) {
                if (d11 < 10.0d) {
                    C19412b.m62204d(C19412b.this);
                } else if (d11 < 20.0d) {
                    C19412b.m62206f(C19412b.this);
                } else if (d11 < 30.0d) {
                    C19412b.m62208h(C19412b.this);
                } else if (d11 < 40.0d) {
                    C19412b.m62210j(C19412b.this);
                }
                C19412b.this.f56946e.setText(String.format("%dt<10, %dt<20, %dt<30, %dt<40", Integer.valueOf(C19412b.this.f56948g), Integer.valueOf(C19412b.this.f56949h), Integer.valueOf(C19412b.this.f56950i), Integer.valueOf(C19412b.this.f56951j)) + " | " + C19412b.this.f56952k.format(d11) + "\n" + C19412b.this.m62218p() + "\n" + C19412b.this.m62219q());
                C19412b.m62214n(C19412b.this);
            }
        }
    }

    /* renamed from: na.b$c */
    public interface c {
    }

    public C19412b(Application application) {
        m62220s(application);
        m62221t(application);
    }

    /* renamed from: d */
    public static /* synthetic */ int m62204d(C19412b c19412b) {
        int i11 = c19412b.f56948g;
        c19412b.f56948g = i11 + 1;
        return i11;
    }

    /* renamed from: f */
    public static /* synthetic */ int m62206f(C19412b c19412b) {
        int i11 = c19412b.f56949h;
        c19412b.f56949h = i11 + 1;
        return i11;
    }

    /* renamed from: h */
    public static /* synthetic */ int m62208h(C19412b c19412b) {
        int i11 = c19412b.f56950i;
        c19412b.f56950i = i11 + 1;
        return i11;
    }

    /* renamed from: j */
    public static /* synthetic */ int m62210j(C19412b c19412b) {
        int i11 = c19412b.f56951j;
        c19412b.f56951j = i11 + 1;
        return i11;
    }

    /* renamed from: n */
    public static /* synthetic */ c m62214n(C19412b c19412b) {
        c19412b.getClass();
        return null;
    }

    /* renamed from: r */
    public static C19412b m62215r(Application application) {
        if (f56941n == null) {
            synchronized (C19412b.class) {
                try {
                    if (f56941n == null) {
                        f56941n = new C19412b(application);
                    }
                } finally {
                }
            }
        }
        return f56941n;
    }

    /* renamed from: A */
    public void m62216A() {
        if (!this.f56943b || this.f56945d == null) {
            return;
        }
        this.f56942a.m62199d();
        try {
            this.f56944c.removeView(this.f56945d);
        } catch (Exception unused) {
        }
        this.f56943b = false;
    }

    /* renamed from: o */
    public final void m62217o() {
        this.f56948g = 0;
        this.f56949h = 0;
        this.f56950i = 0;
        this.f56951j = 0;
    }

    /* renamed from: p */
    public final String m62218p() {
        Activity activityM71627f = C22438a.m71626h().m71627f();
        return activityM71627f != null ? activityM71627f.getClass().getSimpleName() : "";
    }

    /* renamed from: q */
    public final String m62219q() {
        Fragment fragmentM71628g = C22438a.m71626h().m71628g();
        return fragmentM71628g != null ? fragmentM71628g.getClass().getSimpleName() : "";
    }

    /* renamed from: s */
    public final void m62220s(Application application) {
        Context applicationContext = application.getApplicationContext();
        this.f56953l = applicationContext;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        if (defaultSharedPreferences != null) {
            this.f56954m = defaultSharedPreferences.getBoolean("fps_trace", true);
        } else {
            this.f56954m = false;
        }
    }

    /* renamed from: t */
    public final void m62221t(Application application) {
        this.f56942a = new ChoreographerFrameCallbackC19411a();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f56947f = layoutParams;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.type = ErrorCode.DECOMPRESS_UNKNOW_ERROR;
        layoutParams.flags = 184;
        layoutParams.format = -3;
        layoutParams.gravity = 8388661;
        layoutParams.x = 10;
        this.f56944c = (WindowManager) WindowManager.class.cast(application.getSystemService("window"));
        this.f56945d = new RelativeLayout(application);
        TextView textView = new TextView(application);
        this.f56946e = textView;
        textView.setTextColor(Color.parseColor("#ffffff"));
        this.f56946e.setGravity(53);
        this.f56946e.setShadowLayer(4.0f, 6.0f, 6.0f, Color.parseColor("#700000"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(10);
        this.f56945d.addView(this.f56946e, layoutParams2);
        this.f56946e.setOnClickListener(new a());
        m62225x(new b());
    }

    /* renamed from: u */
    public final void m62222u() {
        if (this.f56943b) {
            return;
        }
        this.f56942a.m62198c();
        try {
            this.f56944c.addView(this.f56945d, this.f56947f);
        } catch (Exception unused) {
        }
        this.f56943b = true;
    }

    /* renamed from: v */
    public C19412b m62223v(int i11) {
        this.f56946e.setTextColor(i11);
        return f56941n;
    }

    /* renamed from: w */
    public C19412b m62224w(int i11) {
        this.f56942a.m62196a(i11);
        return f56941n;
    }

    /* renamed from: x */
    public final void m62225x(ChoreographerFrameCallbackC19411a.a aVar) {
        this.f56942a.m62197b(aVar);
    }

    /* renamed from: y */
    public C19412b m62226y(float f11) {
        this.f56946e.setTextSize(f11);
        return f56941n;
    }

    /* renamed from: z */
    public void m62227z() {
        if (this.f56954m) {
            m62222u();
        }
    }
}
