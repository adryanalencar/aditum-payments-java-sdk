/*    */ package br.com.aditum.data.v2.model.transactions;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import android.os.Parcelable;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\f\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B\035\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\003¢\006\002\020\005J\013\020\f\032\004\030\0010\003HÆ\003J\013\020\r\032\004\030\0010\003HÆ\003J!\020\016\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\003HÆ\001J\t\020\017\032\0020\020HÖ\001J\023\020\021\032\0020\0222\b\020\023\032\004\030\0010\024HÖ\003J\t\020\025\032\0020\020HÖ\001J\t\020\026\032\0020\003HÖ\001J\031\020\027\032\0020\0302\006\020\031\032\0020\0322\006\020\033\032\0020\020HÖ\001R\034\020\004\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\006\020\007\"\004\b\b\020\tR\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\n\020\007\"\004\b\013\020\t¨\006\034"}, d2 = {"Lbr/com/aditum/data/v2/model/transactions/ChargeRequest;", "Landroid/os/Parcelable;", "nsu", "", "merchantChargeId", "(Ljava/lang/String;Ljava/lang/String;)V", "getMerchantChargeId", "()Ljava/lang/String;", "setMerchantChargeId", "(Ljava/lang/String;)V", "getNsu", "setNsu", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class ChargeRequest implements Parcelable {
/*    */   @Nullable
/*    */   private String nsu;
/*    */   @Nullable
/*    */   private String merchantChargeId;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<ChargeRequest> CREATOR = new Creator();
/*    */   
/* 19 */   public ChargeRequest(@Nullable String nsu, @Nullable String merchantChargeId) { this.nsu = nsu;
/* 20 */     this.merchantChargeId = merchantChargeId; } @Nullable public final String getNsu() { return this.nsu; } @Nullable public final String getMerchantChargeId() { return this.merchantChargeId; } public final void setNsu(@Nullable String <set-?>) { this.nsu = <set-?>; } public final void setMerchantChargeId(@Nullable String <set-?>) { this.merchantChargeId = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final String component1() {
/*    */     return this.nsu;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.merchantChargeId;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ChargeRequest copy(@Nullable String nsu, @Nullable String merchantChargeId) {
/*    */     return new ChargeRequest(nsu, merchantChargeId);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "ChargeRequest(nsu=" + this.nsu + ", merchantChargeId=" + this.merchantChargeId + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.nsu == null) ? 0 : this.nsu.hashCode();
/*    */     return result * 31 + ((this.merchantChargeId == null) ? 0 : this.merchantChargeId.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof ChargeRequest))
/*    */       return false; 
/*    */     ChargeRequest chargeRequest = (ChargeRequest)other;
/*    */     return !Intrinsics.areEqual(this.nsu, chargeRequest.nsu) ? false : (!!Intrinsics.areEqual(this.merchantChargeId, chargeRequest.merchantChargeId));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.nsu);
/*    */     out.writeString(this.merchantChargeId);
/*    */   }
/*    */   
/*    */   public ChargeRequest() {
/*    */     this(null, null, 3, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<ChargeRequest> {
/*    */     @NotNull
/*    */     public final ChargeRequest[] newArray(int size) {
/*    */       return new ChargeRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final ChargeRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new ChargeRequest(parcel.readString(), parcel.readString());
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/transactions/ChargeRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */