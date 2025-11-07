/*    */ package br.com.aditum.data.v2.model;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\020\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B#\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\003\022\b\b\002\020\005\032\0020\003¢\006\002\020\006J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\003HÆ\003J'\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\003HÆ\001J\t\020\023\032\0020\024HÖ\001J\023\020\025\032\0020\0262\b\020\027\032\004\030\0010\030HÖ\003J\t\020\031\032\0020\024HÖ\001J\t\020\032\032\0020\003HÖ\001J\031\020\033\032\0020\0342\006\020\035\032\0020\0362\006\020\037\032\0020\024HÖ\001R\032\020\005\032\0020\003X\016¢\006\016\n\000\032\004\b\007\020\b\"\004\b\t\020\nR\032\020\002\032\0020\003X\016¢\006\016\n\000\032\004\b\013\020\b\"\004\b\f\020\nR\032\020\004\032\0020\003X\016¢\006\016\n\000\032\004\b\r\020\b\"\004\b\016\020\n¨\006 "}, d2 = {"Lbr/com/aditum/data/v2/model/Customization;", "Landroid/os/Parcelable;", "primaryColor", "", "secondaryColor", "hostName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHostName", "()Ljava/lang/String;", "setHostName", "(Ljava/lang/String;)V", "getPrimaryColor", "setPrimaryColor", "getSecondaryColor", "setSecondaryColor", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class Customization implements Parcelable {
/*    */   @NotNull
/*    */   private String primaryColor;
/*    */   @NotNull
/*    */   private String secondaryColor;
/*    */   @NotNull
/*    */   private String hostName;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<Customization> CREATOR = new Creator();
/*    */   
/* 18 */   public Customization(@NotNull String primaryColor, @NotNull String secondaryColor, @NotNull String hostName) { this.primaryColor = primaryColor;
/* 19 */     this.secondaryColor = secondaryColor;
/* 20 */     this.hostName = hostName; } @NotNull public final String getPrimaryColor() { return this.primaryColor; } public final void setPrimaryColor(@NotNull String <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.primaryColor = <set-?>; } @NotNull public final String getHostName() { return this.hostName; } @NotNull public final String getSecondaryColor() { return this.secondaryColor; } public final void setSecondaryColor(@NotNull String <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.secondaryColor = <set-?>; } public final void setHostName(@NotNull String <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.hostName = <set-?>; }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public final String component1() {
/*    */     return this.primaryColor;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component2() {
/*    */     return this.secondaryColor;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component3() {
/*    */     return this.hostName;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final Customization copy(@NotNull String primaryColor, @NotNull String secondaryColor, @NotNull String hostName) {
/*    */     Intrinsics.checkNotNullParameter(primaryColor, "primaryColor");
/*    */     Intrinsics.checkNotNullParameter(secondaryColor, "secondaryColor");
/*    */     Intrinsics.checkNotNullParameter(hostName, "hostName");
/*    */     return new Customization(primaryColor, secondaryColor, hostName);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "Customization(primaryColor=" + this.primaryColor + ", secondaryColor=" + this.secondaryColor + ", hostName=" + this.hostName + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = this.primaryColor.hashCode();
/*    */     result = result * 31 + this.secondaryColor.hashCode();
/*    */     return result * 31 + this.hostName.hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof Customization))
/*    */       return false; 
/*    */     Customization customization = (Customization)other;
/*    */     return !Intrinsics.areEqual(this.primaryColor, customization.primaryColor) ? false : (!Intrinsics.areEqual(this.secondaryColor, customization.secondaryColor) ? false : (!!Intrinsics.areEqual(this.hostName, customization.hostName)));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.primaryColor);
/*    */     out.writeString(this.secondaryColor);
/*    */     out.writeString(this.hostName);
/*    */   }
/*    */   
/*    */   public Customization() {
/*    */     this(null, null, null, 7, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<Customization> {
/*    */     @NotNull
/*    */     public final Customization[] newArray(int size) {
/*    */       return new Customization[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final Customization createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new Customization(parcel.readString(), parcel.readString(), parcel.readString());
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/Customization.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */