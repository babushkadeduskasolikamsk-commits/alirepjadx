package com.aliexpress.module.suggestion;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import p563rq.AbstractC20863h;
import p686vt.AbstractC22579f;
import p686vt.AbstractC22580g;

/* loaded from: classes4.dex */
public class PhotoView extends FrameLayout {

    /* renamed from: a */
    public ImageView f24882a;

    /* renamed from: b */
    public RemoteImageView f24883b;

    /* renamed from: c */
    public InterfaceC8091c f24884c;

    /* renamed from: d */
    public InterfaceC8092d f24885d;

    /* renamed from: e */
    public String f24886e;

    /* renamed from: com.aliexpress.module.suggestion.PhotoView$a */
    public class ViewOnClickListenerC8089a implements View.OnClickListener {
        public ViewOnClickListenerC8089a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC8091c interfaceC8091c = PhotoView.this.f24884c;
            if (interfaceC8091c != null) {
                interfaceC8091c.mo30348a(PhotoView.this);
            }
        }
    }

    /* renamed from: com.aliexpress.module.suggestion.PhotoView$b */
    public class ViewOnClickListenerC8090b implements View.OnClickListener {
        public ViewOnClickListenerC8090b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC8092d interfaceC8092d = PhotoView.this.f24885d;
            if (interfaceC8092d != null) {
                interfaceC8092d.mo30349b(PhotoView.this);
            }
        }
    }

    /* renamed from: com.aliexpress.module.suggestion.PhotoView$c */
    public interface InterfaceC8091c {
        /* renamed from: a */
        void mo30348a(PhotoView photoView);
    }

    /* renamed from: com.aliexpress.module.suggestion.PhotoView$d */
    public interface InterfaceC8092d {
        /* renamed from: b */
        void mo30349b(PhotoView photoView);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m30357c(String str) {
        this.f24883b.m17335j(str);
    }

    public String getImageUrl() {
        return this.f24886e;
    }

    public ImageView getImageView() {
        return this.f24883b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i11);
    }

    public void setDelBtnVisible(boolean z11) {
        if (z11) {
            this.f24882a.setVisibility(0);
        } else {
            this.f24882a.setVisibility(8);
        }
    }

    public void setImageResource(int i11) {
        this.f24883b.setImageResource(i11);
    }

    public void setImageUrl(String str) {
        this.f24886e = str;
    }

    public void setOnPhotoClickListener(InterfaceC8091c interfaceC8091c) {
        this.f24884c = interfaceC8091c;
    }

    public void setOnPhotoDeleteListener(InterfaceC8092d interfaceC8092d) {
        this.f24885d = interfaceC8092d;
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC22580g.f67155h, this);
        this.f24883b = (RemoteImageView) viewInflate.findViewById(AbstractC22579f.f67134g);
        this.f24882a = (ImageView) viewInflate.findViewById(AbstractC22579f.f67135h);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC20863h.f61801j, i11, 0);
        try {
            if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
                this.f24882a.setVisibility(0);
            } else {
                this.f24882a.setVisibility(8);
            }
            typedArrayObtainStyledAttributes.recycle();
            this.f24883b.setOnClickListener(new ViewOnClickListenerC8089a());
            this.f24882a.setOnClickListener(new ViewOnClickListenerC8090b());
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
