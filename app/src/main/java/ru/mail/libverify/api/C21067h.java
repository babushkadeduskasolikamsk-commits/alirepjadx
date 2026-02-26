package ru.mail.libverify.api;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.mail.libverify.p586r0.InterfaceC21237b;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.api.h */
/* loaded from: classes6.dex */
public final class C21067h implements Gsonable {

    @InterfaceC21237b("isCallInEnabled")
    private boolean callInEnabled;

    @InterfaceC21237b("isCallUIEnabled")
    @Nullable
    private Boolean callUIEnabled;

    @Nullable
    private String externalId;
    private boolean messengerEnabled;
    private boolean callEnabled = true;
    private boolean mobileIdEnabled = true;
    private boolean pushEnabled = true;
    private boolean smsEnabled = true;

    @InterfaceC21237b("isStateChangeOnErrorEnabled")
    private boolean stateChangeOnErrorEnabled = true;

    /* renamed from: a */
    public final boolean m67487a() {
        return this.callEnabled;
    }

    /* renamed from: b */
    public final boolean m67488b() {
        return this.callInEnabled;
    }

    /* renamed from: c */
    public final Boolean m67489c() {
        return this.callUIEnabled;
    }

    /* renamed from: d */
    public final String m67490d() {
        return this.externalId;
    }

    /* renamed from: e */
    public final boolean m67491e() {
        return this.messengerEnabled;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C21067h.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        C21067h c21067h = (C21067h) obj;
        return Intrinsics.areEqual(this.externalId, c21067h.externalId) && Intrinsics.areEqual(this.callUIEnabled, c21067h.callUIEnabled) && this.callInEnabled == c21067h.callInEnabled && this.callEnabled == c21067h.callEnabled && this.mobileIdEnabled == c21067h.mobileIdEnabled && this.pushEnabled == c21067h.pushEnabled && this.smsEnabled == c21067h.smsEnabled && this.stateChangeOnErrorEnabled == c21067h.stateChangeOnErrorEnabled && this.messengerEnabled == c21067h.messengerEnabled;
    }

    /* renamed from: f */
    public final boolean m67492f() {
        return this.mobileIdEnabled;
    }

    /* renamed from: g */
    public final boolean m67493g() {
        return this.pushEnabled;
    }

    /* renamed from: h */
    public final boolean m67494h() {
        return this.smsEnabled;
    }

    public int hashCode() {
        String str = this.externalId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Boolean bool = this.callUIEnabled;
        return AbstractC2394o.m11299a(this.messengerEnabled) + ((AbstractC2394o.m11299a(this.stateChangeOnErrorEnabled) + ((AbstractC2394o.m11299a(this.smsEnabled) + ((AbstractC2394o.m11299a(this.pushEnabled) + ((AbstractC2394o.m11299a(this.mobileIdEnabled) + ((AbstractC2394o.m11299a(this.callEnabled) + ((AbstractC2394o.m11299a(this.callInEnabled) + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    /* renamed from: i */
    public final boolean m67495i() {
        return this.stateChangeOnErrorEnabled;
    }
}
