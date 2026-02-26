package com.aliexpress.component.media.old_version;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.MediaController;
import java.io.IOException;
import java.util.Map;
import p315j$.util.Objects;

/* loaded from: classes4.dex */
public class VideoTextureView extends TextureView implements MediaController.MediaPlayerControl {

    /* renamed from: A */
    public MediaPlayer.OnErrorListener f24058A;

    /* renamed from: B */
    public MediaPlayer.OnBufferingUpdateListener f24059B;

    /* renamed from: C */
    public TextureView.SurfaceTextureListener f24060C;

    /* renamed from: a */
    public String f24061a;

    /* renamed from: b */
    public Uri f24062b;

    /* renamed from: c */
    public Map f24063c;

    /* renamed from: d */
    public int f24064d;

    /* renamed from: e */
    public int f24065e;

    /* renamed from: f */
    public Surface f24066f;

    /* renamed from: g */
    public MediaPlayer f24067g;

    /* renamed from: h */
    public int f24068h;

    /* renamed from: i */
    public int f24069i;

    /* renamed from: j */
    public int f24070j;

    /* renamed from: k */
    public MediaController f24071k;

    /* renamed from: l */
    public MediaPlayer.OnCompletionListener f24072l;

    /* renamed from: m */
    public MediaPlayer.OnPreparedListener f24073m;

    /* renamed from: n */
    public int f24074n;

    /* renamed from: o */
    public MediaPlayer.OnErrorListener f24075o;

    /* renamed from: p */
    public MediaPlayer.OnInfoListener f24076p;

    /* renamed from: q */
    public int f24077q;

    /* renamed from: r */
    public boolean f24078r;

    /* renamed from: s */
    public boolean f24079s;

    /* renamed from: t */
    public boolean f24080t;

    /* renamed from: u */
    public boolean f24081u;

    /* renamed from: v */
    public boolean f24082v;

    /* renamed from: w */
    public MediaPlayer.OnVideoSizeChangedListener f24083w;

    /* renamed from: x */
    public MediaPlayer.OnPreparedListener f24084x;

    /* renamed from: y */
    public MediaPlayer.OnCompletionListener f24085y;

    /* renamed from: z */
    public MediaPlayer.OnInfoListener f24086z;

