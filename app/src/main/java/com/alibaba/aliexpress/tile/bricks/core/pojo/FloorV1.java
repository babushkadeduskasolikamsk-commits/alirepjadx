package com.alibaba.aliexpress.tile.bricks.core.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import java.util.List;
import p261h8.C15059d;
import p386l8.InterfaceC18886b;

/* loaded from: classes4.dex */
public class FloorV1 implements Floor {
    public static final Parcelable.Creator<FloorV1> CREATOR = new Parcelable.Creator<FloorV1>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FloorV1 createFromParcel(Parcel parcel) {
            return new FloorV1(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FloorV1[] newArray(int i11) {
            return new FloorV1[i11];
        }
    };
    public String bizId;
    public ControlBlock controls;
    public List<TextBlock> fields;
    public boolean fromCache;
    public List<Item> items;
    public boolean showTranslate = true;
    public Styles styles;
    public String templateId;
    public String traceId;
    public Track track;
    public String type;

    public static class ClickArea implements Parcelable {
        public static final Parcelable.Creator<ClickArea> CREATOR = new Parcelable.Creator<ClickArea>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1.ClickArea.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ClickArea createFromParcel(Parcel parcel) {
                return new ClickArea(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ClickArea[] newArray(int i11) {
                return new ClickArea[i11];
            }
        };
        public String action;
        public float leftTopPoint_x;
        public float leftTopPoint_y;
        public float rightBottomPoint_x;
        public float rightBottomPoint_y;

        public ClickArea() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeFloat(this.leftTopPoint_x);
            parcel.writeFloat(this.leftTopPoint_y);
            parcel.writeFloat(this.rightBottomPoint_x);
            parcel.writeFloat(this.rightBottomPoint_y);
            parcel.writeString(this.action);
        }

        public ClickArea(Parcel parcel) {
            this.leftTopPoint_x = parcel.readFloat();
            this.leftTopPoint_y = parcel.readFloat();
            this.rightBottomPoint_x = parcel.readFloat();
            this.rightBottomPoint_y = parcel.readFloat();
            this.action = parcel.readString();
        }
    }

    public static class ControlBlock implements Parcelable {
        public static final Parcelable.Creator<ControlBlock> CREATOR = new Parcelable.Creator<ControlBlock>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1.ControlBlock.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ControlBlock createFromParcel(Parcel parcel) {
                return new ControlBlock(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ControlBlock[] newArray(int i11) {
                return new ControlBlock[i11];
            }
        };
        public String activeFlag;
        public String foldingEnabled;
        public String groupId;
        public String isFolded;
        public String testFlag;
        public String virtualTemplateId;

        public ControlBlock() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.foldingEnabled);
            parcel.writeString(this.isFolded);
            parcel.writeString(this.activeFlag);
            parcel.writeString(this.testFlag);
            parcel.writeString(this.virtualTemplateId);
            parcel.writeString(this.groupId);
        }

        public ControlBlock(Parcel parcel) {
            this.foldingEnabled = parcel.readString();
            this.isFolded = parcel.readString();
            this.activeFlag = parcel.readString();
            this.testFlag = parcel.readString();
            this.virtualTemplateId = parcel.readString();
            this.groupId = parcel.readString();
        }
    }

    public static class ExtInfo implements Parcelable {
        public static final Parcelable.Creator<ExtInfo> CREATOR = new Parcelable.Creator<ExtInfo>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1.ExtInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExtInfo createFromParcel(Parcel parcel) {
                return new ExtInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExtInfo[] newArray(int i11) {
                return new ExtInfo[i11];
            }
        };
        public String action;
        public boolean blockClick;
        public List<ClickArea> clickAreas;
        public String currency;
        public String evaluationId;
        public boolean focus;
        public String gameId;

        /* renamed from: id */
        public String f14070id;
        public boolean isFollowed;
        public String lang;
        public boolean likeByMe;
        public String memberSeq;
        public String postId;
        public String productId;
        public String referId;
        public String referMemberSeq;
        public String reportMemberSeq;
        public String rowkey;
        public String sellerAdminSeq;
        public String shareActionUrl;
        public String shareContent;
        public String shareTitle;
        public String shoppingCouponId;
        public String shoppingCouponPromotionId;
        public boolean signed;
        public String size;
        public String subGameId;
        public boolean success;
        public String tagId;
        public String toggleImage;
        public String toggleText;
        public String wishedCount;

