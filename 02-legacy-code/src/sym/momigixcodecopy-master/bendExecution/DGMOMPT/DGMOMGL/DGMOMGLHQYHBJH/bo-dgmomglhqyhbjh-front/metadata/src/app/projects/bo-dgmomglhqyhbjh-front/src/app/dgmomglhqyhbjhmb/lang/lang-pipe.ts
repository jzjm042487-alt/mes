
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhbjh-front/dgmomglhqyhbjhmb/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe/placeHolder":"","GridField/momSafetyStock_dbb9665e_mrlg/editor/TextBox/momSafetyStock_dbb9665e_n7yw/placeHolder":"","GridField/momSafetyStock_dbb9665e_mrlg/editor/NumericBox/momSafetyStock_dbb9665e_n7yw/placeHolder":"","LookupEdit/momTemplateName_ec3cd45c_cmuj/placeHolder":"","LookupEdit/momTemplateName_ec3cd45c_cmuj/dialogTitle":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"烘焙计划模板","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglhqyhbjhmbmx-tab-page":"烘焙计划模板明细","dgmomglhqyhbjhmbmx-component-ref":"","dgmomglhqyhbjhmbmx-tab-toolbar":"","dgmomglhqyhbjhmbmxAddButton":"新增","dgmomglhqyhbjhmbmxRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh":"仓库名称","LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh/placeHolder":"","LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh/dialogTitle":"","momTemplateName_ec3cd45c_cmuj":"模板名称","TextBox/momTemplateName_ec3cd45c_cmuj/placeHolder":"","dgmomglhqyhbjhmbmx-component":"","dgmomglhqyhbjhmbmx-component-layout":"","dataGrid_dgmomglhqyhbjhmbmx":"","DataGrid/dataGrid_dgmomglhqyhbjhmbmx/lineNumberTitle":"","DataGrid/dataGrid_dgmomglhqyhbjhmbmx/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglhqyhbjhmbmx/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglhqyhbjhmbmx/OperateColumn":"操作","momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe/placeHolder":"","GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe/dialogTitle":"","momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt/editor/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_j5s7":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_j5s7/placeHolder":"","momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy/editor/momMaterialId_MomMaterialId_MomMark_763fa0e0_f09b":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy/editor/TextBox/momMaterialId_MomMaterialId_MomMark_763fa0e0_f09b/placeHolder":"","momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5/editor/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_cs7g":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5/editor/TextBox/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_cs7g/placeHolder":"","momSafetyStock_dbb9665e_mrlg":"安全库存","GridField/momSafetyStock_dbb9665e_mrlg/editor/momSafetyStock_dbb9665e_n7yw":"安全库存","GridField/momSafetyStock_dbb9665e_mrlg/editor/NumberSpinner/momSafetyStock_dbb9665e_n7yw/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhbjh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyhbjhmb/" + langCode + ".json";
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
