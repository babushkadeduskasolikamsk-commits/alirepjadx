package com.p125uc.webview.export.media;

import android.content.Context;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public interface MediaPlayerFactory {
    MediaPlayer create(int i11, Context context, String str, boolean z11, boolean z12, String str2);

    MediaController createMediaController(int i11, Context context);

    void init(Context context, Settings settings, String str);

    boolean isMediaSupported(String str);

    boolean isTypeSupported(String str);

    boolean mediaControllerOnlyForSelfPlayer();

    String playerName();

    String[] typeSupports();

    boolean valid();
}
