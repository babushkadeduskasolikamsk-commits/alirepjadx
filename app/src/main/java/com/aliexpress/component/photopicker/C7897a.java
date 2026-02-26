package com.aliexpress.component.photopicker;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.app.DialogInterfaceC0516c;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.painter.widget.ThumbnailImageView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.framework.widget.CameraView;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.common.Constants;
import com.taobao.tao.log.TLogConstant;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kr.AbstractC18764d;
import p436nq.AbstractC19499f;
import p436nq.AbstractC19500g;
import p436nq.AbstractC19501h;
import p436nq.AbstractC19502i;
import p436nq.InterfaceC19498e;
import p563rq.AbstractC20858c;
import p563rq.AbstractC20861f;
import p754xq.AbstractC23029c;
import rd0.C20766f;
import sh.C21545a;
import su.AbstractC21602a;

/* renamed from: com.aliexpress.component.photopicker.a */
/* loaded from: classes4.dex */
public class C7897a extends AbstractC23029c implements AbstractC21602a.b {

    /* renamed from: L0 */
    public InterfaceC19498e f24206L0;

    /* renamed from: M0 */
    public m f24207M0;

    /* renamed from: N0 */
    public ThumbnailImageView f24208N0;

    /* renamed from: O0 */
    public ThumbnailImageView f24209O0;

    /* renamed from: P0 */
    public ThumbnailImageView f24210P0;

    /* renamed from: Q0 */
    public ThumbnailImageView f24211Q0;

    /* renamed from: R0 */
    public ThumbnailImageView f24212R0;

    /* renamed from: S0 */
    public Button f24213S0;

    /* renamed from: T0 */
    public Button f24214T0;

    /* renamed from: U0 */
    public Button f24215U0;

    /* renamed from: V0 */
    public Button f24216V0;

    /* renamed from: W0 */
    public Button f24217W0;

    /* renamed from: X0 */
    public ImageView f24218X0;

    /* renamed from: Y0 */
    public ImageView f24219Y0;

    /* renamed from: Z0 */
    public ImageView f24220Z0;

    /* renamed from: a1 */
    public ImageView f24221a1;

    /* renamed from: b1 */
    public ImageView f24222b1;

    /* renamed from: c1 */
    public LinearLayout f24223c1;

    /* renamed from: d1 */
    public LinearLayout f24224d1;

    /* renamed from: e1 */
    public LinearLayout f24225e1;

    /* renamed from: f1 */
    public ImageView f24226f1;

    /* renamed from: g1 */
    public ImageView f24227g1;

    /* renamed from: h1 */
    public ImageView f24228h1;

    /* renamed from: i1 */
    public ImageView f24229i1;

    /* renamed from: l1 */
    public CameraView f24232l1;

    /* renamed from: o1 */
    public RelativeLayout f24235o1;

    /* renamed from: p1 */
    public RelativeLayout f24236p1;

    /* renamed from: q1 */
    public View f24237q1;

    /* renamed from: r1 */
    public ImageView f24238r1;

    /* renamed from: s1 */
    public ProgressBar f24239s1;

    /* renamed from: t1 */
    public ImageView f24240t1;

    /* renamed from: J0 */
    public boolean f24204J0 = false;

    /* renamed from: K0 */
    public ArrayList f24205K0 = new ArrayList();

    /* renamed from: j1 */
    public int f24230j1 = -1;

    /* renamed from: k1 */
    public int f24231k1 = 0;

    /* renamed from: m1 */
    public Handler f24233m1 = new Handler();

    /* renamed from: n1 */
    public boolean f24234n1 = false;

    /* renamed from: u1 */
    public boolean f24241u1 = false;

    /* renamed from: v1 */
    public boolean f24242v1 = false;

    /* renamed from: w1 */
    public boolean f24243w1 = false;

    /* renamed from: x1 */
    public boolean f24244x1 = false;

    /* renamed from: y1 */
    public boolean f24245y1 = false;

    /* renamed from: z1 */
    public boolean f24246z1 = false;

    /* renamed from: A1 */
    public boolean f24202A1 = false;

    /* renamed from: B1 */
    public View.OnClickListener f24203B1 = new d();

    /* renamed from: com.aliexpress.component.photopicker.a$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (C7897a.this.f24206L0 != null) {
                C7897a.this.f24206L0.mo29595P0();
            }
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f24248a;

        /* renamed from: b */
        public final /* synthetic */ boolean f24249b;

