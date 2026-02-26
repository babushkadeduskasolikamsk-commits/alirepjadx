package com.aliexpress.component.photopicker.crop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: com.aliexpress.component.photopicker.crop.a */
/* loaded from: classes4.dex */
public class C7908a {

    /* renamed from: a */
    public Intent f24355a;

    public C7908a(Uri uri, Uri uri2) {
        Intent intent = new Intent();
        this.f24355a = intent;
        intent.setData(uri);
        this.f24355a.putExtra("output", uri2);
    }

    /* renamed from: c */
    public static Uri m29747c(Intent intent) {
        return (Uri) intent.getParcelableExtra("outputRect");
    }

    /* renamed from: d */
    public static C7908a m29748d(Uri uri, Uri uri2) {
        return new C7908a(uri, uri2);
    }

    /* renamed from: a */
    public C7908a m29749a() {
        this.f24355a.putExtra("aspect_x", 1);
        this.f24355a.putExtra("aspect_y", 1);
        return this;
    }

    /* renamed from: b */
    public Intent m29750b(Context context) {
        this.f24355a.setClass(context, CropActivity.class);
        return this.f24355a;
    }

    /* renamed from: e */
    public void m29751e(Activity activity, int i11) {
        activity.startActivityForResult(m29750b(activity), i11);
    }
}
