package com.aliexpress.component.media.old_version;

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
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.Toast;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.painter.util.AbstractC4096a;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.optional.dialog.C4426a;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.service.utils.AbstractC8190i;
import gq.AbstractC14943b;
import gq.AbstractC14944c;
import gq.AbstractC14945d;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p546r7.AbstractC20679a;
import p563rq.AbstractC20861f;

/* loaded from: classes4.dex */
public class VideoPlayActivity extends AEBasicActivity implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {

    /* renamed from: F0 */
    public static C4426a f24030F0;

    /* renamed from: A0 */
    public VideoTextureView f24031A0;

    /* renamed from: B0 */
    public MediaController f24032B0;

    /* renamed from: C0 */
    public BroadcastReceiver f24033C0;

    /* renamed from: D0 */
    public String f24034D0;

    /* renamed from: p0 */
    public Intent f24036p0;

    /* renamed from: q0 */
    public Bundle f24037q0;

    /* renamed from: r0 */
    public String f24038r0;

    /* renamed from: s0 */
    public String f24039s0;

    /* renamed from: t0 */
    public String f24040t0;

    /* renamed from: u0 */
    public View f24041u0;

    /* renamed from: v0 */
    public RemoteImageView f24042v0;

    /* renamed from: w0 */
    public ImageView f24043w0;

    /* renamed from: x0 */
    public ImageView f24044x0;

    /* renamed from: y0 */
    public long f24045y0;

    /* renamed from: z0 */
    public Handler f24046z0 = new Handler(new C7872a());

    /* renamed from: E0 */
    public Runnable f24035E0 = new RunnableC7876e();

