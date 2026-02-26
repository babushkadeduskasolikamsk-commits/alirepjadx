package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.p021pm.ShortcutInfoCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p421n2.AbstractC19338b;
import p482p2.C20011c;
import p802z2.C23299a;

/* loaded from: classes3.dex */
public abstract class NotificationCompat {

    public static class Action {

        /* renamed from: a */
        public final Bundle f5971a;

        /* renamed from: b */
        public IconCompat f5972b;

        /* renamed from: c */
        public final RemoteInput[] f5973c;

        /* renamed from: d */
        public final RemoteInput[] f5974d;

        /* renamed from: e */
        public boolean f5975e;

        /* renamed from: f */
        public boolean f5976f;

        /* renamed from: g */
        public final int f5977g;

        /* renamed from: h */
        public final boolean f5978h;

        /* renamed from: i */
        public int f5979i;

        /* renamed from: j */
        public CharSequence f5980j;

        /* renamed from: k */
        public PendingIntent f5981k;

        /* renamed from: l */
        public boolean f5982l;

        @Retention(RetentionPolicy.SOURCE)
        public @interface SemanticAction {
        }

        public Action(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i11 != 0 ? IconCompat.m7029d(null, "", i11) : null, charSequence, pendingIntent);
        }

        /* renamed from: a */
        public PendingIntent m6603a() {
            return this.f5981k;
        }

        /* renamed from: b */
        public boolean m6604b() {
            return this.f5975e;
        }

        /* renamed from: c */
        public Bundle m6605c() {
            return this.f5971a;
        }

        /* renamed from: d */
        public IconCompat m6606d() {
            int i11;
            if (this.f5972b == null && (i11 = this.f5979i) != 0) {
                this.f5972b = IconCompat.m7029d(null, "", i11);
            }
            return this.f5972b;
        }

        /* renamed from: e */
        public RemoteInput[] m6607e() {
            return this.f5973c;
        }

        /* renamed from: f */
        public int m6608f() {
            return this.f5977g;
        }

        /* renamed from: g */
        public boolean m6609g() {
            return this.f5976f;
        }

        /* renamed from: h */
        public CharSequence m6610h() {
            return this.f5980j;
        }

        /* renamed from: i */
        public boolean m6611i() {
            return this.f5982l;
        }

