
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymqtslcrk-front/tqckwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa/placeHolder":"","TextBox/momApplicant_7166b0e7_hw05/placeHolder":"","TextBox/momAssignmentGroup_4fd571d3_biuj/placeHolder":"","EnumField/momDocumentType_9ef40d24_p014/enumData/0":"申领入库","EnumField/momDocumentType_9ef40d24_p014/enumData/2":"退库","EnumField/momDocumentType_9ef40d24_p014/enumData/3":"借出","EnumField/momDocumentType_9ef40d24_p014/enumData/4":"借入","EnumField/momDocumentType_9ef40d24_p014/enumData/5":"报损","EnumField/momDocumentType_9ef40d24_p014/enumData/6":"报溢","EnumField/momDocumentType_9ef40d24_p014/enumData/7":"其他入库","momMaterialId_MomMaterialId_MomIsSpecialUse_246eea50_rof9":"是否专用","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_246eea50_rof9/enumData/0":"否","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_246eea50_rof9/enumData/1":"是","GridField/momJobNumber_9749537c_pnhq/editor/TextBox/momJobNumber_9749537c_6arg/placeHolder":"","GridField/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx/placeHolder":"","GridField/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx/dialogTitle":"","GridField/momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn/placeHolder":"","EnumField/momDocumentType_9ef40d24_p014/enumData/1":"申领出库","momHandledBy_fc8dbef5_zc14":"经手人","TextBox/momHandledBy_fc8dbef5_zc14/placeHolder":"","momApplicant_7166b0e7_hw05":"申请人","LookupEdit/momApplicant_7166b0e7_hw05/placeHolder":"","LookupEdit/momApplicant_7166b0e7_hw05/dialogTitle":"","LookupEdit/momApplicant_7166b0e7_2hkv/placeHolder":"","LookupEdit/momApplicant_7166b0e7_2hkv/dialogTitle":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_b84bd044_z1nm":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_b84bd044_z1nm/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_b84bd044_6jqw":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_b84bd044_z1nm/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_b84bd044_6jqw/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz/dialogTitle":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"其他出库维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","toolBarItem-cl1l":"存草稿","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","ljslcrkmx-tab-page":"申领出入库明细","ljslcrkmx-component-ref":"","ljslcrkmx-tab-toolbar":"","ljslcrkmxAddButton":"新增","ljslcrkmxRemoveButton":"删除","tabToolbarItem-kv7t":"按钮","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momNumber_bf915071_7mth":"单据编号","TextBox/momNumber_bf915071_7mth/placeHolder":"","momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa":"仓库名称","LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa/placeHolder":"","LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa/dialogTitle":"","momAssignmentGroup_4fd571d3_biuj":"所属作业组","LookupEdit/momAssignmentGroup_4fd571d3_biuj/placeHolder":"","LookupEdit/momAssignmentGroup_4fd571d3_biuj/dialogTitle":"","momApplicant_7166b0e7_2hkv":"申请人","TextBox/momApplicant_7166b0e7_2hkv/placeHolder":"","momDocumentType_9ef40d24_p014":"单据类型","EnumField/momDocumentType_9ef40d24_p014/placeHolder":"","EnumField/momDocumentType_9ef40d24_p014/enumData/8":"其他出库","EnumField/momDocumentType_9ef40d24_p014/enumData/9":"其他车间出库","momDocumentTime_a65bac13_u3je":"单据时间","DateBox/momDocumentTime_a65bac13_u3je/placeHolder":"","momNotes_246914f6_be28":"备注","MultiTextBox/momNotes_246914f6_be28/placeHolder":"","ljslcrkmx-component":"","ljslcrkmx-component-layout":"","dataGrid_ljslcrkmx":"","DataGrid/dataGrid_ljslcrkmx/lineNumberTitle":"","DataGrid/dataGrid_ljslcrkmx/OperateEditButton":"编辑","DataGrid/dataGrid_ljslcrkmx/OperateDeleteButton":"删除","DataGrid/dataGrid_ljslcrkmx/OperateColumn":"操作","momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg/editor/momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn/placeHolder":"","GridField/momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn/dialogTitle":"","momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7/editor/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx/placeHolder":"","momMaterialId_MomMaterialId_MomMark_b0466668_4z4d":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_b0466668_4z4d/editor/momMaterialId_MomMaterialId_MomMark_b0466668_ignu":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_b0466668_4z4d/editor/TextBox/momMaterialId_MomMaterialId_MomMark_b0466668_ignu/placeHolder":"","momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99":"单位","GridField/momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99/editor/momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_l2bk":"单位","GridField/momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99/editor/TextBox/momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_l2bk/placeHolder":"","momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs/editor/momMaterialId_MomMaterialId_MomSpecifications_971e63b3_t0n9":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs/editor/TextBox/momMaterialId_MomMaterialId_MomSpecifications_971e63b3_t0n9/placeHolder":"","momInspectionCode_694b0801_w8m2":"检验编码","GridField/momInspectionCode_694b0801_w8m2/editor/momInspectionCode_694b0801_57m8":"检验编码","GridField/momInspectionCode_694b0801_w8m2/editor/TextBox/momInspectionCode_694b0801_57m8/placeHolder":"","momPeriodValidity_653aaf90_jzk8":"有效期","GridField/momPeriodValidity_653aaf90_jzk8/editor/momPeriodValidity_653aaf90_0wnm":"有效期","GridField/momPeriodValidity_653aaf90_jzk8/editor/DateBox/momPeriodValidity_653aaf90_0wnm/placeHolder":"","momBakingCount_bd51b3d9_eljk":"烘焙次数","GridField/momBakingCount_bd51b3d9_eljk/editor/momBakingCount_bd51b3d9_xzj1":"烘焙次数","GridField/momBakingCount_bd51b3d9_eljk/editor/NumberSpinner/momBakingCount_bd51b3d9_xzj1/placeHolder":"","momBy1_61742e5d_299j":"实物库存","GridField/momBy1_61742e5d_299j/editor/momBy1_61742e5d_bfj5":"实物库存","GridField/momBy1_61742e5d_299j/editor/TextBox/momBy1_61742e5d_bfj5/placeHolder":"","momQuantity_5274269d_9o56":"出库数量","GridField/momQuantity_5274269d_9o56/editor/momQuantity_5274269d_2ija":"出库数量","GridField/momQuantity_5274269d_9o56/editor/NumberSpinner/momQuantity_5274269d_2ija/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_kncf":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_kncf/placeHolder":"","momIsSpecialUse_95bb842d_hq27":"是否专用","GridField/momIsSpecialUse_95bb842d_hq27/enumData/0":"否","GridField/momIsSpecialUse_95bb842d_hq27/enumData/1":"是","momJobNumber_9749537c_pnhq":"工号","GridField/momJobNumber_9749537c_pnhq/editor/momJobNumber_9749537c_6arg":"工号","GridField/momJobNumber_9749537c_pnhq/editor/LookupEdit/momJobNumber_9749537c_6arg/placeHolder":"","GridField/momJobNumber_9749537c_pnhq/editor/LookupEdit/momJobNumber_9749537c_6arg/dialogTitle":"","momComponentDrawing_d45c6f8a_t3ms":"部件图号","GridField/momComponentDrawing_d45c6f8a_t3ms/editor/momComponentDrawing_d45c6f8a_bu9y":"部件图号","GridField/momComponentDrawing_d45c6f8a_t3ms/editor/TextBox/momComponentDrawing_d45c6f8a_bu9y/placeHolder":"","momWorkOrderRemarks_2b76e3ac_05ag":"备注","GridField/momWorkOrderRemarks_2b76e3ac_05ag/editor/momWorkOrderRemarks_2b76e3ac_ek50":"备注","GridField/momWorkOrderRemarks_2b76e3ac_05ag/editor/TextBox/momWorkOrderRemarks_2b76e3ac_ek50/placeHolder":""}};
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
          const versionKey = "tqckwh/" + langCode + ".json";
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
