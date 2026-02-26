package com.p125uc.webview.export.extension;

import android.graphics.Bitmap;
import android.view.View;
import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes.dex */
public interface IEmbedView {
    Bitmap getSnapShot();

    View getView();
}
