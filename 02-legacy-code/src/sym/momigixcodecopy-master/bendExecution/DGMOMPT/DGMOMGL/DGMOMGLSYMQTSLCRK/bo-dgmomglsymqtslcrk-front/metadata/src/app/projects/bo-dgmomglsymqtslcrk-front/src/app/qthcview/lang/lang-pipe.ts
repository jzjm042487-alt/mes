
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymqtslcrk-front/qthcview/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momJobNumber_bac53c7d_ku76":"工号","TextBox/momJobNumber_bac53c7d_ku76/placeHolder":"","momIsSpecialUse_e3985f38_6716":"是否专用","GridField/momIsSpecialUse_e3985f38_6716/enumData/0":"否","GridField/momIsSpecialUse_e3985f38_6716/enumData/1":"是","momMaterialId_MomMaterialId_MomIsSpecialUse_22363e2f_4jwu":"是否专用","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_22363e2f_4jwu/enumData/0":"否","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_22363e2f_4jwu/enumData/1":"是","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"查看详情","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","ljslcrkmx-tab-page":"申领出入库明细","ljslcrkmx-component-ref":"","ljslcrkmx-tab-toolbar":"","ljslcrkmxAddButton":"新增","ljslcrkmxRemoveButton":"删除","tabToolbarItem-hlyy":"红冲","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momNumber_eb1d41d6_y7r1":"单据编号","TextBox/momNumber_eb1d41d6_y7r1/placeHolder":"","momDocumentTime_c4f73591_tnah":"单据时间","DateBox/momDocumentTime_c4f73591_tnah/placeHolder":"","momWarehouse_MomWarehouse_MomWarehouseName_824183ac_ccmt":"仓库名称","TextBox/momWarehouse_MomWarehouse_MomWarehouseName_824183ac_ccmt/placeHolder":"","momHandledBy_7e8cb9df_ie8s":"经手人","TextBox/momHandledBy_7e8cb9df_ie8s/placeHolder":"","momApplicant_aa975653_4q6u":"申请人","TextBox/momApplicant_aa975653_4q6u/placeHolder":"","momAssignmentGroup_56ccd1f8_wsnf":"所属作业组","TextBox/momAssignmentGroup_56ccd1f8_wsnf/placeHolder":"","ljslcrkmx-component":"","ljslcrkmx-component-layout":"","dataGrid_ljslcrkmx":"","DataGrid/dataGrid_ljslcrkmx/lineNumberTitle":"","DataGrid/dataGrid_ljslcrkmx/OperateEditButton":"编辑","DataGrid/dataGrid_ljslcrkmx/OperateDeleteButton":"删除","DataGrid/dataGrid_ljslcrkmx/OperateColumn":"操作","momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3/editor/momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_hkb1":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_hkb1/placeHolder":"","momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4/editor/momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_3n90":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_3n90/placeHolder":"","momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8/editor/momMaterialId_MomMaterialId_MomMark_f50cd9aa_okrm":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8/editor/TextBox/momMaterialId_MomMaterialId_MomMark_f50cd9aa_okrm/placeHolder":"","momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw/editor/momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_3j1x":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw/editor/TextBox/momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_3j1x/placeHolder":"","momMaterialId_MomMaterialId_MomUnit_f7893555_ayew":"单位","GridField/momMaterialId_MomMaterialId_MomUnit_f7893555_ayew/editor/momMaterialId_MomMaterialId_MomUnit_f7893555_2tfd":"单位","GridField/momMaterialId_MomMaterialId_MomUnit_f7893555_ayew/editor/TextBox/momMaterialId_MomMaterialId_MomUnit_f7893555_2tfd/placeHolder":"","momIsSpecialUse_e3985f38_abdf":"是否专用","GridField/momIsSpecialUse_e3985f38_abdf/enumData/0":"否","GridField/momIsSpecialUse_e3985f38_abdf/enumData/1":"是","momQuantity_6900b555_5h0y":"出入库数量","GridField/momQuantity_6900b555_5h0y/editor/momQuantity_6900b555_lewo":"出入库数量","GridField/momQuantity_6900b555_5h0y/editor/NumberSpinner/momQuantity_6900b555_lewo/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_dl69":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_dl69/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_hfo1":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_hfo1/placeHolder":"","momInspectionCode_7f8eefd1_902g":"检验编码","GridField/momInspectionCode_7f8eefd1_902g/editor/momInspectionCode_7f8eefd1_m9yp":"检验编码","GridField/momInspectionCode_7f8eefd1_902g/editor/TextBox/momInspectionCode_7f8eefd1_m9yp/placeHolder":"","momPeriodValidity_bb2f8aa1_qxe7":"有效期","GridField/momPeriodValidity_bb2f8aa1_qxe7/editor/momPeriodValidity_bb2f8aa1_vei6":"有效期","GridField/momPeriodValidity_bb2f8aa1_qxe7/editor/DateBox/momPeriodValidity_bb2f8aa1_vei6/placeHolder":"","momBakingCount_c19fcca5_el2z":"烘焙次数","GridField/momBakingCount_c19fcca5_el2z/editor/momBakingCount_c19fcca5_8zru":"烘焙次数","GridField/momBakingCount_c19fcca5_el2z/editor/NumberSpinner/momBakingCount_c19fcca5_8zru/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglsymqtslcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "qthcview/" + langCode + ".json";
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
