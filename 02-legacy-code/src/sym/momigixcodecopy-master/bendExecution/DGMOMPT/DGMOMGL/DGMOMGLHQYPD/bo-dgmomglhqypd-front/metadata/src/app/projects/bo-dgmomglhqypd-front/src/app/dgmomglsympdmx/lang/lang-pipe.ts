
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqypd-front/dgmomglsympdmx/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_9149fa34_kirh":"超期时间","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_9149fa34_kirh/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_9149fa34_040n":"超期时间","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_9149fa34_kirh/editor/DateBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime_9149fa34_040n/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_5e8035c5_8685":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_5e8035c5_8685/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_5e8035c5_idlp":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_5e8035c5_8685/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode_5e8035c5_idlp/placeHolder":"","profitLossFigures_30c3c703_twvr":"盈亏数","GridField/profitLossFigures_30c3c703_twvr/editor/profitLossFigures_30c3c703_8ix4":"盈亏数","GridField/profitLossFigures_30c3c703_twvr/editor/NumberSpinner/profitLossFigures_30c3c703_8ix4/placeHolder":"","query-scheme-container-9i1e":"","Section/query-scheme-container-9i1e/mainTitle":"","Section/query-scheme-container-9i1e/subTitle":"","query-scheme-9i1e":"默认筛选方案","QueryScheme/query-scheme-9i1e/filterText":"筛选","QueryScheme/query-scheme-9i1e/cca7a3f9-5b88-4e42-8635-fda170c140b2":"上级对象主键","QueryScheme/query-scheme-9i1e/cca7a3f9-5b88-4e42-8635-fda170c140b2/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_60047bbe_8tm4":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_60047bbe_8tm4/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_60047bbe_9aga":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_60047bbe_8tm4/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirArea_MomReservoirAreaName_60047bbe_9aga/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_87907469_0zmj":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_87907469_0zmj/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_87907469_r3b5":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_87907469_0zmj/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_87907469_r3b5/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"盘点任务明细","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-delete":"删除","toolBarItem-drpk":"报溢报损","button-cancel":"取消","toolBarItem-r9oa":"按钮","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_jt0r":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_jt0r/editor/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_9fxi":"货位","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_jt0r/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_9fxi/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_8zyo":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_8zyo/editor/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_4lmr":"库区名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_8zyo/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_4lmr/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_aoh2":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_aoh2/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_t1k5":"物料编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_aoh2/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_t1k5/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_ahsg":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_ahsg/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_57ve":"物料名称","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_ahsg/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_57ve/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_fowj":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_fowj/editor/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_bduf":"检验编码","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_fowj/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_bduf/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_6fqc":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_6fqc/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_lpqs":"有效期","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_6fqc/editor/DateBox/momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_lpqs/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_ui48":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_ui48/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_wo42":"规格","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_ui48/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_wo42/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_it4j":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_it4j/editor/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_94f9":"牌号","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_it4j/editor/TextBox/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_94f9/placeHolder":"","momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_d6vs":"实物库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_d6vs/editor/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_u9r8":"实物库存","GridField/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_d6vs/editor/NumberSpinner/momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_u9r8/placeHolder":"","momInventoryNumber_df169cd4_1azr":"盘点数量","GridField/momInventoryNumber_df169cd4_1azr/editor/momInventoryNumber_df169cd4_o4x0":"盘点数量","GridField/momInventoryNumber_df169cd4_1azr/editor/NumberSpinner/momInventoryNumber_df169cd4_o4x0/placeHolder":"","profitLossFigures_6e878594_dtcv":"盈亏数","GridField/profitLossFigures_6e878594_dtcv/editor/profitLossFigures_6e878594_h37a":"盈亏数","GridField/profitLossFigures_6e878594_dtcv/editor/NumberSpinner/profitLossFigures_6e878594_h37a/placeHolder":"","momEmployeeId_MomEmployeeId_Name_7b392d84_h2md":"操作人员","GridField/momEmployeeId_MomEmployeeId_Name_7b392d84_h2md/editor/momEmployeeId_MomEmployeeId_Name_7b392d84_nh5z":"操作人员","GridField/momEmployeeId_MomEmployeeId_Name_7b392d84_h2md/editor/TextBox/momEmployeeId_MomEmployeeId_Name_7b392d84_nh5z/placeHolder":"","momInventoryTime_379cb292_7lej":"盘点时间","GridField/momInventoryTime_379cb292_7lej/editor/momInventoryTime_379cb292_mw4a":"盘点时间","GridField/momInventoryTime_379cb292_7lej/editor/DateBox/momInventoryTime_379cb292_mw4a/placeHolder":""}};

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
          const versionKey = "dgmomglsympdmx/" + langCode + ".json";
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
