package com.p130vk.sdk.api.video.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.audio.dto.AudioArtist;
import com.p130vk.sdk.api.audio.dto.AudioGenre;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseLikes;
import com.p130vk.sdk.api.base.dto.BasePropertyExists;
import com.p130vk.sdk.api.base.dto.BaseRepostsInfo;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0003\b\u0083\u0001\b\u0086\b\u0018\u00002\u00020\u0001:\u0004É\u0001Ê\u0001B·\u0005\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000106\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001a\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u001a¢\u0006\u0002\u0010IJ\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010\u0092\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0095\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0012\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aHÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0098\u0001\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aHÆ\u0003J\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0011\u0010\u009a\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0011\u0010\u009b\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010!HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010!HÆ\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u009f\u0001\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0002\u0010jJ\f\u0010 \u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010/HÆ\u0003J\u0011\u0010©\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0011\u0010ª\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0011\u0010«\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010¬\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010®\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010¯\u0001\u001a\u0004\u0018\u000106HÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\u0011\u0010²\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010³\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010´\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010µ\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\f\u0010¶\u0001\u001a\u0004\u0018\u00010>HÆ\u0003J\f\u0010·\u0001\u001a\u0004\u0018\u00010@HÆ\u0003J\u0011\u0010¸\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\f\u0010¹\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0012\u0010º\u0001\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001aHÆ\u0003J\u0012\u0010»\u0001\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001aHÆ\u0003J\f\u0010¼\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010½\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0012\u0010¾\u0001\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u001aHÆ\u0003J\f\u0010¿\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010À\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010Á\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010Â\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003JÂ\u0005\u0010Ã\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\n\b\u0002\u00107\u001a\u0004\u0018\u00010(2\n\b\u0002\u00108\u001a\u0004\u0018\u00010(2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001a2\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001a2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u001aHÆ\u0001¢\u0006\u0003\u0010Ä\u0001J\u0015\u0010Å\u0001\u001a\u00020%2\t\u0010Æ\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010Ç\u0001\u001a\u00020\nHÖ\u0001J\n\u0010È\u0001\u001a\u00020\bHÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0018\u0010*\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bN\u0010OR\u001a\u00104\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bQ\u0010OR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010MR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010MR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010MR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010MR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010MR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010MR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010MR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010MR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bZ\u0010OR\u001a\u00102\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\b[\u0010OR\u0018\u00103\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010KR\u0018\u0010)\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010MR\u001a\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\b^\u0010OR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010KR\u001a\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\b`\u0010OR\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010bR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010bR\u001a\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bg\u0010OR\u001a\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bh\u0010OR\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010bR\u0018\u0010A\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010MR\u001a\u0010$\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010k\u001a\u0004\b$\u0010jR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010MR\u0018\u0010+\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010MR\u0018\u0010=\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0018\u00107\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0018\u0010:\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bp\u0010MR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bq\u0010rR\u001a\u00109\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bs\u0010OR\u0018\u00105\u001a\u0004\u0018\u0001068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u001a\u00101\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bv\u0010OR\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bw\u0010bR\u0018\u0010 \u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bx\u0010yR\u0018\u0010<\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bz\u0010KR\u0018\u0010&\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b{\u0010KR\u0018\u0010'\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b|\u0010oR\u001a\u0010F\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\b}\u0010OR\u0018\u0010-\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b~\u0010oR\u0019\u0010?\u001a\u0004\u0018\u00010@8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010;\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000b\n\u0002\u0010P\u001a\u0005\b\u0081\u0001\u0010OR\u0019\u0010E\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010KR\u0019\u0010#\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010KR\u0019\u0010,\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010KR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010dR\u001a\u0010.\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u00108\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010oR\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010yR\u001b\u00100\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000b\n\u0002\u0010P\u001a\u0005\b\u008a\u0001\u0010OR\u001b\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000b\n\u0002\u0010P\u001a\u0005\b\u008b\u0001\u0010O¨\u0006Ë\u0001"}, m57991d2 = {"Lcom/vk/sdk/api/video/dto/VideoVideoFull;", "", AVFSCacheConstants.AVFS_FIlE_PATH_NAME, "Lcom/vk/sdk/api/video/dto/VideoVideoFiles;", "trailer", "liveSettings", "Lcom/vk/sdk/api/video/dto/VideoLiveSettings;", "accessKey", "", "addingDate", "", "canComment", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "canEdit", "canLike", "canRepost", "canSubscribe", "canAddToFaves", "canAdd", "canAttachLink", "isPrivate", "comments", "date", "description", "duration", "image", "", "Lcom/vk/sdk/api/video/dto/VideoVideoImage;", "firstFrame", "width", "height", "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "userId", ShareConstants.SHARE_TITLE, "isFavorite", "", "player", "processing", "Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "converting", "added", "isSubscribed", "trackCode", "repeat", "type", "Lcom/vk/sdk/api/video/dto/VideoVideoFull$Type;", "views", "localViews", "contentRestricted", "contentRestrictedMessage", "balance", "liveStatus", "Lcom/vk/sdk/api/video/dto/VideoVideoFull$LiveStatus;", "live", "upcoming", "liveStartTime", "liveNotify", "spectators", "platform", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikes;", "reposts", "Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "isExplicit", "mainArtists", "Lcom/vk/sdk/api/audio/dto/AudioArtist;", "featuredArtists", "subtitle", "releaseDate", "genres", "Lcom/vk/sdk/api/audio/dto/AudioGenre;", "(Lcom/vk/sdk/api/video/dto/VideoVideoFiles;Lcom/vk/sdk/api/video/dto/VideoVideoFiles;Lcom/vk/sdk/api/video/dto/VideoLiveSettings;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Lcom/vk/sdk/api/video/dto/VideoVideoFull$Type;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/video/dto/VideoVideoFull$LiveStatus;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLikes;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getAccessKey", "()Ljava/lang/String;", "getAdded", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getAddingDate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBalance", "getCanAdd", "getCanAddToFaves", "getCanAttachLink", "getCanComment", "getCanEdit", "getCanLike", "getCanRepost", "getCanSubscribe", "getComments", "getContentRestricted", "getContentRestrictedMessage", "getConverting", "getDate", "getDescription", "getDuration", "getFeaturedArtists", "()Ljava/util/List;", "getFiles", "()Lcom/vk/sdk/api/video/dto/VideoVideoFiles;", "getFirstFrame", "getGenres", "getHeight", "getId", "getImage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikes;", "getLive", "()Lcom/vk/sdk/api/base/dto/BasePropertyExists;", "getLiveNotify", "getLiveSettings", "()Lcom/vk/sdk/api/video/dto/VideoLiveSettings;", "getLiveStartTime", "getLiveStatus", "()Lcom/vk/sdk/api/video/dto/VideoVideoFull$LiveStatus;", "getLocalViews", "getMainArtists", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPlatform", "getPlayer", "getProcessing", "getReleaseDate", "getRepeat", "getReposts", "()Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "getSpectators", "getSubtitle", "getTitle", "getTrackCode", "getTrailer", "getType", "()Lcom/vk/sdk/api/video/dto/VideoVideoFull$Type;", "getUpcoming", "getUserId", "getViews", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component6", "component7", "component8", "component9", "copy", "(Lcom/vk/sdk/api/video/dto/VideoVideoFiles;Lcom/vk/sdk/api/video/dto/VideoVideoFiles;Lcom/vk/sdk/api/video/dto/VideoLiveSettings;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Lcom/vk/sdk/api/video/dto/VideoVideoFull$Type;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/vk/sdk/api/video/dto/VideoVideoFull$LiveStatus;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Lcom/vk/sdk/api/base/dto/BasePropertyExists;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/sdk/api/base/dto/BaseLikes;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/vk/sdk/api/video/dto/VideoVideoFull;", "equals", "other", "hashCode", "toString", "LiveStatus", "Type", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VideoVideoFull {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("added")
    @Nullable
    private final BaseBoolInt added;

    @SerializedName("adding_date")
    @Nullable
    private final Integer addingDate;

    @SerializedName("balance")
    @Nullable
    private final Integer balance;

    @SerializedName("can_add")
    @Nullable
    private final BaseBoolInt canAdd;

    @SerializedName("can_add_to_faves")
    @Nullable
    private final BaseBoolInt canAddToFaves;

    @SerializedName("can_attach_link")
    @Nullable
    private final BaseBoolInt canAttachLink;

    @SerializedName("can_comment")
    @Nullable
    private final BaseBoolInt canComment;

    @SerializedName("can_edit")
    @Nullable
    private final BaseBoolInt canEdit;

    @SerializedName("can_like")
    @Nullable
    private final BaseBoolInt canLike;

    @SerializedName("can_repost")
    @Nullable
    private final BaseBoolInt canRepost;

    @SerializedName("can_subscribe")
    @Nullable
    private final BaseBoolInt canSubscribe;

    @SerializedName("comments")
    @Nullable
    private final Integer comments;

    @SerializedName("content_restricted")
    @Nullable
    private final Integer contentRestricted;

    @SerializedName("content_restricted_message")
    @Nullable
    private final String contentRestrictedMessage;

    @SerializedName("converting")
    @Nullable
    private final BaseBoolInt converting;

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("duration")
    @Nullable
    private final Integer duration;

    @SerializedName("featured_artists")
    @Nullable
    private final List<AudioArtist> featuredArtists;

    @SerializedName(AVFSCacheConstants.AVFS_FIlE_PATH_NAME)
    @Nullable
    private final VideoVideoFiles files;

    @SerializedName("first_frame")
    @Nullable
    private final List<VideoVideoImage> firstFrame;

    @SerializedName("genres")
    @Nullable
    private final List<AudioGenre> genres;

    @SerializedName("height")
    @Nullable
    private final Integer height;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("image")
    @Nullable
    private final List<VideoVideoImage> image;

    @SerializedName("is_explicit")
    @Nullable
    private final BaseBoolInt isExplicit;

    @SerializedName("is_favorite")
    @Nullable
    private final Boolean isFavorite;

    @SerializedName("is_private")
    @Nullable
    private final BaseBoolInt isPrivate;

    @SerializedName("is_subscribed")
    @Nullable
    private final BaseBoolInt isSubscribed;

    @SerializedName("likes")
    @Nullable
    private final BaseLikes likes;

    @SerializedName("live")
    @Nullable
    private final BasePropertyExists live;

    @SerializedName("live_notify")
    @Nullable
    private final BaseBoolInt liveNotify;

    @SerializedName("live_settings")
    @Nullable
    private final VideoLiveSettings liveSettings;

    @SerializedName("live_start_time")
    @Nullable
    private final Integer liveStartTime;

    @SerializedName("live_status")
    @Nullable
    private final LiveStatus liveStatus;

    @SerializedName("local_views")
    @Nullable
    private final Integer localViews;

    @SerializedName("main_artists")
    @Nullable
    private final List<AudioArtist> mainArtists;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @Nullable
    private final UserId ownerId;

    @SerializedName("platform")
    @Nullable
    private final String platform;

    @SerializedName("player")
    @Nullable
    private final String player;

    @SerializedName("processing")
    @Nullable
    private final BasePropertyExists processing;

    @SerializedName("release_date")
    @Nullable
    private final Integer releaseDate;

    @SerializedName("repeat")
    @Nullable
    private final BasePropertyExists repeat;

    @SerializedName("reposts")
    @Nullable
    private final BaseRepostsInfo reposts;

    @SerializedName("spectators")
    @Nullable
    private final Integer spectators;

    @SerializedName("subtitle")
    @Nullable
    private final String subtitle;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("track_code")
    @Nullable
    private final String trackCode;

    @SerializedName("trailer")
    @Nullable
    private final VideoVideoFiles trailer;

    @SerializedName("type")
    @Nullable
    private final Type type;

    @SerializedName("upcoming")
    @Nullable
    private final BasePropertyExists upcoming;

    @SerializedName(InsAccessToken.USER_ID)
    @Nullable
    private final UserId userId;

    @SerializedName("views")
    @Nullable
    private final Integer views;

    @SerializedName("width")
    @Nullable
    private final Integer width;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/vk/sdk/api/video/dto/VideoVideoFull$LiveStatus;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "WAITING", "STARTED", "FINISHED", "FAILED", "UPCOMING", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum LiveStatus {
        WAITING("waiting"),
        STARTED("started"),
        FINISHED("finished"),
        FAILED("failed"),
        UPCOMING("upcoming");


        @NotNull
        private final String value;

        LiveStatus(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/vk/sdk/api/video/dto/VideoVideoFull$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "VIDEO", "MUSIC_VIDEO", "MOVIE", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum Type {
        VIDEO("video"),
        MUSIC_VIDEO("music_video"),
        MOVIE("movie");


        @NotNull
        private final String value;

        Type(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public VideoVideoFull() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 8388607, null);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final VideoVideoFiles getFiles() {
        return this.files;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final BaseBoolInt getCanSubscribe() {
        return this.canSubscribe;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final BaseBoolInt getCanAddToFaves() {
        return this.canAddToFaves;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final BaseBoolInt getCanAdd() {
        return this.canAdd;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final BaseBoolInt getCanAttachLink() {
        return this.canAttachLink;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final BaseBoolInt getIsPrivate() {
        return this.isPrivate;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getComments() {
        return this.comments;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    @Nullable
    public final List<VideoVideoImage> component19() {
        return this.image;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final VideoVideoFiles getTrailer() {
        return this.trailer;
    }

    @Nullable
    public final List<VideoVideoImage> component20() {
        return this.firstFrame;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final Boolean getIsFavorite() {
        return this.isFavorite;
    }

    @Nullable
    /* renamed from: component28, reason: from getter */
    public final String getPlayer() {
        return this.player;
    }

    @Nullable
    /* renamed from: component29, reason: from getter */
    public final BasePropertyExists getProcessing() {
        return this.processing;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final VideoLiveSettings getLiveSettings() {
        return this.liveSettings;
    }

    @Nullable
    /* renamed from: component30, reason: from getter */
    public final BaseBoolInt getConverting() {
        return this.converting;
    }

    @Nullable
    /* renamed from: component31, reason: from getter */
    public final BaseBoolInt getAdded() {
        return this.added;
    }

    @Nullable
    /* renamed from: component32, reason: from getter */
    public final BaseBoolInt getIsSubscribed() {
        return this.isSubscribed;
    }

    @Nullable
    /* renamed from: component33, reason: from getter */
    public final String getTrackCode() {
        return this.trackCode;
    }

    @Nullable
    /* renamed from: component34, reason: from getter */
    public final BasePropertyExists getRepeat() {
        return this.repeat;
    }

    @Nullable
    /* renamed from: component35, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component36, reason: from getter */
    public final Integer getViews() {
        return this.views;
    }

    @Nullable
    /* renamed from: component37, reason: from getter */
    public final Integer getLocalViews() {
        return this.localViews;
    }

    @Nullable
    /* renamed from: component38, reason: from getter */
    public final Integer getContentRestricted() {
        return this.contentRestricted;
    }

    @Nullable
    /* renamed from: component39, reason: from getter */
    public final String getContentRestrictedMessage() {
        return this.contentRestrictedMessage;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    /* renamed from: component40, reason: from getter */
    public final Integer getBalance() {
        return this.balance;
    }

    @Nullable
    /* renamed from: component41, reason: from getter */
    public final LiveStatus getLiveStatus() {
        return this.liveStatus;
    }

    @Nullable
    /* renamed from: component42, reason: from getter */
    public final BasePropertyExists getLive() {
        return this.live;
    }

    @Nullable
    /* renamed from: component43, reason: from getter */
    public final BasePropertyExists getUpcoming() {
        return this.upcoming;
    }

    @Nullable
    /* renamed from: component44, reason: from getter */
    public final Integer getLiveStartTime() {
        return this.liveStartTime;
    }

    @Nullable
    /* renamed from: component45, reason: from getter */
    public final BaseBoolInt getLiveNotify() {
        return this.liveNotify;
    }

    @Nullable
    /* renamed from: component46, reason: from getter */
    public final Integer getSpectators() {
        return this.spectators;
    }

    @Nullable
    /* renamed from: component47, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    /* renamed from: component48, reason: from getter */
    public final BaseLikes getLikes() {
        return this.likes;
    }

    @Nullable
    /* renamed from: component49, reason: from getter */
    public final BaseRepostsInfo getReposts() {
        return this.reposts;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getAddingDate() {
        return this.addingDate;
    }

    @Nullable
    /* renamed from: component50, reason: from getter */
    public final BaseBoolInt getIsExplicit() {
        return this.isExplicit;
    }

    @Nullable
    public final List<AudioArtist> component51() {
        return this.mainArtists;
    }

    @Nullable
    public final List<AudioArtist> component52() {
        return this.featuredArtists;
    }

    @Nullable
    /* renamed from: component53, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* renamed from: component54, reason: from getter */
    public final Integer getReleaseDate() {
        return this.releaseDate;
    }

    @Nullable
    public final List<AudioGenre> component55() {
        return this.genres;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final BaseBoolInt getCanEdit() {
        return this.canEdit;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BaseBoolInt getCanLike() {
        return this.canLike;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final BaseBoolInt getCanRepost() {
        return this.canRepost;
    }

    @NotNull
    public final VideoVideoFull copy(@Nullable VideoVideoFiles files, @Nullable VideoVideoFiles trailer, @Nullable VideoLiveSettings liveSettings, @Nullable String accessKey, @Nullable Integer addingDate, @Nullable BaseBoolInt canComment, @Nullable BaseBoolInt canEdit, @Nullable BaseBoolInt canLike, @Nullable BaseBoolInt canRepost, @Nullable BaseBoolInt canSubscribe, @Nullable BaseBoolInt canAddToFaves, @Nullable BaseBoolInt canAdd, @Nullable BaseBoolInt canAttachLink, @Nullable BaseBoolInt isPrivate, @Nullable Integer comments, @Nullable Integer date, @Nullable String description, @Nullable Integer duration, @Nullable List<VideoVideoImage> image, @Nullable List<VideoVideoImage> firstFrame, @Nullable Integer width, @Nullable Integer height, @Nullable Integer id2, @Nullable UserId ownerId, @Nullable UserId userId, @Nullable String title, @Nullable Boolean isFavorite, @Nullable String player, @Nullable BasePropertyExists processing, @Nullable BaseBoolInt converting, @Nullable BaseBoolInt added, @Nullable BaseBoolInt isSubscribed, @Nullable String trackCode, @Nullable BasePropertyExists repeat, @Nullable Type type, @Nullable Integer views, @Nullable Integer localViews, @Nullable Integer contentRestricted, @Nullable String contentRestrictedMessage, @Nullable Integer balance, @Nullable LiveStatus liveStatus, @Nullable BasePropertyExists live, @Nullable BasePropertyExists upcoming, @Nullable Integer liveStartTime, @Nullable BaseBoolInt liveNotify, @Nullable Integer spectators, @Nullable String platform, @Nullable BaseLikes likes, @Nullable BaseRepostsInfo reposts, @Nullable BaseBoolInt isExplicit, @Nullable List<AudioArtist> mainArtists, @Nullable List<AudioArtist> featuredArtists, @Nullable String subtitle, @Nullable Integer releaseDate, @Nullable List<AudioGenre> genres) {
        return new VideoVideoFull(files, trailer, liveSettings, accessKey, addingDate, canComment, canEdit, canLike, canRepost, canSubscribe, canAddToFaves, canAdd, canAttachLink, isPrivate, comments, date, description, duration, image, firstFrame, width, height, id2, ownerId, userId, title, isFavorite, player, processing, converting, added, isSubscribed, trackCode, repeat, type, views, localViews, contentRestricted, contentRestrictedMessage, balance, liveStatus, live, upcoming, liveStartTime, liveNotify, spectators, platform, likes, reposts, isExplicit, mainArtists, featuredArtists, subtitle, releaseDate, genres);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoVideoFull)) {
            return false;
        }
        VideoVideoFull videoVideoFull = (VideoVideoFull) other;
        return Intrinsics.areEqual(this.files, videoVideoFull.files) && Intrinsics.areEqual(this.trailer, videoVideoFull.trailer) && Intrinsics.areEqual(this.liveSettings, videoVideoFull.liveSettings) && Intrinsics.areEqual(this.accessKey, videoVideoFull.accessKey) && Intrinsics.areEqual(this.addingDate, videoVideoFull.addingDate) && this.canComment == videoVideoFull.canComment && this.canEdit == videoVideoFull.canEdit && this.canLike == videoVideoFull.canLike && this.canRepost == videoVideoFull.canRepost && this.canSubscribe == videoVideoFull.canSubscribe && this.canAddToFaves == videoVideoFull.canAddToFaves && this.canAdd == videoVideoFull.canAdd && this.canAttachLink == videoVideoFull.canAttachLink && this.isPrivate == videoVideoFull.isPrivate && Intrinsics.areEqual(this.comments, videoVideoFull.comments) && Intrinsics.areEqual(this.date, videoVideoFull.date) && Intrinsics.areEqual(this.description, videoVideoFull.description) && Intrinsics.areEqual(this.duration, videoVideoFull.duration) && Intrinsics.areEqual(this.image, videoVideoFull.image) && Intrinsics.areEqual(this.firstFrame, videoVideoFull.firstFrame) && Intrinsics.areEqual(this.width, videoVideoFull.width) && Intrinsics.areEqual(this.height, videoVideoFull.height) && Intrinsics.areEqual(this.id, videoVideoFull.id) && Intrinsics.areEqual(this.ownerId, videoVideoFull.ownerId) && Intrinsics.areEqual(this.userId, videoVideoFull.userId) && Intrinsics.areEqual(this.title, videoVideoFull.title) && Intrinsics.areEqual(this.isFavorite, videoVideoFull.isFavorite) && Intrinsics.areEqual(this.player, videoVideoFull.player) && this.processing == videoVideoFull.processing && this.converting == videoVideoFull.converting && this.added == videoVideoFull.added && this.isSubscribed == videoVideoFull.isSubscribed && Intrinsics.areEqual(this.trackCode, videoVideoFull.trackCode) && this.repeat == videoVideoFull.repeat && this.type == videoVideoFull.type && Intrinsics.areEqual(this.views, videoVideoFull.views) && Intrinsics.areEqual(this.localViews, videoVideoFull.localViews) && Intrinsics.areEqual(this.contentRestricted, videoVideoFull.contentRestricted) && Intrinsics.areEqual(this.contentRestrictedMessage, videoVideoFull.contentRestrictedMessage) && Intrinsics.areEqual(this.balance, videoVideoFull.balance) && this.liveStatus == videoVideoFull.liveStatus && this.live == videoVideoFull.live && this.upcoming == videoVideoFull.upcoming && Intrinsics.areEqual(this.liveStartTime, videoVideoFull.liveStartTime) && this.liveNotify == videoVideoFull.liveNotify && Intrinsics.areEqual(this.spectators, videoVideoFull.spectators) && Intrinsics.areEqual(this.platform, videoVideoFull.platform) && Intrinsics.areEqual(this.likes, videoVideoFull.likes) && Intrinsics.areEqual(this.reposts, videoVideoFull.reposts) && this.isExplicit == videoVideoFull.isExplicit && Intrinsics.areEqual(this.mainArtists, videoVideoFull.mainArtists) && Intrinsics.areEqual(this.featuredArtists, videoVideoFull.featuredArtists) && Intrinsics.areEqual(this.subtitle, videoVideoFull.subtitle) && Intrinsics.areEqual(this.releaseDate, videoVideoFull.releaseDate) && Intrinsics.areEqual(this.genres, videoVideoFull.genres);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    public final BaseBoolInt getAdded() {
        return this.added;
    }

    @Nullable
    public final Integer getAddingDate() {
        return this.addingDate;
    }

    @Nullable
    public final Integer getBalance() {
        return this.balance;
    }

    @Nullable
    public final BaseBoolInt getCanAdd() {
        return this.canAdd;
    }

    @Nullable
    public final BaseBoolInt getCanAddToFaves() {
        return this.canAddToFaves;
    }

    @Nullable
    public final BaseBoolInt getCanAttachLink() {
        return this.canAttachLink;
    }

    @Nullable
    public final BaseBoolInt getCanComment() {
        return this.canComment;
    }

    @Nullable
    public final BaseBoolInt getCanEdit() {
        return this.canEdit;
    }

    @Nullable
    public final BaseBoolInt getCanLike() {
        return this.canLike;
    }

    @Nullable
    public final BaseBoolInt getCanRepost() {
        return this.canRepost;
    }

    @Nullable
    public final BaseBoolInt getCanSubscribe() {
        return this.canSubscribe;
    }

    @Nullable
    public final Integer getComments() {
        return this.comments;
    }

    @Nullable
    public final Integer getContentRestricted() {
        return this.contentRestricted;
    }

    @Nullable
    public final String getContentRestrictedMessage() {
        return this.contentRestrictedMessage;
    }

    @Nullable
    public final BaseBoolInt getConverting() {
        return this.converting;
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    @Nullable
    public final List<AudioArtist> getFeaturedArtists() {
        return this.featuredArtists;
    }

    @Nullable
    public final VideoVideoFiles getFiles() {
        return this.files;
    }

    @Nullable
    public final List<VideoVideoImage> getFirstFrame() {
        return this.firstFrame;
    }

    @Nullable
    public final List<AudioGenre> getGenres() {
        return this.genres;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final List<VideoVideoImage> getImage() {
        return this.image;
    }

    @Nullable
    public final BaseLikes getLikes() {
        return this.likes;
    }

    @Nullable
    public final BasePropertyExists getLive() {
        return this.live;
    }

    @Nullable
    public final BaseBoolInt getLiveNotify() {
        return this.liveNotify;
    }

    @Nullable
    public final VideoLiveSettings getLiveSettings() {
        return this.liveSettings;
    }

    @Nullable
    public final Integer getLiveStartTime() {
        return this.liveStartTime;
    }

    @Nullable
    public final LiveStatus getLiveStatus() {
        return this.liveStatus;
    }

    @Nullable
    public final Integer getLocalViews() {
        return this.localViews;
    }

    @Nullable
    public final List<AudioArtist> getMainArtists() {
        return this.mainArtists;
    }

    @Nullable
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final String getPlayer() {
        return this.player;
    }

    @Nullable
    public final BasePropertyExists getProcessing() {
        return this.processing;
    }

    @Nullable
    public final Integer getReleaseDate() {
        return this.releaseDate;
    }

    @Nullable
    public final BasePropertyExists getRepeat() {
        return this.repeat;
    }

    @Nullable
    public final BaseRepostsInfo getReposts() {
        return this.reposts;
    }

    @Nullable
    public final Integer getSpectators() {
        return this.spectators;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTrackCode() {
        return this.trackCode;
    }

    @Nullable
    public final VideoVideoFiles getTrailer() {
        return this.trailer;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final BasePropertyExists getUpcoming() {
        return this.upcoming;
    }

    @Nullable
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    public final Integer getViews() {
        return this.views;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        VideoVideoFiles videoVideoFiles = this.files;
        int iHashCode = (videoVideoFiles == null ? 0 : videoVideoFiles.hashCode()) * 31;
        VideoVideoFiles videoVideoFiles2 = this.trailer;
        int iHashCode2 = (iHashCode + (videoVideoFiles2 == null ? 0 : videoVideoFiles2.hashCode())) * 31;
        VideoLiveSettings videoLiveSettings = this.liveSettings;
        int iHashCode3 = (iHashCode2 + (videoLiveSettings == null ? 0 : videoLiveSettings.hashCode())) * 31;
        String str = this.accessKey;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.addingDate;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.canComment;
        int iHashCode6 = (iHashCode5 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        BaseBoolInt baseBoolInt2 = this.canEdit;
        int iHashCode7 = (iHashCode6 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
        BaseBoolInt baseBoolInt3 = this.canLike;
        int iHashCode8 = (iHashCode7 + (baseBoolInt3 == null ? 0 : baseBoolInt3.hashCode())) * 31;
        BaseBoolInt baseBoolInt4 = this.canRepost;
        int iHashCode9 = (iHashCode8 + (baseBoolInt4 == null ? 0 : baseBoolInt4.hashCode())) * 31;
        BaseBoolInt baseBoolInt5 = this.canSubscribe;
        int iHashCode10 = (iHashCode9 + (baseBoolInt5 == null ? 0 : baseBoolInt5.hashCode())) * 31;
        BaseBoolInt baseBoolInt6 = this.canAddToFaves;
        int iHashCode11 = (iHashCode10 + (baseBoolInt6 == null ? 0 : baseBoolInt6.hashCode())) * 31;
        BaseBoolInt baseBoolInt7 = this.canAdd;
        int iHashCode12 = (iHashCode11 + (baseBoolInt7 == null ? 0 : baseBoolInt7.hashCode())) * 31;
        BaseBoolInt baseBoolInt8 = this.canAttachLink;
        int iHashCode13 = (iHashCode12 + (baseBoolInt8 == null ? 0 : baseBoolInt8.hashCode())) * 31;
        BaseBoolInt baseBoolInt9 = this.isPrivate;
        int iHashCode14 = (iHashCode13 + (baseBoolInt9 == null ? 0 : baseBoolInt9.hashCode())) * 31;
        Integer num2 = this.comments;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.date;
        int iHashCode16 = (iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode17 = (iHashCode16 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.duration;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<VideoVideoImage> list = this.image;
        int iHashCode19 = (iHashCode18 + (list == null ? 0 : list.hashCode())) * 31;
        List<VideoVideoImage> list2 = this.firstFrame;
        int iHashCode20 = (iHashCode19 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num5 = this.width;
        int iHashCode21 = (iHashCode20 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.height;
        int iHashCode22 = (iHashCode21 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.id;
        int iHashCode23 = (iHashCode22 + (num7 == null ? 0 : num7.hashCode())) * 31;
        UserId userId = this.ownerId;
        int iHashCode24 = (iHashCode23 + (userId == null ? 0 : userId.hashCode())) * 31;
        UserId userId2 = this.userId;
        int iHashCode25 = (iHashCode24 + (userId2 == null ? 0 : userId2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode26 = (iHashCode25 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isFavorite;
        int iHashCode27 = (iHashCode26 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.player;
        int iHashCode28 = (iHashCode27 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BasePropertyExists basePropertyExists = this.processing;
        int iHashCode29 = (iHashCode28 + (basePropertyExists == null ? 0 : basePropertyExists.hashCode())) * 31;
        BaseBoolInt baseBoolInt10 = this.converting;
        int iHashCode30 = (iHashCode29 + (baseBoolInt10 == null ? 0 : baseBoolInt10.hashCode())) * 31;
        BaseBoolInt baseBoolInt11 = this.added;
        int iHashCode31 = (iHashCode30 + (baseBoolInt11 == null ? 0 : baseBoolInt11.hashCode())) * 31;
        BaseBoolInt baseBoolInt12 = this.isSubscribed;
        int iHashCode32 = (iHashCode31 + (baseBoolInt12 == null ? 0 : baseBoolInt12.hashCode())) * 31;
        String str5 = this.trackCode;
        int iHashCode33 = (iHashCode32 + (str5 == null ? 0 : str5.hashCode())) * 31;
        BasePropertyExists basePropertyExists2 = this.repeat;
        int iHashCode34 = (iHashCode33 + (basePropertyExists2 == null ? 0 : basePropertyExists2.hashCode())) * 31;
        Type type = this.type;
        int iHashCode35 = (iHashCode34 + (type == null ? 0 : type.hashCode())) * 31;
        Integer num8 = this.views;
        int iHashCode36 = (iHashCode35 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.localViews;
        int iHashCode37 = (iHashCode36 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.contentRestricted;
        int iHashCode38 = (iHashCode37 + (num10 == null ? 0 : num10.hashCode())) * 31;
        String str6 = this.contentRestrictedMessage;
        int iHashCode39 = (iHashCode38 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num11 = this.balance;
        int iHashCode40 = (iHashCode39 + (num11 == null ? 0 : num11.hashCode())) * 31;
        LiveStatus liveStatus = this.liveStatus;
        int iHashCode41 = (iHashCode40 + (liveStatus == null ? 0 : liveStatus.hashCode())) * 31;
        BasePropertyExists basePropertyExists3 = this.live;
        int iHashCode42 = (iHashCode41 + (basePropertyExists3 == null ? 0 : basePropertyExists3.hashCode())) * 31;
        BasePropertyExists basePropertyExists4 = this.upcoming;
        int iHashCode43 = (iHashCode42 + (basePropertyExists4 == null ? 0 : basePropertyExists4.hashCode())) * 31;
        Integer num12 = this.liveStartTime;
        int iHashCode44 = (iHashCode43 + (num12 == null ? 0 : num12.hashCode())) * 31;
        BaseBoolInt baseBoolInt13 = this.liveNotify;
        int iHashCode45 = (iHashCode44 + (baseBoolInt13 == null ? 0 : baseBoolInt13.hashCode())) * 31;
        Integer num13 = this.spectators;
        int iHashCode46 = (iHashCode45 + (num13 == null ? 0 : num13.hashCode())) * 31;
        String str7 = this.platform;
        int iHashCode47 = (iHashCode46 + (str7 == null ? 0 : str7.hashCode())) * 31;
        BaseLikes baseLikes = this.likes;
        int iHashCode48 = (iHashCode47 + (baseLikes == null ? 0 : baseLikes.hashCode())) * 31;
        BaseRepostsInfo baseRepostsInfo = this.reposts;
        int iHashCode49 = (iHashCode48 + (baseRepostsInfo == null ? 0 : baseRepostsInfo.hashCode())) * 31;
        BaseBoolInt baseBoolInt14 = this.isExplicit;
        int iHashCode50 = (iHashCode49 + (baseBoolInt14 == null ? 0 : baseBoolInt14.hashCode())) * 31;
        List<AudioArtist> list3 = this.mainArtists;
        int iHashCode51 = (iHashCode50 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<AudioArtist> list4 = this.featuredArtists;
        int iHashCode52 = (iHashCode51 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str8 = this.subtitle;
        int iHashCode53 = (iHashCode52 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num14 = this.releaseDate;
        int iHashCode54 = (iHashCode53 + (num14 == null ? 0 : num14.hashCode())) * 31;
        List<AudioGenre> list5 = this.genres;
        return iHashCode54 + (list5 != null ? list5.hashCode() : 0);
    }

    @Nullable
    public final BaseBoolInt isExplicit() {
        return this.isExplicit;
    }

    @Nullable
    public final Boolean isFavorite() {
        return this.isFavorite;
    }

    @Nullable
    public final BaseBoolInt isPrivate() {
        return this.isPrivate;
    }

    @Nullable
    public final BaseBoolInt isSubscribed() {
        return this.isSubscribed;
    }

    @NotNull
    public String toString() {
        return "VideoVideoFull(files=" + this.files + ", trailer=" + this.trailer + ", liveSettings=" + this.liveSettings + ", accessKey=" + this.accessKey + ", addingDate=" + this.addingDate + ", canComment=" + this.canComment + ", canEdit=" + this.canEdit + ", canLike=" + this.canLike + ", canRepost=" + this.canRepost + ", canSubscribe=" + this.canSubscribe + ", canAddToFaves=" + this.canAddToFaves + ", canAdd=" + this.canAdd + ", canAttachLink=" + this.canAttachLink + ", isPrivate=" + this.isPrivate + ", comments=" + this.comments + ", date=" + this.date + ", description=" + this.description + ", duration=" + this.duration + ", image=" + this.image + ", firstFrame=" + this.firstFrame + ", width=" + this.width + ", height=" + this.height + ", id=" + this.id + ", ownerId=" + this.ownerId + ", userId=" + this.userId + ", title=" + this.title + ", isFavorite=" + this.isFavorite + ", player=" + this.player + ", processing=" + this.processing + ", converting=" + this.converting + ", added=" + this.added + ", isSubscribed=" + this.isSubscribed + ", trackCode=" + this.trackCode + ", repeat=" + this.repeat + ", type=" + this.type + ", views=" + this.views + ", localViews=" + this.localViews + ", contentRestricted=" + this.contentRestricted + ", contentRestrictedMessage=" + this.contentRestrictedMessage + ", balance=" + this.balance + ", liveStatus=" + this.liveStatus + ", live=" + this.live + ", upcoming=" + this.upcoming + ", liveStartTime=" + this.liveStartTime + ", liveNotify=" + this.liveNotify + ", spectators=" + this.spectators + ", platform=" + this.platform + ", likes=" + this.likes + ", reposts=" + this.reposts + ", isExplicit=" + this.isExplicit + ", mainArtists=" + this.mainArtists + ", featuredArtists=" + this.featuredArtists + ", subtitle=" + this.subtitle + ", releaseDate=" + this.releaseDate + ", genres=" + this.genres + ")";
    }

    public VideoVideoFull(@Nullable VideoVideoFiles videoVideoFiles, @Nullable VideoVideoFiles videoVideoFiles2, @Nullable VideoLiveSettings videoLiveSettings, @Nullable String str, @Nullable Integer num, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable BaseBoolInt baseBoolInt3, @Nullable BaseBoolInt baseBoolInt4, @Nullable BaseBoolInt baseBoolInt5, @Nullable BaseBoolInt baseBoolInt6, @Nullable BaseBoolInt baseBoolInt7, @Nullable BaseBoolInt baseBoolInt8, @Nullable BaseBoolInt baseBoolInt9, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str2, @Nullable Integer num4, @Nullable List<VideoVideoImage> list, @Nullable List<VideoVideoImage> list2, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable UserId userId, @Nullable UserId userId2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable BasePropertyExists basePropertyExists, @Nullable BaseBoolInt baseBoolInt10, @Nullable BaseBoolInt baseBoolInt11, @Nullable BaseBoolInt baseBoolInt12, @Nullable String str5, @Nullable BasePropertyExists basePropertyExists2, @Nullable Type type, @Nullable Integer num8, @Nullable Integer num9, @Nullable Integer num10, @Nullable String str6, @Nullable Integer num11, @Nullable LiveStatus liveStatus, @Nullable BasePropertyExists basePropertyExists3, @Nullable BasePropertyExists basePropertyExists4, @Nullable Integer num12, @Nullable BaseBoolInt baseBoolInt13, @Nullable Integer num13, @Nullable String str7, @Nullable BaseLikes baseLikes, @Nullable BaseRepostsInfo baseRepostsInfo, @Nullable BaseBoolInt baseBoolInt14, @Nullable List<AudioArtist> list3, @Nullable List<AudioArtist> list4, @Nullable String str8, @Nullable Integer num14, @Nullable List<AudioGenre> list5) {
        this.files = videoVideoFiles;
        this.trailer = videoVideoFiles2;
        this.liveSettings = videoLiveSettings;
        this.accessKey = str;
        this.addingDate = num;
        this.canComment = baseBoolInt;
        this.canEdit = baseBoolInt2;
        this.canLike = baseBoolInt3;
        this.canRepost = baseBoolInt4;
        this.canSubscribe = baseBoolInt5;
        this.canAddToFaves = baseBoolInt6;
        this.canAdd = baseBoolInt7;
        this.canAttachLink = baseBoolInt8;
        this.isPrivate = baseBoolInt9;
        this.comments = num2;
        this.date = num3;
        this.description = str2;
        this.duration = num4;
        this.image = list;
        this.firstFrame = list2;
        this.width = num5;
        this.height = num6;
        this.id = num7;
        this.ownerId = userId;
        this.userId = userId2;
        this.title = str3;
        this.isFavorite = bool;
        this.player = str4;
        this.processing = basePropertyExists;
        this.converting = baseBoolInt10;
        this.added = baseBoolInt11;
        this.isSubscribed = baseBoolInt12;
        this.trackCode = str5;
        this.repeat = basePropertyExists2;
        this.type = type;
        this.views = num8;
        this.localViews = num9;
        this.contentRestricted = num10;
        this.contentRestrictedMessage = str6;
        this.balance = num11;
        this.liveStatus = liveStatus;
        this.live = basePropertyExists3;
        this.upcoming = basePropertyExists4;
        this.liveStartTime = num12;
        this.liveNotify = baseBoolInt13;
        this.spectators = num13;
        this.platform = str7;
        this.likes = baseLikes;
        this.reposts = baseRepostsInfo;
        this.isExplicit = baseBoolInt14;
        this.mainArtists = list3;
        this.featuredArtists = list4;
        this.subtitle = str8;
        this.releaseDate = num14;
        this.genres = list5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VideoVideoFull(VideoVideoFiles videoVideoFiles, VideoVideoFiles videoVideoFiles2, VideoLiveSettings videoLiveSettings, String str, Integer num, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, BaseBoolInt baseBoolInt3, BaseBoolInt baseBoolInt4, BaseBoolInt baseBoolInt5, BaseBoolInt baseBoolInt6, BaseBoolInt baseBoolInt7, BaseBoolInt baseBoolInt8, BaseBoolInt baseBoolInt9, Integer num2, Integer num3, String str2, Integer num4, List list, List list2, Integer num5, Integer num6, Integer num7, UserId userId, UserId userId2, String str3, Boolean bool, String str4, BasePropertyExists basePropertyExists, BaseBoolInt baseBoolInt10, BaseBoolInt baseBoolInt11, BaseBoolInt baseBoolInt12, String str5, BasePropertyExists basePropertyExists2, Type type, Integer num8, Integer num9, Integer num10, String str6, Integer num11, LiveStatus liveStatus, BasePropertyExists basePropertyExists3, BasePropertyExists basePropertyExists4, Integer num12, BaseBoolInt baseBoolInt13, Integer num13, String str7, BaseLikes baseLikes, BaseRepostsInfo baseRepostsInfo, BaseBoolInt baseBoolInt14, List list3, List list4, String str8, Integer num14, List list5, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        VideoVideoFiles videoVideoFiles3 = (i11 & 1) != 0 ? null : videoVideoFiles;
        this(videoVideoFiles3, (i11 & 2) != 0 ? null : videoVideoFiles2, (i11 & 4) != 0 ? null : videoLiveSettings, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : baseBoolInt, (i11 & 64) != 0 ? null : baseBoolInt2, (i11 & 128) != 0 ? null : baseBoolInt3, (i11 & 256) != 0 ? null : baseBoolInt4, (i11 & 512) != 0 ? null : baseBoolInt5, (i11 & 1024) != 0 ? null : baseBoolInt6, (i11 & 2048) != 0 ? null : baseBoolInt7, (i11 & 4096) != 0 ? null : baseBoolInt8, (i11 & 8192) != 0 ? null : baseBoolInt9, (i11 & 16384) != 0 ? null : num2, (i11 & 32768) != 0 ? null : num3, (i11 & 65536) != 0 ? null : str2, (i11 & 131072) != 0 ? null : num4, (i11 & 262144) != 0 ? null : list, (i11 & 524288) != 0 ? null : list2, (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : num5, (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : num6, (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : num7, (i11 & 8388608) != 0 ? null : userId, (i11 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? null : userId2, (i11 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : str3, (i11 & 67108864) != 0 ? null : bool, (i11 & 134217728) != 0 ? null : str4, (i11 & 268435456) != 0 ? null : basePropertyExists, (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : baseBoolInt10, (i11 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : baseBoolInt11, (i11 & Integer.MIN_VALUE) != 0 ? null : baseBoolInt12, (i12 & 1) != 0 ? null : str5, (i12 & 2) != 0 ? null : basePropertyExists2, (i12 & 4) != 0 ? null : type, (i12 & 8) != 0 ? null : num8, (i12 & 16) != 0 ? null : num9, (i12 & 32) != 0 ? null : num10, (i12 & 64) != 0 ? null : str6, (i12 & 128) != 0 ? null : num11, (i12 & 256) != 0 ? null : liveStatus, (i12 & 512) != 0 ? null : basePropertyExists3, (i12 & 1024) != 0 ? null : basePropertyExists4, (i12 & 2048) != 0 ? null : num12, (i12 & 4096) != 0 ? null : baseBoolInt13, (i12 & 8192) != 0 ? null : num13, (i12 & 16384) != 0 ? null : str7, (i12 & 32768) != 0 ? null : baseLikes, (i12 & 65536) != 0 ? null : baseRepostsInfo, (i12 & 131072) != 0 ? null : baseBoolInt14, (i12 & 262144) != 0 ? null : list3, (i12 & 524288) != 0 ? null : list4, (i12 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : str8, (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : num14, (i12 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : list5);
    }
}
