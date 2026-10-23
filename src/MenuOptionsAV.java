public class MenuOptionsAV extends SoccerUserInterface {
   static final int ID_OK = 400;
   static final int ID_CANCEL = 401;
   int m_nResolutionPrev = -1;
   float m_fMusicVolPrev = 0.0F;
   float m_fSoundVolPrev = 0.0F;
   float m_fCommVolPrev = 0.0F;
   UIComboBox m_cResolution = null;
   UIComboBox m_cQuality = null;
   UISlider m_cCommentaryVolume = null;
   UISlider m_cSFXVolume = null;
   UISlider m_cMusicVolume = null;
   UIButton m_cShadowsCheck = null;

   void OnOK() {
      this.DisableCallPlaySounds();
      this.UpdateVolumes();
      SoccerGame.SetDetails(this.m_cQuality.GetSelection());
      SoccerGame.SetResolution(this.m_cResolution.GetSelection());
      SoccerGame.m_cSettings.m_bShadows = this.m_cShadowsCheck.GetCheck();
      if (this.m_nResolutionPrev != SoccerGame.GetResolution()) {
         ((SoccerMainMenuModule)this.GetModule()).StopMusic();
         SoccerGame.m_cSettings.SetCurrentSettings();
         ((SoccerMainMenuModule)this.GetModule()).PlayMusic();
         ((SoccerMenuModule)this.GetModule()).CallMethodIn("OnChangeResolution", 0.0F);
      } else {
         SoccerGame.m_cSettings.SetCurrentSettings();
      }

      SoccerGame.SaveAttrib();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(5);
   }

   MenuOptionsAV() {
      super.m_sFiles = new String[]{"data\\menu\\scr\\OptionsAV640.scr", "data\\menu\\scr\\OptionsAV.scr", "data\\menu\\scr\\OptionsAV1024.scr"};
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 7) {
         this.UpdateVolumes();
         if (cSender.m_sId.equals("ID_SLIDER_SFX")) {
            this.DisableCallPlaySounds();
            this.CallMethodIn("PlayFXSound", 0.2F);
         }

         if (cSender.m_sId.equals("ID_SLIDER_COMM")) {
            this.DisableCallPlaySounds();
            this.CallMethodIn("PlayCommSound", 0.2F);
         }
      }

      if (nCommand == 1) {
         GameObject.LogLine("-i-- Double Click -----" + cSender.m_sId);
      }

      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_OK")) {
            nID = 400;
         }

         if (cSender.m_sId.equals("ID_CANCEL")) {
            nID = 401;
         }

         switch (nID) {
            case 400:
               this.OnOK();
               break;
            case 401:
               this.OnCancel();
               break;
            default:
               ((SoccerMenuModule)this.GetModule()).HandleUIClick(nID);
         }

         GameObject.LogLine("-i--  Click -----" + cSender.m_sId);
      }

      if (nCommand == 5) {
         GameObject.LogLine("-i--  Sel -----" + cSender.m_sId + " z menu " + ((UIMenuButton)cSender).GetMenu().m_sId);
      }

      if (nCommand == 6) {
         GameObject.LogLine("-i--  Sel_dbClick -----" + cSender.m_sId + " z menu " + ((UIMenuButton)cSender).GetMenu().m_sId);
      }

      this.UpdateVolumes();
   }

   void PlayFXSound() {
      this.DisableCallPlaySounds();
      this.PlaySound("Bounce01.wav");
   }

   public void FillQualityCombo() {
      this.m_cQuality.AddItem(Text.Get("&MenuOptionsAVQLow&"), null);
      this.m_cQuality.AddItem(Text.Get("&MenuOptionsAVQNormal&"), null);
      this.m_cQuality.AddItem(Text.Get("&MenuOptionsAVQHigh&"), null);
   }

   void UpdateVolumes() {
      SoccerGame.SetCommentaryVolume(this.m_cCommentaryVolume.GetSliderPos());
      SoccerGame.SetMusicVolume(this.m_cMusicVolume.GetSliderPos());
      SoccerGame.SetFXVolume(this.m_cSFXVolume.GetSliderPos());
   }

   public void OnInit() {
      super.OnInit();
      this.m_cResolution = (UIComboBox)this.GetElem("ID_COMBOBOX_RES");
      this.FillResolutionCombo();
      this.m_cQuality = (UIComboBox)this.GetElem("ID_COMBOBOX_Q");
      this.FillQualityCombo();
      this.m_cCommentaryVolume = (UISlider)this.GetElem("ID_SLIDER_COMM");
      this.m_cCommentaryVolume.SetRange(0.0F, 1.0F);
      this.m_cMusicVolume = (UISlider)this.GetElem("ID_SLIDER_MUSIC");
      this.m_cMusicVolume.SetRange(0.0F, 1.0F);
      this.m_cSFXVolume = (UISlider)this.GetElem("ID_SLIDER_SFX");
      this.m_cSFXVolume.SetRange(0.0F, 1.0F);
      this.m_cShadowsCheck = (UIButton)this.GetElem("ID_SHADOWS_CHECK");
      this.AddToSlideIn(this.GetElem("ID_OK"));
      this.AddToSlideIn(this.GetElem("ID_CANCEL"));
   }

   void OnCancel() {
      this.DisableCallPlaySounds();
      this.m_cCommentaryVolume.SetSliderPos(this.m_fCommVolPrev);
      this.m_cSFXVolume.SetSliderPos(this.m_fSoundVolPrev);
      this.m_cMusicVolume.SetSliderPos(this.m_fMusicVolPrev);
      SoccerGame.SetCommentaryVolume(this.m_fCommVolPrev);
      SoccerGame.SetMusicVolume(this.m_fMusicVolPrev);
      SoccerGame.SetFXVolume(this.m_fSoundVolPrev);
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(5);
   }

   public void FillResolutionCombo() {
      this.m_cResolution.AddItem("640 x 480", null);
      this.m_cResolution.AddItem("800 x 600", null);
      this.m_cResolution.AddItem("1024 x 768", null);
      this.m_cResolution.SetSelection(0);
   }

   public void Show() {
      this.m_fMusicVolPrev = SoccerGame.GetMusicVolume();
      this.m_fSoundVolPrev = SoccerGame.GetFXVolume();
      this.m_fCommVolPrev = SoccerGame.GetCommentaryVolume();
      this.m_cCommentaryVolume.SetSliderPos(this.m_fCommVolPrev);
      this.m_cSFXVolume.SetSliderPos(this.m_fSoundVolPrev);
      this.m_cMusicVolume.SetSliderPos(this.m_fMusicVolPrev);
      this.m_nResolutionPrev = SoccerGame.GetResolution();
      this.m_cQuality.SetSelection(SoccerGame.GetDetails());
      this.m_cResolution.SetSelection(SoccerGame.GetResolution());
      this.m_cShadowsCheck.SetCheck(SoccerGame.m_cSettings.m_bShadows);
      super.Show();
   }

   void DisableCallPlaySounds() {
      this.DisableCallMethod("PlayFXSound");
      this.DisableCallMethod("PlayCommSound");
   }

   public void OnCreate() {
      super.OnCreate();
   }

   void PlayCommSound() {
      this.DisableCallPlaySounds();
      float fCommVol = SoccerGame.GetCommentaryVolume();
      String sWav = "189.wav";
      SoccerGame.GetCommModule().GetCommentator().SayForMenuOptionsAV("data/sounds/commentary/" + sWav, fCommVol);
   }
}
