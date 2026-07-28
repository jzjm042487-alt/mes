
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymqtslcrk-front/qthcrkwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60/placeHolder":"","momReportLossesType_f551c5ef_fsbw":"报损类型","EnumField/momReportLossesType_f551c5ef_fsbw/placeHolder":"","EnumField/momReportLossesType_f551c5ef_fsbw/enumData/0":"盘点报废","EnumField/momReportLossesType_f551c5ef_fsbw/enumData/1":"盘点报溢","EnumField/momReportLossesType_f551c5ef_fsbw/enumData/2":"超期报废","EnumField/momReportLossesType_f551c5ef_fsbw/enumData/3":"正常报溢","EnumField/momReportLossesType_f551c5ef_fsbw/enumData/4":"正常报损","TextBox/momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28/placeHolder":"","TextBox/momAssignmentGroup_e759e862_od0p/placeHolder":"","GridField/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_lbqm/editor/TextBox/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_zp4y/placeHolder":"","momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_lbqm":"货位","GridField/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_lbqm/editor/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_zp4y":"货位","GridField/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_lbqm/editor/LookupEdit/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_zp4y/placeHolder":"","GridField/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_lbqm/editor/LookupEdit/momTranshipmentHW_MomTranshipmentHW_MomGoodsAllocation_3fd0b0c3_zp4y/dialogTitle":"","momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName_44beb43c_wqf8":"库区名称","GridField/momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName_44beb43c_wqf8/editor/momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName_44beb43c_phnx":"库区名称","GridField/momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName_44beb43c_wqf8/editor/TextBox/momTranshipmentKQ_MomTranshipmentKQ_MomReservoirAreaName_44beb43c_phnx/placeHolder":"","TextBox/momNotes_e4b70244_t22c/placeHolder":"","LookupEdit/momHandledBy_75081be9_fryc/placeHolder":"","LookupEdit/momHandledBy_75081be9_fryc/dialogTitle":"","TextBox/momApplicant_3b98953c_3u1r/placeHolder":"","EnumField/momDocumentType_032e4038_rx05/enumData/1":"申领出库","EnumField/momDocumentType_032e4038_rx05/enumData/2":"退库","EnumField/momDocumentType_032e4038_rx05/enumData/3":"借出","EnumField/momDocumentType_032e4038_rx05/enumData/4":"借入","EnumField/momDocumentType_032e4038_rx05/enumData/5":"报损","EnumField/momDocumentType_032e4038_rx05/enumData/6":"报溢","EnumField/momDocumentType_032e4038_rx05/enumData/8":"其他出库","EnumField/momDocumentType_032e4038_rx05/enumData/9":"转运","EnumField/momDocumentType_032e4038_rx05/enumData/0":"申领入库","momHandledBy_75081be9_fryc":"经手人","TextBox/momHandledBy_75081be9_fryc/placeHolder":"","momAssignmentGroup_e759e862_od0p":"所属作业组","LookupEdit/momAssignmentGroup_e759e862_od0p/placeHolder":"","LookupEdit/momAssignmentGroup_e759e862_od0p/dialogTitle":"","GridField/momJobNumber_a4ae188b_xni0/editor/LookupEdit/momJobNumber_a4ae188b_p8yp/placeHolder":"","GridField/momJobNumber_a4ae188b_xni0/editor/LookupEdit/momJobNumber_a4ae188b_p8yp/dialogTitle":"","GridField/momJobNumber_a4ae188b_xni0/editor/TextBox/momJobNumber_a4ae188b_p8yp/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"其他焊材入库维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"提交","button-cancel":"取消","toolBarItem-6b9b":"存草稿","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","ljslcrkmx-tab-page":"申领出入库明细","ljslcrkmx-component-ref":"","ljslcrkmx-tab-toolbar":"","ljslcrkmxAddButton":"新增","ljslcrkmxRemoveButton":"删除","tabToolbarItem-yb99":"按钮","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momNumber_576412d1_vxkm":"单据编号","TextBox/momNumber_576412d1_vxkm/placeHolder":"","momDocumentTime_0a6e844b_jybw":"单据时间","DateBox/momDocumentTime_0a6e844b_jybw/placeHolder":"","momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28":"仓库名称","LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28/placeHolder":"","LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28/dialogTitle":"","momApplicant_3b98953c_3u1r":"申请人","LookupEdit/momApplicant_3b98953c_3u1r/placeHolder":"","LookupEdit/momApplicant_3b98953c_3u1r/dialogTitle":"","momDocumentType_032e4038_rx05":"单据类型","EnumField/momDocumentType_032e4038_rx05/placeHolder":"","EnumField/momDocumentType_032e4038_rx05/enumData/7":"其他入库","momNotes_e4b70244_t22c":"备注","MultiTextBox/momNotes_e4b70244_t22c/placeHolder":"","ljslcrkmx-component":"","ljslcrkmx-component-layout":"","dataGrid_ljslcrkmx":"","DataGrid/dataGrid_ljslcrkmx/lineNumberTitle":"","DataGrid/dataGrid_ljslcrkmx/OperateEditButton":"编辑","DataGrid/dataGrid_ljslcrkmx/OperateDeleteButton":"删除","DataGrid/dataGrid_ljslcrkmx/OperateColumn":"操作","momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt/editor/momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60/placeHolder":"","GridField/momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialName_510cd790_gr60/dialogTitle":"","momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi/editor/momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_5op8":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_5op8/placeHolder":"","momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f/editor/momMaterialId_MomMaterialId_MomMark_a9deeb5f_s5fs":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f/editor/TextBox/momMaterialId_MomMaterialId_MomMark_a9deeb5f_s5fs/placeHolder":"","momInspectionCode_a3fa103a_i4la":"检验编码","GridField/momInspectionCode_a3fa103a_i4la/editor/momInspectionCode_a3fa103a_b49w":"检验编码","GridField/momInspectionCode_a3fa103a_i4la/editor/TextBox/momInspectionCode_a3fa103a_b49w/placeHolder":"","momPeriodValidity_335754bd_ensv":"有效期","GridField/momPeriodValidity_335754bd_ensv/editor/momPeriodValidity_335754bd_l97m":"有效期","GridField/momPeriodValidity_335754bd_ensv/editor/DateBox/momPeriodValidity_335754bd_l97m/placeHolder":"","momBakingCount_2ee298ac_qhrp":"烘焙次数","GridField/momBakingCount_2ee298ac_qhrp/editor/momBakingCount_2ee298ac_0gih":"烘焙次数","GridField/momBakingCount_2ee298ac_qhrp/editor/NumberSpinner/momBakingCount_2ee298ac_0gih/placeHolder":"","momQuantity_77d9f688_rmcq":"入库数量","GridField/momQuantity_77d9f688_rmcq/editor/momQuantity_77d9f688_3d4w":"入库数量","GridField/momQuantity_77d9f688_rmcq/editor/NumberSpinner/momQuantity_77d9f688_3d4w/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29/placeHolder":"","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um/editor/LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_uz29/dialogTitle":"","momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh/editor/momMaterialId_MomMaterialId_MomSpecifications_cd59270c_pqu2":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh/editor/TextBox/momMaterialId_MomMaterialId_MomSpecifications_cd59270c_pqu2/placeHolder":"","momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif":"单位","GridField/momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif/editor/momMaterialId_MomMaterialId_MomUnit_5fc14fd2_7r73":"单位","GridField/momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif/editor/TextBox/momMaterialId_MomMaterialId_MomUnit_5fc14fd2_7r73/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_5q4t":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_5q4t/placeHolder":"","momIsSpecialUse_5b223a25_xcox":"是否专用","GridField/momIsSpecialUse_5b223a25_xcox/enumData/0":"否","GridField/momIsSpecialUse_5b223a25_xcox/enumData/1":"是","momJobNumber_a4ae188b_xni0":"工号","GridField/momJobNumber_a4ae188b_xni0/editor/momJobNumber_a4ae188b_p8yp":"工号","GridField/momJobNumber_a4ae188b_xni0/editor/MultiTextBox/momJobNumber_a4ae188b_p8yp/placeHolder":"","momComponentDrawing_4a4c2665_njur":"部件图号","GridField/momComponentDrawing_4a4c2665_njur/editor/momComponentDrawing_4a4c2665_9yoo":"部件图号","GridField/momComponentDrawing_4a4c2665_njur/editor/TextBox/momComponentDrawing_4a4c2665_9yoo/placeHolder":"","momWorkOrderRemarks_22eb2b85_11wa":"备注","GridField/momWorkOrderRemarks_22eb2b85_11wa/editor/momWorkOrderRemarks_22eb2b85_3lfy":"备注","GridField/momWorkOrderRemarks_22eb2b85_11wa/editor/TextBox/momWorkOrderRemarks_22eb2b85_3lfy/placeHolder":""}};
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
          const versionKey = "qthcrkwh/" + langCode + ".json";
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