        /* renamed from: j */
        public boolean m6612j() {
            return this.f5978h;
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z11, int i11, boolean z12, boolean z13, boolean z14) {
            this.f5976f = true;
            this.f5972b = iconCompat;
            if (iconCompat != null && iconCompat.m7034h() == 2) {
                this.f5979i = iconCompat.m7032f();
            }
            this.f5980j = C1519d.m6633f(charSequence);
            this.f5981k = pendingIntent;
            this.f5971a = bundle == null ? new Bundle() : bundle;
            this.f5973c = remoteInputArr;
            this.f5974d = remoteInputArr2;
            this.f5975e = z11;
            this.f5977g = i11;
            this.f5976f = z12;
            this.f5978h = z13;
            this.f5982l = z14;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface BadgeIconType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GroupAlertBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NotificationVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ServiceNotificationBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface StreamType {
    }

    /* renamed from: androidx.core.app.NotificationCompat$a */
    public static class C1516a extends AbstractC1521f {

        /* renamed from: e */
        public IconCompat f5983e;

        /* renamed from: f */
        public IconCompat f5984f;

        /* renamed from: g */
        public boolean f5985g;

        /* renamed from: h */
        public CharSequence f5986h;

        /* renamed from: i */
        public boolean f5987i;

        /* renamed from: androidx.core.app.NotificationCompat$a$a */
        public static class a {
            @DoNotInline
            /* renamed from: a */
            public static Notification.BigPictureStyle m6617a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                return bigPictureStyle.bigPicture(bitmap);
            }

            @DoNotInline
            /* renamed from: b */
            public static Notification.BigPictureStyle m6618b(Notification.Builder builder) {
                return new Notification.BigPictureStyle(builder);
            }

            @DoNotInline
            /* renamed from: c */
            public static Notification.BigPictureStyle m6619c(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                return bigPictureStyle.setBigContentTitle(charSequence);
            }

            @RequiresApi
            /* renamed from: d */
            public static void m6620d(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            @RequiresApi
            /* renamed from: e */
            public static void m6621e(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$a$b */
        public static class b {
            @RequiresApi
            /* renamed from: a */
            public static void m6622a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$a$c */
        public static class c {
            @RequiresApi
            /* renamed from: a */
            public static void m6623a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            @RequiresApi
            /* renamed from: b */
            public static void m6624b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            @RequiresApi
            /* renamed from: c */
            public static void m6625c(Notification.BigPictureStyle bigPictureStyle, boolean z11) {
                bigPictureStyle.showBigPictureWhenCollapsed(z11);
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: b */
        public void mo6613b(InterfaceC1537k interfaceC1537k) {
            int i11 = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle bigPictureStyleM6619c = a.m6619c(a.m6618b(interfaceC1537k.mo6778a()), this.f6049b);
            IconCompat iconCompat = this.f5983e;
            if (iconCompat != null) {
                if (i11 >= 31) {
                    c.m6623a(bigPictureStyleM6619c, this.f5983e.m7041o(interfaceC1537k instanceof C1541o ? ((C1541o) interfaceC1537k).m6813f() : null));
                } else if (iconCompat.m7034h() == 1) {
                    bigPictureStyleM6619c = a.m6617a(bigPictureStyleM6619c, this.f5983e.m7031e());
                }
            }
            if (this.f5985g) {
                IconCompat iconCompat2 = this.f5984f;
                if (iconCompat2 == null) {
                    a.m6620d(bigPictureStyleM6619c, null);
                } else if (i11 >= 23) {
                    b.m6622a(bigPictureStyleM6619c, this.f5984f.m7041o(interfaceC1537k instanceof C1541o ? ((C1541o) interfaceC1537k).m6813f() : null));
                } else if (iconCompat2.m7034h() == 1) {
                    a.m6620d(bigPictureStyleM6619c, this.f5984f.m7031e());
                } else {
                    a.m6620d(bigPictureStyleM6619c, null);
                }
            }
            if (this.f6051d) {
                a.m6621e(bigPictureStyleM6619c, this.f6050c);
            }
            if (i11 >= 31) {
                c.m6625c(bigPictureStyleM6619c, this.f5987i);
                c.m6624b(bigPictureStyleM6619c, this.f5986h);
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: c */
        public String mo6614c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        /* renamed from: h */
        public C1516a m6615h(Bitmap bitmap) {
            this.f5984f = bitmap == null ? null : IconCompat.m7028c(bitmap);
            this.f5985g = true;
            return this;
        }

        /* renamed from: i */
        public C1516a m6616i(Bitmap bitmap) {
            this.f5983e = bitmap == null ? null : IconCompat.m7028c(bitmap);
            return this;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$b */
    public static class C1517b extends AbstractC1521f {

        /* renamed from: e */
        public CharSequence f5988e;

        /* renamed from: androidx.core.app.NotificationCompat$b$a */
        public static class a {
            @DoNotInline
            /* renamed from: a */
            public static Notification.BigTextStyle m6628a(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
                return bigTextStyle.bigText(charSequence);
            }

            @DoNotInline
            /* renamed from: b */
            public static Notification.BigTextStyle m6629b(Notification.Builder builder) {
                return new Notification.BigTextStyle(builder);
            }

            @DoNotInline
            /* renamed from: c */
            public static Notification.BigTextStyle m6630c(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
                return bigTextStyle.setBigContentTitle(charSequence);
            }

            @DoNotInline
            /* renamed from: d */
            public static Notification.BigTextStyle m6631d(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
                return bigTextStyle.setSummaryText(charSequence);
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: a */
        public void mo6626a(Bundle bundle) {
            super.mo6626a(bundle);
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: b */
        public void mo6613b(InterfaceC1537k interfaceC1537k) {
            Notification.BigTextStyle bigTextStyleM6628a = a.m6628a(a.m6630c(a.m6629b(interfaceC1537k.mo6778a()), this.f6049b), this.f5988e);
            if (this.f6051d) {
                a.m6631d(bigTextStyleM6628a, this.f6050c);
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: c */
        public String mo6614c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        /* renamed from: h */
        public C1517b m6627h(CharSequence charSequence) {
            this.f5988e = C1519d.m6633f(charSequence);
            return this;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$c */
    public static final class C1518c {
        /* renamed from: a */
        public static Notification.BubbleMetadata m6632a(C1518c c1518c) {
            return null;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$e */
    public static class C1520e extends AbstractC1521f {

        /* renamed from: e */
        public final List f6037e = new ArrayList();

        /* renamed from: f */
        public final List f6038f = new ArrayList();

        /* renamed from: g */
        public C1547u f6039g;

        /* renamed from: h */
        public CharSequence f6040h;

        /* renamed from: i */
        public Boolean f6041i;

        /* renamed from: androidx.core.app.NotificationCompat$e$a */
        public static class a {
            @DoNotInline
            /* renamed from: a */
            public static Notification.BigTextStyle m6676a(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
                return bigTextStyle.bigText(charSequence);
            }

            @DoNotInline
            /* renamed from: b */
            public static Notification.BigTextStyle m6677b(Notification.Builder builder) {
                return new Notification.BigTextStyle(builder);
            }

            @DoNotInline
            /* renamed from: c */
            public static Notification.BigTextStyle m6678c(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
                return bigTextStyle.setBigContentTitle(charSequence);
            }

            @DoNotInline
            /* renamed from: d */
            public static void m6679d(Notification.Style style, Notification.Builder builder) {
                style.setBuilder(builder);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$e$b */
        public static class b {
            @DoNotInline
            /* renamed from: a */
            public static Notification.MessagingStyle m6680a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            @DoNotInline
            /* renamed from: b */
            public static Notification.MessagingStyle m6681b(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            @DoNotInline
            /* renamed from: c */
            public static Notification.MessagingStyle m6682c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$e$c */
        public static class c {
            @DoNotInline
            /* renamed from: a */
            public static Notification.MessagingStyle m6683a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$e$d */
        public static class d {
            @DoNotInline
            /* renamed from: a */
            public static Notification.MessagingStyle m6684a(Person person) {
                return new Notification.MessagingStyle(person);
            }

            @DoNotInline
            /* renamed from: b */
            public static Notification.MessagingStyle m6685b(Notification.MessagingStyle messagingStyle, boolean z11) {
                return messagingStyle.setGroupConversation(z11);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$e$e */
        public static final class e {

            /* renamed from: a */
            public final CharSequence f6042a;

            /* renamed from: b */
            public final long f6043b;

            /* renamed from: c */
            public final C1547u f6044c;

            /* renamed from: d */
            public Bundle f6045d = new Bundle();

            /* renamed from: e */
            public String f6046e;

            /* renamed from: f */
            public Uri f6047f;

            /* renamed from: androidx.core.app.NotificationCompat$e$e$a */
            public static class a {
                @DoNotInline
                /* renamed from: a */
                public static Notification.MessagingStyle.Message m6694a(CharSequence charSequence, long j11, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j11, charSequence2);
                }

                @DoNotInline
                /* renamed from: b */
                public static Notification.MessagingStyle.Message m6695b(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            /* renamed from: androidx.core.app.NotificationCompat$e$e$b */
            public static class b {
                @DoNotInline
                /* renamed from: a */
                public static Parcelable m6696a(Person person) {
                    return person;
                }

                @DoNotInline
                /* renamed from: b */
                public static Notification.MessagingStyle.Message m6697b(CharSequence charSequence, long j11, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j11, person);
                }
            }

            public e(CharSequence charSequence, long j11, C1547u c1547u) {
                this.f6042a = charSequence;
                this.f6043b = j11;
                this.f6044c = c1547u;
            }

            /* renamed from: a */
            public static Bundle[] m6686a(List list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    bundleArr[i11] = ((e) list.get(i11)).m6693h();
                }
                return bundleArr;
            }

            /* renamed from: b */
            public String m6687b() {
                return this.f6046e;
            }

            /* renamed from: c */
            public Uri m6688c() {
                return this.f6047f;
            }

            /* renamed from: d */
            public C1547u m6689d() {
                return this.f6044c;
            }

            /* renamed from: e */
            public CharSequence m6690e() {
                return this.f6042a;
            }

            /* renamed from: f */
            public long m6691f() {
                return this.f6043b;
            }

            /* renamed from: g */
            public Notification.MessagingStyle.Message m6692g() {
                Notification.MessagingStyle.Message messageM6694a;
                C1547u c1547uM6689d = m6689d();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageM6694a = b.m6697b(m6690e(), m6691f(), c1547uM6689d != null ? c1547uM6689d.m6871h() : null);
                } else {
                    messageM6694a = a.m6694a(m6690e(), m6691f(), c1547uM6689d != null ? c1547uM6689d.m6866c() : null);
                }
                if (m6687b() != null) {
                    a.m6695b(messageM6694a, m6687b(), m6688c());
                }
                return messageM6694a;
            }

            /* renamed from: h */
            public final Bundle m6693h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f6042a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f6043b);
                C1547u c1547u = this.f6044c;
                if (c1547u != null) {
                    bundle.putCharSequence("sender", c1547u.m6866c());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", b.m6696a(this.f6044c.m6871h()));
                    } else {
                        bundle.putBundle("person", this.f6044c.m6872i());
                    }
                }
                String str = this.f6046e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f6047f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f6045d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }
        }

        public C1520e(C1547u c1547u) {
            if (TextUtils.isEmpty(c1547u.m6866c())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.f6039g = c1547u;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: a */
        public void mo6626a(Bundle bundle) {
            super.mo6626a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f6039g.m6866c());
            bundle.putBundle("android.messagingStyleUser", this.f6039g.m6872i());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f6040h);
            if (this.f6040h != null && this.f6041i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f6040h);
            }
            if (!this.f6037e.isEmpty()) {
                bundle.putParcelableArray("android.messages", e.m6686a(this.f6037e));
            }
            if (!this.f6038f.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", e.m6686a(this.f6038f));
            }
            Boolean bool = this.f6041i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: b */
        public void mo6613b(InterfaceC1537k interfaceC1537k) {
            m6675n(m6672k());
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 24) {
                Notification.MessagingStyle messagingStyleM6684a = i11 >= 28 ? d.m6684a(this.f6039g.m6871h()) : b.m6681b(this.f6039g.m6866c());
                Iterator it = this.f6037e.iterator();
                while (it.hasNext()) {
                    b.m6680a(messagingStyleM6684a, ((e) it.next()).m6692g());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator it2 = this.f6038f.iterator();
                    while (it2.hasNext()) {
                        c.m6683a(messagingStyleM6684a, ((e) it2.next()).m6692g());
                    }
                }
                if (this.f6041i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    b.m6682c(messagingStyleM6684a, this.f6040h);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    d.m6685b(messagingStyleM6684a, this.f6041i.booleanValue());
                }
                a.m6679d(messagingStyleM6684a, interfaceC1537k.mo6778a());
                return;
            }
            e eVarM6670i = m6670i();
            if (this.f6040h != null && this.f6041i.booleanValue()) {
                interfaceC1537k.mo6778a().setContentTitle(this.f6040h);
            } else if (eVarM6670i != null) {
                interfaceC1537k.mo6778a().setContentTitle("");
                if (eVarM6670i.m6689d() != null) {
                    interfaceC1537k.mo6778a().setContentTitle(eVarM6670i.m6689d().m6866c());
                }
            }
            if (eVarM6670i != null) {
                interfaceC1537k.mo6778a().setContentText(this.f6040h != null ? m6674m(eVarM6670i) : eVarM6670i.m6690e());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z11 = this.f6040h != null || m6671j();
            for (int size = this.f6037e.size() - 1; size >= 0; size--) {
                e eVar = (e) this.f6037e.get(size);
                CharSequence charSequenceM6674m = z11 ? m6674m(eVar) : eVar.m6690e();
                if (size != this.f6037e.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) "\n");
                }
                spannableStringBuilder.insert(0, charSequenceM6674m);
            }
            a.m6676a(a.m6678c(a.m6677b(interfaceC1537k.mo6778a()), null), spannableStringBuilder);
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC1521f
        /* renamed from: c */
        public String mo6614c() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        /* renamed from: h */
        public C1520e m6669h(e eVar) {
            if (eVar != null) {
                this.f6037e.add(eVar);
                if (this.f6037e.size() > 25) {
                    this.f6037e.remove(0);
                }
            }
            return this;
        }

        /* renamed from: i */
        public final e m6670i() {
            for (int size = this.f6037e.size() - 1; size >= 0; size--) {
                e eVar = (e) this.f6037e.get(size);
                if (eVar.m6689d() != null && !TextUtils.isEmpty(eVar.m6689d().m6866c())) {
                    return eVar;
                }
            }
            if (this.f6037e.isEmpty()) {
                return null;
            }
            return (e) this.f6037e.get(r0.size() - 1);
        }

        /* renamed from: j */
        public final boolean m6671j() {
            for (int size = this.f6037e.size() - 1; size >= 0; size--) {
                e eVar = (e) this.f6037e.get(size);
                if (eVar.m6689d() != null && eVar.m6689d().m6866c() == null) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: k */
        public boolean m6672k() {
            C1519d c1519d = this.f6048a;
            if (c1519d != null && c1519d.f6011a.getApplicationInfo().targetSdkVersion < 28 && this.f6041i == null) {
                return this.f6040h != null;
            }
            Boolean bool = this.f6041i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        /* renamed from: l */
        public final TextAppearanceSpan m6673l(int i11) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i11), null);
        }

        /* renamed from: m */
        public final CharSequence m6674m(e eVar) {
            C23299a c23299aM73697c = C23299a.m73697c();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequenceM6866c = eVar.m6689d() == null ? "" : eVar.m6689d().m6866c();
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM6866c);
            int iM6643d = UCExtension.EXTEND_INPUT_TYPE_MASK;
            if (zIsEmpty) {
                charSequenceM6866c = this.f6039g.m6866c();
                if (this.f6048a.m6643d() != 0) {
                    iM6643d = this.f6048a.m6643d();
                }
            }
            CharSequence charSequenceM73702h = c23299aM73697c.m73702h(charSequenceM6866c);
            spannableStringBuilder.append(charSequenceM73702h);
            spannableStringBuilder.setSpan(m6673l(iM6643d), spannableStringBuilder.length() - charSequenceM73702h.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(c23299aM73697c.m73702h(eVar.m6690e() != null ? eVar.m6690e() : ""));
            return spannableStringBuilder;
        }

        /* renamed from: n */
        public C1520e m6675n(boolean z11) {
            this.f6041i = Boolean.valueOf(z11);
            return this;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$f */
    public static abstract class AbstractC1521f {

        /* renamed from: a */
        public C1519d f6048a;

        /* renamed from: b */
        public CharSequence f6049b;

        /* renamed from: c */
        public CharSequence f6050c;

        /* renamed from: d */
        public boolean f6051d = false;

        /* renamed from: a */
        public void mo6626a(Bundle bundle) {
            if (this.f6051d) {
                bundle.putCharSequence("android.summaryText", this.f6050c);
            }
            CharSequence charSequence = this.f6049b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strMo6614c = mo6614c();
            if (strMo6614c != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo6614c);
            }
        }

        /* renamed from: b */
        public abstract void mo6613b(InterfaceC1537k interfaceC1537k);

        /* renamed from: c */
        public abstract String mo6614c();

        /* renamed from: d */
        public RemoteViews m6698d(InterfaceC1537k interfaceC1537k) {
            return null;
        }

        /* renamed from: e */
        public RemoteViews m6699e(InterfaceC1537k interfaceC1537k) {
            return null;
        }

        /* renamed from: f */
        public RemoteViews m6700f(InterfaceC1537k interfaceC1537k) {
            return null;
        }

        /* renamed from: g */
        public void m6701g(C1519d c1519d) {
            if (this.f6048a != c1519d) {
                this.f6048a = c1519d;
                if (c1519d != null) {
                    c1519d.m6635B(this);
                }
            }
        }
    }

    /* renamed from: a */
    public static Bundle m6601a(Notification notification) {
        return notification.extras;
    }

    /* renamed from: b */
    public static Bitmap m6602b(Context context, Bitmap bitmap) throws Resources.NotFoundException {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC19338b.f56641b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC19338b.f56640a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dMin), (int) Math.ceil(bitmap.getHeight() * dMin), true);
    }

    /* renamed from: androidx.core.app.NotificationCompat$d */
    public static class C1519d {

        /* renamed from: A */
        public boolean f5989A;

        /* renamed from: B */
        public boolean f5990B;

        /* renamed from: C */
        public String f5991C;

        /* renamed from: D */
        public Bundle f5992D;

        /* renamed from: E */
        public int f5993E;

        /* renamed from: F */
        public int f5994F;

        /* renamed from: G */
        public Notification f5995G;

        /* renamed from: H */
        public RemoteViews f5996H;

        /* renamed from: I */
        public RemoteViews f5997I;

        /* renamed from: J */
        public RemoteViews f5998J;

        /* renamed from: K */
        public String f5999K;

        /* renamed from: L */
        public int f6000L;

        /* renamed from: M */
        public String f6001M;

        /* renamed from: N */
        public C20011c f6002N;

        /* renamed from: O */
        public long f6003O;

        /* renamed from: P */
        public int f6004P;

        /* renamed from: Q */
        public int f6005Q;

        /* renamed from: R */
        public boolean f6006R;

        /* renamed from: S */
        public Notification f6007S;

        /* renamed from: T */
        public boolean f6008T;

        /* renamed from: U */
        public Object f6009U;

        /* renamed from: V */
        public ArrayList f6010V;

        /* renamed from: a */
        public Context f6011a;

        /* renamed from: b */
        public ArrayList f6012b;

        /* renamed from: c */
        public ArrayList f6013c;

        /* renamed from: d */
        public ArrayList f6014d;

        /* renamed from: e */
        public CharSequence f6015e;

        /* renamed from: f */
        public CharSequence f6016f;

        /* renamed from: g */
        public PendingIntent f6017g;

        /* renamed from: h */
        public PendingIntent f6018h;

        /* renamed from: i */
        public RemoteViews f6019i;

        /* renamed from: j */
        public IconCompat f6020j;

        /* renamed from: k */
        public CharSequence f6021k;

        /* renamed from: l */
        public int f6022l;

        /* renamed from: m */
        public int f6023m;

        /* renamed from: n */
        public boolean f6024n;

        /* renamed from: o */
        public boolean f6025o;

        /* renamed from: p */
        public AbstractC1521f f6026p;

        /* renamed from: q */
        public CharSequence f6027q;

        /* renamed from: r */
        public CharSequence f6028r;

        /* renamed from: s */
        public CharSequence[] f6029s;

        /* renamed from: t */
        public int f6030t;

        /* renamed from: u */
        public int f6031u;

        /* renamed from: v */
        public boolean f6032v;

        /* renamed from: w */
        public String f6033w;

        /* renamed from: x */
        public boolean f6034x;

        /* renamed from: y */
        public String f6035y;

        /* renamed from: z */
        public boolean f6036z;

        /* renamed from: androidx.core.app.NotificationCompat$d$a */
        public static class a {
            @DoNotInline
            /* renamed from: a */
            public static AudioAttributes m6665a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            @DoNotInline
            /* renamed from: b */
            public static AudioAttributes.Builder m6666b() {
                return new AudioAttributes.Builder();
            }

            @DoNotInline
            /* renamed from: c */
            public static AudioAttributes.Builder m6667c(AudioAttributes.Builder builder, int i11) {
                return builder.setContentType(i11);
            }

            @DoNotInline
            /* renamed from: d */
            public static AudioAttributes.Builder m6668d(AudioAttributes.Builder builder, int i11) {
                return builder.setUsage(i11);
            }
        }

        public C1519d(Context context, String str) {
            this.f6012b = new ArrayList();
            this.f6013c = new ArrayList();
            this.f6014d = new ArrayList();
            this.f6024n = true;
            this.f6036z = false;
            this.f5993E = 0;
            this.f5994F = 0;
            this.f6000L = 0;
            this.f6004P = 0;
            this.f6005Q = 0;
            Notification notification = new Notification();
            this.f6007S = notification;
            this.f6011a = context;
            this.f5999K = str;
            notification.when = System.currentTimeMillis();
            this.f6007S.audioStreamType = -1;
            this.f6023m = 0;
            this.f6010V = new ArrayList();
            this.f6006R = true;
        }

        /* renamed from: f */
        public static CharSequence m6633f(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* renamed from: A */
        public C1519d m6634A(Uri uri) {
            Notification notification = this.f6007S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderM6668d = a.m6668d(a.m6667c(a.m6666b(), 4), 5);
            this.f6007S.audioAttributes = a.m6665a(builderM6668d);
            return this;
        }

        /* renamed from: B */
        public C1519d m6635B(AbstractC1521f abstractC1521f) {
            if (this.f6026p != abstractC1521f) {
                this.f6026p = abstractC1521f;
                if (abstractC1521f != null) {
                    abstractC1521f.m6701g(this);
                }
            }
            return this;
        }

        /* renamed from: C */
        public C1519d m6636C(CharSequence charSequence) {
            this.f6007S.tickerText = m6633f(charSequence);
            return this;
        }

        /* renamed from: D */
        public C1519d m6637D(long[] jArr) {
            this.f6007S.vibrate = jArr;
            return this;
        }

        /* renamed from: E */
        public C1519d m6638E(int i11) {
            this.f5994F = i11;
            return this;
        }

        /* renamed from: F */
        public C1519d m6639F(long j11) {
            this.f6007S.when = j11;
            return this;
        }

        /* renamed from: a */
        public C1519d m6640a(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f6012b.add(new Action(i11, charSequence, pendingIntent));
            return this;
        }

        /* renamed from: b */
        public C1519d m6641b(C1547u c1547u) {
            if (c1547u != null) {
                this.f6013c.add(c1547u);
            }
            return this;
        }

        /* renamed from: c */
        public Notification m6642c() {
            return new C1541o(this).m6811c();
        }

        /* renamed from: d */
        public int m6643d() {
            return this.f5993E;
        }

        /* renamed from: e */
        public Bundle m6644e() {
            if (this.f5992D == null) {
                this.f5992D = new Bundle();
            }
            return this.f5992D;
        }

        /* renamed from: g */
        public C1519d m6645g(boolean z11) {
            m6654p(16, z11);
            return this;
        }

        /* renamed from: h */
        public C1519d m6646h(String str) {
            this.f5991C = str;
            return this;
        }

        /* renamed from: i */
        public C1519d m6647i(String str) {
            this.f5999K = str;
            return this;
        }

        /* renamed from: j */
        public C1519d m6648j(int i11) {
            this.f5993E = i11;
            return this;
        }

        /* renamed from: k */
        public C1519d m6649k(PendingIntent pendingIntent) {
            this.f6017g = pendingIntent;
            return this;
        }

        /* renamed from: l */
        public C1519d m6650l(CharSequence charSequence) {
            this.f6016f = m6633f(charSequence);
            return this;
        }

        /* renamed from: m */
        public C1519d m6651m(CharSequence charSequence) {
            this.f6015e = m6633f(charSequence);
            return this;
        }

        /* renamed from: n */
        public C1519d m6652n(int i11) {
            Notification notification = this.f6007S;
            notification.defaults = i11;
            if ((i11 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* renamed from: o */
        public C1519d m6653o(PendingIntent pendingIntent) {
            this.f6007S.deleteIntent = pendingIntent;
            return this;
        }

        /* renamed from: p */
        public final void m6654p(int i11, boolean z11) {
            if (z11) {
                Notification notification = this.f6007S;
                notification.flags = i11 | notification.flags;
            } else {
                Notification notification2 = this.f6007S;
                notification2.flags = (~i11) & notification2.flags;
            }
        }

        /* renamed from: q */
        public C1519d m6655q(Bitmap bitmap) {
            this.f6020j = bitmap == null ? null : IconCompat.m7028c(NotificationCompat.m6602b(this.f6011a, bitmap));
            return this;
        }

        /* renamed from: r */
        public C1519d m6656r(int i11, int i12, int i13) {
            Notification notification = this.f6007S;
            notification.ledARGB = i11;
            notification.ledOnMS = i12;
            notification.ledOffMS = i13;
            notification.flags = ((i12 == 0 || i13 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        /* renamed from: s */
        public C1519d m6657s(boolean z11) {
            this.f6036z = z11;
            return this;
        }

        /* renamed from: t */
        public C1519d m6658t(int i11) {
            this.f6022l = i11;
            return this;
        }

        /* renamed from: u */
        public C1519d m6659u(boolean z11) {
            m6654p(2, z11);
            return this;
        }

        /* renamed from: v */
        public C1519d m6660v(int i11) {
            this.f6023m = i11;
            return this;
        }

        /* renamed from: w */
        public C1519d m6661w(Notification notification) {
            this.f5995G = notification;
            return this;
        }

        /* renamed from: x */
        public C1519d m6662x(ShortcutInfoCompat shortcutInfoCompat) {
            if (shortcutInfoCompat != null) {
                this.f6001M = shortcutInfoCompat.m6948b();
                if (this.f6002N == null) {
                    if (shortcutInfoCompat.m6949c() != null) {
                        this.f6002N = shortcutInfoCompat.m6949c();
                    } else if (shortcutInfoCompat.m6948b() != null) {
                        this.f6002N = new C20011c(shortcutInfoCompat.m6948b());
                    }
                }
                if (this.f6015e == null) {
                    m6651m(shortcutInfoCompat.m6951e());
                }
            }
            return this;
        }

        /* renamed from: y */
        public C1519d m6663y(boolean z11) {
            this.f6024n = z11;
            return this;
        }

        /* renamed from: z */
        public C1519d m6664z(int i11) {
            this.f6007S.icon = i11;
            return this;
        }

        public C1519d(Context context) {
            this(context, null);
        }
    }
}