        public b(Context context, boolean z11) {
            this.f24248a = context;
            this.f24249b = z11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC8182a.m30821D(this.f24248a);
            dialogInterface.dismiss();
            if (this.f24249b) {
                Context context = this.f24248a;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f24248a).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f24251a;

        /* renamed from: b */
        public final /* synthetic */ Context f24252b;

        public c(boolean z11, Context context) {
            this.f24251a = z11;
            this.f24252b = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            if (this.f24251a) {
                Context context = this.f24252b;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f24252b).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == AbstractC19500g.f57220D) {
                if (C7897a.this.f24206L0 != null) {
                    C7897a.this.f24206L0.mo29599q0(C7897a.this.f24230j1, C7897a.this.f24205K0);
                    C7897a.this.m29604O5("done");
                    return;
                }
                return;
            }
            if (id2 == AbstractC19500g.f57219C) {
                if (C7897a.this.f24241u1) {
                    C7897a.this.f24205K0.clear();
                }
                if (C7897a.this.f24206L0 != null) {
                    C7897a.this.f24206L0.mo29597i0(C7897a.this.f24230j1, C7897a.this.f24205K0, C7897a.this.f24231k1);
                    C7897a.this.m29604O5("switchtoalbum");
                    return;
                }
                return;
            }
            int i11 = 8;
            if (id2 == AbstractC19500g.f57221E) {
                if (C7897a.this.f24238r1.getVisibility() == 0) {
                    C7897a.this.f24238r1.setVisibility(8);
                }
                if (C7897a.this.f24241u1) {
                    C7897a.this.f24227g1.setEnabled(false);
                    C7897a.this.f24228h1.setEnabled(false);
                    C7897a.this.f24224d1.setEnabled(false);
                    C7897a.this.f24240t1.setVisibility(8);
                }
                if (C7897a.this.f24243w1) {
                    C7897a.this.f24239s1.setVisibility(0);
                }
                C7897a.this.m29646T5();
                C7897a.this.m29604O5("TakePhoto");
                return;
            }
            if (id2 == AbstractC19500g.f57235b) {
                C7897a.this.m29605P5(0);
                return;
            }
            if (id2 == AbstractC19500g.f57236c) {
                C7897a.this.m29605P5(1);
                return;
            }
            if (id2 == AbstractC19500g.f57237d) {
                C7897a.this.m29605P5(2);
                return;
            }
            if (id2 == AbstractC19500g.f57238e) {
                C7897a.this.m29605P5(3);
                return;
            }
            if (id2 == AbstractC19500g.f57239f) {
                C7897a.this.m29605P5(4);
                return;
            }
            if (id2 == AbstractC19500g.f57251r) {
                C7897a.this.m29636E5();
                return;
            }
            if (id2 == AbstractC19500g.f57252s) {
                C7897a.this.f24232l1.m29974s();
                C7897a.this.f24227g1.setImageResource(C7897a.this.f24232l1.getFlashRes());
                C7897a.this.m29648V5();
                C7897a.this.m29604O5("lightclick");
                return;
            }
            if (id2 != AbstractC19500g.f57254u) {
                if (id2 == AbstractC19500g.f57253t) {
                    Nav.m30740h(C7897a.this.m9576d2()).m30750D("http://sale." + C21545a.m69153a("sale") + "/imageSearchTips.htm");
                    C7897a.this.m29649W5();
                    return;
                }
                return;
            }
            try {
                C7897a.this.f24232l1.m29962D();
                ImageView imageView = C7897a.this.f24227g1;
                if (!C7897a.this.m29642M5()) {
                    i11 = 0;
                }
                imageView.setVisibility(i11);
                C7897a.this.m29647U5();
                C7897a c7897a = C7897a.this;
                c7897a.m29604O5(c7897a.m29642M5() ? "switchfrontcamera" : "switchdefaultcamera");
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$e */
    public class e implements CameraView.InterfaceC7957i {
        public e() {
        }

        @Override // com.aliexpress.framework.widget.CameraView.InterfaceC7957i
        /* renamed from: a */
        public void mo29650a(String str) {
            if (C7897a.this.m72950N4()) {
                C7897a.this.f24234n1 = false;
                if (AbstractC18764d.m60389f(str) || C7897a.this.f24205K0.size() >= 5 || C7897a.this.f24205K0.contains(str)) {
                    return;
                }
                if (C7897a.this.f24241u1) {
                    C7897a.this.f24205K0.clear();
                }
                if (C7897a.this.f24245y1 && C7897a.this.f24207M0 != null) {
                    C7897a.this.f24207M0.mo29592I(str);
                    return;
                }
                C7897a.this.f24205K0.add(str);
                if (C7897a.this.f24241u1 && !C7897a.this.f24242v1) {
                    if (C7897a.this.f24244x1) {
                        C7897a.this.f24239s1.setVisibility(8);
                        if (C7897a.this.f24206L0 != null) {
                            C7897a.this.f24206L0.mo29599q0(C7897a.this.f24230j1, C7897a.this.f24205K0);
                            return;
                        }
                        return;
                    }
                    C7897a.this.f24240t1.setImageBitmap(BitmapFactory.decodeFile(str));
                    C7897a.this.f24240t1.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    C7897a.this.f24240t1.setVisibility(0);
                    C7897a.this.f24242v1 = true;
                }
                C7897a.this.m29600B5();
            }
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$f */
    public class f implements CameraView.InterfaceC7956h {

        /* renamed from: com.aliexpress.component.photopicker.a$f$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C7897a.this.f24238r1.getVisibility() == 0) {
                    C7897a.this.f24238r1.setVisibility(8);
                }
            }
        }

        public f() {
        }

        @Override // com.aliexpress.framework.widget.CameraView.InterfaceC7956h
        /* renamed from: a */
        public void mo29651a(boolean z11, int i11, int i12) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) C7897a.this.f24238r1.getLayoutParams();
            layoutParams.leftMargin = i11 - (C7897a.this.f24238r1.getWidth() / 2);
            layoutParams.topMargin = i12 - (C7897a.this.f24238r1.getHeight() / 2);
            C7897a.this.f24238r1.setLayoutParams(layoutParams);
            C7897a.this.f24238r1.setImageResource(AbstractC19499f.f57216a);
            C7897a.this.f24234n1 = false;
            new Handler().postDelayed(new a(), 2000L);
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$g */
    public class g implements View.OnTouchListener {
        public g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                C7897a.this.m29634C5(motionEvent.getX(), motionEvent.getY());
                return true;
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
                return true;
            }
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$k */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7897a.this.f24232l1.setVisibility(8);
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$l */
    public class l implements DialogInterface.OnClickListener {
        public l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.a$m */
    public interface m {
        /* renamed from: I */
        void mo29592I(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B5 */
    public void m29600B5() {
        if (this.f24241u1) {
            return;
        }
        int size = this.f24205K0.size();
        int i11 = 0;
        if (size < 5) {
            this.f24224d1.setEnabled(true);
            this.f24239s1.setVisibility(8);
        } else {
            this.f24224d1.setEnabled(false);
        }
        while (i11 < 5) {
            String str = i11 < size ? (String) this.f24205K0.get(i11) : null;
            if (i11 == 0) {
                m29603N5(this.f24208N0, str, i11);
                m29607X5(this.f24213S0, this.f24218X0, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 1) {
                m29603N5(this.f24209O0, str, i11);
                m29607X5(this.f24214T0, this.f24219Y0, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 2) {
                m29603N5(this.f24210P0, str, i11);
                m29607X5(this.f24215U0, this.f24220Z0, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 3) {
                m29603N5(this.f24211Q0, str, i11);
                m29607X5(this.f24216V0, this.f24221a1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 4) {
                m29603N5(this.f24212R0, str, i11);
                m29607X5(this.f24217W0, this.f24222b1, AbstractC18764d.m60389f(str), i11);
            }
            i11++;
        }
    }

    /* renamed from: I5 */
    private String m29601I5() {
        return Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.WRITE_EXTERNAL_STORAGE";
    }

    /* renamed from: L5 */
    private void m29602L5() {
        this.f24213S0.setOnClickListener(this.f24203B1);
        this.f24214T0.setOnClickListener(this.f24203B1);
        this.f24215U0.setOnClickListener(this.f24203B1);
        this.f24216V0.setOnClickListener(this.f24203B1);
        this.f24217W0.setOnClickListener(this.f24203B1);
        this.f24223c1.setOnClickListener(this.f24203B1);
        this.f24224d1.setOnClickListener(this.f24203B1);
        this.f24225e1.setOnClickListener(this.f24203B1);
        this.f24228h1.setOnClickListener(this.f24203B1);
        this.f24229i1.setOnClickListener(this.f24203B1);
        this.f24227g1.setOnClickListener(this.f24203B1);
        this.f24226f1.setOnClickListener(this.f24203B1);
        this.f24232l1.setOnTakePhotoListener(new e());
        this.f24232l1.setOnAutoFocusListener(new f());
        this.f24232l1.setOnTouchListener(new g());
        m29600B5();
        this.f24235o1.setOnClickListener(new h());
        this.f24237q1.setOnClickListener(new i());
        this.f24236p1.setOnClickListener(new j());
    }

    /* renamed from: N5 */
    private void m29603N5(ThumbnailImageView thumbnailImageView, String str, int i11) {
        if (thumbnailImageView == null) {
            return;
        }
        if (str == null) {
            thumbnailImageView.setImageResource(AbstractC20858c.f61735c);
        } else {
            thumbnailImageView.setMask(i11 < this.f24231k1);
            thumbnailImageView.m17335j(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public void m29604O5(String str) {
        try {
            TrackUtil.onUserClick(getPage(), str, new HashMap());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P5 */
    public void m29605P5(int i11) {
        this.f24202A1 = true;
        if (this.f24205K0.size() > i11 && i11 >= this.f24231k1) {
            this.f24205K0.remove(i11);
            m29600B5();
            m29604O5("RemovePhoto");
        }
    }

    /* renamed from: S5 */
    private void m29606S5(Context context, boolean z11) {
        try {
            new DialogInterfaceC0516c.a(context).m1533s(AbstractC19502i.f57277j).m1523i(AbstractC20861f.f61781s).m1518d(false).m1525k(AbstractC20861f.f61779q, new c(z11, context)).m1530p(AbstractC20861f.f61777o, new b(context, z11)).m1536v();
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
        }
    }

    /* renamed from: X5 */
    private void m29607X5(Button button, ImageView imageView, boolean z11, int i11) {
        if (button == null || imageView == null) {
            return;
        }
        if (i11 >= this.f24231k1) {
            button.setBackgroundResource(AbstractC20858c.f61743k);
            button.setVisibility(z11 ? 8 : 0);
            imageView.setVisibility(8);
        } else {
            button.setBackgroundResource(AbstractC20858c.f61744l);
            imageView.setVisibility(z11 ? 8 : 0);
            button.setVisibility(8);
        }
    }

    /* renamed from: A5 */
    public void m29633A5(String str) {
        this.f24205K0.add(str);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: C3 */
    public boolean mo9509C3(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.mo9509C3(menuItem);
        }
        m29636E5();
        return true;
    }

    /* renamed from: C5 */
    public final void m29634C5(float f11, float f12) {
        if (this.f24205K0.size() >= 5 || this.f24234n1) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f24238r1.getLayoutParams();
        layoutParams.leftMargin = (int) (f11 - (this.f24238r1.getWidth() / 2));
        layoutParams.topMargin = (int) (f12 - (this.f24238r1.getHeight() / 2));
        this.f24238r1.setLayoutParams(layoutParams);
        this.f24238r1.setVisibility(0);
        this.f24238r1.setImageResource(AbstractC20858c.f61733a);
        this.f24234n1 = true;
        this.f24232l1.m29966k(f11, f12);
    }

    /* renamed from: D5 */
    public void m29635D5() {
        boolean zM69284d = AbstractC21602a.m69284d(m9576d2(), "android.permission.CAMERA");
        boolean zM69284d2 = AbstractC21602a.m69284d(m9576d2(), m29601I5());
        if (zM69284d && zM69284d2) {
            CameraView cameraView = this.f24232l1;
            if (cameraView != null) {
                cameraView.m29975t();
                return;
            }
            return;
        }
        if (!zM69284d && !zM69284d2) {
            AbstractC21602a.m69288h(this, m9539N2(AbstractC19502i.f57273f), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, "android.permission.CAMERA", m29601I5());
        } else if (!zM69284d) {
            AbstractC21602a.m69288h(this, m9539N2(AbstractC19502i.f57275h), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, "android.permission.CAMERA");
        } else {
            if (zM69284d2) {
                return;
            }
            AbstractC21602a.m69288h(this, m9539N2(AbstractC19502i.f57274g), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, m29601I5());
        }
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: E1 */
    public void mo17646E1(int i11, List list) {
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
        m29637F5();
    }

    /* renamed from: E5 */
    public void m29636E5() {
        if (this.f24202A1) {
            new DialogInterfaceC0516c.a(m9576d2()).m1523i(AbstractC19502i.f57269b).m1530p(AbstractC19502i.f57270c, new a()).m1525k(AbstractC19502i.f57268a, new l()).m1515a().show();
            return;
        }
        InterfaceC19498e interfaceC19498e = this.f24206L0;
        if (interfaceC19498e != null) {
            interfaceC19498e.mo29595P0();
        }
    }

    /* renamed from: F5 */
    public void m29637F5() {
        this.f24232l1.m29976u();
        m30722M4(new k());
    }

    /* renamed from: G5 */
    public void m29638G5() {
        if (!this.f24204J0) {
            m29635D5();
        }
        m29643Q5();
    }

    /* renamed from: H5 */
    public final void m29639H5() {
        if (this.f24232l1 != null && m29641K5()) {
            this.f24232l1.m29975t();
        }
        m29643Q5();
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        m29639H5();
    }

    /* renamed from: J5 */
    public final String m29640J5() {
        return "on".equalsIgnoreCase(this.f24232l1.getFlashMode()) ? "on" : TLogConstant.TLOG_MODULE_OFF.equalsIgnoreCase(this.f24232l1.getFlashMode()) ? TLogConstant.TLOG_MODULE_OFF : "auto".equalsIgnoreCase(this.f24232l1.getFlashMode()) ? "auto" : "none";
    }

    /* renamed from: K5 */
    public final boolean m29641K5() {
        return AbstractC21602a.m69284d(m9576d2(), "android.permission.CAMERA") && AbstractC21602a.m69284d(m9576d2(), m29601I5());
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: L */
    public void mo17657L(int i11, List list) {
        this.f24204J0 = true;
        if (i11 == 123 && AbstractC21602a.m69291k(this, list)) {
            m29606S5(m9576d2(), true);
        }
    }

    /* renamed from: M5 */
    public final boolean m29642M5() {
        CameraView cameraView = this.f24232l1;
        return cameraView != null && cameraView.getFacing() == 1;
    }

    /* renamed from: Q5 */
    public void m29643Q5() {
        this.f24232l1.setVisibility(0);
        this.f24240t1.setVisibility(8);
        this.f24227g1.setEnabled(true);
        this.f24227g1.setVisibility(m29642M5() ? 8 : 0);
        this.f24228h1.setEnabled(true);
        this.f24224d1.setEnabled(m29641K5());
        this.f24239s1.setVisibility(8);
        if (!this.f24241u1) {
            m29600B5();
        }
        this.f24242v1 = false;
        if (this.f24241u1) {
            this.f24205K0.clear();
        }
    }

    /* renamed from: R5 */
    public void m29644R5(int i11, List list, int i12) {
        this.f24230j1 = i11;
        if (list != null) {
            this.f24205K0.clear();
            this.f24205K0.addAll(list);
            this.f24231k1 = i12;
        }
    }

    @Override // p754xq.AbstractC23029c
    /* renamed from: S4 */
    public String mo29645S4() {
        return "TakePhotoFragment";
    }

    /* renamed from: T5 */
    public final void m29646T5() {
        this.f24202A1 = true;
        if (this.f24205K0.size() < 5) {
            this.f24232l1.m29963E();
        }
    }

    /* renamed from: U5 */
    public void m29647U5() {
        if ((m9576d2() instanceof PhotoPickerActivity) && ((PhotoPickerActivity) m9576d2()).f24200y0) {
            HashMap map = new HashMap();
            map.put(Constants.KEY_MODE, m29642M5() ? "front" : "rear");
            TrackUtil.onUserClick(getPage(), "PhotoMode", map);
        }
    }

    /* renamed from: V5 */
    public void m29648V5() {
        if ((m9576d2() instanceof PhotoPickerActivity) && ((PhotoPickerActivity) m9576d2()).f24200y0) {
            HashMap map = new HashMap();
            map.put(Constants.KEY_MODE, m29640J5());
            TrackUtil.onUserClick(getPage(), "FlashLampMode", map);
        }
    }

    /* renamed from: W5 */
    public void m29649W5() {
        if ((m9576d2() instanceof PhotoPickerActivity) && ((PhotoPickerActivity) m9576d2()).f24200y0) {
            TrackUtil.onUserClick(getPage(), "Help");
        }
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return this.f24243w1 ? "PhotoSearch" : "TakePhotoPage";
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return this.f24243w1 ? "photosearch" : "10821168";
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        this.f24206L0 = (InterfaceC19498e) m9576d2();
        if (m9576d2() instanceof m) {
            this.f24207M0 = (m) m9576d2();
        }
        m29602L5();
        m29638G5();
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        C20766f.f61365a.m66502f(this);
        m9507B4(true);
        if (m9588h2() != null) {
            this.f24241u1 = m9588h2().getBoolean("isChooseOne", false);
            this.f24243w1 = m9588h2().getBoolean("isImageSearch", false);
            if (this.f24241u1) {
                this.f24244x1 = m9588h2().getBoolean("isTakeOnePhotoSave", false);
            }
            this.f24245y1 = m9588h2().getBoolean("isOpenTakePhotoPreview", false);
            this.f24246z1 = m9588h2().getBoolean("ONLY_TAKE_PHOTO", false);
        }
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f24232l1 == null || m9576d2() == null) {
            return;
        }
        this.f24232l1.setOrientation(m9576d2());
    }

    @Override // androidx.fragment.app.Fragment, androidx.core.app.AbstractC1528b.h
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        AbstractC21602a.m69285e(i11, strArr, iArr, this);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: r3 */
    public void mo9618r3(Menu menu, MenuInflater menuInflater) {
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.mo9621s3(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(AbstractC19501h.f57265f, (ViewGroup) null);
        this.f24208N0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57245l);
        this.f24209O0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57246m);
        this.f24210P0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57247n);
        this.f24211Q0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57248o);
        this.f24212R0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57249p);
        this.f24213S0 = (Button) viewInflate.findViewById(AbstractC19500g.f57235b);
        this.f24214T0 = (Button) viewInflate.findViewById(AbstractC19500g.f57236c);
        this.f24215U0 = (Button) viewInflate.findViewById(AbstractC19500g.f57237d);
        this.f24216V0 = (Button) viewInflate.findViewById(AbstractC19500g.f57238e);
        this.f24217W0 = (Button) viewInflate.findViewById(AbstractC19500g.f57239f);
        this.f24223c1 = (LinearLayout) viewInflate.findViewById(AbstractC19500g.f57219C);
        this.f24218X0 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57256w);
        this.f24219Y0 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57257x);
        this.f24220Z0 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57258y);
        this.f24221a1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57259z);
        this.f24222b1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57217A);
        this.f24224d1 = (LinearLayout) viewInflate.findViewById(AbstractC19500g.f57221E);
        this.f24225e1 = (LinearLayout) viewInflate.findViewById(AbstractC19500g.f57220D);
        this.f24226f1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57251r);
        this.f24227g1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57252s);
        this.f24228h1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57254u);
        this.f24229i1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57253t);
        this.f24232l1 = (CameraView) viewInflate.findViewById(AbstractC19500g.f57228L);
        this.f24235o1 = (RelativeLayout) viewInflate.findViewById(AbstractC19500g.f57223G);
        this.f24236p1 = (RelativeLayout) viewInflate.findViewById(AbstractC19500g.f57234a);
        this.f24237q1 = viewInflate.findViewById(AbstractC19500g.f57230N);
        this.f24238r1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57250q);
        this.f24240t1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57218B);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(AbstractC19500g.f57222F);
        this.f24239s1 = progressBar;
        progressBar.setVisibility(8);
        this.f24238r1.setVisibility(4);
        this.f24213S0.setVisibility(8);
        this.f24214T0.setVisibility(8);
        this.f24215U0.setVisibility(8);
        this.f24216V0.setVisibility(8);
        this.f24217W0.setVisibility(8);
        this.f24218X0.setVisibility(8);
        this.f24219Y0.setVisibility(8);
        this.f24220Z0.setVisibility(8);
        this.f24221a1.setVisibility(8);
        this.f24222b1.setVisibility(8);
        this.f24208N0.setRoundCorner(true);
        this.f24209O0.setRoundCorner(true);
        this.f24210P0.setRoundCorner(true);
        this.f24211Q0.setRoundCorner(true);
        this.f24212R0.setRoundCorner(true);
        if (this.f24241u1) {
            this.f24235o1.setVisibility(8);
        }
        if (this.f24243w1) {
            this.f24225e1.setVisibility(8);
        }
        if (this.f24246z1) {
            this.f24223c1.setVisibility(8);
        }
        this.f24229i1.setVisibility(this.f24243w1 ? 0 : 8);
        return viewInflate;
    }
}
