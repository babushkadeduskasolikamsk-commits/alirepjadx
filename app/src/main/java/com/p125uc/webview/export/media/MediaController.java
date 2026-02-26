package com.p125uc.webview.export.media;

import android.view.View;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public interface MediaController {

    @Api
    public interface MediaPlayerControl {
        Object execute(String str, int i11, int i12, Object obj);
    }

    View asView();

    void onMessage(String str, long j11, long j12, Object obj);

    void setMediaPlayerControl(MediaPlayerControl mediaPlayerControl);
}
