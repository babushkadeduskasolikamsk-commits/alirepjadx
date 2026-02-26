package com.aliexpress.component.media;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.painter.util.AbstractC4096a;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.felin.optional.dialog.C4426a;
import com.aliexpress.component.media.VideoPlayActivity;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.controller.TxVideoPlayerControllerView;
import com.aliexpress.component.media.video.manager.AEVideoPlayerManager;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.media.MessageID;
import gq.AbstractC14943b;
import gq.AbstractC14944c;
import gq.AbstractC14945d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p546r7.AbstractC20679a;
import p563rq.AbstractC20861f;

@Metadata(m57990d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 D2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002EFB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\tH\u0014¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u0006R\u0018\u0010&\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010(¨\u0006G"}, m57991d2 = {"Lcom/aliexpress/component/media/VideoPlayActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/media/MediaPlayer;", "mediaPlayer", MessageID.onCompletion, "(Landroid/media/MediaPlayer;)V", MessageID.onPrepared, "", "what", "extra", "", MessageID.onError, "(Landroid/media/MediaPlayer;II)Z", "needTrack", "()Z", "", "getPage", "()Ljava/lang/String;", "", "H0", "()Ljava/util/Map;", MessageID.onPause, "onResume", MessageID.onStop, "onBackPressed", "onDestroy", "p0", "Landroid/os/Bundle;", "bundle", "q0", "Ljava/lang/String;", "videoUrl", "r0", "coverUrl", "s0", "productId", "Landroid/widget/ImageView;", "t0", "Landroid/widget/ImageView;", "iv_video_close", "", "u0", "J", "mill", "Lcom/aliexpress/component/media/video/AEVideoPlayerView;", "v0", "Lcom/aliexpress/component/media/video/AEVideoPlayerView;", "vv_video", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "w0", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "mediaController", "Landroid/content/BroadcastReceiver;", "x0", "Landroid/content/BroadcastReceiver;", "networkChangeReceiver", "y0", "useMobileNet", "z0", "NetworkChangeReceiver", "a", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class VideoPlayActivity extends AEBasicActivity implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {

    /* renamed from: A0 */
    public static C4426a f24017A0;

    /* renamed from: z0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p0, reason: from kotlin metadata */
    public Bundle bundle;

    /* renamed from: q0, reason: from kotlin metadata */
    public String videoUrl;

    /* renamed from: r0, reason: from kotlin metadata */
    public String coverUrl;

    /* renamed from: s0, reason: from kotlin metadata */
    public String productId;

    /* renamed from: t0, reason: from kotlin metadata */
    public ImageView iv_video_close;

    /* renamed from: u0, reason: from kotlin metadata */
    public long mill;

    /* renamed from: v0, reason: from kotlin metadata */
    public AEVideoPlayerView vv_video;

    /* renamed from: w0, reason: from kotlin metadata */
    public AEBaseVideoControllerView mediaController;

    /* renamed from: x0, reason: from kotlin metadata */
    public BroadcastReceiver networkChangeReceiver;

    /* renamed from: y0, reason: from kotlin metadata */
    public String useMobileNet;

    @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/component/media/VideoPlayActivity$NetworkChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/aliexpress/component/media/VideoPlayActivity;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public final class NetworkChangeReceiver extends BroadcastReceiver {
        public NetworkChangeReceiver() {
        }

        /* renamed from: d */
        public static final void m29468d(VideoPlayActivity videoPlayActivity, DialogInterface dialogInterface, int i11) {
            AEVideoPlayerView aEVideoPlayerView = videoPlayActivity.vv_video;
            Intrinsics.checkNotNull(aEVideoPlayerView);
            if (aEVideoPlayerView.isPlaying()) {
                return;
            }
            AEVideoPlayerView aEVideoPlayerView2 = videoPlayActivity.vv_video;
            Intrinsics.checkNotNull(aEVideoPlayerView2);
            aEVideoPlayerView2.start();
        }

        /* renamed from: e */
        public static final void m29469e(VideoPlayActivity videoPlayActivity, DialogInterface dialogInterface, int i11) throws IllegalStateException {
            dialogInterface.dismiss();
            AEVideoPlayerView aEVideoPlayerView = videoPlayActivity.vv_video;
            Intrinsics.checkNotNull(aEVideoPlayerView);
            if (aEVideoPlayerView.isPlaying()) {
                AEVideoPlayerView aEVideoPlayerView2 = videoPlayActivity.vv_video;
                Intrinsics.checkNotNull(aEVideoPlayerView2);
                aEVideoPlayerView2.pause();
            }
        }

        /* renamed from: f */
        public static final void m29470f(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            try {
                Object systemService = context.getSystemService("connectivity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                    AEVideoPlayerView aEVideoPlayerView = VideoPlayActivity.this.vv_video;
                    Intrinsics.checkNotNull(aEVideoPlayerView);
                    if (aEVideoPlayerView.isPlaying()) {
                        AEVideoPlayerView aEVideoPlayerView2 = VideoPlayActivity.this.vv_video;
                        Intrinsics.checkNotNull(aEVideoPlayerView2);
                        aEVideoPlayerView2.pause();
                    }
                    if (VideoPlayActivity.f24017A0 != null) {
                        C4426a c4426a = VideoPlayActivity.f24017A0;
                        Intrinsics.checkNotNull(c4426a);
                        c4426a.m18542h();
                    }
                    Companion companion = VideoPlayActivity.INSTANCE;
                    VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
                    String string = videoPlayActivity.getString(AbstractC20861f.f61778p);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = VideoPlayActivity.this.getString(AbstractC20861f.f61779q);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    companion.m29472b(videoPlayActivity, string, null, null, string2, new DialogInterface.OnClickListener() { // from class: gq.h
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            VideoPlayActivity.NetworkChangeReceiver.m29470f(dialogInterface, i11);
                        }
                    });
                } else {
                    Intrinsics.checkNotNull(activeNetworkInfo);
                    if (activeNetworkInfo.getType() != 1 && TextUtils.isEmpty(VideoPlayActivity.this.useMobileNet)) {
                        AEVideoPlayerView aEVideoPlayerView3 = VideoPlayActivity.this.vv_video;
                        Intrinsics.checkNotNull(aEVideoPlayerView3);
                        if (aEVideoPlayerView3.isPlaying()) {
                            AEVideoPlayerView aEVideoPlayerView4 = VideoPlayActivity.this.vv_video;
                            Intrinsics.checkNotNull(aEVideoPlayerView4);
                            aEVideoPlayerView4.pause();
                        }
                        if (VideoPlayActivity.f24017A0 != null) {
                            C4426a c4426a2 = VideoPlayActivity.f24017A0;
                            Intrinsics.checkNotNull(c4426a2);
                            c4426a2.m18542h();
                        }
                        Companion companion2 = VideoPlayActivity.INSTANCE;
                        VideoPlayActivity videoPlayActivity2 = VideoPlayActivity.this;
                        String string3 = videoPlayActivity2.getString(AbstractC14945d.f44181c);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        String string4 = VideoPlayActivity.this.getString(AbstractC14945d.f44182d);
                        final VideoPlayActivity videoPlayActivity3 = VideoPlayActivity.this;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: gq.f
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i11) {
                                VideoPlayActivity.NetworkChangeReceiver.m29468d(videoPlayActivity3, dialogInterface, i11);
                            }
                        };
                        String string5 = VideoPlayActivity.this.getString(R.string.cancel);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        final VideoPlayActivity videoPlayActivity4 = VideoPlayActivity.this;
                        companion2.m29472b(videoPlayActivity2, string3, string4, onClickListener, string5, new DialogInterface.OnClickListener() { // from class: gq.g
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i11) throws IllegalStateException {
                                VideoPlayActivity.NetworkChangeReceiver.m29469e(videoPlayActivity4, dialogInterface, i11);
                            }
                        });
                    }
                }
                AbstractC8190i.m30863a("ConnectionChangeReceiver", "onReceive", new Object[0]);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.aliexpress.component.media.VideoPlayActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final void m29472b(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2) {
            VideoPlayActivity.f24017A0 = new C4426a(context);
            C4426a c4426a = VideoPlayActivity.f24017A0;
            Intrinsics.checkNotNull(c4426a);
            c4426a.m18544j(str);
            if (!TextUtils.isEmpty(str2)) {
                C4426a c4426a2 = VideoPlayActivity.f24017A0;
                Intrinsics.checkNotNull(c4426a2);
                Intrinsics.checkNotNull(str2);
                c4426a2.m18545k(str2, onClickListener);
            }
            if (!TextUtils.isEmpty(str3)) {
                C4426a c4426a3 = VideoPlayActivity.f24017A0;
                Intrinsics.checkNotNull(c4426a3);
                c4426a3.m18546l(str3, onClickListener2);
            }
            C4426a c4426a4 = VideoPlayActivity.f24017A0;
            Intrinsics.checkNotNull(c4426a4);
            c4426a4.m18543i(true);
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            C4426a c4426a5 = VideoPlayActivity.f24017A0;
            Intrinsics.checkNotNull(c4426a5);
            c4426a5.m18548n();
        }

        public Companion() {
        }
    }

    /* renamed from: O2 */
    public static final void m29464O2(VideoPlayActivity videoPlayActivity, View view) {
        AEVideoPlayerView aEVideoPlayerView = videoPlayActivity.vv_video;
        if (aEVideoPlayerView != null) {
            aEVideoPlayerView.mo29534a();
        }
        HashMap map = new HashMap();
        String str = videoPlayActivity.productId;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            map.put("productId", str);
        }
        TrackUtil.onUserClick(videoPlayActivity.getPage(), "videoDetailClose", map);
        videoPlayActivity.finish();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        if (TextUtils.isEmpty(this.productId)) {
            return null;
        }
        HashMap map = new HashMap();
        String str = this.productId;
        if (str == null) {
            str = ShareConstants.PARAMS_INVALID;
        }
        map.put("productId", str);
        return map;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "PlayVideo";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        AEVideoPlayerManager.f24170a.m29585b();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        try {
            AbstractC8190i.m30863a(this.f24421K, "onCompletion called", new Object[0]);
            mediaPlayer.seekTo(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFormat(-3);
        getWindow().setFlags(1024, 1024);
        if (getIntent() != null && getIntent().getExtras() != null) {
            setIntent(getIntent());
            Intent intent = getIntent();
            Intrinsics.checkNotNull(intent);
            Bundle extras = intent.getExtras();
            this.bundle = extras;
            Intrinsics.checkNotNull(extras);
            this.videoUrl = extras.getString("videoUrl");
            Bundle bundle = this.bundle;
            Intrinsics.checkNotNull(bundle);
            this.coverUrl = bundle.getString("coverUrl");
            Bundle bundle2 = this.bundle;
            Intrinsics.checkNotNull(bundle2);
            this.productId = bundle2.getString("productId");
            Bundle bundle3 = this.bundle;
            Intrinsics.checkNotNull(bundle3);
            this.useMobileNet = bundle3.getString("useMobileNet");
        }
        setContentView(AbstractC14944c.f44175b);
        this.vv_video = (AEVideoPlayerView) findViewById(AbstractC14943b.f44145W);
        ImageView imageView = (ImageView) findViewById(AbstractC14943b.f44125C);
        this.iv_video_close = imageView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        try {
            TxVideoPlayerControllerView txVideoPlayerControllerView = new TxVideoPlayerControllerView(this);
            this.mediaController = txVideoPlayerControllerView;
            RemoteImageViewExt remoteImageViewExt = (RemoteImageViewExt) txVideoPlayerControllerView.findViewById(AbstractC14943b.f44169v);
            if (!TextUtils.isEmpty(this.coverUrl) && remoteImageViewExt != null) {
                remoteImageViewExt.m17335j(this.coverUrl);
                remoteImageViewExt.setVisibility(0);
            } else if (remoteImageViewExt != null) {
                remoteImageViewExt.setVisibility(8);
            }
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mediaController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.setVisibility(0);
            }
            AEVideoPlayerView aEVideoPlayerView = this.vv_video;
            Intrinsics.checkNotNull(aEVideoPlayerView);
            aEVideoPlayerView.setMController(this.mediaController);
            AEVideoPlayerView aEVideoPlayerView2 = this.vv_video;
            Intrinsics.checkNotNull(aEVideoPlayerView2);
            aEVideoPlayerView2.requestFocus();
            ImageView imageView2 = this.iv_video_close;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: gq.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayActivity.m29464O2(this.f44183a, view);
                }
            });
            AEVideoPlayerView aEVideoPlayerView3 = this.vv_video;
            if (aEVideoPlayerView3 != null) {
                String str = this.videoUrl;
                Intrinsics.checkNotNull(str);
                aEVideoPlayerView3.m29532N(str, null);
            }
            if (AbstractC4096a.m17283c(this)) {
                AEVideoPlayerView aEVideoPlayerView4 = this.vv_video;
                Intrinsics.checkNotNull(aEVideoPlayerView4);
                String str2 = this.videoUrl;
                Intrinsics.checkNotNull(str2);
                aEVideoPlayerView4.m29532N(str2, null);
                this.mill = System.currentTimeMillis();
            }
            this.networkChangeReceiver = new NetworkChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            registerReceiver(this.networkChangeReceiver, intentFilter);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            AEVideoPlayerView aEVideoPlayerView = this.vv_video;
            if (aEVideoPlayerView != null) {
                aEVideoPlayerView.mo29534a();
            }
            unregisterReceiver(this.networkChangeReceiver);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        Toast.makeText(this, AbstractC20861f.f61786x, 0).show();
        HashMap map = new HashMap();
        String str = this.videoUrl;
        if (str == null) {
            str = "unknown resource";
        }
        map.put("videoUrl", str);
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        map.put("deviceId", AbstractC20679a.m66169c(this));
        TrackUtil.onCommitEvent("EVENT_VIDEO_ERROR", map);
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            AEVideoPlayerView aEVideoPlayerView = this.vv_video;
            if (aEVideoPlayerView != null) {
                aEVideoPlayerView.pause();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mill;
            HashMap map = new HashMap();
            String str = this.videoUrl;
            if (str == null) {
                str = "unknown resource";
            }
            map.put("videoUrl", str);
            map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jCurrentTimeMillis);
            map.put("speed", sb2.toString());
            TrackUtil.onCommitEvent("EVENT_VIDEO_LOAD", map);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AEVideoPlayerManager.f24170a.m29586c();
    }
}
