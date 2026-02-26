package com.aliexpress.aer.notifications.permission.domain.model;

import com.aliexpress.aer.notifications.general.domain.model.BaseNotificationsInfo;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/permission/domain/model/NotificationsPermissionInfo;", "Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", "", ShareConstants.SHARE_TITLE, "subtitle", "image", "turnOnButtonTitle", "skipButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$onboarding_release", "(Lcom/aliexpress/aer/notifications/permission/domain/model/NotificationsPermissionInfo;Lta0/d;Lsa0/f;)V", "write$Self", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getImage", "getTurnOnButtonTitle", "getSkipButtonTitle", "Companion", "$serializer", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class NotificationsPermissionInfo implements BaseNotificationsInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String image;

    @NotNull
    private final String skipButtonTitle;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    @NotNull
    private final String turnOnButtonTitle;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/permission/domain/model/NotificationsPermissionInfo$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/notifications/permission/domain/model/NotificationsPermissionInfo;", "serializer", "()Lqa0/b;", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return NotificationsPermissionInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ NotificationsPermissionInfo(int i11, String str, String str2, String str3, String str4, String str5, AbstractC22159q2 abstractC22159q2) {
        if (31 != (i11 & 31)) {
            AbstractC22084b2.m70440a(i11, 31, NotificationsPermissionInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.title = str;
        this.subtitle = str2;
        this.image = str3;
        this.turnOnButtonTitle = str4;
        this.skipButtonTitle = str5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$onboarding_release(NotificationsPermissionInfo self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.title);
        output.mo69759s(serialDesc, 1, self.subtitle);
        output.mo69759s(serialDesc, 2, self.image);
        output.mo69759s(serialDesc, 3, self.turnOnButtonTitle);
        output.mo69759s(serialDesc, 4, self.skipButtonTitle);
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getSkipButtonTitle() {
        return this.skipButtonTitle;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTurnOnButtonTitle() {
        return this.turnOnButtonTitle;
    }

    public NotificationsPermissionInfo(@NotNull String title, @NotNull String subtitle, @NotNull String image, @NotNull String turnOnButtonTitle, @NotNull String skipButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(turnOnButtonTitle, "turnOnButtonTitle");
        Intrinsics.checkNotNullParameter(skipButtonTitle, "skipButtonTitle");
        this.title = title;
        this.subtitle = subtitle;
        this.image = image;
        this.turnOnButtonTitle = turnOnButtonTitle;
        this.skipButtonTitle = skipButtonTitle;
    }
}
