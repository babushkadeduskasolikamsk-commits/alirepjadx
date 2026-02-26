package com.aliexpress.component.media.video.controller;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.CountDownTimer;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.media.video.VerticalSeekBar;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import gq.AbstractC14942a;
import gq.AbstractC14943b;
import gq.AbstractC14945d;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kr.AbstractC18763c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p276hq.C15193a;
import p371kq.InterfaceC18760g;
import p563rq.AbstractC20861f;

@Metadata(m57990d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001vB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0010H\u0014¢\u0006\u0004\b%\u0010\u0014J)\u0010*\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b.\u0010-J\u0017\u00101\u001a\u00020\u00102\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010!J\u0017\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010!J\u0019\u00109\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J'\u0010>\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00102\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00102\u0006\u0010D\u001a\u00020(H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020(2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000bH\u0016¢\u0006\u0004\bI\u0010JJ!\u0010M\u001a\u0004\u0018\u00010\u00102\u0006\u0010K\u001a\u00020(2\b\b\u0002\u0010L\u001a\u00020(¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0010¢\u0006\u0004\bO\u0010\u0014R\"\u0010Q\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010FR\"\u0010V\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010P\u001a\u0004\bT\u0010R\"\u0004\bU\u0010FR*\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R*\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010X\u001a\u0004\b^\u0010Z\"\u0004\b_\u0010\\R\"\u0010c\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010P\u001a\u0004\ba\u0010R\"\u0004\bb\u0010FR\"\u0010g\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010P\u001a\u0004\be\u0010R\"\u0004\bf\u0010FR\u0014\u0010j\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010lR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010oR\u0016\u0010r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010qR\u0014\u0010u\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010t¨\u0006w"}, m57991d2 = {"Lcom/aliexpress/component/media/video/controller/AEDetailVideoControllerView;", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "Landroid/view/View$OnClickListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", UCCore.EVENT_PROGRESS, "secondaryProgress", "", "q", "(II)V", "r", "()V", "o", "l", "", ShareConstants.SHARE_TITLE, "setTitle", "(Ljava/lang/String;)V", "", "length", "setLength", "(J)V", "resId", "setCoverImage", "(I)V", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getCoverImageView", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "n", "Landroid/widget/SeekBar;", "seekBar", "", "fromUser", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "onStopTrackingTouch", "Lkq/g;", "player", "setVideoPlayer", "(Lkq/g;)V", "playState", "k", "playMode", "j", "Landroid/view/View;", MtopJSBridge.MtopJSParam.f38572V, "onClick", "(Landroid/view/View;)V", "status", "level", "scale", "e", "(III)V", "Landroid/net/NetworkInfo;", "info", "i", "(Landroid/net/NetworkInfo;)V", "mute", "h", "(Z)V", "messageId", "extra", "f", "(II)Z", "visible", "runToggleCallback", "t", "(ZZ)Lkotlin/Unit;", "s", "Z", "isHorizontalVideo", "()Z", "setHorizontalVideo", "getDisableFullScreen", "setDisableFullScreen", "disableFullScreen", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "getOnMuteButtonTap", "()Lkotlin/jvm/functions/Function0;", "setOnMuteButtonTap", "(Lkotlin/jvm/functions/Function0;)V", "onMuteButtonTap", "getToggleCallback", "setToggleCallback", "toggleCallback", "getTimerIsDisable", "setTimerIsDisable", "timerIsDisable", "m", "p", "setNavigationVisible", "isNavigationVisible", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTitle", "Landroid/os/CountDownTimer;", "Landroid/os/CountDownTimer;", "mDismissTopBottomCountDownTimer", "", "Ljava/util/List;", "clarities", "I", "defaultClarityIndex", "Lhq/a;", "Lhq/a;", "binding", "a", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AEDetailVideoControllerView extends AEBaseVideoControllerView implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isHorizontalVideo;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean disableFullScreen;

    /* renamed from: j, reason: from kotlin metadata */
    public Function0 onMuteButtonTap;

    /* renamed from: k, reason: from kotlin metadata */
    public Function0 toggleCallback;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean timerIsDisable;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isNavigationVisible;

    /* renamed from: n, reason: from kotlin metadata */
    public final TextView mTitle;

    /* renamed from: o, reason: from kotlin metadata */
    public CountDownTimer mDismissTopBottomCountDownTimer;

    /* renamed from: p, reason: from kotlin metadata */
    public List clarities;

    /* renamed from: q, reason: from kotlin metadata */
    public int defaultClarityIndex;

    /* renamed from: r, reason: from kotlin metadata */
    public final C15193a binding;

    /* renamed from: com.aliexpress.component.media.video.controller.AEDetailVideoControllerView$b */
    public static final class CountDownTimerC7892b extends CountDownTimer {
        public CountDownTimerC7892b() {
            super(4000L, 4000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            AEDetailVideoControllerView.m29571u(AEDetailVideoControllerView.this, false, false, 2, null);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEDetailVideoControllerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C15193a c15193aM52991c = C15193a.m52991c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(c15193aM52991c, "inflate(...)");
        this.binding = c15193aM52991c;
        View viewFindViewById = findViewById(AbstractC14943b.f44144V);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTitle = (TextView) viewFindViewById;
        c15193aM52991c.f44917h.setOnClickListener(this);
        c15193aM52991c.f44911b.setOnClickListener(this);
        c15193aM52991c.f44912c.setOnClickListener(this);
        c15193aM52991c.f44901L.setOnClickListener(this);
        c15193aM52991c.f44902M.setOnClickListener(this);
        c15193aM52991c.f44896G.setOnClickListener(this);
        c15193aM52991c.f44897H.setOnClickListener(this);
        c15193aM52991c.f44891B.setOnClickListener(this);
        c15193aM52991c.f44892C.setOnClickListener(this);
        c15193aM52991c.f44925p.setOnClickListener(this);
        c15193aM52991c.f44926q.setOnClickListener(this);
        c15193aM52991c.f44895F.setOnClickListener(this);
        c15193aM52991c.f44935z.setOnClickListener(this);
        c15193aM52991c.f44900K.setOnClickListener(this);
        c15193aM52991c.f44905P.setOnClickListener(this);
        c15193aM52991c.f44908S.setOnClickListener(this);
        setOnClickListener(this);
        c15193aM52991c.f44903N.setOnSeekBarChangeListener(this);
        c15193aM52991c.f44904O.setOnSeekBarChangeListener(this);
    }

    /* renamed from: u */
    public static /* synthetic */ Unit m29571u(AEDetailVideoControllerView aEDetailVideoControllerView, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        return aEDetailVideoControllerView.m29577t(z11, z12);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: e */
    public void mo29560e(int status, int level, int scale) {
        if (status == 2) {
            this.binding.f44913d.setImageResource(AbstractC14942a.f44114f);
        } else if (status == 5) {
            this.binding.f44913d.setImageResource(AbstractC14942a.f44115g);
        } else {
            int i11 = (int) ((level / scale) * 100);
            this.binding.f44913d.setImageResource((i11 < 0 || i11 >= 10) ? (10 > i11 || i11 >= 20) ? (20 > i11 || i11 >= 50) ? (49 > i11 || i11 >= 80) ? (80 > i11 || i11 >= 101) ? AbstractC14942a.f44112d : AbstractC14942a.f44110b : AbstractC14942a.f44113e : AbstractC14942a.f44112d : AbstractC14942a.f44111c : AbstractC14942a.f44109a);
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: f */
    public boolean mo29561f(int messageId, int extra) {
        if (messageId == -38 || messageId == Integer.MIN_VALUE || extra == -38 || extra == Integer.MIN_VALUE) {
            return true;
        }
        if (messageId == -1004 || messageId == -110 || messageId == 100) {
            this.binding.f44890A.setText(getContext().getString(AbstractC14945d.f44180b));
            this.binding.f44895F.setImageResource(AbstractC14942a.f44119k);
            this.binding.f44895F.setVisibility(0);
        } else {
            this.binding.f44890A.setText(getContext().getString(AbstractC14945d.f44179a));
            this.binding.f44895F.setVisibility(8);
        }
        return false;
    }

    public final boolean getDisableFullScreen() {
        return this.disableFullScreen;
    }

    @Nullable
    public final Function0<Unit> getOnMuteButtonTap() {
        return this.onMuteButtonTap;
    }

    public final boolean getTimerIsDisable() {
        return this.timerIsDisable;
    }

    @Nullable
    public final Function0<Unit> getToggleCallback() {
        return this.toggleCallback;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: h */
    public void mo29562h(boolean mute) {
        this.binding.f44896G.setImageResource(mute ? AbstractC14942a.f44120l : AbstractC14942a.f44122n);
        this.binding.f44897H.setImageResource(mute ? AbstractC14942a.f44120l : AbstractC14942a.f44122n);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: i */
    public void mo29563i(NetworkInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: j */
    public void mo29564j(int playMode) {
        switch (playMode) {
            case 10:
                C15193a c15193a = this.binding;
                c15193a.f44911b.setVisibility(8);
                c15193a.f44912c.setVisibility(8);
                c15193a.f44891B.setImageResource(AbstractC14942a.f44116h);
                if (this.disableFullScreen) {
                    c15193a.f44891B.setVisibility(4);
                } else {
                    c15193a.f44891B.setVisibility(0);
                }
                c15193a.f44892C.setImageResource(AbstractC14942a.f44116h);
                c15193a.f44892C.setVisibility(0);
                c15193a.f44925p.setVisibility(8);
                c15193a.f44926q.setVisibility(8);
                c15193a.f44914e.setVisibility(8);
                c15193a.f44931v.setVisibility(8);
                c15193a.f44929t.setVisibility(8);
                break;
            case 11:
                C15193a c15193a2 = this.binding;
                c15193a2.f44911b.setVisibility(0);
                c15193a2.f44912c.setVisibility(0);
                c15193a2.f44891B.setImageResource(AbstractC14942a.f44117i);
                c15193a2.f44892C.setImageResource(AbstractC14942a.f44117i);
                List list = this.clarities;
                if (list != null && list.size() > 1) {
                    c15193a2.f44925p.setVisibility(0);
                    c15193a2.f44926q.setVisibility(0);
                }
                c15193a2.f44914e.setVisibility(8);
                if (this.isHorizontalVideo) {
                    c15193a2.f44930u.setVisibility(8);
                    c15193a2.f44931v.setVisibility(0);
                    c15193a2.f44928s.setVisibility(8);
                    c15193a2.f44929t.setVisibility(0);
                    break;
                }
                break;
            case 12:
                C15193a c15193a3 = this.binding;
                c15193a3.f44911b.setVisibility(0);
                c15193a3.f44912c.setVisibility(0);
                c15193a3.f44925p.setVisibility(8);
                c15193a3.f44926q.setVisibility(8);
                c15193a3.f44931v.setVisibility(8);
                c15193a3.f44929t.setVisibility(8);
                break;
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: k */
    public void mo29565k(int playState) {
        switch (playState) {
            case -1:
                m29559d();
                m29571u(this, false, false, 2, null);
                this.binding.f44930u.setVisibility(this.isHorizontalVideo ? 8 : 0);
                this.binding.f44931v.setVisibility(this.isHorizontalVideo ? 0 : 8);
                this.binding.f44935z.setVisibility(0);
                this.binding.f44917h.setVisibility(8);
                break;
            case 1:
                this.binding.f44932w.setVisibility(8);
                this.binding.f44908S.setVisibility(8);
                this.binding.f44894E.setVisibility(0);
                this.binding.f44893D.setText(getContext().getString(AbstractC20861f.f61761D));
                this.binding.f44935z.setVisibility(8);
                this.binding.f44927r.setVisibility(8);
                this.binding.f44930u.setVisibility(8);
                this.binding.f44931v.setVisibility(8);
                this.binding.f44928s.setVisibility(8);
                this.binding.f44929t.setVisibility(8);
                this.binding.f44917h.setVisibility(8);
                break;
            case 2:
                m29567m();
                m29577t(this.isNavigationVisible, false);
                break;
            case 3:
                this.binding.f44894E.setVisibility(8);
                this.binding.f44901L.setImageResource(AbstractC14942a.f44118j);
                this.binding.f44902M.setImageResource(AbstractC14942a.f44118j);
                m29575r();
                m29577t(this.isNavigationVisible, false);
                break;
            case 4:
                this.binding.f44894E.setVisibility(8);
                this.binding.f44901L.setImageResource(AbstractC14942a.f44121m);
                this.binding.f44902M.setImageResource(AbstractC14942a.f44121m);
                m29572o();
                break;
            case 5:
                this.binding.f44894E.setVisibility(0);
                this.binding.f44901L.setImageResource(AbstractC14942a.f44118j);
                this.binding.f44902M.setImageResource(AbstractC14942a.f44118j);
                m29575r();
                break;
            case 6:
                this.binding.f44894E.setVisibility(0);
                this.binding.f44901L.setImageResource(AbstractC14942a.f44121m);
                this.binding.f44902M.setImageResource(AbstractC14942a.f44121m);
                this.binding.f44893D.setText(getContext().getString(AbstractC20861f.f61761D));
                m29572o();
                break;
            case 7:
                m29559d();
                m29577t(false, false);
                InterfaceC18760g mVideoPlayer = getMVideoPlayer();
                if (mVideoPlayer != null) {
                    mVideoPlayer.mo29534a();
                    break;
                }
                break;
            case 8:
                this.binding.f44908S.setVisibility(0);
                break;
        }
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: l */
    public void mo29566l() {
        setControllVisible(false);
        m29559d();
        m29572o();
        m29574q(0, 0);
        C15193a c15193a = this.binding;
        c15193a.f44917h.setVisibility(0);
        c15193a.f44932w.setVisibility(0);
        c15193a.f44928s.setVisibility(8);
        c15193a.f44929t.setVisibility(8);
        c15193a.f44891B.setImageResource(AbstractC14942a.f44116h);
        if (this.disableFullScreen) {
            c15193a.f44891B.setVisibility(8);
        }
        c15193a.f44892C.setImageResource(AbstractC14942a.f44116h);
        c15193a.f44930u.setVisibility(this.isHorizontalVideo ? 8 : 0);
        c15193a.f44931v.setVisibility(this.isHorizontalVideo ? 0 : 8);
        c15193a.f44911b.setVisibility(8);
        c15193a.f44912c.setVisibility(8);
        c15193a.f44894E.setVisibility(8);
        c15193a.f44935z.setVisibility(8);
        c15193a.f44927r.setVisibility(8);
        c15193a.f44908S.setVisibility(8);
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    /* renamed from: n */
    public void mo29568n() {
        InterfaceC18760g mVideoPlayer = getMVideoPlayer();
        long currentPosition = mVideoPlayer != null ? mVideoPlayer.getCurrentPosition() : 0L;
        InterfaceC18760g mVideoPlayer2 = getMVideoPlayer();
        long duration = mVideoPlayer2 != null ? mVideoPlayer2.getDuration() : 0L;
        InterfaceC18760g mVideoPlayer3 = getMVideoPlayer();
        m29574q((int) ((currentPosition * 100.0f) / duration), mVideoPlayer3 != null ? mVideoPlayer3.getMBufferPercentage() : 0);
        C15193a c15193a = this.binding;
        c15193a.f44898I.setText(AbstractC18763c.m60382f(currentPosition));
        c15193a.f44899J.setText(AbstractC18763c.m60382f(currentPosition));
        c15193a.f44933x.setText(AbstractC18763c.m60382f(duration));
        c15193a.f44934y.setText(AbstractC18763c.m60382f(duration));
        c15193a.f44906Q.setText(AbstractC18763c.m60380d(new Date()));
    }

    /* renamed from: o */
    public final void m29572o() {
        CountDownTimer countDownTimer = this.mDismissTopBottomCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC18760g mVideoPlayer;
        InterfaceC18760g mVideoPlayer2;
        InterfaceC18760g mVideoPlayer3;
        InterfaceC18760g mVideoPlayer4;
        InterfaceC18760g mVideoPlayer5;
        InterfaceC18760g mVideoPlayer6;
        if (Intrinsics.areEqual(v11, this.binding.f44917h)) {
            m29576s();
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44911b) || Intrinsics.areEqual(v11, this.binding.f44912c)) {
            InterfaceC18760g mVideoPlayer7 = getMVideoPlayer();
            if (mVideoPlayer7 != null && mVideoPlayer7.mo29537e()) {
                InterfaceC18760g mVideoPlayer8 = getMVideoPlayer();
                if (mVideoPlayer8 != null) {
                    mVideoPlayer8.mo29535c();
                    return;
                }
                return;
            }
            InterfaceC18760g mVideoPlayer9 = getMVideoPlayer();
            if (mVideoPlayer9 == null || !mVideoPlayer9.mo29543l()) {
                AbstractC8190i.m30865c("AEDetailVideoController", "Click should not be here", new Object[0]);
                return;
            }
            InterfaceC18760g mVideoPlayer10 = getMVideoPlayer();
            if (mVideoPlayer10 != null) {
                mVideoPlayer10.mo29539h();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44901L) || Intrinsics.areEqual(v11, this.binding.f44902M)) {
            InterfaceC18760g mVideoPlayer11 = getMVideoPlayer();
            if ((mVideoPlayer11 != null && mVideoPlayer11.isPlaying()) || ((mVideoPlayer = getMVideoPlayer()) != null && mVideoPlayer.mo29545n())) {
                InterfaceC18760g mVideoPlayer12 = getMVideoPlayer();
                if (mVideoPlayer12 != null) {
                    mVideoPlayer12.pause();
                    return;
                }
                return;
            }
            InterfaceC18760g mVideoPlayer13 = getMVideoPlayer();
            if ((mVideoPlayer13 == null || !mVideoPlayer13.mo29538f()) && ((mVideoPlayer2 = getMVideoPlayer()) == null || !mVideoPlayer2.mo29536d())) {
                AbstractC8190i.m30865c("AEDetailVideoController", "Click should not be here", new Object[0]);
                return;
            }
            InterfaceC18760g mVideoPlayer14 = getMVideoPlayer();
            if (mVideoPlayer14 != null) {
                mVideoPlayer14.resume();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44896G) || Intrinsics.areEqual(v11, this.binding.f44897H)) {
            setMute(!AEBaseVideoControllerView.INSTANCE.m29569a());
            Function0 function0 = this.onMuteButtonTap;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44891B) || Intrinsics.areEqual(v11, this.binding.f44892C)) {
            InterfaceC18760g mVideoPlayer15 = getMVideoPlayer();
            if ((mVideoPlayer15 != null && mVideoPlayer15.mo29546o()) || ((mVideoPlayer3 = getMVideoPlayer()) != null && mVideoPlayer3.mo29543l())) {
                InterfaceC18760g mVideoPlayer16 = getMVideoPlayer();
                if (mVideoPlayer16 != null) {
                    mVideoPlayer16.mo29540i();
                    return;
                }
                return;
            }
            InterfaceC18760g mVideoPlayer17 = getMVideoPlayer();
            if (mVideoPlayer17 == null || !mVideoPlayer17.mo29537e()) {
                AbstractC8190i.m30865c("AEDetailVideoController", "Click should not be here", new Object[0]);
                return;
            }
            InterfaceC18760g mVideoPlayer18 = getMVideoPlayer();
            if (mVideoPlayer18 != null) {
                mVideoPlayer18.mo29535c();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44925p) || Intrinsics.areEqual(v11, this.binding.f44926q)) {
            m29571u(this, false, false, 2, null);
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44895F)) {
            InterfaceC18760g mVideoPlayer19 = getMVideoPlayer();
            if (mVideoPlayer19 != null) {
                mVideoPlayer19.resume();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44900K)) {
            InterfaceC18760g mVideoPlayer20 = getMVideoPlayer();
            if (mVideoPlayer20 != null) {
                mVideoPlayer20.resume();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44908S) || Intrinsics.areEqual(v11, this.binding.f44935z)) {
            InterfaceC18760g mVideoPlayer21 = getMVideoPlayer();
            if (mVideoPlayer21 != null) {
                mVideoPlayer21.mo29534a();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(v11, this.binding.f44905P)) {
            ToastUtil.m29423a(getContext(), getContext().getString(AbstractC20861f.f61770h), 1);
            return;
        }
        if (Intrinsics.areEqual(v11, this)) {
            InterfaceC18760g mVideoPlayer22 = getMVideoPlayer();
            if ((mVideoPlayer22 == null || !mVideoPlayer22.isPlaying()) && (((mVideoPlayer4 = getMVideoPlayer()) == null || !mVideoPlayer4.mo29538f()) && (((mVideoPlayer5 = getMVideoPlayer()) == null || !mVideoPlayer5.mo29545n()) && ((mVideoPlayer6 = getMVideoPlayer()) == null || !mVideoPlayer6.mo29536d())))) {
                return;
            }
            m29571u(this, !getControllVisible(), false, 2, null);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (seekBar != null) {
            long duration = (long) (((getMVideoPlayer() != null ? r3.getDuration() : 0L) * progress) / 100.0f);
            this.binding.f44898I.setText(AbstractC18763c.m60382f(duration));
            this.binding.f44899J.setText(AbstractC18763c.m60382f(duration));
        }
        AbstractC8190i.m30863a("AEDetailVideoController", "OnProgressChange", new Object[0]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        AbstractC8190i.m30863a("AEDetailVideoController", "SeekBar Tracking Touch Start", new Object[0]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        InterfaceC18760g mVideoPlayer;
        InterfaceC18760g mVideoPlayer2;
        InterfaceC18760g mVideoPlayer3 = getMVideoPlayer();
        if (((mVideoPlayer3 != null && mVideoPlayer3.mo29536d()) || ((mVideoPlayer = getMVideoPlayer()) != null && mVideoPlayer.mo29538f())) && (mVideoPlayer2 = getMVideoPlayer()) != null) {
            mVideoPlayer2.resume();
        }
        float duration = ((getMVideoPlayer() != null ? r5.getDuration() : 0L) * (this.isHorizontalVideo ? this.binding.f44904O : this.binding.f44903N).getProgress()) / 100.0f;
        InterfaceC18760g mVideoPlayer4 = getMVideoPlayer();
        if (mVideoPlayer4 != null) {
            mVideoPlayer4.mo29542k((long) duration);
        }
        m29575r();
    }

    /* renamed from: p, reason: from getter */
    public final boolean getIsNavigationVisible() {
        return this.isNavigationVisible;
    }

    /* renamed from: q */
    public final void m29574q(int progress, int secondaryProgress) {
        C15193a c15193a = this.binding;
        c15193a.f44903N.setProgress(progress);
        VerticalSeekBar.m29553b(c15193a.f44904O, progress, false, 2, null);
        c15193a.f44915f.setProgress(progress);
        c15193a.f44916g.setProgress(progress);
        c15193a.f44903N.setSecondaryProgress(secondaryProgress);
        c15193a.f44904O.setSecondaryProgress(secondaryProgress);
        c15193a.f44915f.setSecondaryProgress(secondaryProgress);
        c15193a.f44916g.setSecondaryProgress(secondaryProgress);
    }

    /* renamed from: r */
    public final void m29575r() {
        if (this.timerIsDisable) {
            return;
        }
        m29572o();
        if (this.mDismissTopBottomCountDownTimer == null) {
            this.mDismissTopBottomCountDownTimer = new CountDownTimerC7892b();
        }
        CountDownTimer countDownTimer = this.mDismissTopBottomCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    /* renamed from: s */
    public final void m29576s() {
        InterfaceC18760g mVideoPlayer;
        InterfaceC18760g mVideoPlayer2;
        InterfaceC18760g mVideoPlayer3;
        InterfaceC18760g mVideoPlayer4 = getMVideoPlayer();
        if ((mVideoPlayer4 != null && mVideoPlayer4.mo29544m()) || ((mVideoPlayer = getMVideoPlayer()) != null && mVideoPlayer.mo29541j())) {
            InterfaceC18760g mVideoPlayer5 = getMVideoPlayer();
            if (mVideoPlayer5 != null) {
                mVideoPlayer5.start();
            }
            setMute(AEBaseVideoControllerView.INSTANCE.m29569a());
            return;
        }
        InterfaceC18760g mVideoPlayer6 = getMVideoPlayer();
        if (((mVideoPlayer6 == null || !mVideoPlayer6.mo29538f()) && ((mVideoPlayer2 = getMVideoPlayer()) == null || !mVideoPlayer2.mo29536d())) || (mVideoPlayer3 = getMVideoPlayer()) == null) {
            return;
        }
        mVideoPlayer3.resume();
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setCoverImage(int resId) {
        this.binding.f44932w.setImageResource(resId);
    }

    public final void setDisableFullScreen(boolean z11) {
        this.disableFullScreen = z11;
    }

    public final void setHorizontalVideo(boolean z11) {
        this.isHorizontalVideo = z11;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setLength(long length) {
    }

    public final void setNavigationVisible(boolean z11) {
        this.isNavigationVisible = z11;
    }

    public final void setOnMuteButtonTap(@Nullable Function0<Unit> function0) {
        this.onMuteButtonTap = function0;
    }

    public final void setTimerIsDisable(boolean z11) {
        this.timerIsDisable = z11;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mTitle.setText(title);
    }

    public final void setToggleCallback(@Nullable Function0<Unit> function0) {
        this.toggleCallback = function0;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    public void setVideoPlayer(@NotNull InterfaceC18760g player) {
        Intrinsics.checkNotNullParameter(player, "player");
        super.setVideoPlayer(player);
        List list = this.clarities;
        if (list == null || list.size() <= 1 || getMVideoPlayer() == null) {
            return;
        }
        AbstractC0272a.m854a(list.get(this.defaultClarityIndex));
        throw null;
    }

    /* renamed from: t */
    public final Unit m29577t(boolean visible, boolean runToggleCallback) {
        Function0 function0;
        C15193a c15193a = this.binding;
        int i11 = 8;
        c15193a.f44930u.setVisibility((!visible || this.isHorizontalVideo) ? 8 : 0);
        c15193a.f44931v.setVisibility((visible && this.isHorizontalVideo) ? 0 : 8);
        c15193a.f44928s.setVisibility((!visible || this.isHorizontalVideo) ? 8 : 0);
        c15193a.f44929t.setVisibility((visible && this.isHorizontalVideo) ? 0 : 8);
        c15193a.f44915f.setVisibility((visible || this.isHorizontalVideo) ? 8 : 0);
        VerticalSeekBar verticalSeekBar = c15193a.f44916g;
        if (!visible && this.isHorizontalVideo) {
            i11 = 0;
        }
        verticalSeekBar.setVisibility(i11);
        setControllVisible(visible);
        AEBaseVideoControllerView.InterfaceC7889b mControllToggleListener = getMControllToggleListener();
        if (mControllToggleListener != null) {
            mControllToggleListener.mo29570a(visible);
        }
        if (runToggleCallback && (function0 = this.toggleCallback) != null) {
            function0.invoke();
        }
        if (!visible) {
            m29572o();
            return Unit.INSTANCE;
        }
        InterfaceC18760g mVideoPlayer = getMVideoPlayer();
        if (mVideoPlayer == null) {
            return null;
        }
        if (mVideoPlayer.mo29538f() && mVideoPlayer.mo29536d()) {
            m29575r();
        }
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView
    @NotNull
    public RemoteImageView getCoverImageView() {
        RemoteImageViewExt coverImage = this.binding.f44932w;
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
        return coverImage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEDetailVideoControllerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C15193a c15193aM52991c = C15193a.m52991c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(c15193aM52991c, "inflate(...)");
        this.binding = c15193aM52991c;
        View viewFindViewById = findViewById(AbstractC14943b.f44144V);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTitle = (TextView) viewFindViewById;
        c15193aM52991c.f44917h.setOnClickListener(this);
        c15193aM52991c.f44911b.setOnClickListener(this);
        c15193aM52991c.f44912c.setOnClickListener(this);
        c15193aM52991c.f44901L.setOnClickListener(this);
        c15193aM52991c.f44902M.setOnClickListener(this);
        c15193aM52991c.f44896G.setOnClickListener(this);
        c15193aM52991c.f44897H.setOnClickListener(this);
        c15193aM52991c.f44891B.setOnClickListener(this);
        c15193aM52991c.f44892C.setOnClickListener(this);
        c15193aM52991c.f44925p.setOnClickListener(this);
        c15193aM52991c.f44926q.setOnClickListener(this);
        c15193aM52991c.f44895F.setOnClickListener(this);
        c15193aM52991c.f44935z.setOnClickListener(this);
        c15193aM52991c.f44900K.setOnClickListener(this);
        c15193aM52991c.f44905P.setOnClickListener(this);
        c15193aM52991c.f44908S.setOnClickListener(this);
        setOnClickListener(this);
        c15193aM52991c.f44903N.setOnSeekBarChangeListener(this);
        c15193aM52991c.f44904O.setOnSeekBarChangeListener(this);
    }
}
