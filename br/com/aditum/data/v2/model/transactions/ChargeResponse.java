/*    */ package br.com.aditum.data.v2.model.transactions;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import android.os.Parcelable;
/*    */ import br.com.aditum.data.v2.model.Charge;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\007\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\002\n\002\020\016\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B\021\022\n\b\002\020\002\032\004\030\0010\003¢\006\002\020\004J\013\020\b\032\004\030\0010\003HÆ\003J\025\020\t\032\0020\0002\n\b\002\020\002\032\004\030\0010\003HÆ\001J\t\020\n\032\0020\013HÖ\001J\023\020\f\032\0020\r2\b\020\016\032\004\030\0010\017HÖ\003J\t\020\020\032\0020\013HÖ\001J\t\020\021\032\0020\022HÖ\001J\031\020\023\032\0020\0242\006\020\025\032\0020\0262\006\020\027\032\0020\013HÖ\001R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\005\020\006\"\004\b\007\020\004¨\006\030"}, d2 = {"Lbr/com/aditum/data/v2/model/transactions/ChargeResponse;", "Landroid/os/Parcelable;", "charge", "Lbr/com/aditum/data/v2/model/Charge;", "(Lbr/com/aditum/data/v2/model/Charge;)V", "getCharge", "()Lbr/com/aditum/data/v2/model/Charge;", "setCharge", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class ChargeResponse implements Parcelable {
/*    */   @Nullable
/*    */   private Charge charge;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<ChargeResponse> CREATOR = new Creator();
/*    */   
/* 18 */   public ChargeResponse(@Nullable Charge charge) { this.charge = charge; } @Nullable public final Charge getCharge() { return this.charge; } public final void setCharge(@Nullable Charge <set-?>) { this.charge = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final Charge component1() {
/*    */     return this.charge;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ChargeResponse copy(@Nullable Charge charge) {
/*    */     return new ChargeResponse(charge);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "ChargeResponse(charge=" + this.charge + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     return (this.charge == null) ? 0 : this.charge.hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof ChargeResponse))
/*    */       return false; 
/*    */     ChargeResponse chargeResponse = (ChargeResponse)other;
/*    */     return !!Intrinsics.areEqual(this.charge, chargeResponse.charge);
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     Charge charge = this.charge;
/*    */     if (charge == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       charge.writeToParcel(out, flags);
/*    */     } 
/*    */   }
/*    */   
/*    */   public ChargeResponse() {
/*    */     this(null, 1, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<ChargeResponse> {
/*    */     @NotNull
/*    */     public final ChargeResponse[] newArray(int size) {
/*    */       return new ChargeResponse[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final ChargeResponse createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new ChargeResponse((parcel.readInt() == 0) ? null : (Charge)Charge.CREATOR.createFromParcel(parcel));
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/transactions/ChargeResponse.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */