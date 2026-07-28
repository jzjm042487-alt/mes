
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqypd-front/dgmomglsympdwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta/placeHolder":"","TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_704061a0_ncp7/placeHolder":"","TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_dacaeb58_amlq/placeHolder":"","TextBox/momDesignatedPeopleId_MomDesignatedPeopleId_Name_dca02b86_c02y/placeHolder":"","dgmomglsympdmx-3jqz-component-ref":"","dgmomglsympdmx-3jqz-component":"","dgmomglsympdmx-3jqz-form-section":"","Section/dgmomglsympdmx-3jqz-form-section/mainTitle":"","Section/dgmomglsympdmx-3jqz-form-section/subTitle":"","dgmomglsympdmx-3jqz-form-layout":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vlhu":"物料名称","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vlhu/placeHolder":"","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vlhu/dialogTitle":"","TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_ko5j/placeHolder":"","dgmomglsympdmx-g19g-component-ref":"","dgmomglsympdmx-g19g-component":"","dgmomglsympdmx-g19g-form-section":"","Section/dgmomglsympdmx-g19g-form-section/mainTitle":"盘点任务明细","Section/dgmomglsympdmx-g19g-form-section/subTitle":"","dgmomglsympdmx-g19g-form-layout":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_ko5j":"物料名称","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_ko5j/placeHolder":"","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_ko5j/dialogTitle":"","TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_dacaeb58_amlq":"物料名称","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_dacaeb58_amlq/placeHolder":"","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_dacaeb58_amlq/dialogTitle":"","momInventoryTime_1dbda9b5_qwf7":"盘点时间","DateBox/momInventoryTime_1dbda9b5_qwf7/placeHolder":"","momInventoryNumber_b20c8a0e_ep9u":"盘点数量","NumberSpinner/momInventoryNumber_b20c8a0e_ep9u/placeHolder":"","PersonnelSelector/momDesignatedPeopleId_MomDesignatedPeopleId_Name_dca02b86_c02y/placeHolder":"","momDesignatedPeopleId_MomDesignatedPeopleId_Name_dca02b86_c02y":"指定人员","LookupEdit/momDesignatedPeopleId_MomDesignatedPeopleId_Name_dca02b86_c02y/placeHolder":"","LookupEdit/momDesignatedPeopleId_MomDesignatedPeopleId_Name_dca02b86_c02y/dialogTitle":"","momDesignatedPeopleId_MomDesignatedPeopleId_Name_87222b5a_w6sz":"指定人员","PersonnelSelector/momDesignatedPeopleId_MomDesignatedPeopleId_Name_87222b5a_w6sz/placeHolder":"","momDesignatedPeopleId_91a5c556_2ei7":"指定人员id","TextBox/momDesignatedPeopleId_91a5c556_2ei7/placeHolder":"","momWareHouseId_fd34ae99_63fj":"盘点仓库","TextBox/momWareHouseId_fd34ae99_63fj/placeHolder":"","toolBarItem-e33n":"确定","momReservoirArea_MomReservoirArea_MomReservoirAreaName_704061a0_ncp7":"库区名称","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_704061a0_ncp7/placeHolder":"","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_704061a0_ncp7/dialogTitle":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_8aef9fad_ao4v":"库区名称","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8aef9fad_ao4v/placeHolder":"","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8aef9fad_ao4v/dialogTitle":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"盘点任务维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"确定","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","dgmomglsympdmx-ukrc-component-ref":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta":"仓库名称","LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta/placeHolder":"","LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta/dialogTitle":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432":"库区名称","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432/placeHolder":"","LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432/dialogTitle":"","momDesignatedPeopleName_3b056837_q7hr":"指定人员名称","LookupEdit/momDesignatedPeopleName_3b056837_q7hr/placeHolder":"","LookupEdit/momDesignatedPeopleName_3b056837_q7hr/dialogTitle":"","momTaskCode_4070cecb_0cmd":"任务编号","TextBox/momTaskCode_4070cecb_0cmd/placeHolder":"","dgmomglsympdmx-ukrc-component":"","dgmomglsympdmx-ukrc-form-section":"","Section/dgmomglsympdmx-ukrc-form-section/mainTitle":"","Section/dgmomglsympdmx-ukrc-form-section/subTitle":"","dgmomglsympdmx-ukrc-form-layout":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6":"物料名称","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6/placeHolder":"","LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6/dialogTitle":""}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqypd-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsympdwh/" + langCode + ".json";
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
