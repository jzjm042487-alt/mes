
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/pcsjwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/placeHolder":"","GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/TextBox/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf/placeHolder":"","DateBox/momProductTime_9ce4cbdd_lwu5/placeHolder":"","TimePicker/momProductTime_9ce4cbdd_lwu5/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"排产数据维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-approve":"提交审批","button-cancel-approve":"取消提交审批","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglsympcjcsjwhmx-tab-page":"修正系数","dgmomglsympcjcsjwhmx-component-ref":"","dgmomglsympcjcsjwhmx-tab-toolbar":"","dgmomglsympcjcsjwhmxAddButton":"新增","dgmomglsympcjcsjwhmxRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8":"所属工厂","LookupEdit/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/placeHolder":"","LookupEdit/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/dialogTitle":"","momPartType_MomPartType_MomPartType_4b43e657_80zp":"部件类型","LookupEdit/momPartType_MomPartType_MomPartType_4b43e657_80zp/placeHolder":"","LookupEdit/momPartType_MomPartType_MomPartType_4b43e657_80zp/dialogTitle":"","momProcessName_5eadaf40_yftr":"工序名称","TextBox/momProcessName_5eadaf40_yftr/placeHolder":"","momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp":"开始工序","LookupEdit/momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp/placeHolder":"","LookupEdit/momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp/dialogTitle":"","momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo":"结束工序","LookupEdit/momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo/placeHolder":"","LookupEdit/momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo/dialogTitle":"","momProductTime_9ce4cbdd_lwu5":"生产时间","TextBox/momProductTime_9ce4cbdd_lwu5/placeHolder":"","dgmomglsympcjcsjwhmx-component":"","dgmomglsympcjcsjwhmx-component-layout":"","dataGrid_dgmomglsympcjcsjwhmx":"","DataGrid/dataGrid_dgmomglsympcjcsjwhmx/lineNumberTitle":"","DataGrid/dataGrid_dgmomglsympcjcsjwhmx/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglsympcjcsjwhmx/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglsympcjcsjwhmx/OperateColumn":"操作","momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug":"材质","GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf":"材质","GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/LookupEdit/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf/placeHolder":"","GridField/momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug/editor/LookupEdit/momMaterial_MomMaterial_MomMaterialQuality_36dac535_b7sf/dialogTitle":"","momDiameterUpper_cdea0551_gebr":"外径上限","GridField/momDiameterUpper_cdea0551_gebr/editor/momDiameterUpper_cdea0551_a04s":"外径上限","GridField/momDiameterUpper_cdea0551_gebr/editor/NumberSpinner/momDiameterUpper_cdea0551_a04s/placeHolder":"","momDiameterLower_80f9f3ed_rq3s":"外径下限","GridField/momDiameterLower_80f9f3ed_rq3s/editor/momDiameterLower_80f9f3ed_3aaf":"外径下限","GridField/momDiameterLower_80f9f3ed_rq3s/editor/NumberSpinner/momDiameterLower_80f9f3ed_3aaf/placeHolder":"","momWallThicknessUpper_56c9a55e_2hrc":"壁厚上限","GridField/momWallThicknessUpper_56c9a55e_2hrc/editor/momWallThicknessUpper_56c9a55e_gszl":"壁厚上限","GridField/momWallThicknessUpper_56c9a55e_2hrc/editor/NumberSpinner/momWallThicknessUpper_56c9a55e_gszl/placeHolder":"","momWallThicknessLower_ea4f5298_boyd":"壁厚下限","GridField/momWallThicknessLower_ea4f5298_boyd/editor/momWallThicknessLower_ea4f5298_w3p9":"壁厚下限","GridField/momWallThicknessLower_ea4f5298_boyd/editor/NumberSpinner/momWallThicknessLower_ea4f5298_w3p9/placeHolder":"","momCorrectionFactor_cb3cd05f_v1oa":"修正系数","GridField/momCorrectionFactor_cb3cd05f_v1oa/editor/momCorrectionFactor_cb3cd05f_vhe3":"修正系数","GridField/momCorrectionFactor_cb3cd05f_v1oa/editor/NumberSpinner/momCorrectionFactor_cb3cd05f_vhe3/placeHolder":""}};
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
          const versionKey = "pcsjwh/" + langCode + ".json";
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
