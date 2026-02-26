package com.aliexpress.aer.login.data.models;

import android.content.Context;
import androidx.annotation.Keep;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.aliexpress.aer.login.tools.EntrySource;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p385l7.AbstractC18882a;

@Keep
@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/EntryByPhoneInitRequestBody;", "", "phone", "", "entrySource", "Lcom/aliexpress/aer/login/tools/EntrySource;", "environment", "Lcom/aliexpress/aer/login/data/models/EntryByPhoneInitRequestBody$Environment;", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/EntrySource;Lcom/aliexpress/aer/login/data/models/EntryByPhoneInitRequestBody$Environment;)V", "getPhone", "()Ljava/lang/String;", "getEntrySource", "()Lcom/aliexpress/aer/login/tools/EntrySource;", "getEnvironment", "()Lcom/aliexpress/aer/login/data/models/EntryByPhoneInitRequestBody$Environment;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Environment", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EntryByPhoneInitRequestBody {

    @NotNull
    private final EntrySource entrySource;

    @NotNull
    private final Environment environment;

    @NotNull
    private final String phone;

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/EntryByPhoneInitRequestBody$Environment;", "", "", DictionaryKeys.V2_UMID, "wua", "", "securityTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "copy", "(Ljava/lang/String;Ljava/lang/String;J)Lcom/aliexpress/aer/login/data/models/EntryByPhoneInitRequestBody$Environment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUmidToken", "getWua", "J", "getSecurityTimestamp", "Companion", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Environment {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final long securityTimestamp;

        @NotNull
        private final String umidToken;

        @NotNull
        private final String wua;

        /* renamed from: com.aliexpress.aer.login.data.models.EntryByPhoneInitRequestBody$Environment$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Environment m22722a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                String strM17068k = AbstractC4064f.m17068k(context);
                Intrinsics.checkNotNullExpressionValue(strM17068k, "getUmidToken(...)");
                String strM17069l = AbstractC4064f.m17069l(context);
                Intrinsics.checkNotNullExpressionValue(strM17069l, "getWua(...)");
                long jM60709a = AbstractC18882a.m60709a();
                if (jM60709a == 0) {
                    jM60709a = System.currentTimeMillis();
                }
                return new Environment(strM17068k, strM17069l, jM60709a);
            }

            public Companion() {
            }
        }

        public Environment(@NotNull String umidToken, @NotNull String wua, long j11) {
            Intrinsics.checkNotNullParameter(umidToken, "umidToken");
            Intrinsics.checkNotNullParameter(wua, "wua");
            this.umidToken = umidToken;
            this.wua = wua;
            this.securityTimestamp = j11;
        }

        public static /* synthetic */ Environment copy$default(Environment environment, String str, String str2, long j11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = environment.umidToken;
            }
            if ((i11 & 2) != 0) {
                str2 = environment.wua;
            }
            if ((i11 & 4) != 0) {
                j11 = environment.securityTimestamp;
            }
            return environment.copy(str, str2, j11);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUmidToken() {
            return this.umidToken;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getWua() {
            return this.wua;
        }

        /* renamed from: component3, reason: from getter */
        public final long getSecurityTimestamp() {
            return this.securityTimestamp;
        }

        @NotNull
        public final Environment copy(@NotNull String umidToken, @NotNull String wua, long securityTimestamp) {
            Intrinsics.checkNotNullParameter(umidToken, "umidToken");
            Intrinsics.checkNotNullParameter(wua, "wua");
            return new Environment(umidToken, wua, securityTimestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Environment)) {
                return false;
            }
            Environment environment = (Environment) other;
            return Intrinsics.areEqual(this.umidToken, environment.umidToken) && Intrinsics.areEqual(this.wua, environment.wua) && this.securityTimestamp == environment.securityTimestamp;
        }

        public final long getSecurityTimestamp() {
            return this.securityTimestamp;
        }

        @NotNull
        public final String getUmidToken() {
            return this.umidToken;
        }

        @NotNull
        public final String getWua() {
            return this.wua;
        }

        public int hashCode() {
            return (((this.umidToken.hashCode() * 31) + this.wua.hashCode()) * 31) + AbstractC0051k.m126a(this.securityTimestamp);
        }

        @NotNull
        public String toString() {
            return "Environment(umidToken=" + this.umidToken + ", wua=" + this.wua + ", securityTimestamp=" + this.securityTimestamp + ")";
        }
    }

    public EntryByPhoneInitRequestBody(@NotNull String phone, @NotNull EntrySource entrySource, @NotNull Environment environment) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.phone = phone;
        this.entrySource = entrySource;
        this.environment = environment;
    }

    public static /* synthetic */ EntryByPhoneInitRequestBody copy$default(EntryByPhoneInitRequestBody entryByPhoneInitRequestBody, String str, EntrySource entrySource, Environment environment, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = entryByPhoneInitRequestBody.phone;
        }
        if ((i11 & 2) != 0) {
            entrySource = entryByPhoneInitRequestBody.entrySource;
        }
        if ((i11 & 4) != 0) {
            environment = entryByPhoneInitRequestBody.environment;
        }
        return entryByPhoneInitRequestBody.copy(str, entrySource, environment);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EntrySource getEntrySource() {
        return this.entrySource;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final EntryByPhoneInitRequestBody copy(@NotNull String phone, @NotNull EntrySource entrySource, @NotNull Environment environment) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        Intrinsics.checkNotNullParameter(environment, "environment");
        return new EntryByPhoneInitRequestBody(phone, entrySource, environment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryByPhoneInitRequestBody)) {
            return false;
        }
        EntryByPhoneInitRequestBody entryByPhoneInitRequestBody = (EntryByPhoneInitRequestBody) other;
        return Intrinsics.areEqual(this.phone, entryByPhoneInitRequestBody.phone) && this.entrySource == entryByPhoneInitRequestBody.entrySource && Intrinsics.areEqual(this.environment, entryByPhoneInitRequestBody.environment);
    }

    @NotNull
    public final EntrySource getEntrySource() {
        return this.entrySource;
    }

    @NotNull
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    public int hashCode() {
        return (((this.phone.hashCode() * 31) + this.entrySource.hashCode()) * 31) + this.environment.hashCode();
    }

    @NotNull
    public String toString() {
        return "EntryByPhoneInitRequestBody(phone=" + this.phone + ", entrySource=" + this.entrySource + ", environment=" + this.environment + ")";
    }
}
