package com.aliexpress.component.photopicker;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.component.photopicker.C7897a;
import com.aliexpress.component.photopicker.C7898b;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.ArrayList;
import p436nq.AbstractC19500g;
import p436nq.AbstractC19501h;
import p436nq.C19494a;
import p436nq.C19503j;
import p436nq.InterfaceC19498e;
import p599s3.C21406a;

/* loaded from: classes4.dex */
public class PhotoPickerActivity extends AEBasicActivity implements InterfaceC19498e, C7897a.m, C7898b.e {

    /* renamed from: D0 */
    public int f24187D0;

    /* renamed from: F0 */
    public ArrayList f24189F0;

    /* renamed from: G0 */
    public FragmentManager f24190G0;

    /* renamed from: p0 */
    public C19494a f24191p0;

    /* renamed from: q0 */
    public C7897a f24192q0;

    /* renamed from: r0 */
    public C19503j f24193r0;

    /* renamed from: s0 */
    public String f24194s0 = "";

    /* renamed from: t0 */
    public boolean f24195t0 = false;

    /* renamed from: u0 */
    public boolean f24196u0 = false;

    /* renamed from: v0 */
    public boolean f24197v0 = false;

    /* renamed from: w0 */
    public boolean f24198w0 = false;

    /* renamed from: x0 */
    public boolean f24199x0 = false;

    /* renamed from: y0 */
    public boolean f24200y0 = false;

    /* renamed from: z0 */
    public boolean f24201z0 = false;

    /* renamed from: A0 */
    public boolean f24184A0 = false;

    /* renamed from: B0 */
    public boolean f24185B0 = false;

    /* renamed from: C0 */
    public long f24186C0 = 0;

    /* renamed from: E0 */
    public boolean f24188E0 = false;

    @Override // p436nq.InterfaceC19498e
    /* renamed from: F0 */
    public void mo29591F0(int i11, ArrayList arrayList, int i12) {
        this.f24201z0 = true;
        FragmentManager fragmentManager = this.f24190G0;
        if (fragmentManager == null) {
            return;
        }
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManager.m9794r();
        m29594K2(abstractC2075o0M9794r);
        C19494a c19494a = (C19494a) this.f24190G0.m9792q0("albumFragment");
        this.f24191p0 = c19494a;
        if (c19494a != null) {
            c19494a.m62476r5();
        }
        C7897a c7897a = (C7897a) this.f24190G0.m9792q0("takePhotoFragment");
        this.f24192q0 = c7897a;
        if (c7897a == null) {
            this.f24192q0 = new C7897a();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isOpenTakePhotoPreview", this.f24188E0);
            bundle.putBoolean("isChooseOne", this.f24195t0);
            boolean z11 = this.f24200y0;
            if (z11) {
                bundle.putBoolean("isImageSearch", z11);
            }
            this.f24192q0.m9642z4(bundle);
            this.f24192q0.m29644R5(i11, arrayList, i12);
            abstractC2075o0M9794r.m10018c(AbstractC19500g.f57242i, this.f24192q0, "takePhotoFragment");
        } else {
            c7897a.m29644R5(i11, arrayList, i12);
            this.f24192q0.m29638G5();
            abstractC2075o0M9794r.mo9927v(this.f24192q0);
        }
        abstractC2075o0M9794r.mo9920i();
    }

    @Override // com.aliexpress.component.photopicker.C7897a.m
    /* renamed from: I */
    public void mo29592I(String str) {
        FragmentManager fragmentManager;
        if (m29846m2() && (fragmentManager = this.f24190G0) != null) {
            AbstractC2075o0 abstractC2075o0M9794r = fragmentManager.m9794r();
            m29594K2(abstractC2075o0M9794r);
            C7897a c7897a = (C7897a) m9661l1().m9792q0("takePhotoFragment");
            if (c7897a != null) {
                c7897a.m29637F5();
            }
            C7898b c7898b = (C7898b) m9661l1().m9792q0("takePhotoPreviewFragment");
            if (c7898b == null) {
                abstractC2075o0M9794r.m10018c(AbstractC19500g.f57242i, C7898b.m29667u5(str), "takePhotoPreviewFragment");
            } else {
                c7898b.m29674x5(str);
                c7898b.m29672r5();
                abstractC2075o0M9794r.mo9927v(c7898b);
            }
            abstractC2075o0M9794r.mo9920i();
        }
    }

    /* renamed from: J2 */
    public int m29593J2() {
        return AbstractC19501h.f57261b;
    }

