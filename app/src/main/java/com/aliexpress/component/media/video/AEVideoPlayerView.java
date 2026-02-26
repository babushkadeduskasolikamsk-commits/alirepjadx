package com.aliexpress.component.media.video;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.NetworkInfo;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.component.media.video.manager.AEVideoPlayerManager;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p125uc.webview.export.media.CommandID;
import com.p125uc.webview.export.media.MessageID;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import iq.C16860b;
import iq.InterfaceC16859a;
import java.io.IOException;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m90.C19065d;
import mq.InterfaceC19202a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p271hi.AbstractC15144h;
import p339jq.AbstractC17532a;
import p371kq.InterfaceC18760g;

@Metadata(m57990d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 S2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001ZB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000b¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000b¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u0010J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010\u0010J\u000f\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010\u0010J\u0017\u0010/\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b/\u0010,J\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u000bH\u0017¢\u0006\u0004\b5\u0010'J\u0017\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000200H\u0016¢\u0006\u0004\b7\u00103J\u000f\u00108\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u0010\u0010J\u000f\u00109\u001a\u00020\u0015H\u0016¢\u0006\u0004\b9\u0010\u0017J\u000f\u0010:\u001a\u00020\u0015H\u0016¢\u0006\u0004\b:\u0010\u0017J\u000f\u0010;\u001a\u00020\u0015H\u0016¢\u0006\u0004\b;\u0010\u0017J\u000f\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b<\u0010\u0017J\u000f\u0010=\u001a\u00020\u0015H\u0016¢\u0006\u0004\b=\u0010\u0017J\u000f\u0010>\u001a\u00020\u0015H\u0016¢\u0006\u0004\b>\u0010\u0017J\u000f\u0010?\u001a\u00020\u0015H\u0016¢\u0006\u0004\b?\u0010\u0017J\u000f\u0010@\u001a\u00020\u0015H\u0016¢\u0006\u0004\b@\u0010\u0017J\u000f\u0010A\u001a\u00020\u0015H\u0016¢\u0006\u0004\bA\u0010\u0017J\u000f\u0010B\u001a\u00020\u0015H\u0016¢\u0006\u0004\bB\u0010\u0017J\u000f\u0010C\u001a\u00020)H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u000bH\u0016¢\u0006\u0004\bE\u0010$J\u000f\u0010F\u001a\u00020\u0015H\u0016¢\u0006\u0004\bF\u0010\u0017J\u000f\u0010G\u001a\u00020\u0015H\u0016¢\u0006\u0004\bG\u0010\u0017J\u000f\u0010H\u001a\u00020\u0015H\u0016¢\u0006\u0004\bH\u0010\u0017J\u000f\u0010I\u001a\u00020\u000bH\u0016¢\u0006\u0004\bI\u0010$J\u000f\u0010J\u001a\u00020)H\u0016¢\u0006\u0004\bJ\u0010DJ\u000f\u0010K\u001a\u00020\u000bH\u0016¢\u0006\u0004\bK\u0010$J\u000f\u0010L\u001a\u00020)H\u0016¢\u0006\u0004\bL\u0010DJ'\u0010O\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u000eH\u0016¢\u0006\u0004\bU\u0010\u0010J\u0017\u0010X\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020VH\u0007¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u000eH\u0016¢\u0006\u0004\bZ\u0010\u0010J'\u0010_\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000bH\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\bc\u0010dJ'\u0010e\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000bH\u0016¢\u0006\u0004\be\u0010`R\u0018\u0010h\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010gR\u0016\u0010j\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010OR\u0018\u0010m\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010lR\u0016\u0010o\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010nR\u0018\u0010r\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010sR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010z\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010{R$\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010}R\u0016\u0010\u007f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010OR\u0018\u0010\u0081\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bG\u0010\u0080\u0001R\u0017\u0010\u0082\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010OR\u0018\u0010\u0083\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010\u0080\u0001R\u0017\u0010\u0084\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010SR\u0018\u0010\u0086\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010OR,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u0092\u0001\u001a\u00020\u000b2\u0007\u0010\u008f\u0001\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010O\u001a\u0005\b\u0091\u0001\u0010$R8\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R&\u0010\u009e\u0001\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010S\u001a\u0005\b\u009c\u0001\u0010D\"\u0005\b\u009d\u0001\u0010,R,\u0010¦\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R+\u0010\u00ad\u0001\u001a\u0005\u0018\u00010§\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u000f\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R+\u0010´\u0001\u001a\u0005\u0018\u00010®\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R+\u0010»\u0001\u001a\u0005\u0018\u00010µ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0012\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R'\u0010¿\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u0080\u0001\u001a\u0005\b¼\u0001\u0010\u0017\"\u0006\b½\u0001\u0010¾\u0001R'\u0010Â\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bA\u0010\u0080\u0001\u001a\u0005\bÀ\u0001\u0010\u0017\"\u0006\bÁ\u0001\u0010¾\u0001R1\u0010É\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010Ã\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0016\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R1\u0010Ì\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010Ã\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bB\u0010Ä\u0001\u001a\u0006\bÊ\u0001\u0010Æ\u0001\"\u0006\bË\u0001\u0010È\u0001R_\u0010_\u001a9\u0012\u0015\u0012\u00130\u000b¢\u0006\u000e\bÎ\u0001\u0012\t\bÏ\u0001\u0012\u0004\b\b(]\u0012\u0015\u0012\u00130\u000b¢\u0006\u000e\bÎ\u0001\u0012\t\bÏ\u0001\u0012\u0004\b\b(^\u0012\u0004\u0012\u00020\u000e\u0018\u00010Í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R\u0018\u0010×\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010¨\u0001R\u0018\u0010Û\u0001\u001a\u00030Ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0018\u0010Ý\u0001\u001a\u00030®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010¯\u0001R\u0018\u0010ß\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010¶\u0001R\u0018\u0010ã\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0017\u0010ä\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010¡\u0001R,\u0010æ\u0001\u001a\u0005\u0018\u00010å\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R,\u0010í\u0001\u001a\u0005\u0018\u00010ì\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001¨\u0006ó\u0001"}, m57991d2 = {"Lcom/aliexpress/component/media/video/AEVideoPlayerView;", "Landroid/widget/FrameLayout;", "Lkq/g;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroidx/lifecycle/u;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", MtopJSBridge.MtopJSParam.f38572V, "()V", "y", "x", "w", "K", "", "A", "()Z", "", "url", "", "headers", "N", "(Ljava/lang/String;Ljava/util/Map;)V", "mediaId", "M", "(ILjava/lang/String;Ljava/util/Map;)V", "getUrl", "()Ljava/lang/String;", "getMediaId", "()I", "type", "setPlayerType", "(I)V", "start", "", "position", "O", "(J)V", UCCore.EVENT_RESUME, "pause", "k", "", "scale", "setVideoVolume", "(F)V", "volume", "setStreamVolume", "speed", "setSpeed", "i", "c", "h", "m", "j", "n", "d", "isPlaying", "f", "z", "B", CommandID.getCurrentPosition, "()J", "getVolume", "e", "l", "o", "getMaxVolume", "getDuration", "getBufferPercentage", "getTcpSpeed", "status", "level", "I", "(III)V", "Landroid/net/NetworkInfo;", "activeNetworkInfo", "J", "(Landroid/net/NetworkInfo;)V", "L", "Landroidx/lifecycle/v;", "owner", "onDestroy", "(Landroidx/lifecycle/v;)V", "a", "Landroid/graphics/SurfaceTexture;", "surface", "width", "height", "onSurfaceTextureSizeChanged", "(Landroid/graphics/SurfaceTexture;II)V", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "onSurfaceTextureAvailable", "Landroid/media/AudioManager;", "Landroid/media/AudioManager;", "mAudioManager", "b", "mDuration", "Landroid/media/MediaPlayer;", "Landroid/media/MediaPlayer;", "mMediaPlayer", "Landroid/widget/FrameLayout;", "mContainer", "Lcom/aliexpress/component/media/video/SimpleVideoTextureView;", "Lcom/aliexpress/component/media/video/SimpleVideoTextureView;", "mTextureView", "Landroid/graphics/SurfaceTexture;", "mSurfaceTexture", "Landroid/view/Surface;", "g", "Landroid/view/Surface;", "mSurface", "Ljava/lang/String;", "mUrl", "Ljava/lang/Integer;", "mMediaId", "Ljava/util/Map;", "mHeaders", "mBufferPercentage", "Z", "continueFromLastPosition", "mCurrentMode", "mMute", "mMaxLength", "p", "mPlayerType", "Lm90/d;", "q", "Lm90/d;", "getStateController", "()Lm90/d;", "setStateController", "(Lm90/d;)V", "stateController", "value", "r", "getMCurrentState", "mCurrentState", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "s", "Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "getMController", "()Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;", "setMController", "(Lcom/aliexpress/component/media/video/controller/AEBaseVideoControllerView;)V", "mController", "t", "getSkipToPosition", "setSkipToPosition", "skipToPosition", "Landroid/media/MediaPlayer$OnCompletionListener;", "u", "Landroid/media/MediaPlayer$OnCompletionListener;", "getOnCompletionListener", "()Landroid/media/MediaPlayer$OnCompletionListener;", "setOnCompletionListener", "(Landroid/media/MediaPlayer$OnCompletionListener;)V", "onCompletionListener", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnPreparedListener;", "getOnPreparedListener", "()Landroid/media/MediaPlayer$OnPreparedListener;", "setOnPreparedListener", "(Landroid/media/MediaPlayer$OnPreparedListener;)V", "onPreparedListener", "Landroid/media/MediaPlayer$OnErrorListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "getOnErrorListener", "()Landroid/media/MediaPlayer$OnErrorListener;", "setOnErrorListener", "(Landroid/media/MediaPlayer$OnErrorListener;)V", "onErrorListener", "Landroid/media/MediaPlayer$OnInfoListener;", "Landroid/media/MediaPlayer$OnInfoListener;", "getOnInfoListener", "()Landroid/media/MediaPlayer$OnInfoListener;", "setOnInfoListener", "(Landroid/media/MediaPlayer$OnInfoListener;)V", "onInfoListener", "getDisableRotation", "setDisableRotation", "(Z)V", "disableRotation", "getDisableFullScreen", "setDisableFullScreen", "disableFullScreen", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "getEnterFullScreen", "()Lkotlin/jvm/functions/Function0;", "setEnterFullScreen", "(Lkotlin/jvm/functions/Function0;)V", CommandID.enterFullScreen, "getOnPause", "setOnPause", MessageID.onPause, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "C", "Lkotlin/jvm/functions/Function2;", "getOnSurfaceTextureSizeChanged", "()Lkotlin/jvm/functions/Function2;", "setOnSurfaceTextureSizeChanged", "(Lkotlin/jvm/functions/Function2;)V", "D", "mOnPreparedListener", "Landroid/media/MediaPlayer$OnVideoSizeChangedListener;", "E", "Landroid/media/MediaPlayer$OnVideoSizeChangedListener;", "mOnVideoSizeChangedListener", "F", "mOnErrorListener", "G", "mOnInfoListener", "Landroid/media/MediaPlayer$OnBufferingUpdateListener;", "H", "Landroid/media/MediaPlayer$OnBufferingUpdateListener;", "mOnBufferingUpdateListener", "mOnCompletionListener", "Lmq/a;", "mPositionStore", "Lmq/a;", "getMPositionStore", "()Lmq/a;", "setMPositionStore", "(Lmq/a;)V", "Liq/a;", "trackInfoListener", "Liq/a;", "getTrackInfoListener", "()Liq/a;", "setTrackInfoListener", "(Liq/a;)V", "component-media_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAEVideoPlayerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEVideoPlayerView.kt\ncom/aliexpress/component/media/video/AEVideoPlayerView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,739:1\n96#2,13:740\n1#3:753\n*S KotlinDebug\n*F\n+ 1 AEVideoPlayerView.kt\ncom/aliexpress/component/media/video/AEVideoPlayerView\n*L\n122#1:740,13\n*E\n"})
/* loaded from: classes4.dex */
public final class AEVideoPlayerView extends FrameLayout implements InterfaceC18760g, TextureView.SurfaceTextureListener, InterfaceC2176u {

    /* renamed from: A, reason: from kotlin metadata */
    public Function0 enterFullScreen;

    /* renamed from: B, reason: from kotlin metadata */
    public Function0 onPause;

    /* renamed from: C, reason: from kotlin metadata */
    public Function2 onSurfaceTextureSizeChanged;

    /* renamed from: D, reason: from kotlin metadata */
    public final MediaPlayer.OnPreparedListener mOnPreparedListener;

    /* renamed from: E, reason: from kotlin metadata */
    public final MediaPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener;

    /* renamed from: F, reason: from kotlin metadata */
    public final MediaPlayer.OnErrorListener mOnErrorListener;

    /* renamed from: G, reason: from kotlin metadata */
    public final MediaPlayer.OnInfoListener mOnInfoListener;

    /* renamed from: H, reason: from kotlin metadata */
    public final MediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;

    /* renamed from: I, reason: from kotlin metadata */
    public final MediaPlayer.OnCompletionListener mOnCompletionListener;

    /* renamed from: a, reason: from kotlin metadata */
    public AudioManager mAudioManager;

    /* renamed from: b, reason: from kotlin metadata */
    public int mDuration;

    /* renamed from: c, reason: from kotlin metadata */
    public MediaPlayer mMediaPlayer;

    /* renamed from: d, reason: from kotlin metadata */
    public FrameLayout mContainer;

    /* renamed from: e, reason: from kotlin metadata */
    public SimpleVideoTextureView mTextureView;

    /* renamed from: f, reason: from kotlin metadata */
    public SurfaceTexture mSurfaceTexture;

    /* renamed from: g, reason: from kotlin metadata */
    public Surface mSurface;

    /* renamed from: h, reason: from kotlin metadata */
    public String mUrl;

    /* renamed from: i, reason: from kotlin metadata */
    public Integer mMediaId;

    /* renamed from: j, reason: from kotlin metadata */
    public Map mHeaders;

    /* renamed from: k, reason: from kotlin metadata */
    public int mBufferPercentage;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean continueFromLastPosition;

    /* renamed from: m, reason: from kotlin metadata */
    public int mCurrentMode;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean mMute;

    /* renamed from: o, reason: from kotlin metadata */
    public long mMaxLength;

    /* renamed from: p, reason: from kotlin metadata */
    public int mPlayerType;

    /* renamed from: q, reason: from kotlin metadata */
    public C19065d stateController;

    /* renamed from: r, reason: from kotlin metadata */
    public int mCurrentState;

    /* renamed from: s, reason: from kotlin metadata */
    public AEBaseVideoControllerView mController;

    /* renamed from: t, reason: from kotlin metadata */
    public long skipToPosition;

    /* renamed from: u, reason: from kotlin metadata */
    public MediaPlayer.OnCompletionListener onCompletionListener;

    /* renamed from: v, reason: from kotlin metadata */
    public MediaPlayer.OnPreparedListener onPreparedListener;

    /* renamed from: w, reason: from kotlin metadata */
    public MediaPlayer.OnErrorListener onErrorListener;

    /* renamed from: x, reason: from kotlin metadata */
    public MediaPlayer.OnInfoListener onInfoListener;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean disableRotation;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean disableFullScreen;

    /* renamed from: com.aliexpress.component.media.video.AEVideoPlayerView$b */
    public static final class ViewOnAttachStateChangeListenerC7886b implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f24131a;

        /* renamed from: b */
        public final /* synthetic */ AEVideoPlayerView f24132b;

        public ViewOnAttachStateChangeListenerC7886b(View view, AEVideoPlayerView aEVideoPlayerView) {
            this.f24131a = view;
            this.f24132b = aEVideoPlayerView;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f24131a.removeOnAttachStateChangeListener(this);
            AbstractC15144h.m52882e(this.f24132b).mo1133U1().mo10257a(this.f24132b);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.aliexpress.component.media.video.AEVideoPlayerView$c */
    public static final class ViewOnAttachStateChangeListenerC7887c implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f24133a;

        /* renamed from: b */
        public final /* synthetic */ AEVideoPlayerView f24134b;

        public ViewOnAttachStateChangeListenerC7887c(View view, AEVideoPlayerView aEVideoPlayerView) {
            this.f24133a = view;
            this.f24134b = aEVideoPlayerView;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f24133a.removeOnAttachStateChangeListener(this);
            AbstractC15144h.m52882e(this.f24134b).mo1133U1().mo10257a(this.f24134b);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEVideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.mContainer = frameLayout;
        this.continueFromLastPosition = true;
        this.mCurrentMode = 10;
        this.mMute = true;
        this.mPlayerType = 222;
        frameLayout.setBackgroundColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
        addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
        if (ViewCompat.m7254c0(this)) {
            AbstractC15144h.m52882e(this).mo1133U1().mo10257a(this);
        } else {
            addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC7886b(this, this));
        }
        this.mOnPreparedListener = new MediaPlayer.OnPreparedListener() { // from class: kq.a
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
                AEVideoPlayerView.m29517G(this.f54327a, mediaPlayer);
            }
        };
        this.mOnVideoSizeChangedListener = new MediaPlayer.OnVideoSizeChangedListener() { // from class: kq.b
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i11, int i12) {
                AEVideoPlayerView.m29518H(this.f54328a, mediaPlayer, i11, i12);
            }
        };
        this.mOnErrorListener = new MediaPlayer.OnErrorListener() { // from class: kq.c
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i11, int i12) {
                return AEVideoPlayerView.m29515E(this.f54329a, mediaPlayer, i11, i12);
            }
        };
        this.mOnInfoListener = new MediaPlayer.OnInfoListener() { // from class: kq.d
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
                return AEVideoPlayerView.m29516F(this.f54330a, mediaPlayer, i11, i12);
            }
        };
        this.mOnBufferingUpdateListener = new MediaPlayer.OnBufferingUpdateListener() { // from class: kq.e
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i11) {
                AEVideoPlayerView.m29513C(this.f54331a, mediaPlayer, i11);
            }
        };
        this.mOnCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: kq.f
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                AEVideoPlayerView.m29514D(this.f54332a, mediaPlayer);
            }
        };
    }

    /* renamed from: C */
    public static final void m29513C(AEVideoPlayerView aEVideoPlayerView, MediaPlayer mediaPlayer, int i11) {
        aEVideoPlayerView.mBufferPercentage = i11;
    }

    /* renamed from: D */
    public static final void m29514D(AEVideoPlayerView aEVideoPlayerView, MediaPlayer mediaPlayer) {
        String str = aEVideoPlayerView.mUrl;
        aEVideoPlayerView.mCurrentState = 7;
        AEBaseVideoControllerView aEBaseVideoControllerView = aEVideoPlayerView.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.mo29565k(7);
        }
        MediaPlayer.OnCompletionListener onCompletionListener = aEVideoPlayerView.onCompletionListener;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion(mediaPlayer);
        }
        aEVideoPlayerView.mMaxLength = Math.max(aEVideoPlayerView.mMaxLength, aEVideoPlayerView.getDuration());
        AbstractC8190i.m30863a("AEVideoPlayer", "onCompletion --> STATE_COMPLETED", new Object[0]);
        aEVideoPlayerView.mContainer.setKeepScreenOn(false);
    }

    /* renamed from: E */
    public static final boolean m29515E(AEVideoPlayerView aEVideoPlayerView, MediaPlayer mediaPlayer, int i11, int i12) {
        AEBaseVideoControllerView aEBaseVideoControllerView = aEVideoPlayerView.mController;
        if (aEBaseVideoControllerView != null ? aEBaseVideoControllerView.mo29561f(i11, i12) : false) {
            return true;
        }
        aEVideoPlayerView.mCurrentState = -1;
        AEBaseVideoControllerView aEBaseVideoControllerView2 = aEVideoPlayerView.mController;
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.mo29565k(-1);
        }
        MediaPlayer.OnErrorListener onErrorListener = aEVideoPlayerView.onErrorListener;
        if (onErrorListener != null) {
            onErrorListener.onError(mediaPlayer, i11, i12);
        }
        C16860b.f49263a.m55804c(aEVideoPlayerView.mUrl, null, i11, i12);
        AbstractC8190i.m30863a("AEVideoPlayer", "onError --> STATE_ERROR -- what: " + i11 + ", extra: " + i12, new Object[0]);
        return true;
    }

    /* renamed from: F */
    public static final boolean m29516F(AEVideoPlayerView aEVideoPlayerView, MediaPlayer mediaPlayer, int i11, int i12) {
        if (i11 == 3) {
            aEVideoPlayerView.mCurrentState = 3;
            AEBaseVideoControllerView aEBaseVideoControllerView = aEVideoPlayerView.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.mo29565k(3);
            }
            AbstractC8190i.m30863a("AEVideoPlayer", "onInfo -> MEDIA_INFO_VIDEO_RENDERING_START：STATE_PLAYING", new Object[0]);
        } else if (i11 == 801) {
            AbstractC8190i.m30863a("AEVideoPlayer", "onInfo --> Video cannot seek to, Live show", new Object[0]);
        } else if (i11 == 701) {
            int i13 = aEVideoPlayerView.mCurrentState;
            if (i13 == 4 || i13 == 6) {
                aEVideoPlayerView.mCurrentState = 6;
                AbstractC8190i.m30863a("AEVideoPlayer", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED", new Object[0]);
            } else {
                aEVideoPlayerView.mCurrentState = 5;
                AbstractC8190i.m30863a("AEVideoPlayer", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING", new Object[0]);
            }
            AEBaseVideoControllerView aEBaseVideoControllerView2 = aEVideoPlayerView.mController;
            if (aEBaseVideoControllerView2 != null) {
                aEBaseVideoControllerView2.mo29565k(aEVideoPlayerView.mCurrentState);
            }
        } else if (i11 != 702) {
            AbstractC8190i.m30863a("AEVideoPlayer", "onInfo --> what: " + i11 + ", extra: " + i12, new Object[0]);
        } else {
            if (aEVideoPlayerView.mCurrentState == 5) {
                aEVideoPlayerView.mCurrentState = 3;
                AEBaseVideoControllerView aEBaseVideoControllerView3 = aEVideoPlayerView.mController;
                if (aEBaseVideoControllerView3 != null) {
                    aEBaseVideoControllerView3.mo29565k(3);
                }
                AbstractC8190i.m30863a("AEVideoPlayer", "onInfo --> MEDIA_INFO_BUFFERING_END: STATE_PLAYING", new Object[0]);
            }
            if (aEVideoPlayerView.mCurrentState == 6) {
                aEVideoPlayerView.mCurrentState = 4;
                AEBaseVideoControllerView aEBaseVideoControllerView4 = aEVideoPlayerView.mController;
                if (aEBaseVideoControllerView4 != null) {
                    aEBaseVideoControllerView4.mo29565k(4);
                }
                AbstractC8190i.m30863a("AEVideoPlayer", "onInfo --> MEDIA_INFO_BUFFERING_END: STATE_PAUSED", new Object[0]);
            }
        }
        MediaPlayer.OnInfoListener onInfoListener = aEVideoPlayerView.onInfoListener;
        if (onInfoListener == null) {
            return true;
        }
        onInfoListener.onInfo(mediaPlayer, i11, i12);
        return true;
    }

    /* renamed from: G */
    public static final void m29517G(AEVideoPlayerView aEVideoPlayerView, MediaPlayer mediaPlayer) throws IllegalStateException {
        aEVideoPlayerView.mCurrentState = 2;
        AEBaseVideoControllerView aEBaseVideoControllerView = aEVideoPlayerView.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.mo29565k(2);
        }
        MediaPlayer.OnPreparedListener onPreparedListener = aEVideoPlayerView.onPreparedListener;
        if (onPreparedListener != null) {
            onPreparedListener.onPrepared(mediaPlayer);
        }
        AbstractC8190i.m30863a("AEVideoPlayer", "onPrepared -> STATE_PREPARED", new Object[0]);
        aEVideoPlayerView.mDuration = mediaPlayer != null ? mediaPlayer.getDuration() : 0;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        C16860b.f49263a.m55803b(aEVideoPlayerView.mUrl, null);
        if (aEVideoPlayerView.continueFromLastPosition && aEVideoPlayerView.mUrl != null) {
            mediaPlayer.seekTo((int) 0);
        }
        long j11 = aEVideoPlayerView.skipToPosition;
        if (j11 != 0) {
            mediaPlayer.seekTo((int) j11);
            aEVideoPlayerView.skipToPosition = 0L;
        }
    }

    /* renamed from: H */
    public static final void m29518H(AEVideoPlayerView aEVideoPlayerView, MediaPlayer mediaPlayer, int i11, int i12) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "<unused var>");
        SimpleVideoTextureView simpleVideoTextureView = aEVideoPlayerView.mTextureView;
        if (simpleVideoTextureView != null) {
            simpleVideoTextureView.m29552a(i11, i12);
        }
        AbstractC8190i.m30863a("AEVideoPlayer", "onVideoSizeChanged: width: " + i11 + ", height: " + i12, new Object[0]);
    }

    /* renamed from: A, reason: from getter */
    public final boolean getDisableFullScreen() {
        return this.disableFullScreen;
    }

    /* renamed from: B, reason: from getter */
    public boolean getMMute() {
        return this.mMute;
    }

    /* renamed from: I */
    public void m29527I(int status, int level, int scale) {
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.mo29560e(status, level, scale);
        }
    }

    /* renamed from: J */
    public void m29528J(NetworkInfo activeNetworkInfo) {
        Intrinsics.checkNotNullParameter(activeNetworkInfo, "activeNetworkInfo");
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.mo29563i(activeNetworkInfo);
        }
    }

    /* renamed from: K */
    public final void m29529K() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mContainer.setKeepScreenOn(true);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(this.mOnPreparedListener);
            mediaPlayer.setOnVideoSizeChangedListener(this.mOnVideoSizeChangedListener);
            mediaPlayer.setOnCompletionListener(this.mOnCompletionListener);
            mediaPlayer.setOnErrorListener(this.mOnErrorListener);
            mediaPlayer.setOnInfoListener(this.mOnInfoListener);
            mediaPlayer.setOnBufferingUpdateListener(this.mOnBufferingUpdateListener);
        }
        try {
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setDataSource(this.mUrl);
            }
            Surface surface = this.mSurface;
            if (surface == null) {
                surface = new Surface(this.mSurfaceTexture);
            }
            this.mSurface = surface;
            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setSurface(surface);
            }
            MediaPlayer mediaPlayer4 = this.mMediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.prepareAsync();
            }
            this.mCurrentState = 1;
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.mo29565k(1);
            }
            AbstractC8190i.m30867e("AEVideoPlayer", "Opening Player Data Source", new Object[0]);
        } catch (Exception e11) {
            AbstractC8190i.m30864b("AEVideoPlayer", "Unable to open: " + this.mUrl, e11, new Object[0]);
            ToastUtil.m29423a(getContext(), "", 1);
            this.mCurrentState = -1;
            AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
            if (aEBaseVideoControllerView2 != null) {
                aEBaseVideoControllerView2.mo29565k(-1);
            }
        }
    }

    /* renamed from: L */
    public void m29530L() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
        }
        this.mAudioManager = null;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.mMediaPlayer = null;
        this.mContainer.removeView(this.mTextureView);
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
        }
        this.mSurface = null;
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.mSurfaceTexture = null;
        this.mCurrentState = 0;
    }

    /* renamed from: M */
    public final void m29531M(int mediaId, String url, Map headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mMediaId = Integer.valueOf(mediaId);
        this.mUrl = url;
        this.mHeaders = headers;
    }

    /* renamed from: N */
    public void m29532N(String url, Map headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mUrl = url;
        this.mHeaders = headers;
    }

    /* renamed from: O */
    public void m29533O(long position) {
        this.skipToPosition = position;
        start();
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: a */
    public void mo29534a() {
        if (!isPlaying() && !mo29545n() && !mo29536d() && !mo29538f()) {
            m29551z();
        }
        if (mo29537e()) {
            mo29535c();
        }
        if (mo29543l()) {
            mo29539h();
        }
        this.mCurrentMode = 10;
        m29530L();
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.mo29566l();
        }
        AbstractC8190i.m30863a("AEVideoPlayer", "Release Player View: " + this, new Object[0]);
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: c */
    public boolean mo29535c() {
        if (this.mCurrentMode != 11) {
            return false;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityM57277c = AbstractC17532a.m57277c(context);
        ViewGroup viewGroup = activityM57277c != null ? (ViewGroup) activityM57277c.findViewById(R.id.content) : null;
        if (viewGroup == null) {
            return false;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        AbstractC17532a.m57278d(context2);
        SimpleVideoTextureView simpleVideoTextureView = this.mTextureView;
        if (simpleVideoTextureView != null) {
            simpleVideoTextureView.setRotation(0.0f);
        }
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        Intrinsics.checkNotNull(aEBaseVideoControllerView, "null cannot be cast to non-null type com.aliexpress.component.media.video.controller.AEDetailVideoControllerView");
        ((AEDetailVideoControllerView) aEBaseVideoControllerView).setHorizontalVideo(false);
        viewGroup.removeView(this.mContainer);
        addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
        this.mCurrentMode = 10;
        AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.mo29564j(10);
        }
        AbstractC8190i.m30863a("AEVideoPlayer", "Exit from full screen, current MODE_NORMAL", new Object[0]);
        return true;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: d */
    public boolean mo29536d() {
        return this.mCurrentState == 6;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: e */
    public boolean mo29537e() {
        return this.mCurrentMode == 11;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: f */
    public boolean mo29538f() {
        return this.mCurrentState == 4;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: getBufferPercentage, reason: from getter */
    public int getMBufferPercentage() {
        return this.mBufferPercentage;
    }

    @Override // p371kq.InterfaceC18760g
    public long getCurrentPosition() {
        this.mMaxLength = Math.max(this.mMaxLength, this.mMediaPlayer != null ? r0.getCurrentPosition() : 0L);
        if (this.mMediaPlayer != null) {
            return r0.getCurrentPosition();
        }
        return 0L;
    }

    public final boolean getDisableFullScreen() {
        return this.disableFullScreen;
    }

    public final boolean getDisableRotation() {
        return this.disableRotation;
    }

    @Override // p371kq.InterfaceC18760g
    public long getDuration() {
        return this.mDuration;
    }

    @Nullable
    public final Function0<Unit> getEnterFullScreen() {
        return this.enterFullScreen;
    }

    @Nullable
    public final AEBaseVideoControllerView getMController() {
        return this.mController;
    }

    public final int getMCurrentState() {
        return this.mCurrentState;
    }

    @Nullable
    public final InterfaceC19202a getMPositionStore() {
        return null;
    }

    public int getMaxVolume() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 0;
    }

    public final int getMediaId() {
        Integer num = this.mMediaId;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Nullable
    public final MediaPlayer.OnCompletionListener getOnCompletionListener() {
        return this.onCompletionListener;
    }

    @Nullable
    public final MediaPlayer.OnErrorListener getOnErrorListener() {
        return this.onErrorListener;
    }

    @Nullable
    public final MediaPlayer.OnInfoListener getOnInfoListener() {
        return this.onInfoListener;
    }

    @Nullable
    public final Function0<Unit> getOnPause() {
        return this.onPause;
    }

    @Nullable
    public final MediaPlayer.OnPreparedListener getOnPreparedListener() {
        return this.onPreparedListener;
    }

    @Nullable
    public final Function2<Integer, Integer, Unit> getOnSurfaceTextureSizeChanged() {
        return this.onSurfaceTextureSizeChanged;
    }

    public final long getSkipToPosition() {
        return this.skipToPosition;
    }

    @Nullable
    public final C19065d getStateController() {
        return this.stateController;
    }

    public long getTcpSpeed() {
        AbstractC8190i.m30867e("AEVideoPlayer", "Only IjkPlayer has Tcp Speed", new Object[0]);
        return 1L;
    }

    @Nullable
    public final InterfaceC16859a getTrackInfoListener() {
        return null;
    }

    @NotNull
    public String getUrl() {
        String str = this.mUrl;
        return str == null ? "" : str;
    }

    public int getVolume() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 0;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: h */
    public boolean mo29539h() {
        if (this.mCurrentMode != 12) {
            return false;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityM57277c = AbstractC17532a.m57277c(context);
        ViewGroup viewGroup = activityM57277c != null ? (ViewGroup) activityM57277c.findViewById(R.id.content) : null;
        if (viewGroup == null) {
            return false;
        }
        viewGroup.removeView(this.mContainer);
        addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
        this.mCurrentMode = 10;
        AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.mo29564j(10);
        }
        AbstractC8190i.m30863a("AEVideoPlayer", "MODE_NORMAL", new Object[0]);
        return true;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: i */
    public void mo29540i() {
        Function0 function0 = this.enterFullScreen;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        if (this.mCurrentMode == 11 || getDisableFullScreen()) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityM57277c = AbstractC17532a.m57277c(context);
        ViewGroup viewGroup = activityM57277c != null ? (ViewGroup) activityM57277c.findViewById(R.id.content) : null;
        if (viewGroup != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            AbstractC17532a.m57276b(context2);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.getVideoHeight() < mediaPlayer.getVideoWidth()) {
                AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
                Intrinsics.checkNotNull(aEBaseVideoControllerView, "null cannot be cast to non-null type com.aliexpress.component.media.video.controller.AEDetailVideoControllerView");
                ((AEDetailVideoControllerView) aEBaseVideoControllerView).setHorizontalVideo(true);
                SimpleVideoTextureView simpleVideoTextureView = this.mTextureView;
                if (simpleVideoTextureView != null) {
                    simpleVideoTextureView.setRotation(90.0f);
                }
            }
            if (this.mCurrentMode == 12) {
                viewGroup.removeView(this.mContainer);
            } else {
                removeView(this.mContainer);
            }
            viewGroup.addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
            this.mCurrentMode = 11;
            AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
            if (aEBaseVideoControllerView2 != null) {
                aEBaseVideoControllerView2.mo29564j(11);
            }
            C16860b.f49263a.m55806e(this.mUrl, null, this.mCurrentMode);
            AbstractC8190i.m30863a("AEVideoPlayer", "MODE_FULL_SCREEN", new Object[0]);
        }
    }

    @Override // p371kq.InterfaceC18760g
    public boolean isPlaying() {
        return this.mCurrentState == 3;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: j */
    public boolean mo29541j() {
        return this.mCurrentState == 8;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: k */
    public void mo29542k(long position) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo((int) position);
        }
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: l */
    public boolean mo29543l() {
        return this.mCurrentMode == 12;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: m */
    public boolean mo29544m() {
        return this.mCurrentState == 0;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: n */
    public boolean mo29545n() {
        return this.mCurrentState == 5;
    }

    @Override // p371kq.InterfaceC18760g
    /* renamed from: o */
    public boolean mo29546o() {
        return this.mCurrentMode == 10;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(@NotNull InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C16860b.f49263a.m55805d(this.mUrl, null, this.mMaxLength, getDuration());
        this.onCompletionListener = null;
        this.onPreparedListener = null;
        this.onErrorListener = null;
        this.onInfoListener = null;
        owner.mo1133U1().mo10260d(this);
        mo29534a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(surface, "surface");
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture == null) {
            this.mSurfaceTexture = surface;
            m29529K();
            return;
        }
        SimpleVideoTextureView simpleVideoTextureView = this.mTextureView;
        if (simpleVideoTextureView != null) {
            Intrinsics.checkNotNull(surfaceTexture);
            simpleVideoTextureView.setSurfaceTexture(surfaceTexture);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        return this.mSurfaceTexture == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        AbstractC8190i.m30867e("AEVideoPlayer", "onSurfaceTextureSizeChanged", new Object[0]);
        Function2 function2 = this.onSurfaceTextureSizeChanged;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(width), Integer.valueOf(height));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // p371kq.InterfaceC18760g
    public void pause() throws IllegalStateException {
        if (this.mCurrentState == 3) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
            this.mCurrentState = 4;
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.mo29565k(4);
            }
            AbstractC8190i.m30867e("AEVideoPlayer", "STATE_PAUSED", new Object[0]);
        }
        if (this.mCurrentState == 5) {
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.pause();
            }
            this.mCurrentState = 6;
            AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
            if (aEBaseVideoControllerView2 != null) {
                aEBaseVideoControllerView2.mo29565k(6);
            }
            AbstractC8190i.m30867e("AEVideoPlayer", "STATE_BUFFERING_PAUSED", new Object[0]);
        }
        Function0 function0 = this.onPause;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p371kq.InterfaceC18760g
    public void resume() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int i11 = this.mCurrentState;
        if (i11 != -1) {
            if (i11 == 4) {
                MediaPlayer mediaPlayer = this.mMediaPlayer;
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
                this.mCurrentState = 3;
                AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
                if (aEBaseVideoControllerView != null) {
                    aEBaseVideoControllerView.mo29565k(3);
                }
                AbstractC8190i.m30867e("AEVideoPlayer", "STATE_PLAYING", new Object[0]);
                return;
            }
            if (i11 == 6) {
                MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.start();
                }
                this.mCurrentState = 5;
                AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
                if (aEBaseVideoControllerView2 != null) {
                    aEBaseVideoControllerView2.mo29565k(5);
                }
                AbstractC8190i.m30867e("AEVideoPlayer", "STATE_BUFFERING_PLAYING", new Object[0]);
                return;
            }
            if (i11 != 7) {
                AbstractC8190i.m30867e("AEVideoPlayer", "Current state is " + i11, new Object[0]);
                return;
            }
        }
        MediaPlayer mediaPlayer3 = this.mMediaPlayer;
        if (mediaPlayer3 != null) {
            mediaPlayer3.reset();
        }
        m29529K();
    }

    public final void setDisableFullScreen(boolean z11) {
        this.disableFullScreen = z11;
    }

    public final void setDisableRotation(boolean z11) {
        this.disableRotation = z11;
    }

    public final void setEnterFullScreen(@Nullable Function0<Unit> function0) {
        this.enterFullScreen = function0;
    }

    public final void setMController(@Nullable AEBaseVideoControllerView aEBaseVideoControllerView) {
        this.mContainer.removeView(this.mController);
        this.mController = aEBaseVideoControllerView;
        if (aEBaseVideoControllerView != null) {
            aEBaseVideoControllerView.mo29566l();
        }
        AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.setVideoPlayer(this);
        }
        this.mContainer.addView(this.mController, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void setOnCompletionListener(@Nullable MediaPlayer.OnCompletionListener onCompletionListener) {
        this.onCompletionListener = onCompletionListener;
    }

    public final void setOnErrorListener(@Nullable MediaPlayer.OnErrorListener onErrorListener) {
        this.onErrorListener = onErrorListener;
    }

    public final void setOnInfoListener(@Nullable MediaPlayer.OnInfoListener onInfoListener) {
        this.onInfoListener = onInfoListener;
    }

    public final void setOnPause(@Nullable Function0<Unit> function0) {
        this.onPause = function0;
    }

    public final void setOnPreparedListener(@Nullable MediaPlayer.OnPreparedListener onPreparedListener) {
        this.onPreparedListener = onPreparedListener;
    }

    public final void setOnSurfaceTextureSizeChanged(@Nullable Function2<? super Integer, ? super Integer, Unit> function2) {
        this.onSurfaceTextureSizeChanged = function2;
    }

    public final void setPlayerType(int type) {
        this.mPlayerType = type;
    }

    public final void setSkipToPosition(long j11) {
        this.skipToPosition = j11;
    }

    public void setSpeed(float speed) {
        AbstractC8190i.m30865c("AEVideoPlayer", "Only IjkPlayer Support Speed Change", new Object[0]);
    }

    public final void setStateController(@Nullable C19065d c19065d) {
        this.stateController = c19065d;
    }

    @Deprecated(message = "Use setVideoVolume() instead")
    public void setStreamVolume(int volume) {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            audioManager.setStreamVolume(3, volume, 0);
        }
    }

    @Override // p371kq.InterfaceC18760g
    public void setVideoVolume(float scale) {
        float f11;
        if (scale < 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = 1.0f;
            if (scale <= 1.0f) {
                f11 = scale;
            }
        }
        if (scale > 0.0f) {
            AudioManager audioManager = this.mAudioManager;
            if (audioManager != null) {
                audioManager.requestAudioFocus(null, 3, 1);
            }
        } else {
            AudioManager audioManager2 = this.mAudioManager;
            if (audioManager2 != null) {
                audioManager2.abandonAudioFocus(null);
            }
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f11, f11);
        }
        if (scale <= 0.0f) {
            this.mMute = true;
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.mo29562h(true);
                return;
            }
            return;
        }
        this.mMute = false;
        AEBaseVideoControllerView aEBaseVideoControllerView2 = this.mController;
        if (aEBaseVideoControllerView2 != null) {
            aEBaseVideoControllerView2.mo29562h(false);
        }
    }

    @Override // p371kq.InterfaceC18760g
    public void start() {
        if (AbstractC8182a.m30819B(getContext())) {
            int i11 = this.mCurrentState;
            if (i11 != 0 && i11 != 8) {
                AbstractC8190i.m30865c("AEVideoPlayer", "VideoPlayer can start only under STATE_IDLE/DATA_WARNING", new Object[0]);
                return;
            }
            AEVideoPlayerManager.f24170a.m29587d(this);
            m29548w();
            m29549x();
            m29550y();
            m29547v();
            return;
        }
        int i12 = this.mCurrentState;
        if (i12 == 0) {
            this.mCurrentState = 8;
            AEBaseVideoControllerView aEBaseVideoControllerView = this.mController;
            if (aEBaseVideoControllerView != null) {
                aEBaseVideoControllerView.mo29565k(8);
            }
            AbstractC8190i.m30867e("AEVideoPlayer", "STATE_DATA_WARNING", new Object[0]);
            return;
        }
        if (i12 != 8) {
            AbstractC8190i.m30865c("AEVideoPlayer", "VideoPlayer can start only under IDEL/DATA_WARNING", new Object[0]);
            return;
        }
        AEVideoPlayerManager.f24170a.m29587d(this);
        m29548w();
        m29549x();
        m29550y();
        m29547v();
    }

    /* renamed from: v */
    public final void m29547v() {
        this.mContainer.removeView(this.mTextureView);
        this.mContainer.addView(this.mTextureView, 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    /* renamed from: w */
    public final void m29548w() {
        Object systemService = getContext().getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.mAudioManager = (AudioManager) systemService;
    }

    /* renamed from: x */
    public final void m29549x() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = new MediaPlayer();
        }
        this.mMediaPlayer = mediaPlayer;
        mediaPlayer.reset();
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setAudioStreamType(3);
        }
    }

    /* renamed from: y */
    public final void m29550y() {
        if (this.mTextureView == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SimpleVideoTextureView simpleVideoTextureView = new SimpleVideoTextureView(context);
            this.mTextureView = simpleVideoTextureView;
            simpleVideoTextureView.setSurfaceTextureListener(this);
        }
    }

    /* renamed from: z */
    public boolean m29551z() {
        return this.mCurrentState == 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEVideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.mContainer = frameLayout;
        this.continueFromLastPosition = true;
        this.mCurrentMode = 10;
        this.mMute = true;
        this.mPlayerType = 222;
        frameLayout.setBackgroundColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
        addView(this.mContainer, new FrameLayout.LayoutParams(-1, -1));
        if (ViewCompat.m7254c0(this)) {
            AbstractC15144h.m52882e(this).mo1133U1().mo10257a(this);
        } else {
            addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC7887c(this, this));
        }
        this.mOnPreparedListener = new MediaPlayer.OnPreparedListener() { // from class: kq.a
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
                AEVideoPlayerView.m29517G(this.f54327a, mediaPlayer);
            }
        };
        this.mOnVideoSizeChangedListener = new MediaPlayer.OnVideoSizeChangedListener() { // from class: kq.b
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i112, int i12) {
                AEVideoPlayerView.m29518H(this.f54328a, mediaPlayer, i112, i12);
            }
        };
        this.mOnErrorListener = new MediaPlayer.OnErrorListener() { // from class: kq.c
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i112, int i12) {
                return AEVideoPlayerView.m29515E(this.f54329a, mediaPlayer, i112, i12);
            }
        };
        this.mOnInfoListener = new MediaPlayer.OnInfoListener() { // from class: kq.d
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i112, int i12) {
                return AEVideoPlayerView.m29516F(this.f54330a, mediaPlayer, i112, i12);
            }
        };
        this.mOnBufferingUpdateListener = new MediaPlayer.OnBufferingUpdateListener() { // from class: kq.e
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i112) {
                AEVideoPlayerView.m29513C(this.f54331a, mediaPlayer, i112);
            }
        };
        this.mOnCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: kq.f
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                AEVideoPlayerView.m29514D(this.f54332a, mediaPlayer);
            }
        };
    }

    public final void setMPositionStore(@Nullable InterfaceC19202a interfaceC19202a) {
    }

    public final void setTrackInfoListener(@Nullable InterfaceC16859a interfaceC16859a) {
    }
}
