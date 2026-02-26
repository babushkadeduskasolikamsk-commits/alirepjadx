package bg0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.mail.libverify.p586r0.InterfaceC21237b;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: bg0.p */
/* loaded from: classes6.dex */
public final class C3395p implements Gsonable {

    @NotNull
    public static final a Companion = new a();
    private final boolean callEnabled;

    @InterfaceC21237b("isCallInEnabled")
    private final boolean callInEnabled;

    @InterfaceC21237b("isCallUIEnabled")
    @Nullable
    private final Boolean callUIEnabled;

    @Nullable
    private final String externalId;
    private final boolean messengerEnabled;
    private final boolean mobileIdEnabled;
    private final boolean pushEnabled;
    private final boolean smsEnabled;

    @InterfaceC21237b("isStateChangeOnErrorEnabled")
    private final boolean stateChangeOnErrorEnabled;

    /* renamed from: bg0.p$a */
    public static final class a {
    }

    public C3395p(@Nullable Boolean bool, boolean z11, @Nullable String str, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.callUIEnabled = bool;
        this.callInEnabled = z11;
        this.externalId = str;
        this.stateChangeOnErrorEnabled = z12;
        this.callEnabled = z13;
        this.mobileIdEnabled = z14;
        this.pushEnabled = z15;
        this.smsEnabled = z16;
        this.messengerEnabled = z17;
    }

    /* renamed from: a */
    public final boolean m15221a() {
        return this.callEnabled;
    }

    /* renamed from: b */
    public final boolean m15222b() {
        return this.callInEnabled;
    }

    /* renamed from: c */
    public final Boolean m15223c() {
        return this.callUIEnabled;
    }

    /* renamed from: d */
    public final String m15224d() {
        return this.externalId;
    }

    /* renamed from: e */
    public final boolean m15225e() {
        return this.messengerEnabled;
    }

    /* renamed from: f */
    public final boolean m15226f() {
        return this.mobileIdEnabled;
    }

    /* renamed from: g */
    public final boolean m15227g() {
        return this.pushEnabled;
    }

    /* renamed from: h */
    public final boolean m15228h() {
        return this.smsEnabled;
    }

    /* renamed from: i */
    public final boolean m15229i() {
        return this.stateChangeOnErrorEnabled;
    }

    public /* synthetic */ C3395p(Boolean bool, boolean z11, String str, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? true : z12, (i11 & 16) != 0 ? true : z13, (i11 & 32) != 0 ? true : z14, (i11 & 64) != 0 ? true : z15, (i11 & 128) != 0 ? true : z16, (i11 & 256) != 0 ? false : z17);
    }

    public C3395p() {
        this(null, false, null, false, true, true, true, true, false, 4, null);
    }
}
