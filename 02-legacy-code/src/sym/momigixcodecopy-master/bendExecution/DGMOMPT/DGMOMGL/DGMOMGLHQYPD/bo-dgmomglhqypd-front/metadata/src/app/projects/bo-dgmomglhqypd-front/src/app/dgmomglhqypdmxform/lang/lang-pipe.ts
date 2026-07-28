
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqypd-front/dgmomglhqypdmxform/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momEmployeeId_63371300_ktr0":"操作人员","GridField/momEmployeeId_63371300_ktr0/editor/momEmployeeId_63371300_4da9":"操作人员","GridField/momEmployeeId_63371300_ktr0/editor/TextBox/momEmployeeId_63371300_4da9/placeHolder":"","toolBarItem-4ehy":"按钮","momEmployeeId_MomEmployeeId_Name_96a5b5d7_ckkh":"操作人员","GridField/momEmployeeId_MomEmployeeId_Name_96a5b5d7_ckkh/editor/momEmployeeId_MomEmployeeId_Name_96a5b5d7_q3md":"操作人员","GridField/momEmployeeId_MomEmployeeId_Name_96a5b5d7_ckkh/editor/TextBox/momEmployeeId_MomEmployeeId_Name_96a5b5d7_q3md/placeHolder":"","momInventoryTime_8bb87e2b_zz7l":"盘点时间","GridField/momInventoryTime_8bb87e2b_zz7l/editor/momInventoryTime_8bb87e2b_zo6k":"盘点时间","GridField/momInventoryTime_8bb87e2b_zz7l/editor/DateBox/momInventoryTime_8bb87e2b_zo6k/placeHolder":"","momCreateEdit_LastChangedOn_8fdf93cc_257y":"最后修改时间","GridField/momCreateEdit_LastChangedOn_8fdf93cc_257y/editor/momCreateEdit_LastChangedOn_8fdf93cc_48i1":"最后修改时间","GridField/momCreateEdit_LastChangedOn_8fdf93cc_257y/editor/DateBox/momCreateEdit_LastChangedOn_8fdf93cc_48i1/placeHolder":"","query-scheme-container-oghq":"","Section/query-scheme-container-oghq/mainTitle":"","Section/query-scheme-container-oghq/subTitle":"","query-scheme-oghq":"默认筛选方案","QueryScheme/query-scheme-oghq/filterText":"筛选","QueryScheme/query-scheme-oghq/893c792a-6ae2-4d02-a2ab-bbbbc3da4593":"上级对象主键","QueryScheme/query-scheme-oghq/893c792a-6ae2-4d02-a2ab-bbbbc3da4593/placeHolder":"","query-scheme-container-fap3":"","Section/query-scheme-container-fap3/mainTitle":"","Section/query-scheme-container-fap3/subTitle":"","query-scheme-fap3":"默认筛选方案","QueryScheme/query-scheme-fap3/filterText":"筛选","QueryScheme/query-scheme-fap3/893c792a-6ae2-4d02-a2ab-bbbbc3da4593":"上级对象主键","QueryScheme/query-scheme-fap3/893c792a-6ae2-4d02-a2ab-bbbbc3da4593/placeHolder":"","momInventoryNumber_9edfb559_hp25":"盘点数量","GridField/momInventoryNumber_9edfb559_hp25/editor/momInventoryNumber_9edfb559_gc7a":"盘点数量","GridField/momInventoryNumber_9edfb559_hp25/editor/NumberSpinner/momInventoryNumber_9edfb559_gc7a/placeHolder":"","profitLossFigures_ce8f9c21_dgwk":"盈亏数","GridField/profitLossFigures_ce8f9c21_dgwk/editor/profitLossFigures_ce8f9c21_dasf":"盈亏数","GridField/profitLossFigures_ce8f9c21_dgwk/editor/NumberSpinner/profitLossFigures_ce8f9c21_dasf/placeHolder":"","momInventoryTime_8bb87e2b_j0p8":"盘点时间","GridField/momInventoryTime_8bb87e2b_j0p8/editor/momInventoryTime_8bb87e2b_xh0v":"盘点时间","GridField/momInventoryTime_8bb87e2b_j0p8/editor/DateBox/momInventoryTime_8bb87e2b_xh0v/placeHolder":"","momInventoryNumber_1eec20dc_r3js":"盘点数量","GridField/momInventoryNumber_1eec20dc_r3js/editor/momInventoryNumber_1eec20dc_m3lc":"盘点数量","GridField/momInventoryNumber_1eec20dc_r3js/editor/NumberSpinner/momInventoryNumber_1eec20dc_m3lc/placeHolder":"","profitLossFigures_c2e8d252_5ncs":"盈亏数","GridField/profitLossFigures_c2e8d252_5ncs/editor/profitLossFigures_c2e8d252_bwwf":"盈亏数","GridField/profitLossFigures_c2e8d252_5ncs/editor/NumberSpinner/profitLossFigures_c2e8d252_bwwf/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_dbfa488b_j7aq":"实物库存old","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_dbfa488b_j7aq/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_dbfa488b_splb":"实物库存old","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_dbfa488b_j7aq/editor/NumberSpinner/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_dbfa488b_splb/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_148b15be_5bgv":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_148b15be_5bgv/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_148b15be_0unn":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_148b15be_5bgv/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_148b15be_0unn/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_56d47b93_cxev":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_56d47b93_cxev/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_56d47b93_1v4l":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_56d47b93_cxev/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_56d47b93_1v4l/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"盘点明细表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-a726":"666","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_joss":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_joss/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu/editor/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_l6sr":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_l6sr/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_0wbx":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_0wbx/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_b4t3":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_b4t3/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq/editor/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_1r8g":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_1r8g/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_zuik":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh/editor/DateBox/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_zuik/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_607y":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_607y/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_nmzs":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_nmzs/placeHolder":"","momPhysicalInventory_94fff282_1b8m":"实物库存","GridField/momPhysicalInventory_94fff282_1b8m/editor/momPhysicalInventory_94fff282_syzg":"实物库存","GridField/momPhysicalInventory_94fff282_1b8m/editor/NumberSpinner/momPhysicalInventory_94fff282_syzg/placeHolder":"","momInventoryNumber_cf342783_c4yc":"盘点数量","GridField/momInventoryNumber_cf342783_c4yc/editor/momInventoryNumber_cf342783_8lmw":"盘点数量","GridField/momInventoryNumber_cf342783_c4yc/editor/NumberSpinner/momInventoryNumber_cf342783_8lmw/placeHolder":"","profitLossFigures_27d6bb9f_5lva":"盈亏数","GridField/profitLossFigures_27d6bb9f_5lva/editor/profitLossFigures_27d6bb9f_cfux":"盈亏数","GridField/profitLossFigures_27d6bb9f_5lva/editor/NumberSpinner/profitLossFigures_27d6bb9f_cfux/placeHolder":"","momCreateEdit_LastChangedBy_37b2c35d_gnad":"盘点人","GridField/momCreateEdit_LastChangedBy_37b2c35d_gnad/editor/momCreateEdit_LastChangedBy_37b2c35d_1kqy":"盘点人","GridField/momCreateEdit_LastChangedBy_37b2c35d_gnad/editor/TextBox/momCreateEdit_LastChangedBy_37b2c35d_1kqy/placeHolder":"","momCreateEdit_LastChangedOn_8fdf93cc_wbes":"盘点时间","GridField/momCreateEdit_LastChangedOn_8fdf93cc_wbes/editor/momCreateEdit_LastChangedOn_8fdf93cc_8bwn":"盘点时间","GridField/momCreateEdit_LastChangedOn_8fdf93cc_wbes/editor/DateBox/momCreateEdit_LastChangedOn_8fdf93cc_8bwn/placeHolder":""}};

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
          const versionKey = "dgmomglhqypdmxform/" + langCode + ".json";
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