        public ExtInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.action);
            parcel.writeString(this.currency);
            parcel.writeByte(this.likeByMe ? (byte) 1 : (byte) 0);
            parcel.writeString(this.evaluationId);
            parcel.writeString(this.productId);
            parcel.writeString(this.rowkey);
            parcel.writeString(this.f14070id);
            parcel.writeString(this.toggleText);
            parcel.writeString(this.toggleImage);
            parcel.writeString(this.sellerAdminSeq);
            parcel.writeByte(this.isFollowed ? (byte) 1 : (byte) 0);
            parcel.writeString(this.wishedCount);
            parcel.writeString(this.size);
            parcel.writeString(this.reportMemberSeq);
            parcel.writeString(this.referMemberSeq);
            parcel.writeString(this.lang);
            parcel.writeString(this.referId);
            parcel.writeByte(this.focus ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.signed ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.success ? (byte) 1 : (byte) 0);
            parcel.writeList(this.clickAreas);
            parcel.writeString(this.tagId);
            parcel.writeString(this.gameId);
            parcel.writeString(this.subGameId);
            parcel.writeString(this.shoppingCouponPromotionId);
            parcel.writeString(this.shareTitle);
            parcel.writeString(this.shareContent);
            parcel.writeString(this.shareActionUrl);
            parcel.writeString(this.shoppingCouponId);
        }

        public ExtInfo(Parcel parcel) {
            this.action = parcel.readString();
            this.currency = parcel.readString();
            this.likeByMe = parcel.readByte() != 0;
            this.evaluationId = parcel.readString();
            this.productId = parcel.readString();
            this.rowkey = parcel.readString();
            this.f14070id = parcel.readString();
            this.toggleText = parcel.readString();
            this.toggleImage = parcel.readString();
            this.sellerAdminSeq = parcel.readString();
            this.isFollowed = parcel.readByte() != 0;
            this.wishedCount = parcel.readString();
            this.size = parcel.readString();
            this.reportMemberSeq = parcel.readString();
            this.referMemberSeq = parcel.readString();
            this.lang = parcel.readString();
            this.referId = parcel.readString();
            this.focus = parcel.readByte() != 0;
            this.signed = parcel.readByte() != 0;
            this.success = parcel.readByte() != 0;
            this.clickAreas = parcel.readArrayList(ClickArea.class.getClassLoader());
            this.tagId = parcel.readString();
            this.gameId = parcel.readString();
            this.subGameId = parcel.readString();
            this.shoppingCouponPromotionId = parcel.readString();
            this.shareTitle = parcel.readString();
            this.shareContent = parcel.readString();
            this.shareActionUrl = parcel.readString();
            this.shoppingCouponId = parcel.readString();
        }
    }

    public static class Item implements Parcelable {
        public static final Parcelable.Creator<Item> CREATOR = new Parcelable.Creator<Item>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1.Item.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Item createFromParcel(Parcel parcel) {
                return new Item(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Item[] newArray(int i11) {
                return new Item[i11];
            }
        };
        public String action;
        public String bizId;
        public ControlBlock controls;
        public ExtInfo extInfo;
        public List<TextBlock> fields;
        public String image;
        public List<Item> items;
        public String originalImage;
        public Styles styles;
        public String templateId;
        public String traceId;
        public Track track;

        public Item() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Track getTrack() {
            return this.track;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.templateId);
            parcel.writeList(this.items);
            parcel.writeString(this.image);
            parcel.writeList(this.fields);
            parcel.writeString(this.action);
            parcel.writeString(this.traceId);
            parcel.writeString(this.bizId);
            parcel.writeParcelable(this.styles, i11);
            parcel.writeString(this.originalImage);
            parcel.writeParcelable(this.controls, i11);
            parcel.writeParcelable(this.extInfo, i11);
            parcel.writeParcelable(this.track, i11);
        }

        public Item(Parcel parcel) {
            this.templateId = parcel.readString();
            this.items = parcel.readArrayList(Item.class.getClassLoader());
            this.image = parcel.readString();
            this.fields = parcel.readArrayList(TextBlock.class.getClassLoader());
            this.action = parcel.readString();
            this.traceId = parcel.readString();
            this.bizId = parcel.readString();
            this.styles = (Styles) parcel.readParcelable(Styles.class.getClassLoader());
            this.originalImage = parcel.readString();
            this.controls = (ControlBlock) parcel.readParcelable(ControlBlock.class.getClassLoader());
            this.extInfo = (ExtInfo) parcel.readParcelable(ExtInfo.class.getClassLoader());
            this.track = (Track) parcel.readParcelable(Track.class.getClassLoader());
        }
    }

    public static class TextBlock implements Parcelable {
        public static final String COUNTDOWN_TYPE = "countdown";
        public static final Parcelable.Creator<TextBlock> CREATOR = new Parcelable.Creator<TextBlock>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1.TextBlock.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextBlock createFromParcel(Parcel parcel) {
                return new TextBlock(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextBlock[] newArray(int i11) {
                return new TextBlock[i11];
            }
        };
        public static final String CURRENCY_TYPE = "currency";
        public static final String HEAD_TYPE = "headaction";
        public static final String IMAGE_TYPE = "image";
        public static final String MORE_TYPE = "viewmore";
        public static final String PROGRESSBAR_TYPE = "progressbar";
        public static final String TEXT_TYPE = "text";
        public ExtInfo extInfo;
        public Integer index;
        public Styles style;
        public String type;
        public String value;

        public TextBlock() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getText() {
            ExtInfo extInfo;
            AbstractC0272a.m854a(C15059d.m52605b().mo52606a(InterfaceC18886b.class));
            if (!"currency".equals(this.type) || (extInfo = this.extInfo) == null || extInfo.currency == null || TextUtils.isEmpty(this.value)) {
                return this.value;
            }
            String str = this.extInfo.currency;
            Double.valueOf(this.value).doubleValue();
            throw null;
        }

        public boolean isCountDownType() {
            return COUNTDOWN_TYPE.equals(this.type);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeValue(this.index);
            parcel.writeString(this.type);
            parcel.writeString(this.value);
            parcel.writeParcelable(this.style, i11);
            parcel.writeParcelable(this.extInfo, i11);
        }

        public TextBlock(Parcel parcel) {
            this.index = (Integer) parcel.readValue(Integer.class.getClassLoader());
            this.type = parcel.readString();
            this.value = parcel.readString();
            this.style = (Styles) parcel.readParcelable(Styles.class.getClassLoader());
            this.extInfo = (ExtInfo) parcel.readParcelable(ExtInfo.class.getClassLoader());
        }
    }

    public FloorV1() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.pojo.Area
    public String getBizId() {
        return this.bizId;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.pojo.Area
    public JSONObject getStyle() {
        return null;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.pojo.Area
    public String getTemplateId() {
        return this.templateId;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.pojo.Area
    public String getTraceId() {
        return this.traceId;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.pojo.Area
    public Track getTrack() {
        return this.track;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.pojo.Area
    public String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.type);
        parcel.writeString(this.templateId);
        parcel.writeString(this.bizId);
        parcel.writeString(this.traceId);
        parcel.writeParcelable(this.controls, i11);
        parcel.writeParcelable(this.styles, i11);
        parcel.writeList(this.fields);
        parcel.writeList(this.items);
        parcel.writeParcelable(this.track, i11);
        parcel.writeByte(this.fromCache ? (byte) 1 : (byte) 0);
    }

    public static class Styles implements Parcelable {
        public static final Parcelable.Creator<Styles> CREATOR = new Parcelable.Creator<Styles>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1.Styles.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Styles createFromParcel(Parcel parcel) {
                return new Styles(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Styles[] newArray(int i11) {
                return new Styles[i11];
            }
        };
        public String alpha;
        public String backgroundColor;
        public String backgroundImage;
        public String borderColor;
        public int borderRadius;
        public int borderWidth;
        public String bottomGap;
        public boolean card;
        public String cardBackgroundColor;
        public String color;
        public String columns;
        public String contentMode;
        public String cornerRadius;
        public String fontSize;
        public String fontWeight;
        public String foregroundColor;
        public String hRatio;
        public String height;
        public String imageAligment;
        public String indicatorColor;
        public String itemSpace;
        public String letterSpacing;
        public String lineThrough;
        public String marginSpace;
        public String marginSpaceBottom;
        public String marginSpaceLeft;
        public String marginSpaceRight;
        public String marginSpaceTop;
        public String maxWidth;
        public String rows;
        public String sectionBottomGap;
        public String sectionColor;
        public String selectedColor;
        public String textAlign;
        public String tintColor;
        public String titleImage;
        public String topGap;
        public String width;
        public String withShadow;

        public Styles() {
            this.borderRadius = -1;
            this.borderWidth = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.topGap);
            parcel.writeString(this.bottomGap);
            parcel.writeString(this.width);
            parcel.writeString(this.height);
            parcel.writeString(this.backgroundColor);
            parcel.writeString(this.cardBackgroundColor);
            parcel.writeString(this.foregroundColor);
            parcel.writeString(this.tintColor);
            parcel.writeString(this.backgroundImage);
            parcel.writeString(this.titleImage);
            parcel.writeString(this.alpha);
            parcel.writeString(this.hRatio);
            parcel.writeString(this.marginSpace);
            parcel.writeString(this.marginSpaceLeft);
            parcel.writeString(this.marginSpaceRight);
            parcel.writeString(this.marginSpaceTop);
            parcel.writeString(this.marginSpaceBottom);
            parcel.writeString(this.itemSpace);
            parcel.writeString(this.imageAligment);
            parcel.writeString(this.cornerRadius);
            parcel.writeString(this.columns);
            parcel.writeString(this.rows);
            parcel.writeString(this.contentMode);
            parcel.writeString(this.withShadow);
            parcel.writeString(this.color);
            parcel.writeString(this.fontSize);
            parcel.writeString(this.lineThrough);
            parcel.writeString(this.textAlign);
            parcel.writeString(this.fontWeight);
            parcel.writeString(this.letterSpacing);
            parcel.writeString(this.indicatorColor);
            parcel.writeString(this.selectedColor);
            parcel.writeString(this.sectionColor);
            parcel.writeString(this.sectionBottomGap);
            parcel.writeInt(this.borderRadius);
            parcel.writeInt(this.borderWidth);
            parcel.writeString(this.borderColor);
        }

        public Styles(Parcel parcel) {
            this.borderRadius = -1;
            this.borderWidth = -1;
            this.topGap = parcel.readString();
            this.bottomGap = parcel.readString();
            this.width = parcel.readString();
            this.height = parcel.readString();
            this.backgroundColor = parcel.readString();
            this.cardBackgroundColor = parcel.readString();
            this.foregroundColor = parcel.readString();
            this.tintColor = parcel.readString();
            this.backgroundImage = parcel.readString();
            this.titleImage = parcel.readString();
            this.alpha = parcel.readString();
            this.hRatio = parcel.readString();
            this.marginSpace = parcel.readString();
            this.marginSpaceLeft = parcel.readString();
            this.marginSpaceRight = parcel.readString();
            this.marginSpaceTop = parcel.readString();
            this.marginSpaceBottom = parcel.readString();
            this.itemSpace = parcel.readString();
            this.imageAligment = parcel.readString();
            this.cornerRadius = parcel.readString();
            this.columns = parcel.readString();
            this.rows = parcel.readString();
            this.contentMode = parcel.readString();
            this.withShadow = parcel.readString();
            this.color = parcel.readString();
            this.fontSize = parcel.readString();
            this.lineThrough = parcel.readString();
            this.textAlign = parcel.readString();
            this.fontWeight = parcel.readString();
            this.letterSpacing = parcel.readString();
            this.indicatorColor = parcel.readString();
            this.selectedColor = parcel.readString();
            this.sectionColor = parcel.readString();
            this.sectionBottomGap = parcel.readString();
            this.borderRadius = parcel.readInt();
            this.borderWidth = parcel.readInt();
            this.borderColor = parcel.readString();
        }
    }

    public FloorV1(Parcel parcel) {
        this.type = parcel.readString();
        this.templateId = parcel.readString();
        this.bizId = parcel.readString();
        this.traceId = parcel.readString();
        this.controls = (ControlBlock) parcel.readParcelable(ControlBlock.class.getClassLoader());
        this.styles = (Styles) parcel.readParcelable(Styles.class.getClassLoader());
        this.fields = parcel.readArrayList(TextBlock.class.getClassLoader());
        this.items = parcel.readArrayList(Item.class.getClassLoader());
        this.track = (Track) parcel.readParcelable(Track.class.getClassLoader());
        this.fromCache = parcel.readByte() != 0;
    }
}
