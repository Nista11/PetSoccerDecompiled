public class TriggerObject extends MeshObject {
   public boolean bForceWholeObjectCollision = false;
   public String ActiveElement = null;
   java.util.Vector aActiveElements = null;
   int nActiveElement = -1;
   Module cModule = null;
   boolean bActiveTrigger = true;
   Actor m_ActionExecutor = null;
   int m_ActionExecutorId = -1;
   float m_fExecuteTime = -1.0F;
   static int repSet;
   final int MSG_SERVER_EXECUTE_REQUEST = 0;
   final int MSG_CLIENT_EXECUTE = 1;

   byte GetExecuteMethod() {
      return 0;
   }

   public boolean IsActive(ControlObject Activator, int nCheckingElement) {
      return true;
   }

   public void SGSave(FileChunk cFCParent) {
      super.SGSave(cFCParent);
      FileChunk cFC = GameObject.NewChunk(105, cFCParent);
      cFC.SaveInt(this.nActiveElement);
      cFC.SaveBool(this.bActiveTrigger);
      cFC.delete();
   }

   void DisableAllWaitingMethod() {
   }

   void MessageUnPackData() {
      this.m_ActionExecutorId = this.MessageUnPackInt();
   }

   String GetTip() {
      return "N/A";
   }

   boolean CanActivate(int nHitElement) {
      if (this.aActiveElements == null) {
         this.nActiveElement = -1;
         return true;
      }

      for (int i = 0; i < this.aActiveElements.size(); i++) {
         int nElementID = ((Integer)this.aActiveElements.elementAt(i)).intValue();
         if (nElementID == nHitElement) {
            this.nActiveElement = nElementID;
            return true;
         }
      }

      if (this.bForceWholeObjectCollision) {
         this.nActiveElement = ((Integer)this.aActiveElements.elementAt(0)).intValue();
         return true;
      } else {
         return false;
      }
   }

   public void ReplicationInit() {
      repSet = this.NewReplicationSet("nActiveElement");
      this.SetNetPriority(1.0F);
   }

   void ActionExecute(Actor executor) {
      this.m_ActionExecutor = executor;
      if (executor != null) {
         this.m_ActionExecutorId = executor.GetNetId();
      } else {
         this.m_ActionExecutorId = -1;
      }

      if (super.Role == 4) {
         this.ExecuteTry();
         this.m_fExecuteTime = this.GetTime();
         this.MsgSendClientState();
      } else {
         this.MsgSendServerExecuteRequest();
      }
   }

   void MsgSendClientState() {
   }

   void MsgSendClientExecute() {
      this.MessageNew(1);
      this.MessagePackData();
      this.MessageSend();
   }

   boolean CheckExecuteTime(float fTime) {
      if (this.m_fExecuteTime >= fTime) {
         GameObject.LogD(" HACK: FALSE(m_fExecuteTime " + this.m_fExecuteTime + ",fTime " + fTime + ") -> TRUE\n");
         this.m_fExecuteTime = fTime - 1.0E-4F;
      }

      if (this.m_fExecuteTime < fTime) {
         this.m_fExecuteTime = fTime;
         this.DisableAllWaitingMethod();
         return true;
      } else {
         return false;
      }
   }

   void PackExecuteTime() {
      this.MessagePackFloat(this.m_fExecuteTime);
   }

   void ExecuteDo() {
      this.Execute(this.m_ActionExecutor);
   }

   void MsgSendServerExecuteRequest() {
      this.MessageNew(0);
      this.MessagePackData();
      this.MessageSend();
   }

   void MsgRecvClientExecute() {
      this.MessageUnPackData();
      this.MessageEnd();
      this.ExecuteTry();
   }

   Actor GetActorByNetId(int nNetId) {
      GameObject object = this.GetObjectByNetId(nNetId);

      try {
         return (Actor)object;
      } catch (ClassCastException e) {
         GameObject.LogD(": Object " + object + " (id " + nNetId + ") should have been inherited from Actor\n");
         return null;
      }
   }

   void GetTriggerExtents(Camera cam, Vector vMinExtent, Vector vMaxExtent) {
      if (this.nActiveElement > -1) {
         this.GetScreenExtents(cam, vMinExtent, vMaxExtent, this.nActiveElement);
      } else {
         this.GetScreenExtents(cam, vMinExtent, vMaxExtent);
      }
   }

   float UnPackExecuteTime() {
      return this.MessageUnPackFloat();
   }

   public void OnMessage() {
      int nMessageId = this.MessageGetId();
      switch (nMessageId) {
         case 0:
            GameObject.LogD(" MSG_SERVER_EXECUTE_REQUEST\n");
            this.MsgRecvServerExecuteRequest();
            break;
         case 1:
            GameObject.LogD(" MSG_CLIENT_EXECUTE\n");
            this.MsgRecvClientExecute();
      }
   }

   public void OnReplicateServer() {
      if (super.bNetInit) {
         this.MsgSendClientState();
      }
   }

   void MsgRecvServerExecuteRequest() {
      this.MessageUnPackData();
      this.MessageEnd();
      this.ServerExecute();
   }

   void MessagePackData() {
      this.MessagePackInt(this.m_ActionExecutor.GetNetId());
   }

   void OnCreate() {
      super.OnCreate();
      this.nActiveElement = -1;
      if (this.ActiveElement != null) {
         this.aActiveElements = this.GetElementsWithMask(this.ActiveElement);
         if (this.aActiveElements == null) {
            GameObject.LogD("Any of active elements with mask <" + this.ActiveElement + "> not found!\n");
            this.SetTraceCollType(5);
         } else {
            this.SetTraceCollType(3);
         }
      }

      this.SetFlag(1);
      this.SetFlag(8);
      this.cModule = this.GetModule();
      if (this.cModule == null) {
         GameObject.CrashLog("[TriggerObject.OnCreate] ERROR ! : cModule == null \n");
      }
   }

   void Execute(Actor executor) {
      this.cModule.TriggerExecuted(this, executor);
   }

   void ServerExecute() {
      this.ExecuteTry();
      this.MsgSendClientState();
   }

   void ExecuteTry() {
      if (this.m_ActionExecutorId == -1) {
         this.m_ActionExecutor = null;
      } else {
         this.m_ActionExecutor = this.GetActorByNetId(this.m_ActionExecutorId);
         if (this.m_ActionExecutor == null) {
            this.CallMethodIn("ExecuteTry", 0.1F);
            return;
         }
      }

      this.DisableCallMethod("ExecuteTry");
      this.ExecuteDo();
   }

   public boolean IsRelevant() {
      return true;
   }

   public void SGLoadChunk(int nChk, FileChunk cFC) {
      super.SGLoadChunk(nChk, cFC);
      if (nChk == 105) {
         this.nActiveElement = cFC.LoadInt();
         this.bActiveTrigger = cFC.LoadBool();
      }
   }

   public boolean IsActive(ControlObject Activator) {
      return this.bActiveTrigger;
   }
}
