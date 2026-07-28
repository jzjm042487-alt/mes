
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/pcjcsjwhlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"htmltemplate_1195":"","button-view":"查看","contentcontainer_4760":"","momMaterial_MomMaterial_MomMaterialQuality_b5a09b11_roo4":"材质","modalcontainer_0887":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"排产数据","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","modalcontainer_3678":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-xnsq":"","list-filter-xnsq":"","ListFilter/list-filter-xnsq/0c6445fc-e713-4b19-8106-6f90104092ce":"工序名称","ListFilter/list-filter-xnsq/0c6445fc-e713-4b19-8106-6f90104092ce/placeHolder":"","ListFilter/list-filter-xnsq/60f65778-4598-4a87-96ff-e37fd97b991b":"部件类型","ListFilter/list-filter-xnsq/60f65778-4598-4a87-96ff-e37fd97b991b/placeHolder":"","ListFilter/list-filter-xnsq/75a08f56-fcd1-4aa0-ade3-b9da37a354ce":"开始工序","ListFilter/list-filter-xnsq/75a08f56-fcd1-4aa0-ade3-b9da37a354ce/placeHolder":"","ListFilter/list-filter-xnsq/70b12c8f-e0a9-4e81-8fd2-65f8049277b5":"结束工序","ListFilter/list-filter-xnsq/70b12c8f-e0a9-4e81-8fd2-65f8049277b5/placeHolder":"","ListFilter/list-filter-xnsq/dff1b308-ab7a-4c52-af6e-d62ada011eee":"所属工厂","ListFilter/list-filter-xnsq/dff1b308-ab7a-4c52-af6e-d62ada011eee/placeHolder":"","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","momWorkShopId_MomWorkShopId_MomFactoryName_dff1b308_8c3u":"工厂名称","momPartType_MomPartType_MomPartType_60f65778_bskc":"部件类型","momStartProcess_MomStartProcess_MomProcessName_75a08f56_lxa6":"工序名称","momEndProcess_MomEndProcess_MomProcessName_70b12c8f_4z61":"工序名称","momProcessName_0c6445fc_l5fi":"工序名称","momProductTime_fbef5d6d_vyxv":"生产时间","momCreateEdit_CreatedBy_62f5b757_trtp":"创建人","momCreateEdit_CreatedOn_62f5b757_jlrp":"创建时间","momCreateEdit_LastChangedBy_62f5b757_st38":"最后修改人","momCreateEdit_LastChangedOn_62f5b757_2j61":"最后修改时间","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","momMaterialMW_72fe7621_dbab":"材质","momDiameterUpper_5bf7bbcb_q5kd":"外径上限","momDiameterLower_81a72d18_ka7c":"外径下限","momWallThicknessUpper_ac38de09_alh6":"壁厚上限","momWallThicknessLower_0adedf3a_n82y":"壁厚下限","momCorrectionFactor_31d502bb_8i6a":"修正系数","momCreateEdit_CreatedBy_757c5ff9_vrv1":"创建人","momCreateEdit_CreatedOn_757c5ff9_wup1":"创建时间","momCreateEdit_LastChangedBy_757c5ff9_jlmx":"最后修改人","momCreateEdit_LastChangedOn_757c5ff9_rq34":"最后修改时间","modalcontainer_3678_pcsjwh_TextBox/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/placeHolder":"","modalcontainer_3678_pcsjwh_GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/TextBox/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf/placeHolder":"","modalcontainer_3678_pcsjwh_DateBox/momProductTime_9ce4cbdd_lwu5/placeHolder":"","modalcontainer_3678_pcsjwh_TimePicker/momProductTime_9ce4cbdd_lwu5/placeHolder":"","modalcontainer_3678_pcsjwh_root-component":"","modalcontainer_3678_pcsjwh_root-layout":"","modalcontainer_3678_pcsjwh_page-header":"","modalcontainer_3678_pcsjwh_header-nav":"","modalcontainer_3678_pcsjwh_header-title-container":"","modalcontainer_3678_pcsjwh_page-header-title":"","modalcontainer_3678_pcsjwh_title":"排产数据维护","modalcontainer_3678_pcsjwh_page-header-toolbar":"","modalcontainer_3678_pcsjwh_button-add":"新增","modalcontainer_3678_pcsjwh_button-edit":"编辑","modalcontainer_3678_pcsjwh_button-save":"保存","modalcontainer_3678_pcsjwh_button-cancel":"取消","modalcontainer_3678_pcsjwh_button-approve":"提交审批","modalcontainer_3678_pcsjwh_button-cancel-approve":"取消提交审批","modalcontainer_3678_pcsjwh_main-container":"","modalcontainer_3678_pcsjwh_like-card-container":"","modalcontainer_3678_pcsjwh_basic-form-component-ref":"","modalcontainer_3678_pcsjwh_detail-container":"","modalcontainer_3678_pcsjwh_detail-section":"","modalcontainer_3678_pcsjwh_Section/detail-section/mainTitle":"","modalcontainer_3678_pcsjwh_Section/detail-section/subTitle":"","modalcontainer_3678_pcsjwh_detail-tab":"","modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmx-tab-page":"修正系数","modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmx-component-ref":"","modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmx-tab-toolbar":"","modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmxAddButton":"新增","modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmxRemoveButton":"删除","modalcontainer_3678_pcsjwh_basic-form-component":"","modalcontainer_3678_pcsjwh_basic-form-section":"","modalcontainer_3678_pcsjwh_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_3678_pcsjwh_Section/basic-form-section/subTitle":"","modalcontainer_3678_pcsjwh_basic-form-layout":"","modalcontainer_3678_pcsjwh_momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8":"所属工厂","modalcontainer_3678_pcsjwh_LookupEdit/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/placeHolder":"","modalcontainer_3678_pcsjwh_LookupEdit/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/dialogTitle":"","modalcontainer_3678_pcsjwh_momPartType_MomPartType_MomPartType_4b43e657_80zp":"部件类型","modalcontainer_3678_pcsjwh_LookupEdit/momPartType_MomPartType_MomPartType_4b43e657_80zp/placeHolder":"","modalcontainer_3678_pcsjwh_LookupEdit/momPartType_MomPartType_MomPartType_4b43e657_80zp/dialogTitle":"","modalcontainer_3678_pcsjwh_momProcessName_5eadaf40_yftr":"工序名称","modalcontainer_3678_pcsjwh_TextBox/momProcessName_5eadaf40_yftr/placeHolder":"","modalcontainer_3678_pcsjwh_momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp":"开始工序","modalcontainer_3678_pcsjwh_LookupEdit/momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp/placeHolder":"","modalcontainer_3678_pcsjwh_LookupEdit/momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp/dialogTitle":"","modalcontainer_3678_pcsjwh_momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo":"结束工序","modalcontainer_3678_pcsjwh_LookupEdit/momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo/placeHolder":"","modalcontainer_3678_pcsjwh_LookupEdit/momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo/dialogTitle":"","modalcontainer_3678_pcsjwh_momProductTime_9ce4cbdd_lwu5":"生产时间","modalcontainer_3678_pcsjwh_TextBox/momProductTime_9ce4cbdd_lwu5/placeHolder":"","modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmx-component":"","modalcontainer_3678_pcsjwh_dgmomglsympcjcsjwhmx-component-layout":"","modalcontainer_3678_pcsjwh_dataGrid_dgmomglsympcjcsjwhmx":"","modalcontainer_3678_pcsjwh_DataGrid/dataGrid_dgmomglsympcjcsjwhmx/lineNumberTitle":"","modalcontainer_3678_pcsjwh_DataGrid/dataGrid_dgmomglsympcjcsjwhmx/OperateEditButton":"编辑","modalcontainer_3678_pcsjwh_DataGrid/dataGrid_dgmomglsympcjcsjwhmx/OperateDeleteButton":"删除","modalcontainer_3678_pcsjwh_DataGrid/dataGrid_dgmomglsympcjcsjwhmx/OperateColumn":"操作","modalcontainer_3678_pcsjwh_momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug":"材质","modalcontainer_3678_pcsjwh_GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf":"材质","modalcontainer_3678_pcsjwh_GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/LookupEdit/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf/placeHolder":"","modalcontainer_3678_pcsjwh_GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/LookupEdit/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf/dialogTitle":"","modalcontainer_3678_pcsjwh_momDiameterUpper_cdea0551_gebr":"外径上限","modalcontainer_3678_pcsjwh_GridField/momDiameterUpper_cdea0551_gebr/editor/momDiameterUpper_cdea0551_a04s":"外径上限","modalcontainer_3678_pcsjwh_GridField/momDiameterUpper_cdea0551_gebr/editor/NumberSpinner/momDiameterUpper_cdea0551_a04s/placeHolder":"","modalcontainer_3678_pcsjwh_momDiameterLower_80f9f3ed_rq3s":"外径下限","modalcontainer_3678_pcsjwh_GridField/momDiameterLower_80f9f3ed_rq3s/editor/momDiameterLower_80f9f3ed_3aaf":"外径下限","modalcontainer_3678_pcsjwh_GridField/momDiameterLower_80f9f3ed_rq3s/editor/NumberSpinner/momDiameterLower_80f9f3ed_3aaf/placeHolder":"","modalcontainer_3678_pcsjwh_momWallThicknessUpper_56c9a55e_2hrc":"壁厚上限","modalcontainer_3678_pcsjwh_GridField/momWallThicknessUpper_56c9a55e_2hrc/editor/momWallThicknessUpper_56c9a55e_gszl":"壁厚上限","modalcontainer_3678_pcsjwh_GridField/momWallThicknessUpper_56c9a55e_2hrc/editor/NumberSpinner/momWallThicknessUpper_56c9a55e_gszl/placeHolder":"","modalcontainer_3678_pcsjwh_momWallThicknessLower_ea4f5298_boyd":"壁厚下限","modalcontainer_3678_pcsjwh_GridField/momWallThicknessLower_ea4f5298_boyd/editor/momWallThicknessLower_ea4f5298_w3p9":"壁厚下限","modalcontainer_3678_pcsjwh_GridField/momWallThicknessLower_ea4f5298_boyd/editor/NumberSpinner/momWallThicknessLower_ea4f5298_w3p9/placeHolder":"","modalcontainer_3678_pcsjwh_momCorrectionFactor_cb3cd05f_v1oa":"修正系数","modalcontainer_3678_pcsjwh_GridField/momCorrectionFactor_cb3cd05f_v1oa/editor/momCorrectionFactor_cb3cd05f_vhe3":"修正系数","modalcontainer_3678_pcsjwh_GridField/momCorrectionFactor_cb3cd05f_v1oa/editor/NumberSpinner/momCorrectionFactor_cb3cd05f_vhe3/placeHolder":""}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "pcjcsjwhlist/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