    /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$a */
    public class C7878a implements MediaPlayer.OnVideoSizeChangedListener {
        public C7878a() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i11, int i12) {
            VideoTextureView.this.f24069i = mediaPlayer.getVideoWidth();
            VideoTextureView.this.f24070j = mediaPlayer.getVideoHeight();
            if (VideoTextureView.this.f24069i == 0 || VideoTextureView.this.f24070j == 0) {
                return;
            }
            VideoTextureView.this.getSurfaceTexture().setDefaultBufferSize(VideoTextureView.this.f24069i, VideoTextureView.this.f24070j);
            VideoTextureView.this.requestLayout();
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$b */
    public class C7879b implements MediaPlayer.OnPreparedListener {
        public C7879b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            VideoTextureView.this.f24064d = 2;
            VideoTextureView videoTextureView = VideoTextureView.this;
            videoTextureView.f24080t = true;
            videoTextureView.f24079s = true;
            videoTextureView.f24078r = true;
            if (VideoTextureView.this.f24073m != null) {
                VideoTextureView.this.f24073m.onPrepared(VideoTextureView.this.f24067g);
            }
            if (VideoTextureView.this.f24071k != null) {
                VideoTextureView.this.f24071k.setEnabled(true);
            }
            VideoTextureView.this.f24069i = mediaPlayer.getVideoWidth();
            VideoTextureView.this.f24070j = mediaPlayer.getVideoHeight();
            int i11 = VideoTextureView.this.f24077q;
            if (i11 != 0) {
                VideoTextureView.this.seekTo(i11);
            }
            if (VideoTextureView.this.f24069i == 0 || VideoTextureView.this.f24070j == 0) {
                if (VideoTextureView.this.f24065e == 3) {
                    VideoTextureView.this.start();
                    return;
                }
                return;
            }
            VideoTextureView.this.getSurfaceTexture().setDefaultBufferSize(VideoTextureView.this.f24069i, VideoTextureView.this.f24070j);
            if (VideoTextureView.this.f24065e == 3) {
                VideoTextureView.this.start();
                if (VideoTextureView.this.f24071k != null) {
                    VideoTextureView.this.f24071k.show();
                    return;
                }
                return;
            }
            if (VideoTextureView.this.isPlaying()) {
                return;
            }
            if ((i11 != 0 || VideoTextureView.this.getCurrentPosition() > 0) && VideoTextureView.this.f24071k != null) {
                VideoTextureView.this.f24071k.show(0);
            }
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$c */
    public class C7880c implements MediaPlayer.OnCompletionListener {
        public C7880c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            VideoTextureView.this.f24064d = 5;
            VideoTextureView.this.f24065e = 5;
            if (VideoTextureView.this.f24071k != null) {
                VideoTextureView.this.f24071k.hide();
            }
            if (VideoTextureView.this.f24072l != null) {
                VideoTextureView.this.f24072l.onCompletion(VideoTextureView.this.f24067g);
            }
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$d */
    public class C7881d implements MediaPlayer.OnInfoListener {
        public C7881d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
            if (VideoTextureView.this.f24076p == null) {
                return true;
            }
            VideoTextureView.this.f24076p.onInfo(mediaPlayer, i11, i12);
            return true;
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$e */
    public class C7882e implements MediaPlayer.OnErrorListener {

        /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$e$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                if (VideoTextureView.this.f24072l != null) {
                    VideoTextureView.this.f24072l.onCompletion(VideoTextureView.this.f24067g);
                }
            }
        }

        public C7882e() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i11, int i12) {
            String unused = VideoTextureView.this.f24061a;
            VideoTextureView.this.f24064d = -1;
            VideoTextureView.this.f24065e = -1;
            if (VideoTextureView.this.f24071k != null) {
                VideoTextureView.this.f24071k.hide();
            }
            if ((VideoTextureView.this.f24075o == null || !VideoTextureView.this.f24075o.onError(VideoTextureView.this.f24067g, i11, i12)) && VideoTextureView.this.getWindowToken() != null) {
                VideoTextureView.this.getContext().getResources();
                new AlertDialog.Builder(VideoTextureView.this.getContext()).setMessage(i11 == 200 ? R.string.VideoView_error_text_invalid_progressive_playback : R.string.VideoView_error_text_unknown).setPositiveButton(R.string.VideoView_error_button, new a()).setCancelable(false).show();
            }
            return true;
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$f */
    public class C7883f implements MediaPlayer.OnBufferingUpdateListener {
        public C7883f() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i11) {
            VideoTextureView.this.f24074n = i11;
        }
    }

    /* renamed from: com.aliexpress.component.media.old_version.VideoTextureView$g */
    public class TextureViewSurfaceTextureListenerC7884g implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC7884g() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            VideoTextureView.this.f24066f = new Surface(surfaceTexture);
            VideoTextureView.this.m29506A();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (VideoTextureView.this.f24066f != null) {
                VideoTextureView.this.f24066f.release();
                VideoTextureView.this.f24066f = null;
            }
            if (VideoTextureView.this.f24071k != null) {
                VideoTextureView.this.f24071k.hide();
            }
            VideoTextureView.this.m29507B(true);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) throws IllegalStateException {
            boolean z11 = false;
            boolean z12 = VideoTextureView.this.f24065e == 3;
            if (i11 > 0 && i12 > 0) {
                z11 = true;
            }
            if (VideoTextureView.this.f24067g != null && z12 && z11) {
                if (VideoTextureView.this.f24077q != 0) {
                    VideoTextureView videoTextureView = VideoTextureView.this;
                    videoTextureView.seekTo(videoTextureView.f24077q);
                }
                VideoTextureView.this.start();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public VideoTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        m29511y();
    }

    /* renamed from: A */
    public final void m29506A() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (this.f24062b == null || this.f24066f == null) {
            return;
        }
        m29507B(false);
        if (!this.f24081u) {
            ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).requestAudioFocus(null, 3, 1);
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f24067g = mediaPlayer;
            int i11 = this.f24068h;
            if (i11 != 0) {
                mediaPlayer.setAudioSessionId(i11);
            } else {
                this.f24068h = mediaPlayer.getAudioSessionId();
            }
            this.f24067g.setOnPreparedListener(this.f24084x);
            this.f24067g.setOnVideoSizeChangedListener(this.f24083w);
            this.f24067g.setOnCompletionListener(this.f24085y);
            this.f24067g.setOnErrorListener(this.f24058A);
            this.f24067g.setOnInfoListener(this.f24086z);
            this.f24067g.setOnBufferingUpdateListener(this.f24059B);
            this.f24074n = 0;
            this.f24067g.setDataSource(getContext().getApplicationContext(), this.f24062b, this.f24063c);
            this.f24067g.setSurface(this.f24066f);
            if (this.f24081u) {
                this.f24067g.setVolume(0.0f, 0.0f);
            }
            if (this.f24082v) {
                this.f24067g.setLooping(true);
            }
            this.f24067g.setAudioStreamType(3);
            this.f24067g.setScreenOnWhilePlaying(true);
            this.f24067g.prepareAsync();
            this.f24064d = 1;
            m29510x();
        } catch (IOException unused) {
            Objects.toString(this.f24062b);
            this.f24064d = -1;
            this.f24065e = -1;
            this.f24058A.onError(this.f24067g, 1, 0);
        } catch (IllegalArgumentException unused2) {
            Objects.toString(this.f24062b);
            this.f24064d = -1;
            this.f24065e = -1;
            this.f24058A.onError(this.f24067g, 1, 0);
        } catch (Exception unused3) {
            Objects.toString(this.f24062b);
            this.f24064d = -1;
            this.f24065e = -1;
            this.f24058A.onError(this.f24067g, 1, 0);
        }
    }

