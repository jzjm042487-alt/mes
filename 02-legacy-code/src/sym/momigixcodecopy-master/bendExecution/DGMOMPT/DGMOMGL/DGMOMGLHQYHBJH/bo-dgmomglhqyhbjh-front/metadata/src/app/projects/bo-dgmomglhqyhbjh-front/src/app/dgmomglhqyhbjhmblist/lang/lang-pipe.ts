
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhbjh-front/dgmomglhqyhbjhmblist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momCreateEdit_55a132e1_8a0r":"数据新增和更新的人和时间","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"烘焙计划模板列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","modalcontainer_5178":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","momWareHouseId_MomWareHouseId_MomWarehouseName_12c91cc2_ida8":"仓库名称","momTemplateName_0ff6fd5c_9rv5":"模板名称","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","momMaterialId_MomMaterialId_MomMaterialCode_2defeb8e_5qep":"物料编码","momMaterialId_MomMaterialId_MomMaterialName_b5257bdf_alu6":"物料名称","momMaterialId_MomMaterialId_MomMark_6e350dee_769n":"牌号","momMaterialId_MomMaterialId_MomSpecifications_fa3a6d3b_nyvu":"规格","momSafetyStock_579cf91b_x7w5":"安全库存","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momSafetyStock_dbb9665e_mrlg/editor/TextBox/momSafetyStock_dbb9665e_n7yw/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momSafetyStock_dbb9665e_mrlg/editor/NumericBox/momSafetyStock_dbb9665e_n7yw/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_LookupEdit/momTemplateName_ec3cd45c_cmuj/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_LookupEdit/momTemplateName_ec3cd45c_cmuj/dialogTitle":"","modalcontainer_5178_dgmomglhqyhbjhmb_root-component":"","modalcontainer_5178_dgmomglhqyhbjhmb_root-layout":"","modalcontainer_5178_dgmomglhqyhbjhmb_page-header":"","modalcontainer_5178_dgmomglhqyhbjhmb_header-nav":"","modalcontainer_5178_dgmomglhqyhbjhmb_header-title-container":"","modalcontainer_5178_dgmomglhqyhbjhmb_page-header-title":"","modalcontainer_5178_dgmomglhqyhbjhmb_title":"烘焙计划模板","modalcontainer_5178_dgmomglhqyhbjhmb_page-header-toolbar":"","modalcontainer_5178_dgmomglhqyhbjhmb_button-add":"新增","modalcontainer_5178_dgmomglhqyhbjhmb_button-edit":"编辑","modalcontainer_5178_dgmomglhqyhbjhmb_button-save":"保存","modalcontainer_5178_dgmomglhqyhbjhmb_button-cancel":"取消","modalcontainer_5178_dgmomglhqyhbjhmb_main-container":"","modalcontainer_5178_dgmomglhqyhbjhmb_like-card-container":"","modalcontainer_5178_dgmomglhqyhbjhmb_basic-form-component-ref":"","modalcontainer_5178_dgmomglhqyhbjhmb_detail-container":"","modalcontainer_5178_dgmomglhqyhbjhmb_detail-section":"","modalcontainer_5178_dgmomglhqyhbjhmb_Section/detail-section/mainTitle":"","modalcontainer_5178_dgmomglhqyhbjhmb_Section/detail-section/subTitle":"","modalcontainer_5178_dgmomglhqyhbjhmb_detail-tab":"","modalcontainer_5178_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmx-tab-page":"烘焙计划模板明细","modalcontainer_5178_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmx-component-ref":"","modalcontainer_5178_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmx-tab-toolbar":"","modalcontainer_5178_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmxAddButton":"新增","modalcontainer_5178_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmxRemoveButton":"删除","modalcontainer_5178_dgmomglhqyhbjhmb_basic-form-component":"","modalcontainer_5178_dgmomglhqyhbjhmb_basic-form-section":"","modalcontainer_5178_dgmomglhqyhbjhmb_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_5178_dgmomglhqyhbjhmb_Section/basic-form-section/subTitle":"","modalcontainer_5178_dgmomglhqyhbjhmb_basic-form-layout":"","modalcontainer_5178_dgmomglhqyhbjhmb_momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh":"仓库名称","modalcontainer_5178_dgmomglhqyhbjhmb_LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh/dialogTitle":"","modalcontainer_5178_dgmomglhqyhbjhmb_momTemplateName_ec3cd45c_cmuj":"模板名称","modalcontainer_5178_dgmomglhqyhbjhmb_TextBox/momTemplateName_ec3cd45c_cmuj/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmx-component":"","modalcontainer_5178_dgmomglhqyhbjhmb_dgmomglhqyhbjhmbmx-component-layout":"","modalcontainer_5178_dgmomglhqyhbjhmb_dataGrid_dgmomglhqyhbjhmbmx":"","modalcontainer_5178_dgmomglhqyhbjhmb_DataGrid/dataGrid_dgmomglhqyhbjhmbmx/lineNumberTitle":"","modalcontainer_5178_dgmomglhqyhbjhmb_DataGrid/dataGrid_dgmomglhqyhbjhmbmx/OperateEditButton":"编辑","modalcontainer_5178_dgmomglhqyhbjhmb_DataGrid/dataGrid_dgmomglhqyhbjhmbmx/OperateDeleteButton":"删除","modalcontainer_5178_dgmomglhqyhbjhmb_DataGrid/dataGrid_dgmomglhqyhbjhmbmx/OperateColumn":"操作","modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk":"物料编码","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe":"物料编码","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialCode_171653d9_ubpe/dialogTitle":"","modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt":"物料名称","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt/editor/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_j5s7":"物料名称","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialName_ade569fe_j5s7/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy":"牌号","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy/editor/momMaterialId_MomMaterialId_MomMark_763fa0e0_f09b":"牌号","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy/editor/TextBox/momMaterialId_MomMaterialId_MomMark_763fa0e0_f09b/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5":"规格","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5/editor/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_cs7g":"规格","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5/editor/TextBox/momMaterialId_MomMaterialId_MomSpecifications_71f393b8_cs7g/placeHolder":"","modalcontainer_5178_dgmomglhqyhbjhmb_momSafetyStock_dbb9665e_mrlg":"安全库存","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momSafetyStock_dbb9665e_mrlg/editor/momSafetyStock_dbb9665e_n7yw":"安全库存","modalcontainer_5178_dgmomglhqyhbjhmb_GridField/momSafetyStock_dbb9665e_mrlg/editor/NumberSpinner/momSafetyStock_dbb9665e_n7yw/placeHolder":""}};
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
          const versionKey = "dgmomglhqyhbjhmblist/" + langCode + ".json";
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
