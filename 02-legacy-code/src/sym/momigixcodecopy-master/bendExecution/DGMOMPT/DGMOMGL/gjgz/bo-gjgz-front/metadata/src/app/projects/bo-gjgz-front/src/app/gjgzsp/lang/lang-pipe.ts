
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-gjgz-front/gjgzsp/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momAssignmentGroup_9c65e741_c2q6":"所属作业组","TextBox/momAssignmentGroup_9c65e741_c2q6/placeHolder":"","momDocumentStatus_5bcaf3f1_qhzk":"单据状态","EnumField/momDocumentStatus_5bcaf3f1_qhzk/placeHolder":"","EnumField/momDocumentStatus_5bcaf3f1_qhzk/enumData/0":"已完成","EnumField/momDocumentStatus_5bcaf3f1_qhzk/enumData/1":"待出库","EnumField/momDocumentStatus_5bcaf3f1_qhzk/enumData/2":"借出待还回","momDocumentType_3b7687dc_rumk":"单据类型","EnumField/momDocumentType_3b7687dc_rumk/placeHolder":"","EnumField/momDocumentType_3b7687dc_rumk/enumData/0":"入库","EnumField/momDocumentType_3b7687dc_rumk/enumData/1":"出库","EnumField/momDocumentType_3b7687dc_rumk/enumData/2":"借用申请","EnumField/momDocumentType_3b7687dc_rumk/enumData/3":"换新","EnumField/momDocumentType_3b7687dc_rumk/enumData/4":"申请出库","momLendReturnNumber_ee53ab71_7j0s":"借出还回数","GridField/momLendReturnNumber_ee53ab71_7j0s/editor/momLendReturnNumber_ee53ab71_0utg":"借出还回数","GridField/momLendReturnNumber_ee53ab71_7j0s/editor/NumberSpinner/momLendReturnNumber_ee53ab71_0utg/placeHolder":"","momReturnTime_1eb4f5b2_xbuf":"预计还回时间","GridField/momReturnTime_1eb4f5b2_xbuf/editor/momReturnTime_1eb4f5b2_wh2a":"预计还回时间","GridField/momReturnTime_1eb4f5b2_xbuf/editor/DateBox/momReturnTime_1eb4f5b2_wh2a/placeHolder":"","GridField/momDistributionStatus_b43bf692_bmt8/editor/momDistributionStatus_b43bf692_aahc":"发放状态","GridField/momDistributionStatus_b43bf692_bmt8/editor/TextBox/momDistributionStatus_b43bf692_aahc/placeHolder":"","momApplicationReason_ee2c5272_90rv":"申领原因","GridField/momApplicationReason_ee2c5272_90rv/editor/momApplicationReason_ee2c5272_1jfl":"申领原因","GridField/momApplicationReason_ee2c5272_90rv/editor/TextBox/momApplicationReason_ee2c5272_1jfl/placeHolder":"","momReplaceReturnState_05711f2e_3o2q":"更换还回状态","GridField/momReplaceReturnState_05711f2e_3o2q/editor/momReplaceReturnState_05711f2e_cm4e":"更换还回状态","GridField/momReplaceReturnState_05711f2e_3o2q/editor/TextBox/momReplaceReturnState_05711f2e_cm4e/placeHolder":"","momReplaceNumber_4ae90b19_cemh":"已更换数量","GridField/momReplaceNumber_4ae90b19_cemh/editor/momReplaceNumber_4ae90b19_tpb3":"已更换数量","GridField/momReplaceNumber_4ae90b19_cemh/editor/NumberSpinner/momReplaceNumber_4ae90b19_tpb3/placeHolder":"","momApplicant_f6617eb6_2j2k":"申请人","TextBox/momApplicant_f6617eb6_2j2k/placeHolder":"","momProcessName_2dc5a8c5_f3k3":"工序名称","TextBox/momProcessName_2dc5a8c5_f3k3/placeHolder":"","momWareHouseID_f3b68387_9rjl":"出入库仓库(仓库信息 的ID)","TextBox/momWareHouseID_f3b68387_9rjl/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工具工装审批查看","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-approve":"提交审批","button-cancel-approve":"取消提交审批","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglsymgjgzcrkmxb-tab-page":"工具工装出入库明细表","dgmomglsymgjgzcrkmxb-component-ref":"","dgmomglsymgjgzcrkmxb-tab-toolbar":"","dgmomglsymgjgzcrkmxbAddButton":"新增","dgmomglsymgjgzcrkmxbRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momNumber_c5997129_efn3":"单据编号","TextBox/momNumber_c5997129_efn3/placeHolder":"","momDocumentTime_c5788ff4_43wr":"单据时间","DateBox/momDocumentTime_c5788ff4_43wr/placeHolder":"","momHandledBy_68bf130f_xnbl":"经手人","TextBox/momHandledBy_68bf130f_xnbl/placeHolder":"","dgmomglsymgjgzcrkmxb-component":"","dgmomglsymgjgzcrkmxb-component-layout":"","dataGrid_dgmomglsymgjgzcrkmxb":"","DataGrid/dataGrid_dgmomglsymgjgzcrkmxb/lineNumberTitle":"","DataGrid/dataGrid_dgmomglsymgjgzcrkmxb/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglsymgjgzcrkmxb/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglsymgjgzcrkmxb/OperateColumn":"操作","momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6":"物料编码/图号","GridField/momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6/editor/momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_5lvx":"物料编码/图号","GridField/momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6/editor/TextBox/momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_5lvx/placeHolder":"","momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy":"物料名称","GridField/momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy/editor/momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_rjf3":"物料名称","GridField/momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy/editor/TextBox/momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_rjf3/placeHolder":"","momDistributionStatus_b43bf692_bmt8":"发放状态","GridField/momDistributionStatus_b43bf692_bmt8/enumData/0":"未发放","GridField/momDistributionStatus_b43bf692_bmt8/enumData/1":"部分发放","GridField/momDistributionStatus_b43bf692_bmt8/enumData/2":"已发放","momApplicant_fb580753_39hk":"申请人","GridField/momApplicant_fb580753_39hk/editor/momApplicant_fb580753_x836":"申请人","GridField/momApplicant_fb580753_39hk/editor/TextBox/momApplicant_fb580753_x836/placeHolder":"","momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw":"物料类型","GridField/momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw/editor/momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_7tqy":"物料类型","GridField/momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw/editor/TextBox/momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_7tqy/placeHolder":"","momAssignmentGroup_061d134a_8wlc":"申领班组","GridField/momAssignmentGroup_061d134a_8wlc/editor/momAssignmentGroup_061d134a_fymf":"申领班组","GridField/momAssignmentGroup_061d134a_8wlc/editor/TextBox/momAssignmentGroup_061d134a_fymf/placeHolder":"","momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e":"型号","GridField/momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e/editor/momToolinaId_MomToolinaId_MomModelNumber_2162e35b_647x":"型号","GridField/momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e/editor/TextBox/momToolinaId_MomToolinaId_MomModelNumber_2162e35b_647x/placeHolder":"","momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz":"规格","GridField/momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz/editor/momToolinaId_MomToolinaId_MomSpecification_d6857d8e_s80t":"规格","GridField/momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz/editor/TextBox/momToolinaId_MomToolinaId_MomSpecification_d6857d8e_s80t/placeHolder":"","momToolinaId_MomToolinaId_MomType_500fc48f_swop":"分类","GridField/momToolinaId_MomToolinaId_MomType_500fc48f_swop/editor/momToolinaId_MomToolinaId_MomType_500fc48f_4cui":"分类","GridField/momToolinaId_MomToolinaId_MomType_500fc48f_swop/editor/TextBox/momToolinaId_MomToolinaId_MomType_500fc48f_4cui/placeHolder":"","momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c":"单位","GridField/momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c/editor/momToolinaId_MomToolinaId_MomUnit_17e96ad9_12sr":"单位","GridField/momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c/editor/TextBox/momToolinaId_MomToolinaId_MomUnit_17e96ad9_12sr/placeHolder":"","momNumber_c054a830_r6u0":"数量","GridField/momNumber_c054a830_r6u0/editor/momNumber_c054a830_24gk":"数量","GridField/momNumber_c054a830_r6u0/editor/NumberSpinner/momNumber_c054a830_24gk/placeHolder":"","momDistributionNumber_aa6ac8c2_2yfa":"发放数量","GridField/momDistributionNumber_aa6ac8c2_2yfa/editor/momDistributionNumber_aa6ac8c2_hbo2":"发放数量","GridField/momDistributionNumber_aa6ac8c2_2yfa/editor/NumberSpinner/momDistributionNumber_aa6ac8c2_hbo2/placeHolder":"","momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi":"实物库存","GridField/momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi/editor/momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_7p0h":"实物库存","GridField/momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi/editor/NumberSpinner/momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_7p0h/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-gjgz-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gjgzsp/" + langCode + ".json";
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