    /* renamed from: B */
    public final void m29507B(boolean z11) {
        MediaPlayer mediaPlayer = this.f24067g;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f24067g.release();
            this.f24067g = null;
            this.f24064d = 0;
            if (z11) {
                this.f24065e = 0;
            }
            ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    /* renamed from: C */
    public void m29508C(Uri uri, Map map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f24062b = uri;
        this.f24063c = map;
        this.f24077q = 0;
        m29506A();
        requestLayout();
        invalidate();
    }

    /* renamed from: D */
    public final void m29509D() {
        try {
            if (this.f24071k.isShowing()) {
                this.f24071k.hide();
            } else {
                this.f24071k.show();
            }
        } catch (Exception e11) {
            e11.toString();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return this.f24078r;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return this.f24079s;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return this.f24080t;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.f24068h == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f24068h = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.f24068h;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f24067g != null) {
            return this.f24074n;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (m29512z()) {
            return this.f24067g.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (m29512z()) {
            return this.f24067g.getDuration();
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return m29512z() && this.f24067g.isPlaying();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(VideoTextureView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(VideoTextureView.class.getName());
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) throws IllegalStateException {
        boolean z11 = (i11 == 4 || i11 == 24 || i11 == 25 || i11 == 164 || i11 == 82 || i11 == 5 || i11 == 6) ? false : true;
        if (m29512z() && z11 && this.f24071k != null) {
            if (i11 == 79 || i11 == 85) {
                if (this.f24067g.isPlaying()) {
                    pause();
                    this.f24071k.show();
                } else {
                    start();
                    this.f24071k.hide();
                }
                return true;
            }
            if (i11 == 126) {
                if (!this.f24067g.isPlaying()) {
                    start();
                    this.f24071k.hide();
                }
                return true;
            }
            if (i11 == 86 || i11 == 127) {
                if (this.f24067g.isPlaying()) {
                    pause();
                    this.f24071k.show();
                }
                return true;
            }
            m29509D();
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        float rotation = getRotation();
        if (rotation == 90.0f || rotation == 270.0f) {
            i12 = i11;
            i11 = i12;
        }
        int defaultSize = View.getDefaultSize(this.f24069i, i11);
        int defaultSize2 = View.getDefaultSize(this.f24070j, i12);
        if (this.f24069i > 0 && this.f24070j > 0) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            int size2 = View.MeasureSpec.getSize(i12);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i14 = this.f24069i;
                int i15 = i14 * size2;
                int i16 = this.f24070j;
                if (i15 < size * i16) {
                    defaultSize = (i14 * size2) / i16;
                    defaultSize2 = size2;
                } else {
                    if (i14 * size2 > size * i16) {
                        defaultSize2 = (i16 * size) / i14;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                }
            } else if (mode == 1073741824) {
                int i17 = (this.f24070j * size) / this.f24069i;
                if (mode2 != Integer.MIN_VALUE || i17 <= size2) {
                    defaultSize2 = i17;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i13 = (this.f24069i * size2) / this.f24070j;
                    if (mode == Integer.MIN_VALUE && i13 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i18 = this.f24069i;
                    int i19 = this.f24070j;
                    if (mode2 != Integer.MIN_VALUE || i19 <= size2) {
                        i13 = i18;
                        size2 = i19;
                    } else {
                        i13 = (size2 * i18) / i19;
                    }
                    if (mode == Integer.MIN_VALUE && i13 > size) {
                        defaultSize2 = (i19 * size) / i18;
                        defaultSize = size;
                    }
                }
                defaultSize = i13;
                defaultSize2 = size2;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m29512z() || this.f24071k == null) {
            return false;
        }
        m29509D();
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m29512z() || this.f24071k == null) {
            return false;
        }
        m29509D();
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() throws IllegalStateException {
        if (m29512z() && this.f24067g.isPlaying()) {
            this.f24067g.pause();
            this.f24064d = 4;
        }
        this.f24065e = 4;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i11) throws IllegalStateException {
        if (!m29512z()) {
            this.f24077q = i11;
        } else {
            this.f24067g.seekTo(i11);
            this.f24077q = 0;
        }
    }

    public void setMediaController(MediaController mediaController) {
        MediaController mediaController2 = this.f24071k;
        if (mediaController2 != null) {
            mediaController2.hide();
        }
        this.f24071k = mediaController;
        m29510x();
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f24072l = onCompletionListener;
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        this.f24075o = onErrorListener;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        this.f24076p = onInfoListener;
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        this.f24073m = onPreparedListener;
    }

    public void setVideoPath(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        m29508C(uri, null);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() throws IllegalStateException {
        if (m29512z()) {
            this.f24067g.start();
            this.f24064d = 3;
        }
        this.f24065e = 3;
    }

    /* renamed from: x */
    public final void m29510x() {
        MediaController mediaController;
        if (this.f24067g == null || (mediaController = this.f24071k) == null) {
            return;
        }
        mediaController.setMediaPlayer(this);
        this.f24071k.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
        this.f24071k.setEnabled(m29512z());
    }

    /* renamed from: y */
    public final void m29511y() {
        this.f24069i = 0;
        this.f24070j = 0;
        setSurfaceTextureListener(this.f24060C);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f24064d = 0;
        this.f24065e = 0;
    }

    /* renamed from: z */
    public final boolean m29512z() {
        int i11;
        return (this.f24067g == null || (i11 = this.f24064d) == -1 || i11 == 0 || i11 == 1) ? false : true;
    }

    public VideoTextureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24061a = "TextureVideoView";
        this.f24064d = 0;
        this.f24065e = 0;
        this.f24066f = null;
        this.f24067g = null;
        this.f24083w = new C7878a();
        this.f24084x = new C7879b();
        this.f24085y = new C7880c();
        this.f24086z = new C7881d();
        this.f24058A = new C7882e();
        this.f24059B = new C7883f();
        this.f24060C = new TextureViewSurfaceTextureListenerC7884g();
        m29511y();
    }
}
