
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/gsshlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-container-vf0i":"","Section/query-scheme-container-vf0i/mainTitle":"","Section/query-scheme-container-vf0i/subTitle":"","query-scheme-vf0i":"默认筛选方案","QueryScheme/query-scheme-vf0i/2679efc7-0a14-432e-87c0-97a952fe9f82":"工号","QueryScheme/query-scheme-vf0i/2679efc7-0a14-432e-87c0-97a952fe9f82/placeHolder":"","QueryScheme/query-scheme-vf0i/5940f75f-ed69-42b4-ad27-cda06e4353df":"部件图号","QueryScheme/query-scheme-vf0i/5940f75f-ed69-42b4-ad27-cda06e4353df/placeHolder":"","QueryScheme/query-scheme-vf0i/2c5a006e-642c-4a6e-969f-121684145278":"零件图号","QueryScheme/query-scheme-vf0i/2c5a006e-642c-4a6e-969f-121684145278/placeHolder":"","QueryScheme/query-scheme-vf0i/249b50fd-1265-439d-8556-85d6f2d305dc":"工序名称","QueryScheme/query-scheme-vf0i/249b50fd-1265-439d-8556-85d6f2d305dc/placeHolder":"","QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f":"审核状态","QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/placeHolder":"","QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/0":"未审核","QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/1":"审核通过","QueryScheme/query-scheme-vf0i/ada282aa-10fc-414b-9722-68c39300376f/control/enumValues/2":"驳回","QueryScheme/query-scheme-vf0i/795fc190-f00e-4023-8203-16692ee2a376":"工序编码","QueryScheme/query-scheme-vf0i/795fc190-f00e-4023-8203-16692ee2a376/placeHolder":"","QueryScheme/query-scheme-vf0i/61592c71-ef06-410a-b6a7-00b360ef2609":"调整时间","QueryScheme/query-scheme-vf0i/61592c71-ef06-410a-b6a7-00b360ef2609/placeHolder":"","QueryScheme/query-scheme-vf0i/8fcf7df8-d078-4e0d-951d-bea6de2b01d0":"流程号","QueryScheme/query-scheme-vf0i/8fcf7df8-d078-4e0d-951d-bea6de2b01d0/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工时调整列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_3945":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_76pk":"工号","GridField/momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_76pk/editor/momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_z1du":"工号","GridField/momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_76pk/editor/TextBox/momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_z1du/placeHolder":"","momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_5x7t":"部件图号","GridField/momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_5x7t/editor/momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_j6ig":"部件图号","GridField/momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_5x7t/editor/TextBox/momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_j6ig/placeHolder":"","momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_qpcw":"工序名称","GridField/momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_qpcw/editor/momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_6nef":"工序名称","GridField/momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_qpcw/editor/TextBox/momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_6nef/placeHolder":"","momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_xfu0":"工序编码","GridField/momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_xfu0/editor/momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_dcdg":"工序编码","GridField/momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_xfu0/editor/TextBox/momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_dcdg/placeHolder":"","momCodeNumber_8fcf7df8_szyp":"流程号","GridField/momCodeNumber_8fcf7df8_szyp/editor/momCodeNumber_8fcf7df8_pa5r":"流程号","GridField/momCodeNumber_8fcf7df8_szyp/editor/TextBox/momCodeNumber_8fcf7df8_pa5r/placeHolder":"","momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_mshz":"零件图号","GridField/momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_mshz/editor/momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_x97y":"零件图号","GridField/momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_mshz/editor/TextBox/momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_x97y/placeHolder":"","momOriginalWorkHours_1f768632_02ml":"原始工时","GridField/momOriginalWorkHours_1f768632_02ml/editor/momOriginalWorkHours_1f768632_2yup":"原始工时","GridField/momOriginalWorkHours_1f768632_02ml/editor/NumberSpinner/momOriginalWorkHours_1f768632_2yup/placeHolder":"","momActualHour_64228e68_uc47":"调整工时","GridField/momActualHour_64228e68_uc47/editor/momActualHour_64228e68_esru":"调整工时","GridField/momActualHour_64228e68_uc47/editor/NumberSpinner/momActualHour_64228e68_esru/placeHolder":"","momAuditStatus_ada282aa_srkg":"审核状态","GridField/momAuditStatus_ada282aa_srkg/enumData/0":"未审核","GridField/momAuditStatus_ada282aa_srkg/enumData/1":"审核通过","GridField/momAuditStatus_ada282aa_srkg/enumData/2":"驳回","momAdjuster_MomAdjuster_Name_907624cd_x8il":"调整人","GridField/momAdjuster_MomAdjuster_Name_907624cd_x8il/editor/momAdjuster_MomAdjuster_Name_907624cd_jdgn":"调整人","GridField/momAdjuster_MomAdjuster_Name_907624cd_x8il/editor/TextBox/momAdjuster_MomAdjuster_Name_907624cd_jdgn/placeHolder":"","momAdjustTime_61592c71_6x6o":"调整时间","GridField/momAdjustTime_61592c71_6x6o/editor/momAdjustTime_61592c71_o2ya":"调整时间","GridField/momAdjustTime_61592c71_6x6o/editor/DateBox/momAdjustTime_61592c71_o2ya/placeHolder":"","momAuditUser_MomAuditUser_Name_faea4135_fevw":"审核人","GridField/momAuditUser_MomAuditUser_Name_faea4135_fevw/editor/momAuditUser_MomAuditUser_Name_faea4135_qsku":"审核人","GridField/momAuditUser_MomAuditUser_Name_faea4135_fevw/editor/TextBox/momAuditUser_MomAuditUser_Name_faea4135_qsku/placeHolder":"","momAuditTime_0934551c_hzzd":"审核时间","GridField/momAuditTime_0934551c_hzzd/editor/momAuditTime_0934551c_j9r7":"审核时间","GridField/momAuditTime_0934551c_hzzd/editor/DateBox/momAuditTime_0934551c_j9r7/placeHolder":"","modalcontainer_3945_gstzwh_query-scheme-container-ii9e":"","modalcontainer_3945_gstzwh_Section/query-scheme-container-ii9e/mainTitle":"","modalcontainer_3945_gstzwh_Section/query-scheme-container-ii9e/subTitle":"","modalcontainer_3945_gstzwh_query-scheme-ii9e":"默认筛选方案","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/875a0fda-074b-4ade-afcf-3882825a386f":"工号","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder":"","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/d8b46e3b-0f31-4e6e-8205-a84bf534fda1":"部件图号","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder":"","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/3b683989-3012-4b8f-bfd7-c2a58ebea042":"流程号","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder":"","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/0d619d23-fe77-4f55-bc80-2f7aa6f050af":"工序编码","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ii9e/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder":"","modalcontainer_3945_gstzwh_momActualHour_c88e7e27_4jbi":"调整工时","modalcontainer_3945_gstzwh_GridField/momActualHour_c88e7e27_4jbi/editor/momActualHour_c88e7e27_zqw7":"调整工时","modalcontainer_3945_gstzwh_GridField/momActualHour_c88e7e27_4jbi/editor/NumberSpinner/momActualHour_c88e7e27_zqw7/placeHolder":"","modalcontainer_3945_gstzwh_root-component":"","modalcontainer_3945_gstzwh_root-layout":"","modalcontainer_3945_gstzwh_query-scheme-container-ykat":"","modalcontainer_3945_gstzwh_Section/query-scheme-container-ykat/mainTitle":"","modalcontainer_3945_gstzwh_Section/query-scheme-container-ykat/subTitle":"","modalcontainer_3945_gstzwh_query-scheme-ykat":"默认筛选方案","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/filterText":"筛选","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f":"工号","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder":"","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1":"部件图号","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder":"","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af":"工序编码","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder":"","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042":"流程号","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder":"","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63":"工序名称","modalcontainer_3945_gstzwh_QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63/placeHolder":"","modalcontainer_3945_gstzwh_page-header":"","modalcontainer_3945_gstzwh_header-nav":"","modalcontainer_3945_gstzwh_header-title-container":"","modalcontainer_3945_gstzwh_page-header-title":"","modalcontainer_3945_gstzwh_title":"工时调整维护","modalcontainer_3945_gstzwh_page-header-toolbar":"","modalcontainer_3945_gstzwh_button-add":"新增","modalcontainer_3945_gstzwh_button-edit":"编辑","modalcontainer_3945_gstzwh_button-save":"保存","modalcontainer_3945_gstzwh_button-cancel":"取消","modalcontainer_3945_gstzwh_button-delete":"删除","modalcontainer_3945_gstzwh_page-main":"","modalcontainer_3945_gstzwh_data-grid-component-ref":"","modalcontainer_3945_gstzwh_data-grid-component":"","modalcontainer_3945_gstzwh_data-grid-section":"","modalcontainer_3945_gstzwh_Section/data-grid-section/mainTitle":"","modalcontainer_3945_gstzwh_Section/data-grid-section/subTitle":"","modalcontainer_3945_gstzwh_dataGrid":"","modalcontainer_3945_gstzwh_DataGrid/dataGrid/lineNumberTitle":"","modalcontainer_3945_gstzwh_DataGrid/dataGrid/OperateEditButton":"编辑","modalcontainer_3945_gstzwh_DataGrid/dataGrid/OperateDeleteButton":"删除","modalcontainer_3945_gstzwh_DataGrid/dataGrid/OperateColumn":"操作","modalcontainer_3945_gstzwh_jobNumber_875a0fda_q4lc":"工号","modalcontainer_3945_gstzwh_GridField/jobNumber_875a0fda_q4lc/editor/jobNumber_875a0fda_py5z":"工号","modalcontainer_3945_gstzwh_GridField/jobNumber_875a0fda_q4lc/editor/TextBox/jobNumber_875a0fda_py5z/placeHolder":"","modalcontainer_3945_gstzwh_partsDrawingNumber_d8b46e3b_qmeu":"部件图号","modalcontainer_3945_gstzwh_GridField/partsDrawingNumber_d8b46e3b_qmeu/editor/partsDrawingNumber_d8b46e3b_9nu9":"部件图号","modalcontainer_3945_gstzwh_GridField/partsDrawingNumber_d8b46e3b_qmeu/editor/TextBox/partsDrawingNumber_d8b46e3b_9nu9/placeHolder":"","modalcontainer_3945_gstzwh_componentDrawingNumber_df733ad2_tc2n":"零件图号","modalcontainer_3945_gstzwh_GridField/componentDrawingNumber_df733ad2_tc2n/editor/componentDrawingNumber_df733ad2_ebqt":"零件图号","modalcontainer_3945_gstzwh_GridField/componentDrawingNumber_df733ad2_tc2n/editor/TextBox/componentDrawingNumber_df733ad2_ebqt/placeHolder":"","modalcontainer_3945_gstzwh_momCodeNumber_3b683989_0gcd":"流程号","modalcontainer_3945_gstzwh_GridField/momCodeNumber_3b683989_0gcd/editor/momCodeNumber_3b683989_fl3k":"流程号","modalcontainer_3945_gstzwh_GridField/momCodeNumber_3b683989_0gcd/editor/TextBox/momCodeNumber_3b683989_fl3k/placeHolder":"","modalcontainer_3945_gstzwh_processNo_0d619d23_pcu7":"工序编码","modalcontainer_3945_gstzwh_GridField/processNo_0d619d23_pcu7/editor/processNo_0d619d23_itty":"工序编码","modalcontainer_3945_gstzwh_GridField/processNo_0d619d23_pcu7/editor/TextBox/processNo_0d619d23_itty/placeHolder":"","modalcontainer_3945_gstzwh_processName_0c73fd36_zzyw":"工序名称","modalcontainer_3945_gstzwh_GridField/processName_0c73fd36_zzyw/editor/processName_0c73fd36_ge90":"工序名称","modalcontainer_3945_gstzwh_GridField/processName_0c73fd36_zzyw/editor/TextBox/processName_0c73fd36_ge90/placeHolder":"","modalcontainer_3945_gstzwh_baseTotalManHour_7491b9bf_j26j":"原工时（min）","modalcontainer_3945_gstzwh_GridField/baseTotalManHour_7491b9bf_j26j/editor/baseTotalManHour_7491b9bf_benc":"原工时（min）","modalcontainer_3945_gstzwh_GridField/baseTotalManHour_7491b9bf_j26j/editor/NumberSpinner/baseTotalManHour_7491b9bf_benc/placeHolder":"","modalcontainer_3945_gstzwh_momActualHour_c88e7e27_g51i":"调整工时(min)","modalcontainer_3945_gstzwh_GridField/momActualHour_c88e7e27_g51i/editor/momActualHour_c88e7e27_rnxo":"调整工时(min)","modalcontainer_3945_gstzwh_GridField/momActualHour_c88e7e27_g51i/editor/NumberSpinner/momActualHour_c88e7e27_rnxo/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gsshlist/" + langCode + ".json";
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
