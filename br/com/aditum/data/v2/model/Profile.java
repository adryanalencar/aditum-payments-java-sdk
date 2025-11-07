/*    */ package br.com.aditum.data.v2.model;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import android.os.Parcelable;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\007\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\002\n\002\020\016\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B\r\022\006\020\002\032\0020\003¢\006\002\020\004J\t\020\b\032\0020\003HÆ\003J\023\020\t\032\0020\0002\b\b\002\020\002\032\0020\003HÆ\001J\t\020\n\032\0020\013HÖ\001J\023\020\f\032\0020\r2\b\020\016\032\004\030\0010\017HÖ\003J\t\020\020\032\0020\013HÖ\001J\t\020\021\032\0020\022HÖ\001J\031\020\023\032\0020\0242\006\020\025\032\0020\0262\006\020\027\032\0020\013HÖ\001R\032\020\002\032\0020\003X\016¢\006\016\n\000\032\004\b\005\020\006\"\004\b\007\020\004¨\006\030"}, d2 = {"Lbr/com/aditum/data/v2/model/Profile;", "Landroid/os/Parcelable;", "customization", "Lbr/com/aditum/data/v2/model/Customization;", "(Lbr/com/aditum/data/v2/model/Customization;)V", "getCustomization", "()Lbr/com/aditum/data/v2/model/Customization;", "setCustomization", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class Profile implements Parcelable {
/*    */   @NotNull
/*    */   private Customization customization;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<Profile> CREATOR = new Creator();
/*    */   
/* 16 */   public Profile(@NotNull Customization customization) { this.customization = customization; } @NotNull public final Customization getCustomization() { return this.customization; } public final void setCustomization(@NotNull Customization <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.customization = <set-?>; }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public final Customization component1() {
/*    */     return this.customization;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final Profile copy(@NotNull Customization customization) {
/*    */     Intrinsics.checkNotNullParameter(customization, "customization");
/*    */     return new Profile(customization);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "Profile(customization=" + this.customization + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     return this.customization.hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof Profile))
/*    */       return false; 
/*    */     Profile profile = (Profile)other;
/*    */     return !!Intrinsics.areEqual(this.customization, profile.customization);
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     this.customization.writeToParcel(out, flags);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<Profile> {
/*    */     @NotNull
/*    */     public final Profile[] newArray(int size) {
/*    */       return new Profile[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final Profile createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new Profile((Customization)Customization.CREATOR.createFromParcel(parcel));
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/Profile.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */