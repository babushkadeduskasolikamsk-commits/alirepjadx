package com.aliexpress.component.photopicker.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.aliexpress.component.photopicker.crop.HighlightView;
import com.aliexpress.component.photopicker.crop.ImageViewTouchBase;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class CropImageView extends ImageViewTouchBase {

    /* renamed from: l */
    public ArrayList f24312l;

    /* renamed from: m */
    public HighlightView f24313m;

    /* renamed from: n */
    public Context f24314n;

    /* renamed from: o */
    public float f24315o;

    /* renamed from: p */
    public float f24316p;

    /* renamed from: q */
    public int f24317q;

    /* renamed from: r */
    public int f24318r;

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24312l = new ArrayList();
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    /* renamed from: e */
    public /* bridge */ /* synthetic */ void mo29711e() {
        super.mo29711e();
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ Matrix getUnrotatedMatrix() {
        return super.getUnrotatedMatrix();
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    /* renamed from: j */
    public void mo29712j(float f11, float f12) {
        super.mo29712j(f11, f12);
        Iterator it = this.f24312l.iterator();
        while (it.hasNext()) {
            HighlightView highlightView = (HighlightView) it.next();
            highlightView.f24321c.postTranslate(f11, f12);
            highlightView.m29730n();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo29713l(Bitmap bitmap, boolean z11) {
        super.mo29713l(bitmap, z11);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    /* renamed from: m */
    public /* bridge */ /* synthetic */ void mo29714m(C7912e c7912e, boolean z11) {
        super.mo29714m(c7912e, z11);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    /* renamed from: o */
    public void mo29715o(float f11, float f12, float f13) {
        super.mo29715o(f11, f12, f13);
        Iterator it = this.f24312l.iterator();
        while (it.hasNext()) {
            HighlightView highlightView = (HighlightView) it.next();
            highlightView.f24321c.set(getUnrotatedMatrix());
            highlightView.m29730n();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator it = this.f24312l.iterator();
        while (it.hasNext()) {
            ((HighlightView) it.next()).m29719c(canvas);
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i11, KeyEvent keyEvent) {
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i11, KeyEvent keyEvent) {
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f24345e.m29764a() != null) {
            Iterator it = this.f24312l.iterator();
            while (it.hasNext()) {
                HighlightView highlightView = (HighlightView) it.next();
                highlightView.f24321c.set(getUnrotatedMatrix());
                highlightView.m29730n();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (((CropActivity) this.f24314n).m29689B2()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            Iterator it = this.f24312l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                HighlightView highlightView = (HighlightView) it.next();
                int iM29724h = highlightView.m29724h(motionEvent.getX(), motionEvent.getY());
                if (iM29724h != 1) {
                    this.f24317q = iM29724h;
                    this.f24313m = highlightView;
                    this.f24315o = motionEvent.getX();
                    this.f24316p = motionEvent.getY();
                    this.f24318r = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f24313m.m29735s(iM29724h == 32 ? HighlightView.ModifyMode.Move : HighlightView.ModifyMode.Grow);
                }
            }
        } else if (action == 1) {
            HighlightView highlightView2 = this.f24313m;
            if (highlightView2 != null) {
                highlightView2.m29735s(HighlightView.ModifyMode.None);
            }
            this.f24313m = null;
            m29738b();
        } else if (action == 2) {
            if (this.f24313m != null && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.f24318r) {
                this.f24313m.m29727k(this.f24317q, motionEvent.getX() - this.f24315o, motionEvent.getY() - this.f24316p);
                this.f24315o = motionEvent.getX();
                this.f24316p = motionEvent.getY();
            }
            if (getScale() == 1.0f) {
                m29738b();
            }
        }
        return true;
    }

    /* renamed from: p */
    public void m29716p(HighlightView highlightView) {
        this.f24312l.add(highlightView);
        invalidate();
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase, android.widget.ImageView
    public /* bridge */ /* synthetic */ void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setRecycler(ImageViewTouchBase.InterfaceC7907b interfaceC7907b) {
        super.setRecycler(interfaceC7907b);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24312l = new ArrayList();
    }
}
