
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/dgmomglhqyckyjpzcard/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"toolBarItem-taql":"按钮","GridField/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8/editor/TextBox/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_vp7k/placeHolder":"","QueryScheme/query-scheme-b4ra/2e7cad8c-150f-4b3b-86d8-0111f9bdb965":"仓库名称","QueryScheme/query-scheme-b4ra/2e7cad8c-150f-4b3b-86d8-0111f9bdb965/placeHolder":"","GridField/momInventoryUpperLimit_a4156454_4iss/editor/TextBox/momInventoryUpperLimit_a4156454_wf4d/placeHolder":"","GridField/momInventoryUpperLimit_a4156454_4iss/editor/NumericBox/momInventoryUpperLimit_a4156454_wf4d/placeHolder":"","GridField/momInventoryLowerLimit_e3313f8e_wc98/editor/TextBox/momInventoryLowerLimit_e3313f8e_97ql/placeHolder":"","GridField/momInventoryLowerLimit_e3313f8e_wc98/editor/NumericBox/momInventoryLowerLimit_e3313f8e_97ql/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-b4ra":"","Section/query-scheme-container-b4ra/mainTitle":"","Section/query-scheme-container-b4ra/subTitle":"","query-scheme-b4ra":"默认筛选方案","QueryScheme/query-scheme-b4ra/filterText":"筛选","QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76":"配置状态","QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/placeHolder":"","QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/control/enumValues/0":"未配置","QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/control/enumValues/1":"已配置","QueryScheme/query-scheme-b4ra/d9c8240c-ec01-461f-b22d-780748b052c1":"牌号","QueryScheme/query-scheme-b4ra/d9c8240c-ec01-461f-b22d-780748b052c1/placeHolder":"","QueryScheme/query-scheme-b4ra/d4d5c163-207b-4671-82a0-835639f6da58":"仓库名称","QueryScheme/query-scheme-b4ra/d4d5c163-207b-4671-82a0-835639f6da58/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"库存预警配置页面","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8":"仓库名称","GridField/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8/editor/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_vp7k":"仓库名称","GridField/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8/editor/LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_vp7k/placeHolder":"","GridField/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8/editor/LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_vp7k/dialogTitle":"","momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq/editor/momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_nnd4":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_nnd4/placeHolder":"","momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl/editor/momMaterialId_MomMaterialId_MomMaterialName_81edd53d_027n":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialName_81edd53d_027n/placeHolder":"","momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7/editor/momMaterialId_MomMaterialId_MomMark_d9c8240c_0htd":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7/editor/TextBox/momMaterialId_MomMaterialId_MomMark_d9c8240c_0htd/placeHolder":"","momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm/editor/momMaterialId_MomMaterialId_MomSpecifications_0b960e32_dwfl":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm/editor/TextBox/momMaterialId_MomMaterialId_MomSpecifications_0b960e32_dwfl/placeHolder":"","momInventoryUpperLimit_a4156454_4iss":"库存上限","GridField/momInventoryUpperLimit_a4156454_4iss/editor/momInventoryUpperLimit_a4156454_wf4d":"库存上限","GridField/momInventoryUpperLimit_a4156454_4iss/editor/NumberSpinner/momInventoryUpperLimit_a4156454_wf4d/placeHolder":"","momInventoryLowerLimit_e3313f8e_wc98":"库存下限","GridField/momInventoryLowerLimit_e3313f8e_wc98/editor/momInventoryLowerLimit_e3313f8e_97ql":"库存下限","GridField/momInventoryLowerLimit_e3313f8e_wc98/editor/NumberSpinner/momInventoryLowerLimit_e3313f8e_97ql/placeHolder":"","momConfigurationState_0d819bdc_jf9v":"配置状态","GridField/momConfigurationState_0d819bdc_jf9v/enumData/0":"未配置","GridField/momConfigurationState_0d819bdc_jf9v/enumData/1":"已配置"}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyckyjpzcard/" + langCode + ".json";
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
