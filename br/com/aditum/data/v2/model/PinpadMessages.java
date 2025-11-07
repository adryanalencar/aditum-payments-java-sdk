/*    */ package br.com.aditum.data.v2.model;
/*    */ 
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\030\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001BA\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\003\022\n\b\002\020\005\032\004\030\0010\003\022\n\b\002\020\006\032\004\030\0010\003\022\n\b\002\020\007\032\004\030\0010\003¢\006\002\020\bJ\013\020\025\032\004\030\0010\003HÆ\003J\013\020\026\032\004\030\0010\003HÆ\003J\013\020\027\032\004\030\0010\003HÆ\003J\013\020\030\032\004\030\0010\003HÆ\003J\013\020\031\032\004\030\0010\003HÆ\003JE\020\032\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0032\n\b\002\020\005\032\004\030\0010\0032\n\b\002\020\006\032\004\030\0010\0032\n\b\002\020\007\032\004\030\0010\003HÆ\001J\t\020\033\032\0020\034HÖ\001J\023\020\035\032\0020\0362\b\020\037\032\004\030\0010 HÖ\003J\t\020!\032\0020\034HÖ\001J\t\020\"\032\0020\003HÖ\001J\031\020#\032\0020$2\006\020%\032\0020&2\006\020'\032\0020\034HÖ\001R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\t\020\n\"\004\b\013\020\fR\034\020\004\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\r\020\n\"\004\b\016\020\fR\034\020\005\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\017\020\n\"\004\b\020\020\fR\034\020\006\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\021\020\n\"\004\b\022\020\fR\034\020\007\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\023\020\n\"\004\b\024\020\f¨\006("}, d2 = {"Lbr/com/aditum/data/v2/model/PinpadMessages;", "Landroid/os/Parcelable;", "approvedMessage", "", "declinedMessage", "initializationMessage", "mainMessage", "processingMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApprovedMessage", "()Ljava/lang/String;", "setApprovedMessage", "(Ljava/lang/String;)V", "getDeclinedMessage", "setDeclinedMessage", "getInitializationMessage", "setInitializationMessage", "getMainMessage", "setMainMessage", "getProcessingMessage", "setProcessingMessage", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class PinpadMessages implements Parcelable {
/*    */   @Nullable
/*    */   private String approvedMessage;
/*    */   @Nullable
/*    */   private String declinedMessage;
/*    */   @Nullable
/*    */   private String initializationMessage;
/*    */   @Nullable
/*    */   private String mainMessage;
/*    */   @Nullable
/*    */   private String processingMessage;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<PinpadMessages> CREATOR = new Creator();
/*    */   
/* 20 */   public PinpadMessages(@Nullable String approvedMessage, @Nullable String declinedMessage, @Nullable String initializationMessage, @Nullable String mainMessage, @Nullable String processingMessage) { this.approvedMessage = approvedMessage;
/* 21 */     this.declinedMessage = declinedMessage;
/* 22 */     this.initializationMessage = initializationMessage;
/* 23 */     this.mainMessage = mainMessage;
/* 24 */     this.processingMessage = processingMessage; } @Nullable public final String getApprovedMessage() { return this.approvedMessage; } public final void setApprovedMessage(@Nullable String <set-?>) { this.approvedMessage = <set-?>; } @Nullable public final String getDeclinedMessage() { return this.declinedMessage; } public final void setDeclinedMessage(@Nullable String <set-?>) { this.declinedMessage = <set-?>; } @Nullable public final String getProcessingMessage() { return this.processingMessage; } @Nullable public final String getInitializationMessage() { return this.initializationMessage; } public final void setInitializationMessage(@Nullable String <set-?>) { this.initializationMessage = <set-?>; } @Nullable public final String getMainMessage() { return this.mainMessage; } public final void setMainMessage(@Nullable String <set-?>) { this.mainMessage = <set-?>; } public final void setProcessingMessage(@Nullable String <set-?>) { this.processingMessage = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final String component1() {
/*    */     return this.approvedMessage;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.declinedMessage;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component3() {
/*    */     return this.initializationMessage;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component4() {
/*    */     return this.mainMessage;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component5() {
/*    */     return this.processingMessage;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final PinpadMessages copy(@Nullable String approvedMessage, @Nullable String declinedMessage, @Nullable String initializationMessage, @Nullable String mainMessage, @Nullable String processingMessage) {
/*    */     return new PinpadMessages(approvedMessage, declinedMessage, initializationMessage, mainMessage, processingMessage);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "PinpadMessages(approvedMessage=" + this.approvedMessage + ", declinedMessage=" + this.declinedMessage + ", initializationMessage=" + this.initializationMessage + ", mainMessage=" + this.mainMessage + ", processingMessage=" + this.processingMessage + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.approvedMessage == null) ? 0 : this.approvedMessage.hashCode();
/*    */     result = result * 31 + ((this.declinedMessage == null) ? 0 : this.declinedMessage.hashCode());
/*    */     result = result * 31 + ((this.initializationMessage == null) ? 0 : this.initializationMessage.hashCode());
/*    */     result = result * 31 + ((this.mainMessage == null) ? 0 : this.mainMessage.hashCode());
/*    */     return result * 31 + ((this.processingMessage == null) ? 0 : this.processingMessage.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof PinpadMessages))
/*    */       return false; 
/*    */     PinpadMessages pinpadMessages = (PinpadMessages)other;
/*    */     return !Intrinsics.areEqual(this.approvedMessage, pinpadMessages.approvedMessage) ? false : (!Intrinsics.areEqual(this.declinedMessage, pinpadMessages.declinedMessage) ? false : (!Intrinsics.areEqual(this.initializationMessage, pinpadMessages.initializationMessage) ? false : (!Intrinsics.areEqual(this.mainMessage, pinpadMessages.mainMessage) ? false : (!!Intrinsics.areEqual(this.processingMessage, pinpadMessages.processingMessage)))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.approvedMessage);
/*    */     out.writeString(this.declinedMessage);
/*    */     out.writeString(this.initializationMessage);
/*    */     out.writeString(this.mainMessage);
/*    */     out.writeString(this.processingMessage);
/*    */   }
/*    */   
/*    */   public PinpadMessages() {
/*    */     this(null, null, null, null, null, 31, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<PinpadMessages> {
/*    */     @NotNull
/*    */     public final PinpadMessages[] newArray(int size) {
/*    */       return new PinpadMessages[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final PinpadMessages createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new PinpadMessages(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/PinpadMessages.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */