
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqypd-front/pdzxmxwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momCreateEdit_CreatedBy_617db9d8_ayjt":"创建人","GridField/momCreateEdit_CreatedBy_617db9d8_ayjt/editor/momCreateEdit_CreatedBy_617db9d8_xca6":"创建人","GridField/momCreateEdit_CreatedBy_617db9d8_ayjt/editor/TextBox/momCreateEdit_CreatedBy_617db9d8_xca6/placeHolder":"","momCreateEdit_CreatedOn_fc9ac41f_vk4j":"创建时间","GridField/momCreateEdit_CreatedOn_fc9ac41f_vk4j/editor/momCreateEdit_CreatedOn_fc9ac41f_7ok1":"创建时间","GridField/momCreateEdit_CreatedOn_fc9ac41f_vk4j/editor/DateBox/momCreateEdit_CreatedOn_fc9ac41f_7ok1/placeHolder":"","momCreateEdit_LastChangedBy_d81f02dc_xv82":"最后修改人","GridField/momCreateEdit_LastChangedBy_d81f02dc_xv82/editor/momCreateEdit_LastChangedBy_d81f02dc_3bco":"最后修改人","GridField/momCreateEdit_LastChangedBy_d81f02dc_xv82/editor/TextBox/momCreateEdit_LastChangedBy_d81f02dc_3bco/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity_051c54f8_9ozs":"可领用库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity_051c54f8_9ozs/editor/momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity_051c54f8_7ex4":"可领用库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity_051c54f8_9ozs/editor/NumberSpinner/momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity_051c54f8_7ex4/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_5108c077_mlrz":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_5108c077_mlrz/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_5108c077_wak9":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_5108c077_mlrz/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_5108c077_wak9/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_9svv":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_9svv/editor/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_1hvv":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_9svv/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_1hvv/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_57bb":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_57bb/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_gyld":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_57bb/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_gyld/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_3acz":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_3acz/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_uirj":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_3acz/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_uirj/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity_9de861db_gsde":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity_9de861db_gsde/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity_9de861db_fm6g":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity_9de861db_gsde/editor/DateBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity_9de861db_fm6g/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_jy0y":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_jy0y/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_old8":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_jy0y/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_old8/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_8d3f":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_8d3f/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_5qvj":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_8d3f/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_5qvj/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_4f29a859_ld1m":"实物库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_4f29a859_ld1m/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_4f29a859_sc7b":"实物库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_4f29a859_ld1m/editor/NumberSpinner/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_4f29a859_sc7b/placeHolder":"","momEmployeeId_MomEmployeeId_Name_b813c8ba_o302":"操作人员","GridField/momEmployeeId_MomEmployeeId_Name_b813c8ba_o302/editor/momEmployeeId_MomEmployeeId_Name_b813c8ba_0wob":"操作人员","GridField/momEmployeeId_MomEmployeeId_Name_b813c8ba_o302/editor/TextBox/momEmployeeId_MomEmployeeId_Name_b813c8ba_0wob/placeHolder":"","momInventoryTime_3a789b03_77j4":"盘点时间","GridField/momInventoryTime_3a789b03_77j4/editor/momInventoryTime_3a789b03_hopu":"盘点时间","GridField/momInventoryTime_3a789b03_77j4/editor/DateBox/momInventoryTime_3a789b03_hopu/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_5vu0":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_5vu0/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_5c6b":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_5vu0/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_e52d6cfd_5c6b/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-ihjl":"","Section/query-scheme-container-ihjl/mainTitle":"","Section/query-scheme-container-ihjl/subTitle":"","query-scheme-ihjl":"默认筛选方案","QueryScheme/query-scheme-ihjl/filterText":"筛选","QueryScheme/query-scheme-ihjl/891ec1dd-0a47-40e6-9583-0c64680b1bf0":"检验编码","QueryScheme/query-scheme-ihjl/891ec1dd-0a47-40e6-9583-0c64680b1bf0/placeHolder":"","QueryScheme/query-scheme-ihjl/187902f9-754f-452c-b9b2-f3b3db7c112b":"货位","QueryScheme/query-scheme-ihjl/187902f9-754f-452c-b9b2-f3b3db7c112b/placeHolder":"","QueryScheme/query-scheme-ihjl/d63a843a-926c-4228-b197-493a599ea61e":"规格","QueryScheme/query-scheme-ihjl/d63a843a-926c-4228-b197-493a599ea61e/placeHolder":"","QueryScheme/query-scheme-ihjl/bcbe0610-0f05-4cb1-b9e2-7d1db9408e44":"牌号","QueryScheme/query-scheme-ihjl/bcbe0610-0f05-4cb1-b9e2-7d1db9408e44/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"盘点执行维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp/editor/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_7dmt":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_7dmt/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_ioxl":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj/editor/DateBox/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_ioxl/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt/editor/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_608d":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_608d/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_b7rc":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_b7rc/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_brf0":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_brf0/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_doew":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_doew/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_l0hf":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_l0hf/placeHolder":"","momPhysicalInventory_ee706132_e5gh":"实物库存","GridField/momPhysicalInventory_ee706132_e5gh/editor/momPhysicalInventory_ee706132_bgmq":"实物库存","GridField/momPhysicalInventory_ee706132_e5gh/editor/NumberSpinner/momPhysicalInventory_ee706132_bgmq/placeHolder":"","momInventoryNumber_b69367f3_pngc":"盘点数量","GridField/momInventoryNumber_b69367f3_pngc/editor/momInventoryNumber_b69367f3_q347":"盘点数量","GridField/momInventoryNumber_b69367f3_pngc/editor/NumberSpinner/momInventoryNumber_b69367f3_q347/placeHolder":"","profitLossFigures_3a1dbb30_ubp9":"盈亏数","GridField/profitLossFigures_3a1dbb30_ubp9/editor/profitLossFigures_3a1dbb30_h6p6":"盈亏数","GridField/profitLossFigures_3a1dbb30_ubp9/editor/NumberSpinner/profitLossFigures_3a1dbb30_h6p6/placeHolder":"","momInventoryTime_3a789b03_sfna":"盘点时间","GridField/momInventoryTime_3a789b03_sfna/editor/momInventoryTime_3a789b03_hnyf":"盘点时间","GridField/momInventoryTime_3a789b03_sfna/editor/DateBox/momInventoryTime_3a789b03_hnyf/placeHolder":""}};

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
          const versionKey = "pdzxmxwh/" + langCode + ".json";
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
