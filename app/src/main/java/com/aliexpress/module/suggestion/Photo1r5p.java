package com.aliexpress.module.suggestion;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.aliexpress.module.suggestion.PhotoView;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.ArrayList;
import java.util.List;
import p563rq.AbstractC20858c;
import p686vt.AbstractC22578e;
import p686vt.AbstractC22579f;
import p686vt.AbstractC22580g;

/* loaded from: classes4.dex */
public class Photo1r5p extends FrameLayout implements PhotoView.InterfaceC8091c, PhotoView.InterfaceC8092d {

    /* renamed from: a */
    public ArrayList f24878a;

    /* renamed from: b */
    public InterfaceC8088b f24879b;

    /* renamed from: c */
    public ArrayList f24880c;

    /* renamed from: com.aliexpress.module.suggestion.Photo1r5p$a */
    public class DialogInterfaceOnClickListenerC8087a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8087a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            InterfaceC8088b interfaceC8088b = Photo1r5p.this.f24879b;
            if (i11 == 0) {
                if (interfaceC8088b != null) {
                    interfaceC8088b.mo30353C(Photo1r5p.this.f24880c);
                }
            } else if (i11 == 1 && interfaceC8088b != null) {
                interfaceC8088b.mo30354w(Photo1r5p.this.f24880c);
            }
        }
    }

    /* renamed from: com.aliexpress.module.suggestion.Photo1r5p$b */
    public interface InterfaceC8088b {
        /* renamed from: C */
        void mo30353C(List list);

        /* renamed from: w */
        void mo30354w(List list);
    }

    public Photo1r5p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.aliexpress.module.suggestion.PhotoView.InterfaceC8091c
    /* renamed from: a */
    public void mo30348a(PhotoView photoView) {
        m30351f(photoView);
    }

    @Override // com.aliexpress.module.suggestion.PhotoView.InterfaceC8092d
    /* renamed from: b */
    public void mo30349b(PhotoView photoView) {
        String imageUrl;
        if (photoView != null && (imageUrl = photoView.getImageUrl()) != null) {
            this.f24880c.remove(imageUrl);
        }
        m30352g();
    }

    /* renamed from: e */
    public void m30350e(List list) {
        if (list != null && list.size() > 0) {
            this.f24880c.clear();
            this.f24880c.addAll(list);
        }
        m30352g();
    }

    /* renamed from: f */
    public final void m30351f(PhotoView photoView) {
        new AlertDialog.Builder(getContext()).setItems(AbstractC22578e.f67126a, new DialogInterfaceOnClickListenerC8087a()).create().show();
    }

    /* renamed from: g */
    public final void m30352g() {
        int size = this.f24878a.size();
        for (int i11 = 0; i11 < size; i11++) {
            PhotoView photoView = (PhotoView) this.f24878a.get(i11);
            int size2 = this.f24880c.size();
            if (i11 < size2) {
                photoView.setVisibility(0);
                String str = (String) this.f24880c.get(i11);
                photoView.m30357c(str);
                photoView.setDelBtnVisible(true);
                photoView.setOnPhotoClickListener(null);
                photoView.setOnPhotoDeleteListener(this);
                photoView.setImageUrl(str);
            } else if (i11 == size2) {
                photoView.setVisibility(0);
                photoView.setDelBtnVisible(false);
                photoView.setOnPhotoClickListener(this);
                photoView.setOnPhotoDeleteListener(null);
                photoView.setImageUrl(null);
                try {
                    photoView.m30357c(null);
                    photoView.setImageResource(AbstractC20858c.f61736d);
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("Photo1r5p", e11, new Object[0]);
                }
            } else {
                photoView.setVisibility(4);
                photoView.setDelBtnVisible(false);
                photoView.setOnPhotoClickListener(null);
                photoView.setOnPhotoDeleteListener(null);
                photoView.setImageUrl(null);
                photoView.m30357c(null);
            }
        }
    }

    public List<String> getPhotoList() {
        return this.f24880c;
    }

    public void setPhotoListener(InterfaceC8088b interfaceC8088b) {
        this.f24879b = interfaceC8088b;
    }

    public Photo1r5p(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24878a = new ArrayList();
        this.f24880c = new ArrayList();
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC22580g.f67156i, this);
        PhotoView photoView = (PhotoView) viewInflate.findViewById(AbstractC22579f.f67138k);
        PhotoView photoView2 = (PhotoView) viewInflate.findViewById(AbstractC22579f.f67139l);
        PhotoView photoView3 = (PhotoView) viewInflate.findViewById(AbstractC22579f.f67140m);
        PhotoView photoView4 = (PhotoView) viewInflate.findViewById(AbstractC22579f.f67141n);
        PhotoView photoView5 = (PhotoView) viewInflate.findViewById(AbstractC22579f.f67142o);
        this.f24878a.add(photoView);
        this.f24878a.add(photoView2);
        this.f24878a.add(photoView3);
        this.f24878a.add(photoView4);
        this.f24878a.add(photoView5);
        photoView.setOnPhotoClickListener(this);
        if (photoView.getVisibility() != 0) {
            photoView.setVisibility(0);
        }
    }
}