    /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$a */
    public class C7872a implements Handler.Callback {
        public C7872a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            return true;
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$b */
    public class ViewOnTouchListenerC7873b implements View.OnTouchListener {
        public ViewOnTouchListenerC7873b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            VideoPlayActivity.this.f24046z0.removeCallbacks(VideoPlayActivity.this.f24035E0);
            if (VideoPlayActivity.this.f24044x0.getVisibility() == 0) {
                VideoPlayActivity.this.f24044x0.setVisibility(8);
            } else {
                VideoPlayActivity.this.f24044x0.setVisibility(0);
                VideoPlayActivity.this.f24046z0.postDelayed(VideoPlayActivity.this.f24035E0, DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
            }
            return false;
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$c */
    public class ViewOnClickListenerC7874c implements View.OnClickListener {
        public ViewOnClickListenerC7874c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HashMap map = new HashMap();
            if (VideoPlayActivity.this.f24040t0 != null) {
                map.put("productId", VideoPlayActivity.this.f24040t0);
            }
            TrackUtil.onUserClick(VideoPlayActivity.this.getPage(), "videoDetailClose", map);
            VideoPlayActivity.this.finish();
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$d */
    public class ViewOnClickListenerC7875d implements View.OnClickListener {

        /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$d$a */
        public class a implements Animation.AnimationListener {

            /* renamed from: a */
            public final /* synthetic */ View f24051a;

            public a(View view) {
                this.f24051a = view;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                this.f24051a.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public ViewOnClickListenerC7875d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.1f);
            alphaAnimation.setDuration(1000L);
            view.startAnimation(alphaAnimation);
            alphaAnimation.setAnimationListener(new a(view));
            VideoPlayActivity.this.f24031A0.setVideoPath(VideoPlayActivity.this.f24038r0);
            VideoPlayActivity.this.f24045y0 = System.currentTimeMillis();
            VideoPlayActivity.this.f24031A0.requestFocus();
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$e */
    public class RunnableC7876e implements Runnable {
        public RunnableC7876e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (VideoPlayActivity.this.f24044x0 != null) {
                    VideoPlayActivity.this.f24044x0.setVisibility(8);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$f */
    public class C7877f extends BroadcastReceiver {

        /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$f$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) throws IllegalStateException {
                if (VideoPlayActivity.this.f24031A0.isPlaying()) {
                    return;
                }
                VideoPlayActivity.this.f24031A0.start();
            }
        }

        /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$f$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) throws IllegalStateException {
                dialogInterface.dismiss();
                if (VideoPlayActivity.this.f24031A0.isPlaying()) {
                    VideoPlayActivity.this.f24031A0.pause();
                }
            }
        }

        /* renamed from: com.aliexpress.component.media.old_version.VideoPlayActivity$f$c */
        public class c implements DialogInterface.OnClickListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        }

        public C7877f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                    if (VideoPlayActivity.this.f24031A0.isPlaying()) {
                        VideoPlayActivity.this.f24031A0.pause();
                    }
                    if (VideoPlayActivity.f24030F0 != null) {
                        VideoPlayActivity.f24030F0.m18542h();
                    }
                    VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
                    VideoPlayActivity.m29482S2(videoPlayActivity, videoPlayActivity.getString(AbstractC20861f.f61778p), null, null, VideoPlayActivity.this.getString(AbstractC20861f.f61779q), new c());
                } else if (activeNetworkInfo.getType() != 1 && TextUtils.isEmpty(VideoPlayActivity.this.f24034D0)) {
                    if (VideoPlayActivity.this.f24031A0.isPlaying()) {
                        VideoPlayActivity.this.f24031A0.pause();
                    }
                    if (VideoPlayActivity.f24030F0 != null) {
                        VideoPlayActivity.f24030F0.m18542h();
                    }
                    VideoPlayActivity videoPlayActivity2 = VideoPlayActivity.this;
                    VideoPlayActivity.m29482S2(videoPlayActivity2, videoPlayActivity2.getString(AbstractC14945d.f44181c), VideoPlayActivity.this.getString(AbstractC14945d.f44182d), new a(), VideoPlayActivity.this.getString(R.string.cancel), new b());
                }
                AbstractC8190i.m30863a("ConnectionChangeReceiver", "onReceive", new Object[0]);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: S2 */
    public static void m29482S2(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2) {
        C4426a c4426a = new C4426a(context);
        f24030F0 = c4426a;
        c4426a.m18544j(str);
        if (!TextUtils.isEmpty(str2)) {
            f24030F0.m18545k(str2, onClickListener);
        }
        if (!TextUtils.isEmpty(str3)) {
            f24030F0.m18546l(str3, onClickListener2);
        }
        f24030F0.m18543i(true);
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        f24030F0.m18548n();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        if (TextUtils.isEmpty(this.f24040t0)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("productId", this.f24040t0);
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

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
        try {
            AbstractC8190i.m30863a(this.f24421K, "onCompletion called", new Object[0]);
            mediaPlayer.seekTo(0);
            this.f24043w0.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFormat(-3);
        getWindow().setFlags(1024, 1024);
        if (getIntent() != null && getIntent().getExtras() != null) {
            Intent intent = getIntent();
            this.f24036p0 = intent;
            Bundle extras = intent.getExtras();
            this.f24037q0 = extras;
            this.f24038r0 = extras.getString("videoUrl");
            this.f24039s0 = this.f24037q0.getString("coverUrl");
            this.f24040t0 = this.f24037q0.getString("productId");
            this.f24034D0 = this.f24037q0.getString("useMobileNet");
        }
        setContentView(AbstractC14944c.f44174a);
        this.f24031A0 = (VideoTextureView) findViewById(AbstractC14943b.f44145W);
        this.f24041u0 = findViewById(AbstractC14943b.f44128F);
        this.f24042v0 = (RemoteImageView) findViewById(AbstractC14943b.f44139Q);
        this.f24043w0 = (ImageView) findViewById(AbstractC14943b.f44126D);
        ImageView imageView = (ImageView) findViewById(AbstractC14943b.f44125C);
        this.f24044x0 = imageView;
        imageView.setVisibility(8);
        if (TextUtils.isEmpty(this.f24039s0)) {
            this.f24042v0.setVisibility(8);
            this.f24041u0.setVisibility(0);
        } else {
            this.f24042v0.m17335j(this.f24039s0);
            this.f24042v0.setVisibility(0);
            this.f24041u0.setVisibility(8);
        }
        try {
            MediaController mediaController = new MediaController(this);
            this.f24032B0 = mediaController;
            mediaController.setVisibility(0);
            this.f24031A0.setMediaController(this.f24032B0);
            this.f24031A0.setOnPreparedListener(this);
            this.f24031A0.setOnCompletionListener(this);
            this.f24031A0.setOnErrorListener(this);
            this.f24031A0.requestFocus();
            this.f24031A0.setOnTouchListener(new ViewOnTouchListenerC7873b());
            this.f24044x0.setOnClickListener(new ViewOnClickListenerC7874c());
            this.f24043w0.setOnClickListener(new ViewOnClickListenerC7875d());
            if (AbstractC4096a.m17283c(this)) {
                this.f24031A0.setVideoPath(this.f24038r0);
                this.f24045y0 = System.currentTimeMillis();
                this.f24043w0.setVisibility(8);
            } else {
                this.f24043w0.setVisibility(0);
            }
            this.f24033C0 = new C7877f();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            registerReceiver(this.f24033C0, intentFilter);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            if (this.f24031A0.canPause()) {
                this.f24031A0.pause();
            }
            unregisterReceiver(this.f24033C0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i11, int i12) {
        Toast.makeText(this, AbstractC20861f.f61786x, 0).show();
        HashMap map = new HashMap();
        map.put("videoUrl", this.f24038r0);
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        map.put("deviceId", AbstractC20679a.m66169c(this));
        TrackUtil.onCommitEvent("EVENT_VIDEO_ERROR", map);
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            VideoTextureView videoTextureView = this.f24031A0;
            if (videoTextureView == null || !videoTextureView.isPlaying()) {
                return;
            }
            this.f24031A0.pause();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        try {
            this.f24041u0.setVisibility(8);
            this.f24042v0.setVisibility(8);
            this.f24043w0.setVisibility(8);
            this.f24044x0.setVisibility(8);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f24045y0;
            this.f24031A0.seekTo(0);
            this.f24031A0.start();
            HashMap map = new HashMap();
            map.put("videoUrl", this.f24038r0);
            map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
            map.put("speed", jCurrentTimeMillis + "");
            TrackUtil.onCommitEvent("EVENT_VIDEO_LOAD", map);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