    /* renamed from: K2 */
    public final void m29594K2(AbstractC2075o0 abstractC2075o0) {
        C7898b c7898b = (C7898b) m9661l1().m9792q0("takePhotoPreviewFragment");
        if (c7898b != null) {
            abstractC2075o0.mo9924n(c7898b);
        }
        C7897a c7897a = (C7897a) m9661l1().m9792q0("takePhotoFragment");
        if (c7897a != null) {
            abstractC2075o0.mo9924n(c7897a);
        }
        C19494a c19494a = (C19494a) m9661l1().m9792q0("albumFragment");
        if (c19494a != null) {
            abstractC2075o0.mo9924n(c19494a);
        }
        C19503j c19503j = (C19503j) m9661l1().m9792q0("videoFragment");
        if (c19503j != null) {
            abstractC2075o0.mo9924n(c19503j);
        }
    }

    @Override // p436nq.InterfaceC19498e
    /* renamed from: P0 */
    public void mo29595P0() {
        Intent intent = new Intent();
        intent.setAction("pick.action.cancel");
        C21406a.m68717b(getApplicationContext()).m68720d(intent);
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.aliexpress.component.photopicker.C7898b.e
    /* renamed from: h0 */
    public void mo29596h0() {
        FragmentManager fragmentManager = this.f24190G0;
        if (fragmentManager == null) {
            return;
        }
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManager.m9794r();
        m29594K2(abstractC2075o0M9794r);
        C7898b c7898b = (C7898b) m9661l1().m9792q0("takePhotoPreviewFragment");
        if (c7898b != null) {
            c7898b.m29671q5();
        }
        C7897a c7897a = (C7897a) this.f24190G0.m9792q0("takePhotoFragment");
        if (c7897a != null) {
            c7897a.m29638G5();
            abstractC2075o0M9794r.mo9927v(c7897a);
        }
        abstractC2075o0M9794r.mo9920i();
    }

    @Override // p436nq.InterfaceC19498e
    /* renamed from: i0 */
    public void mo29597i0(int i11, ArrayList arrayList, int i12) {
        this.f24201z0 = false;
        FragmentManager fragmentManager = this.f24190G0;
        if (fragmentManager == null) {
            return;
        }
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManager.m9794r();
        m29594K2(abstractC2075o0M9794r);
        C7897a c7897a = (C7897a) this.f24190G0.m9792q0("takePhotoFragment");
        this.f24192q0 = c7897a;
        if (c7897a != null) {
            c7897a.m29637F5();
        }
        C19494a c19494a = (C19494a) this.f24190G0.m9792q0("albumFragment");
        this.f24191p0 = c19494a;
        if (c19494a == null) {
            C19494a c19494a2 = new C19494a();
            this.f24191p0 = c19494a2;
            c19494a2.m62469A5(i11, arrayList, i12);
            Bundle bundle = new Bundle();
            bundle.putBoolean("isChooseOne", this.f24195t0);
            this.f24191p0.m9642z4(bundle);
            abstractC2075o0M9794r.m10018c(AbstractC19500g.f57242i, this.f24191p0, "albumFragment");
        } else {
            c19494a.m62469A5(i11, arrayList, i12);
            this.f24191p0.m62477s5();
            abstractC2075o0M9794r.mo9927v(this.f24191p0);
        }
        abstractC2075o0M9794r.mo9920i();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(m29593J2());
        this.f24190G0 = m9661l1();
        if (getIntent() != null) {
            this.f24194s0 = getIntent().getStringExtra("_tag");
            this.f24195t0 = getIntent().getBooleanExtra("isChooseOne", false);
            this.f24196u0 = getIntent().getBooleanExtra("needCrop", false);
            this.f24197v0 = getIntent().getBooleanExtra("isTakePhoto", false);
            this.f24198w0 = getIntent().getBooleanExtra("ONLY_SELECT_PHOTO", false);
            this.f24199x0 = getIntent().getBooleanExtra("ONLY_TAKE_PHOTO", false);
            this.f24200y0 = getIntent().getBooleanExtra("isImageSearch", false);
            this.f24184A0 = getIntent().getBooleanExtra("isTakeOnePhotoSave", false);
            this.f24187D0 = getIntent().getIntExtra("pickerId", 0);
            this.f24189F0 = getIntent().getStringArrayListExtra("list");
            this.f24188E0 = getIntent().getBooleanExtra("isOpenTakePhotoPreview", false);
            this.f24185B0 = getIntent().getBooleanExtra("isChooseVideo", false);
            this.f24186C0 = getIntent().getLongExtra("videoTimeLength", 120L);
            if (this.f24189F0 == null) {
                this.f24189F0 = new ArrayList();
            }
        }
        if (bundle == null) {
            Bundle bundle2 = new Bundle();
            boolean z11 = this.f24195t0;
            if (z11) {
                bundle2.putBoolean("isChooseOne", z11);
                boolean z12 = this.f24184A0;
                if (z12) {
                    bundle2.putBoolean("isTakeOnePhotoSave", z12);
                }
            }
            if (this.f24185B0) {
                bundle2.putLong("videoTimeLength", this.f24186C0);
            }
            bundle2.putBoolean("isFromProfile", getIntent().getBooleanExtra("isFromProfile", false));
            boolean z13 = this.f24200y0;
            if (z13) {
                bundle2.putBoolean("isImageSearch", z13);
            }
            bundle2.putBoolean("isOpenTakePhotoPreview", this.f24188E0);
            bundle2.putBoolean("ONLY_SELECT_PHOTO", this.f24198w0);
            bundle2.putBoolean("ONLY_TAKE_PHOTO", this.f24199x0);
            if (this.f24197v0) {
                this.f24201z0 = true;
                AbstractC2075o0 abstractC2075o0M9794r = this.f24190G0.m9794r();
                C7897a c7897a = new C7897a();
                this.f24192q0 = c7897a;
                c7897a.m9642z4(bundle2);
                this.f24192q0.m29644R5(this.f24187D0, this.f24189F0, 0);
                abstractC2075o0M9794r.m10018c(AbstractC19500g.f57242i, this.f24192q0, "takePhotoFragment");
                abstractC2075o0M9794r.mo9920i();
                return;
            }
            if (this.f24185B0) {
                this.f24193r0 = new C19503j();
                AbstractC2075o0 abstractC2075o0M9794r2 = this.f24190G0.m9794r();
                this.f24193r0.m9642z4(bundle2);
                this.f24193r0.m62517C5(this.f24187D0, this.f24189F0, 0);
                abstractC2075o0M9794r2.m10018c(AbstractC19500g.f57242i, this.f24193r0, "videoFragment");
                abstractC2075o0M9794r2.mo9920i();
                return;
            }
            this.f24201z0 = false;
            this.f24191p0 = new C19494a();
            AbstractC2075o0 abstractC2075o0M9794r3 = this.f24190G0.m9794r();
            this.f24191p0.m9642z4(bundle2);
            this.f24191p0.m62469A5(this.f24187D0, this.f24189F0, 0);
            abstractC2075o0M9794r3.m10018c(AbstractC19500g.f57242i, this.f24191p0, "albumFragment");
            abstractC2075o0M9794r3.mo9920i();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 == 4) {
            C7898b c7898b = (C7898b) this.f24190G0.m9792q0("takePhotoPreviewFragment");
            if (c7898b != null && c7898b.m9586g3()) {
                c7898b.m29670p5();
                return true;
            }
            C7897a c7897a = (C7897a) this.f24190G0.m9792q0("takePhotoFragment");
            this.f24192q0 = c7897a;
            if (c7897a != null && c7897a.m9586g3()) {
                this.f24192q0.m29636E5();
                return true;
            }
            C19494a c19494a = (C19494a) this.f24190G0.m9792q0("albumFragment");
            this.f24191p0 = c19494a;
            if (c19494a != null && c19494a.m9586g3()) {
                this.f24191p0.m62475q5();
                return true;
            }
            C19503j c19503j = (C19503j) this.f24190G0.m9792q0("videoFragment");
            this.f24193r0 = c19503j;
            if (c19503j != null && c19503j.m9586g3()) {
                this.f24193r0.m62519s5();
                return true;
            }
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.aliexpress.component.photopicker.C7898b.e
    /* renamed from: p */
    public void mo29598p(String str) {
        FragmentManager fragmentManager = this.f24190G0;
        if (fragmentManager == null) {
            return;
        }
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManager.m9794r();
        m29594K2(abstractC2075o0M9794r);
        C7898b c7898b = (C7898b) m9661l1().m9792q0("takePhotoPreviewFragment");
        if (c7898b != null) {
            c7898b.m29671q5();
        }
        C7897a c7897a = (C7897a) this.f24190G0.m9792q0("takePhotoFragment");
        if (c7897a != null) {
            if (AbstractC8194m.m30886g(str)) {
                c7897a.m29633A5(str);
            }
            c7897a.m29638G5();
            abstractC2075o0M9794r.mo9927v(c7897a);
        }
        abstractC2075o0M9794r.mo9920i();
    }

    @Override // p436nq.InterfaceC19498e
    /* renamed from: q0 */
    public void mo29599q0(int i11, ArrayList arrayList) {
        if (m29846m2()) {
            AbstractC8190i.m30863a("PhotoPickerActivity", "list:" + arrayList, new Object[0]);
            Intent intent = new Intent();
            intent.putStringArrayListExtra("list", arrayList);
            intent.putExtra("_tag", this.f24194s0);
            intent.putExtra("needCrop", this.f24196u0);
            intent.putExtra("pickerId", i11);
            intent.setAction("pick.action.complete");
            setResult(2001, intent);
            C21406a.m68717b(getApplicationContext()).m68720d(intent);
            finish();
        }
    }
}
