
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljjyhhlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momNotNumber_ff20bfd7_m31c/editor/TextBox/momNotNumber_ff20bfd7_wjkk/placeHolder":"","momReturnNumber_4773a0d5_lak4":"带还回数量","GridField/momReturnNumber_4773a0d5_lak4/editor/momReturnNumber_4773a0d5_4t4u":"带还回数量","GridField/momReturnNumber_4773a0d5_lak4/editor/NumberSpinner/momReturnNumber_4773a0d5_4t4u/placeHolder":"","toolBarItem-crv7":"取消编辑","root-component":"","root-layout":"","query-scheme-container-gjat":"","Section/query-scheme-container-gjat/mainTitle":"","Section/query-scheme-container-gjat/subTitle":"","query-scheme-gjat":"默认筛选方案","QueryScheme/query-scheme-gjat/filterText":"筛选","QueryScheme/query-scheme-gjat/d2fd2538-e2e5-4917-a71a-be4c80939183":"仓库名称","QueryScheme/query-scheme-gjat/d2fd2538-e2e5-4917-a71a-be4c80939183/placeHolder":"","QueryScheme/query-scheme-gjat/46d04ccf-f862-4272-84ce-e1e406a5ab9f":"借出工号","QueryScheme/query-scheme-gjat/46d04ccf-f862-4272-84ce-e1e406a5ab9f/placeHolder":"","QueryScheme/query-scheme-gjat/083ce436-42f6-4a96-85af-6dffae17d89e":"借出部件图号","QueryScheme/query-scheme-gjat/083ce436-42f6-4a96-85af-6dffae17d89e/placeHolder":"","QueryScheme/query-scheme-gjat/cd053dd6-16cb-4883-bc53-1ed7a65063f9":"借用工号","QueryScheme/query-scheme-gjat/cd053dd6-16cb-4883-bc53-1ed7a65063f9/placeHolder":"","QueryScheme/query-scheme-gjat/b4099a82-ebcd-4673-9027-094bf4c10760":"借用部件图号","QueryScheme/query-scheme-gjat/b4099a82-ebcd-4673-9027-094bf4c10760/placeHolder":"","QueryScheme/query-scheme-gjat/8c67a16f-0d10-4873-ac3f-5663a5b29b27":"零件图号","QueryScheme/query-scheme-gjat/8c67a16f-0d10-4873-ac3f-5663a5b29b27/placeHolder":"","QueryScheme/query-scheme-gjat/96a3a23e-176e-482f-8309-eb3312276e97":"零件名称","QueryScheme/query-scheme-gjat/96a3a23e-176e-482f-8309-eb3312276e97/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件借用还回列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-jb6a":"还回","toolBarItem-2zt5":"测试","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_a678":"仓库名称","GridField/momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_a678/editor/momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_c3n0":"仓库名称","GridField/momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_a678/editor/TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_c3n0/placeHolder":"","momJLStatus_a0689aba_foxn":"借出借入状态","GridField/momJLStatus_a0689aba_foxn/enumData/0":"借用","GridField/momJLStatus_a0689aba_foxn/enumData/1":"部分还回","GridField/momJLStatus_a0689aba_foxn/enumData/2":"还回","momJCTime_2baf7dd3_k75r":"借出时间","GridField/momJCTime_2baf7dd3_k75r/editor/momJCTime_2baf7dd3_vqoq":"借出时间","GridField/momJCTime_2baf7dd3_k75r/editor/DateBox/momJCTime_2baf7dd3_vqoq/placeHolder":"","momHHTime_b0b29d54_ppf9":"还回时间","GridField/momHHTime_b0b29d54_ppf9/editor/momHHTime_b0b29d54_5ncm":"还回时间","GridField/momHHTime_b0b29d54_ppf9/editor/DateBox/momHHTime_b0b29d54_5ncm/placeHolder":"","momHandledBy_MomHandledBy_Name_baa4752d_0fb3":"借用人","GridField/momHandledBy_MomHandledBy_Name_baa4752d_0fb3/editor/momHandledBy_MomHandledBy_Name_baa4752d_1jyn":"借用人","GridField/momHandledBy_MomHandledBy_Name_baa4752d_0fb3/editor/TextBox/momHandledBy_MomHandledBy_Name_baa4752d_1jyn/placeHolder":"","momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_pahe":"借用工号","GridField/momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_pahe/editor/momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_xypr":"借用工号","GridField/momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_pahe/editor/TextBox/momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_xypr/placeHolder":"","momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_lqv8":"借出工号","GridField/momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_lqv8/editor/momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_kpzy":"借出工号","GridField/momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_lqv8/editor/TextBox/momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_kpzy/placeHolder":"","momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_okao":"借用部件图号","GridField/momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_okao/editor/momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_5l74":"借用部件图号","GridField/momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_okao/editor/TextBox/momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_5l74/placeHolder":"","momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_1p6a":"借出部件图号","GridField/momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_1p6a/editor/momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_aax0":"借出部件图号","GridField/momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_1p6a/editor/TextBox/momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_aax0/placeHolder":"","momPartList_MomPartList_SeqNo_8b25da9f_hgzx":"序号","GridField/momPartList_MomPartList_SeqNo_8b25da9f_hgzx/editor/momPartList_MomPartList_SeqNo_8b25da9f_n3i6":"序号","GridField/momPartList_MomPartList_SeqNo_8b25da9f_hgzx/editor/TextBox/momPartList_MomPartList_SeqNo_8b25da9f_n3i6/placeHolder":"","momPartList_MomPartList_Drawing_8c67a16f_7vvs":"零件图号","GridField/momPartList_MomPartList_Drawing_8c67a16f_7vvs/editor/momPartList_MomPartList_Drawing_8c67a16f_lta5":"零件图号","GridField/momPartList_MomPartList_Drawing_8c67a16f_7vvs/editor/TextBox/momPartList_MomPartList_Drawing_8c67a16f_lta5/placeHolder":"","momPartList_MomPartList_CompCode_ac8fc1ac_yv0i":"零件编码","GridField/momPartList_MomPartList_CompCode_ac8fc1ac_yv0i/editor/momPartList_MomPartList_CompCode_ac8fc1ac_lr8s":"零件编码","GridField/momPartList_MomPartList_CompCode_ac8fc1ac_yv0i/editor/TextBox/momPartList_MomPartList_CompCode_ac8fc1ac_lr8s/placeHolder":"","momPartList_MomPartList_CompName_96a3a23e_3ixw":"零件名称","GridField/momPartList_MomPartList_CompName_96a3a23e_3ixw/editor/momPartList_MomPartList_CompName_96a3a23e_mfex":"零件名称","GridField/momPartList_MomPartList_CompName_96a3a23e_3ixw/editor/TextBox/momPartList_MomPartList_CompName_96a3a23e_mfex/placeHolder":"","momJCNumber_f713fdbd_zy51":"借用数量","GridField/momJCNumber_f713fdbd_zy51/editor/momJCNumber_f713fdbd_quz4":"借用数量","GridField/momJCNumber_f713fdbd_zy51/editor/NumberSpinner/momJCNumber_f713fdbd_quz4/placeHolder":"","momJRNumber_0b2f3d07_36ee":"已还回数量","GridField/momJRNumber_0b2f3d07_36ee/editor/momJRNumber_0b2f3d07_jgvu":"已还回数量","GridField/momJRNumber_0b2f3d07_36ee/editor/NumberSpinner/momJRNumber_0b2f3d07_jgvu/placeHolder":"","momNotNumber_ff20bfd7_m31c":"未还回数量","GridField/momNotNumber_ff20bfd7_m31c/editor/momNotNumber_ff20bfd7_wjkk":"未还回数量","GridField/momNotNumber_ff20bfd7_m31c/editor/NumberSpinner/momNotNumber_ff20bfd7_wjkk/placeHolder":"","momReturnNumber_4773a0d5_s37u":"本次还回数量","GridField/momReturnNumber_4773a0d5_s37u/editor/momReturnNumber_4773a0d5_e9u5":"本次还回数量","GridField/momReturnNumber_4773a0d5_s37u/editor/NumberSpinner/momReturnNumber_4773a0d5_e9u5/placeHolder":"","momNumber_776e189f_ogo2":"本次还回数量","GridField/momNumber_776e189f_ogo2/editor/momNumber_776e189f_2cuh":"本次还回数量","GridField/momNumber_776e189f_ogo2/editor/NumberSpinner/momNumber_776e189f_2cuh/placeHolder":"","momRecipient_MomRecipient_Name_cb59d396_wpnx":"领用人","GridField/momRecipient_MomRecipient_Name_cb59d396_wpnx/editor/momRecipient_MomRecipient_Name_cb59d396_z4xy":"领用人","GridField/momRecipient_MomRecipient_Name_cb59d396_wpnx/editor/TextBox/momRecipient_MomRecipient_Name_cb59d396_z4xy/placeHolder":"","momTeamId_MomTeamId_MomTeamName_526f9bb8_mgen":"领用班组","GridField/momTeamId_MomTeamId_MomTeamName_526f9bb8_mgen/editor/momTeamId_MomTeamId_MomTeamName_526f9bb8_kskb":"领用班组","GridField/momTeamId_MomTeamId_MomTeamName_526f9bb8_mgen/editor/TextBox/momTeamId_MomTeamId_MomTeamName_526f9bb8_kskb/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ljjyhhlist/" + langCode + ".json";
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
