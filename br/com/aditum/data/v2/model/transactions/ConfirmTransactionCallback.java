/*     */ package br.com.aditum.data.v2.model.transactions;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface ConfirmTransactionCallback
/*     */   extends IInterface
/*     */ {
/*     */   void onResponse(boolean paramBoolean) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements ConfirmTransactionCallback
/*     */   {
/*     */     public void onResponse(boolean confirmed) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  27 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements ConfirmTransactionCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback";
/*     */     static final int TRANSACTION_onResponse = 1;
/*     */     
/*     */     public Stub() {
/*  37 */       attachInterface(this, "br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static ConfirmTransactionCallback asInterface(IBinder obj) {
/*  45 */       if (obj == null) {
/*  46 */         return null;
/*     */       }
/*  48 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback");
/*  49 */       if (iin != null && iin instanceof ConfirmTransactionCallback) {
/*  50 */         return (ConfirmTransactionCallback)iin;
/*     */       }
/*  52 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  56 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       boolean _arg0;
/*  60 */       String descriptor = "br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback";
/*  61 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  65 */           reply.writeString(descriptor);
/*  66 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  70 */           data.enforceInterface(descriptor);
/*     */           
/*  72 */           _arg0 = (0 != data.readInt());
/*  73 */           onResponse(_arg0);
/*  74 */           reply.writeNoException();
/*  75 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  79 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements ConfirmTransactionCallback {
/*     */       private IBinder mRemote;
/*     */       public static ConfirmTransactionCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  88 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  92 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/*  96 */         return "br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void onResponse(boolean confirmed) throws RemoteException {
/* 107 */         Parcel _data = Parcel.obtain();
/* 108 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 110 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback");
/* 111 */           _data.writeInt(confirmed ? 1 : 0);
/* 112 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 113 */           if (!_status && ConfirmTransactionCallback.Stub.getDefaultImpl() != null) {
/* 114 */             ConfirmTransactionCallback.Stub.getDefaultImpl().onResponse(confirmed);
/*     */             return;
/*     */           } 
/* 117 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 120 */           _reply.recycle();
/* 121 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(ConfirmTransactionCallback impl) {
/* 131 */       if (Proxy.sDefaultImpl != null) {
/* 132 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 134 */       if (impl != null) {
/* 135 */         Proxy.sDefaultImpl = impl;
/* 136 */         return true;
/*     */       } 
/* 138 */       return false;
/*     */     }
/*     */     public static ConfirmTransactionCallback getDefaultImpl() {
/* 141 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements ConfirmTransactionCallback {
/*     */     private IBinder mRemote;
/*     */     public static ConfirmTransactionCallback sDefaultImpl;
/*     */     
/*     */     Proxy(IBinder remote) {
/*     */       this.mRemote = remote;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*     */       return this.mRemote;
/*     */     }
/*     */     
/*     */     public String getInterfaceDescriptor() {
/*     */       return "br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback";
/*     */     }
/*     */     
/*     */     public void onResponse(boolean confirmed) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.transactions.ConfirmTransactionCallback");
/*     */         _data.writeInt(confirmed ? 1 : 0);
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && ConfirmTransactionCallback.Stub.getDefaultImpl() != null) {
/*     */           ConfirmTransactionCallback.Stub.getDefaultImpl().onResponse(confirmed);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/transactions/ConfirmTransactionCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */