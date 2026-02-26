package com.alibaba.snsauth.user.yandex.bean;

import androidx.annotation.Keep;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001e\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b.\u00100\"\u0004\b1\u00102R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\t¨\u0006>"}, m57991d2 = {"Lcom/alibaba/snsauth/user/yandex/bean/YandexUserInfo;", "Lcom/alibaba/snsauth/user/bean/internal/BaseSnsUserInfo;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "login", "getLogin", "setLogin", "clientId", "getClientId", "setClientId", "displayName", "getDisplayName", "setDisplayName", "realName", "getRealName", "setRealName", "firstName", "getFirstName", "setFirstName", "lastName", "getLastName", "setLastName", "sex", "getSex", "setSex", "defaultEmail", "getDefaultEmail", "setDefaultEmail", "emails", "", "getEmails", "()Ljava/util/List;", "setEmails", "(Ljava/util/List;)V", "birthday", "getBirthday", "setBirthday", "defaultAvatarId", "getDefaultAvatarId", "setDefaultAvatarId", "isAvatarEmpty", "", "()Ljava/lang/Boolean;", "setAvatarEmpty", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "defaultPhone", "Lcom/alibaba/snsauth/user/yandex/bean/YandexUserInfo$DefaultPhone;", "getDefaultPhone", "()Lcom/alibaba/snsauth/user/yandex/bean/YandexUserInfo$DefaultPhone;", "setDefaultPhone", "(Lcom/alibaba/snsauth/user/yandex/bean/YandexUserInfo$DefaultPhone;)V", "psuid", "getPsuid", "setPsuid", "DefaultPhone", "User_Yandex_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class YandexUserInfo extends BaseSnsUserInfo {

    @Nullable
    private String birthday;

    @Nullable
    private String clientId;

    @Nullable
    private String defaultAvatarId;

    @Nullable
    private String defaultEmail;

    @Nullable
    private DefaultPhone defaultPhone;

    @Nullable
    private String displayName;

    @Nullable
    private List<String> emails;

    @Nullable
    private String firstName;

    @Nullable
    private String id;

    @Nullable
    private Boolean isAvatarEmpty;

    @Nullable
    private String lastName;

    @Nullable
    private String login;

    @Nullable
    private String psuid;

    @Nullable
    private String realName;

    @Nullable
    private String sex;

    @Keep
    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m57991d2 = {"Lcom/alibaba/snsauth/user/yandex/bean/YandexUserInfo$DefaultPhone;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "number", "", "getNumber", "()Ljava/lang/String;", "setNumber", "(Ljava/lang/String;)V", "User_Yandex_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class DefaultPhone {

        @Nullable
        private Long id;

        @Nullable
        private String number;

        @Nullable
        public final Long getId() {
            return this.id;
        }

        @Nullable
        public final String getNumber() {
            return this.number;
        }

        public final void setId(@Nullable Long l11) {
            this.id = l11;
        }

        public final void setNumber(@Nullable String str) {
            this.number = str;
        }
    }

    @Nullable
    public final String getBirthday() {
        return this.birthday;
    }

    @Nullable
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    public final String getDefaultAvatarId() {
        return this.defaultAvatarId;
    }

    @Nullable
    public final String getDefaultEmail() {
        return this.defaultEmail;
    }

    @Nullable
    public final DefaultPhone getDefaultPhone() {
        return this.defaultPhone;
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final List<String> getEmails() {
        return this.emails;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getLogin() {
        return this.login;
    }

    @Nullable
    public final String getPsuid() {
        return this.psuid;
    }

    @Nullable
    public final String getRealName() {
        return this.realName;
    }

    @Nullable
    public final String getSex() {
        return this.sex;
    }

    @Nullable
    /* renamed from: isAvatarEmpty, reason: from getter */
    public final Boolean getIsAvatarEmpty() {
        return this.isAvatarEmpty;
    }

    public final void setAvatarEmpty(@Nullable Boolean bool) {
        this.isAvatarEmpty = bool;
    }

    public final void setBirthday(@Nullable String str) {
        this.birthday = str;
    }

    public final void setClientId(@Nullable String str) {
        this.clientId = str;
    }

    public final void setDefaultAvatarId(@Nullable String str) {
        this.defaultAvatarId = str;
    }

    public final void setDefaultEmail(@Nullable String str) {
        this.defaultEmail = str;
    }

    public final void setDefaultPhone(@Nullable DefaultPhone defaultPhone) {
        this.defaultPhone = defaultPhone;
    }

    public final void setDisplayName(@Nullable String str) {
        this.displayName = str;
    }

    public final void setEmails(@Nullable List<String> list) {
        this.emails = list;
    }

    public final void setFirstName(@Nullable String str) {
        this.firstName = str;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setLastName(@Nullable String str) {
        this.lastName = str;
    }

    public final void setLogin(@Nullable String str) {
        this.login = str;
    }

    public final void setPsuid(@Nullable String str) {
        this.psuid = str;
    }

    public final void setRealName(@Nullable String str) {
        this.realName = str;
    }

    public final void setSex(@Nullable String str) {
        this.sex = str;
    }
}
