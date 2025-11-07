/*    */ package br.com.aditum.data.v2.model;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\0008\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\006\n\002\020\013\n\002\b\034\n\002\020\b\n\002\b\002\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001BW\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\003\022\n\b\002\020\005\032\004\030\0010\003\022\n\b\002\020\006\032\004\030\0010\003\022\n\b\002\020\007\032\004\030\0010\003\022\n\b\002\020\b\032\004\030\0010\003\022\b\b\002\020\t\032\0020\n¢\006\002\020\013J\013\020\036\032\004\030\0010\003HÆ\003J\013\020\037\032\004\030\0010\003HÆ\003J\013\020 \032\004\030\0010\003HÆ\003J\013\020!\032\004\030\0010\003HÆ\003J\013\020\"\032\004\030\0010\003HÆ\003J\013\020#\032\004\030\0010\003HÆ\003J\t\020$\032\0020\nHÆ\003J[\020%\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0032\n\b\002\020\005\032\004\030\0010\0032\n\b\002\020\006\032\004\030\0010\0032\n\b\002\020\007\032\004\030\0010\0032\n\b\002\020\b\032\004\030\0010\0032\b\b\002\020\t\032\0020\nHÆ\001J\t\020&\032\0020'HÖ\001J\023\020(\032\0020\n2\b\020)\032\004\030\0010*HÖ\003J\t\020+\032\0020'HÖ\001J\t\020,\032\0020\003HÖ\001J\031\020-\032\0020.2\006\020/\032\002002\006\0201\032\0020'HÖ\001R\032\020\t\032\0020\nX\016¢\006\016\n\000\032\004\b\f\020\r\"\004\b\016\020\017R\034\020\007\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\020\020\021\"\004\b\022\020\023R\034\020\b\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\024\020\021\"\004\b\025\020\023R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\026\020\021\"\004\b\027\020\023R\034\020\004\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\030\020\021\"\004\b\031\020\023R\034\020\006\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\032\020\021\"\004\b\033\020\023R\034\020\005\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\034\020\021\"\004\b\035\020\023¨\0062"}, d2 = {"Lbr/com/aditum/data/v2/model/TerminalInfo;", "Landroid/os/Parcelable;", "model", "", "osVersion", "specVersion", "serialNumber", "manufacturerName", "manufacturerVersion", "contactlessSupported", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getContactlessSupported", "()Z", "setContactlessSupported", "(Z)V", "getManufacturerName", "()Ljava/lang/String;", "setManufacturerName", "(Ljava/lang/String;)V", "getManufacturerVersion", "setManufacturerVersion", "getModel", "setModel", "getOsVersion", "setOsVersion", "getSerialNumber", "setSerialNumber", "getSpecVersion", "setSpecVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class TerminalInfo implements Parcelable {
/*    */   @Nullable
/*    */   private String model;
/*    */   @Nullable
/*    */   private String osVersion;
/*    */   @Nullable
/*    */   private String specVersion;
/*    */   @Nullable
/*    */   private String serialNumber;
/*    */   @Nullable
/*    */   private String manufacturerName;
/*    */   @Nullable
/*    */   private String manufacturerVersion;
/*    */   private boolean contactlessSupported;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<TerminalInfo> CREATOR = new Creator();
/*    */   
/* 22 */   public TerminalInfo(@Nullable String model, @Nullable String osVersion, @Nullable String specVersion, @Nullable String serialNumber, @Nullable String manufacturerName, @Nullable String manufacturerVersion, boolean contactlessSupported) { this.model = model;
/* 23 */     this.osVersion = osVersion;
/* 24 */     this.specVersion = specVersion;
/* 25 */     this.serialNumber = serialNumber;
/* 26 */     this.manufacturerName = manufacturerName;
/* 27 */     this.manufacturerVersion = manufacturerVersion;
/* 28 */     this.contactlessSupported = contactlessSupported; } @Nullable public final String getModel() { return this.model; } public final void setModel(@Nullable String <set-?>) { this.model = <set-?>; } @Nullable public final String getOsVersion() { return this.osVersion; } public final void setOsVersion(@Nullable String <set-?>) { this.osVersion = <set-?>; } @Nullable public final String getSpecVersion() { return this.specVersion; } public final void setSpecVersion(@Nullable String <set-?>) { this.specVersion = <set-?>; } public final boolean getContactlessSupported() { return this.contactlessSupported; } @Nullable public final String getSerialNumber() { return this.serialNumber; } public final void setSerialNumber(@Nullable String <set-?>) { this.serialNumber = <set-?>; } @Nullable public final String getManufacturerName() { return this.manufacturerName; } public final void setManufacturerName(@Nullable String <set-?>) { this.manufacturerName = <set-?>; } @Nullable public final String getManufacturerVersion() { return this.manufacturerVersion; } public final void setManufacturerVersion(@Nullable String <set-?>) { this.manufacturerVersion = <set-?>; } public final void setContactlessSupported(boolean <set-?>) { this.contactlessSupported = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final String component1() {
/*    */     return this.model;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.osVersion;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component3() {
/*    */     return this.specVersion;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component4() {
/*    */     return this.serialNumber;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component5() {
/*    */     return this.manufacturerName;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component6() {
/*    */     return this.manufacturerVersion;
/*    */   }
/*    */   
/*    */   public final boolean component7() {
/*    */     return this.contactlessSupported;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final TerminalInfo copy(@Nullable String model, @Nullable String osVersion, @Nullable String specVersion, @Nullable String serialNumber, @Nullable String manufacturerName, @Nullable String manufacturerVersion, boolean contactlessSupported) {
/*    */     return new TerminalInfo(model, osVersion, specVersion, serialNumber, manufacturerName, manufacturerVersion, contactlessSupported);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "TerminalInfo(model=" + this.model + ", osVersion=" + this.osVersion + ", specVersion=" + this.specVersion + ", serialNumber=" + this.serialNumber + ", manufacturerName=" + this.manufacturerName + ", manufacturerVersion=" + this.manufacturerVersion + ", contactlessSupported=" + this.contactlessSupported + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.model == null) ? 0 : this.model.hashCode();
/*    */     result = result * 31 + ((this.osVersion == null) ? 0 : this.osVersion.hashCode());
/*    */     result = result * 31 + ((this.specVersion == null) ? 0 : this.specVersion.hashCode());
/*    */     result = result * 31 + ((this.serialNumber == null) ? 0 : this.serialNumber.hashCode());
/*    */     result = result * 31 + ((this.manufacturerName == null) ? 0 : this.manufacturerName.hashCode());
/*    */     result = result * 31 + ((this.manufacturerVersion == null) ? 0 : this.manufacturerVersion.hashCode());
/*    */     if (this.contactlessSupported);
/*    */     return result * 31 + 1;
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof TerminalInfo))
/*    */       return false; 
/*    */     TerminalInfo terminalInfo = (TerminalInfo)other;
/*    */     return !Intrinsics.areEqual(this.model, terminalInfo.model) ? false : (!Intrinsics.areEqual(this.osVersion, terminalInfo.osVersion) ? false : (!Intrinsics.areEqual(this.specVersion, terminalInfo.specVersion) ? false : (!Intrinsics.areEqual(this.serialNumber, terminalInfo.serialNumber) ? false : (!Intrinsics.areEqual(this.manufacturerName, terminalInfo.manufacturerName) ? false : (!Intrinsics.areEqual(this.manufacturerVersion, terminalInfo.manufacturerVersion) ? false : (!(this.contactlessSupported != terminalInfo.contactlessSupported)))))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.model);
/*    */     out.writeString(this.osVersion);
/*    */     out.writeString(this.specVersion);
/*    */     out.writeString(this.serialNumber);
/*    */     out.writeString(this.manufacturerName);
/*    */     out.writeString(this.manufacturerVersion);
/*    */     out.writeInt(this.contactlessSupported ? 1 : 0);
/*    */   }
/*    */   
/*    */   public TerminalInfo() {
/*    */     this(null, null, null, null, null, null, false, 127, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<TerminalInfo> {
/*    */     @NotNull
/*    */     public final TerminalInfo[] newArray(int size) {
/*    */       return new TerminalInfo[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final TerminalInfo createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new TerminalInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (parcel.readInt() != 0));
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/TerminalInfo.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */