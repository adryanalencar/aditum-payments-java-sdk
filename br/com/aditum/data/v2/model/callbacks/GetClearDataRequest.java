/*    */ package br.com.aditum.data.v2.model.callbacks;
/*    */ 
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000<\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\013\n\000\n\002\020\b\n\002\b&\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001BW\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\005\022\n\b\002\020\006\032\004\030\0010\005\022\b\b\002\020\007\032\0020\b\022\n\b\002\020\t\032\004\030\0010\n\022\n\b\002\020\013\032\004\030\0010\n\022\n\b\002\020\f\032\004\030\0010\n¢\006\002\020\rJ\013\020%\032\004\030\0010\003HÆ\003J\013\020&\032\004\030\0010\005HÆ\003J\013\020'\032\004\030\0010\005HÆ\003J\t\020(\032\0020\bHÆ\003J\020\020)\032\004\030\0010\nHÆ\003¢\006\002\020\027J\020\020*\032\004\030\0010\nHÆ\003¢\006\002\020\027J\020\020+\032\004\030\0010\nHÆ\003¢\006\002\020\027J`\020,\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0052\n\b\002\020\006\032\004\030\0010\0052\b\b\002\020\007\032\0020\b2\n\b\002\020\t\032\004\030\0010\n2\n\b\002\020\013\032\004\030\0010\n2\n\b\002\020\f\032\004\030\0010\nHÆ\001¢\006\002\020-J\t\020.\032\0020\nHÖ\001J\023\020/\032\0020\b2\b\0200\032\004\030\00101HÖ\003J\t\0202\032\0020\nHÖ\001J\t\0203\032\0020\005HÖ\001J\031\0204\032\002052\006\0206\032\002072\006\0208\032\0020\nHÖ\001R\032\020\007\032\0020\bX\016¢\006\016\n\000\032\004\b\016\020\017\"\004\b\020\020\021R\034\020\004\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\022\020\023\"\004\b\024\020\025R\036\020\013\032\004\030\0010\nX\016¢\006\020\n\002\020\032\032\004\b\026\020\027\"\004\b\030\020\031R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\033\020\034\"\004\b\035\020\036R\036\020\t\032\004\030\0010\nX\016¢\006\020\n\002\020\032\032\004\b\037\020\027\"\004\b \020\031R\036\020\f\032\004\030\0010\nX\016¢\006\020\n\002\020\032\032\004\b!\020\027\"\004\b\"\020\031R\034\020\006\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b#\020\023\"\004\b$\020\025¨\0069"}, d2 = {"Lbr/com/aditum/data/v2/model/callbacks/GetClearDataRequest;", "Landroid/os/Parcelable;", "messageIndex", "Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;", "description", "", "title", "alphaNumeric", "", "minSize", "", "maxSize", "timeout", "(Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAlphaNumeric", "()Z", "setAlphaNumeric", "(Z)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getMaxSize", "()Ljava/lang/Integer;", "setMaxSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMessageIndex", "()Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;", "setMessageIndex", "(Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;)V", "getMinSize", "setMinSize", "getTimeout", "setTimeout", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lbr/com/aditum/data/v2/enums/GetClearDataMessageIndex;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lbr/com/aditum/data/v2/model/callbacks/GetClearDataRequest;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class GetClearDataRequest implements Parcelable {
/*    */   @Nullable
/*    */   private GetClearDataMessageIndex messageIndex;
/*    */   @Nullable
/*    */   private String description;
/*    */   @Nullable
/*    */   private String title;
/*    */   private boolean alphaNumeric;
/*    */   @Nullable
/*    */   private Integer minSize;
/*    */   @Nullable
/*    */   private Integer maxSize;
/*    */   @Nullable
/*    */   private Integer timeout;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<GetClearDataRequest> CREATOR = new Creator();
/*    */   
/* 23 */   public GetClearDataRequest(@Nullable GetClearDataMessageIndex messageIndex, @Nullable String description, @Nullable String title, boolean alphaNumeric, @Nullable Integer minSize, @Nullable Integer maxSize, @Nullable Integer timeout) { this.messageIndex = messageIndex;
/* 24 */     this.description = description;
/* 25 */     this.title = title;
/* 26 */     this.alphaNumeric = alphaNumeric;
/* 27 */     this.minSize = minSize;
/* 28 */     this.maxSize = maxSize;
/* 29 */     this.timeout = timeout; } @Nullable public final GetClearDataMessageIndex getMessageIndex() { return this.messageIndex; } public final void setMessageIndex(@Nullable GetClearDataMessageIndex <set-?>) { this.messageIndex = <set-?>; } @Nullable public final String getDescription() { return this.description; } public final void setDescription(@Nullable String <set-?>) { this.description = <set-?>; } @Nullable public final String getTitle() { return this.title; } public final void setTitle(@Nullable String <set-?>) { this.title = <set-?>; } @Nullable public final Integer getTimeout() { return this.timeout; } public final boolean getAlphaNumeric() { return this.alphaNumeric; } public final void setAlphaNumeric(boolean <set-?>) { this.alphaNumeric = <set-?>; } @Nullable public final Integer getMinSize() { return this.minSize; } public final void setMinSize(@Nullable Integer <set-?>) { this.minSize = <set-?>; } @Nullable public final Integer getMaxSize() { return this.maxSize; } public final void setMaxSize(@Nullable Integer <set-?>) { this.maxSize = <set-?>; } public final void setTimeout(@Nullable Integer <set-?>) { this.timeout = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final GetClearDataMessageIndex component1() {
/*    */     return this.messageIndex;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.description;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component3() {
/*    */     return this.title;
/*    */   }
/*    */   
/*    */   public final boolean component4() {
/*    */     return this.alphaNumeric;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final Integer component5() {
/*    */     return this.minSize;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final Integer component6() {
/*    */     return this.maxSize;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final Integer component7() {
/*    */     return this.timeout;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final GetClearDataRequest copy(@Nullable GetClearDataMessageIndex messageIndex, @Nullable String description, @Nullable String title, boolean alphaNumeric, @Nullable Integer minSize, @Nullable Integer maxSize, @Nullable Integer timeout) {
/*    */     return new GetClearDataRequest(messageIndex, description, title, alphaNumeric, minSize, maxSize, timeout);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "GetClearDataRequest(messageIndex=" + this.messageIndex + ", description=" + this.description + ", title=" + this.title + ", alphaNumeric=" + this.alphaNumeric + ", minSize=" + this.minSize + ", maxSize=" + this.maxSize + ", timeout=" + this.timeout + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.messageIndex == null) ? 0 : this.messageIndex.hashCode();
/*    */     result = result * 31 + ((this.description == null) ? 0 : this.description.hashCode());
/*    */     result = result * 31 + ((this.title == null) ? 0 : this.title.hashCode());
/*    */     if (this.alphaNumeric);
/*    */     result = result * 31 + 1;
/*    */     result = result * 31 + ((this.minSize == null) ? 0 : this.minSize.hashCode());
/*    */     result = result * 31 + ((this.maxSize == null) ? 0 : this.maxSize.hashCode());
/*    */     return result * 31 + ((this.timeout == null) ? 0 : this.timeout.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof GetClearDataRequest))
/*    */       return false; 
/*    */     GetClearDataRequest getClearDataRequest = (GetClearDataRequest)other;
/*    */     return (this.messageIndex != getClearDataRequest.messageIndex) ? false : (!Intrinsics.areEqual(this.description, getClearDataRequest.description) ? false : (!Intrinsics.areEqual(this.title, getClearDataRequest.title) ? false : ((this.alphaNumeric != getClearDataRequest.alphaNumeric) ? false : (!Intrinsics.areEqual(this.minSize, getClearDataRequest.minSize) ? false : (!Intrinsics.areEqual(this.maxSize, getClearDataRequest.maxSize) ? false : (!!Intrinsics.areEqual(this.timeout, getClearDataRequest.timeout)))))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     GetClearDataMessageIndex getClearDataMessageIndex = this.messageIndex;
/*    */     if (getClearDataMessageIndex == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       getClearDataMessageIndex.writeToParcel(out, flags);
/*    */     } 
/*    */     out.writeString(this.description);
/*    */     out.writeString(this.title);
/*    */     out.writeInt(this.alphaNumeric ? 1 : 0);
/*    */     Integer integer = this.minSize;
/*    */     if (integer == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(integer.intValue());
/*    */     } 
/*    */     integer = this.maxSize;
/*    */     if (integer == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(integer.intValue());
/*    */     } 
/*    */     integer = this.timeout;
/*    */     if (integer == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(integer.intValue());
/*    */     } 
/*    */   }
/*    */   
/*    */   public GetClearDataRequest() {
/*    */     this(null, null, null, false, null, null, null, 127, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<GetClearDataRequest> {
/*    */     @NotNull
/*    */     public final GetClearDataRequest[] newArray(int size) {
/*    */       return new GetClearDataRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final GetClearDataRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new GetClearDataRequest((parcel.readInt() == 0) ? null : (GetClearDataMessageIndex)GetClearDataMessageIndex.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), (parcel.readInt() != 0), (parcel.readInt() == 0) ? null : Integer.valueOf(parcel.readInt()), (parcel.readInt() == 0) ? null : Integer.valueOf(parcel.readInt()), (parcel.readInt() == 0) ? null : Integer.valueOf(parcel.readInt()));
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/callbacks/GetClearDataRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */