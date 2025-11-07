/*     */ package br.com.aditum.data.v2.model.init;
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
/*     */ 
/*     */ public interface UpdateEmvTablesCallback
/*     */   extends IInterface
/*     */ {
/*     */   void onResponse(boolean paramBoolean) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements UpdateEmvTablesCallback
/*     */   {
/*     */     public void onResponse(boolean success) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  28 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements UpdateEmvTablesCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback";
/*     */     static final int TRANSACTION_onResponse = 1;
/*     */     
/*     */     public Stub() {
/*  38 */       attachInterface(this, "br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static UpdateEmvTablesCallback asInterface(IBinder obj) {
/*  46 */       if (obj == null) {
/*  47 */         return null;
/*     */       }
/*  49 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback");
/*  50 */       if (iin != null && iin instanceof UpdateEmvTablesCallback) {
/*  51 */         return (UpdateEmvTablesCallback)iin;
/*     */       }
/*  53 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  57 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       boolean _arg0;
/*  61 */       String descriptor = "br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback";
/*  62 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  66 */           reply.writeString(descriptor);
/*  67 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  71 */           data.enforceInterface(descriptor);
/*     */           
/*  73 */           _arg0 = (0 != data.readInt());
/*  74 */           onResponse(_arg0);
/*  75 */           reply.writeNoException();
/*  76 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  80 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements UpdateEmvTablesCallback {
/*     */       private IBinder mRemote;
/*     */       public static UpdateEmvTablesCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  89 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  93 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/*  97 */         return "br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void onResponse(boolean success) throws RemoteException {
/* 108 */         Parcel _data = Parcel.obtain();
/* 109 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 111 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback");
/* 112 */           _data.writeInt(success ? 1 : 0);
/* 113 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 114 */           if (!_status && UpdateEmvTablesCallback.Stub.getDefaultImpl() != null) {
/* 115 */             UpdateEmvTablesCallback.Stub.getDefaultImpl().onResponse(success);
/*     */             return;
/*     */           } 
/* 118 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 121 */           _reply.recycle();
/* 122 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(UpdateEmvTablesCallback impl) {
/* 132 */       if (Proxy.sDefaultImpl != null) {
/* 133 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 135 */       if (impl != null) {
/* 136 */         Proxy.sDefaultImpl = impl;
/* 137 */         return true;
/*     */       } 
/* 139 */       return false;
/*     */     }
/*     */     public static UpdateEmvTablesCallback getDefaultImpl() {
/* 142 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements UpdateEmvTablesCallback {
/*     */     private IBinder mRemote;
/*     */     public static UpdateEmvTablesCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback";
/*     */     }
/*     */     
/*     */     public void onResponse(boolean success) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.init.UpdateEmvTablesCallback");
/*     */         _data.writeInt(success ? 1 : 0);
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && UpdateEmvTablesCallback.Stub.getDefaultImpl() != null) {
/*     */           UpdateEmvTablesCallback.Stub.getDefaultImpl().onResponse(success);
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


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/init/UpdateEmvTablesCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */