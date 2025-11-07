/*    */ package br.com.aditum.data.v2.model.init;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000>\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\004\n\002\030\002\n\000\n\002\020\013\n\002\b\033\n\002\020\b\n\002\b\002\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001BK\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\003\022\n\b\002\020\005\032\004\030\0010\003\022\n\b\002\020\006\032\004\030\0010\003\022\n\b\002\020\007\032\004\030\0010\b\022\b\b\002\020\t\032\0020\n¢\006\002\020\013J\013\020\036\032\004\030\0010\003HÆ\003J\013\020\037\032\004\030\0010\003HÆ\003J\013\020 \032\004\030\0010\003HÆ\003J\013\020!\032\004\030\0010\003HÆ\003J\013\020\"\032\004\030\0010\bHÆ\003J\t\020#\032\0020\nHÆ\003JO\020$\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0032\n\b\002\020\005\032\004\030\0010\0032\n\b\002\020\006\032\004\030\0010\0032\n\b\002\020\007\032\004\030\0010\b2\b\b\002\020\t\032\0020\nHÆ\001J\t\020%\032\0020&HÖ\001J\023\020'\032\0020\n2\b\020(\032\004\030\0010)HÖ\003J\t\020*\032\0020&HÖ\001J\t\020+\032\0020\003HÖ\001J\031\020,\032\0020-2\006\020.\032\0020/2\006\0200\032\0020&HÖ\001R\034\020\006\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\f\020\r\"\004\b\016\020\017R\034\020\004\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\020\020\r\"\004\b\021\020\017R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\022\020\r\"\004\b\023\020\017R\034\020\005\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\024\020\r\"\004\b\025\020\017R\034\020\007\032\004\030\0010\bX\016¢\006\016\n\000\032\004\b\026\020\027\"\004\b\030\020\031R\032\020\t\032\0020\nX\016¢\006\016\n\000\032\004\b\032\020\033\"\004\b\034\020\035¨\0061"}, d2 = {"Lbr/com/aditum/data/v2/model/init/InitRequest;", "Landroid/os/Parcelable;", "applicationToken", "", "applicationName", "applicationVersion", "activationCode", "pinpadMessages", "Lbr/com/aditum/data/v2/model/PinpadMessages;", "useOnlySdk", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/aditum/data/v2/model/PinpadMessages;Z)V", "getActivationCode", "()Ljava/lang/String;", "setActivationCode", "(Ljava/lang/String;)V", "getApplicationName", "setApplicationName", "getApplicationToken", "setApplicationToken", "getApplicationVersion", "setApplicationVersion", "getPinpadMessages", "()Lbr/com/aditum/data/v2/model/PinpadMessages;", "setPinpadMessages", "(Lbr/com/aditum/data/v2/model/PinpadMessages;)V", "getUseOnlySdk", "()Z", "setUseOnlySdk", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class InitRequest implements Parcelable {
/*    */   @Nullable
/*    */   private String applicationToken;
/*    */   @Nullable
/*    */   private String applicationName;
/*    */   @Nullable
/*    */   private String applicationVersion;
/*    */   @Nullable
/*    */   private String activationCode;
/*    */   @Nullable
/*    */   private PinpadMessages pinpadMessages;
/*    */   private boolean useOnlySdk;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<InitRequest> CREATOR = new Creator();
/*    */   
/* 23 */   public InitRequest(@Nullable String applicationToken, @Nullable String applicationName, @Nullable String applicationVersion, @Nullable String activationCode, @Nullable PinpadMessages pinpadMessages, boolean useOnlySdk) { this.applicationToken = applicationToken;
/* 24 */     this.applicationName = applicationName;
/* 25 */     this.applicationVersion = applicationVersion;
/* 26 */     this.activationCode = activationCode;
/* 27 */     this.pinpadMessages = pinpadMessages;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     this.useOnlySdk = useOnlySdk; } @Nullable public final String getApplicationToken() { return this.applicationToken; } public final void setApplicationToken(@Nullable String <set-?>) { this.applicationToken = <set-?>; } @Nullable public final String getApplicationName() { return this.applicationName; } public final void setApplicationName(@Nullable String <set-?>) { this.applicationName = <set-?>; } @Nullable public final String getApplicationVersion() { return this.applicationVersion; } public final boolean getUseOnlySdk() { return this.useOnlySdk; } public final void setApplicationVersion(@Nullable String <set-?>) { this.applicationVersion = <set-?>; } @Nullable public final String getActivationCode() { return this.activationCode; } public final void setActivationCode(@Nullable String <set-?>) { this.activationCode = <set-?>; } @Nullable public final PinpadMessages getPinpadMessages() { return this.pinpadMessages; } public final void setPinpadMessages(@Nullable PinpadMessages <set-?>) { this.pinpadMessages = <set-?>; } public final void setUseOnlySdk(boolean <set-?>) { this.useOnlySdk = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final String component1() {
/*    */     return this.applicationToken;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.applicationName;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component3() {
/*    */     return this.applicationVersion;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component4() {
/*    */     return this.activationCode;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final PinpadMessages component5() {
/*    */     return this.pinpadMessages;
/*    */   }
/*    */   
/*    */   public final boolean component6() {
/*    */     return this.useOnlySdk;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final InitRequest copy(@Nullable String applicationToken, @Nullable String applicationName, @Nullable String applicationVersion, @Nullable String activationCode, @Nullable PinpadMessages pinpadMessages, boolean useOnlySdk) {
/*    */     return new InitRequest(applicationToken, applicationName, applicationVersion, activationCode, pinpadMessages, useOnlySdk);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "InitRequest(applicationToken=" + this.applicationToken + ", applicationName=" + this.applicationName + ", applicationVersion=" + this.applicationVersion + ", activationCode=" + this.activationCode + ", pinpadMessages=" + this.pinpadMessages + ", useOnlySdk=" + this.useOnlySdk + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.applicationToken == null) ? 0 : this.applicationToken.hashCode();
/*    */     result = result * 31 + ((this.applicationName == null) ? 0 : this.applicationName.hashCode());
/*    */     result = result * 31 + ((this.applicationVersion == null) ? 0 : this.applicationVersion.hashCode());
/*    */     result = result * 31 + ((this.activationCode == null) ? 0 : this.activationCode.hashCode());
/*    */     result = result * 31 + ((this.pinpadMessages == null) ? 0 : this.pinpadMessages.hashCode());
/*    */     if (this.useOnlySdk);
/*    */     return result * 31 + 1;
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof InitRequest))
/*    */       return false; 
/*    */     InitRequest initRequest = (InitRequest)other;
/*    */     return !Intrinsics.areEqual(this.applicationToken, initRequest.applicationToken) ? false : (!Intrinsics.areEqual(this.applicationName, initRequest.applicationName) ? false : (!Intrinsics.areEqual(this.applicationVersion, initRequest.applicationVersion) ? false : (!Intrinsics.areEqual(this.activationCode, initRequest.activationCode) ? false : (!Intrinsics.areEqual(this.pinpadMessages, initRequest.pinpadMessages) ? false : (!(this.useOnlySdk != initRequest.useOnlySdk))))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.applicationToken);
/*    */     out.writeString(this.applicationName);
/*    */     out.writeString(this.applicationVersion);
/*    */     out.writeString(this.activationCode);
/*    */     PinpadMessages pinpadMessages = this.pinpadMessages;
/*    */     if (pinpadMessages == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       pinpadMessages.writeToParcel(out, flags);
/*    */     } 
/*    */     out.writeInt(this.useOnlySdk ? 1 : 0);
/*    */   }
/*    */   
/*    */   public InitRequest() {
/*    */     this(null, null, null, null, null, false, 63, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<InitRequest> {
/*    */     @NotNull
/*    */     public final InitRequest[] newArray(int size) {
/*    */       return new InitRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final InitRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new InitRequest(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (parcel.readInt() == 0) ? null : (PinpadMessages)PinpadMessages.CREATOR.createFromParcel(parcel), (parcel.readInt() != 0));
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/init/InitRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */