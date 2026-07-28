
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-gjgz-front/gjgzcrklist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/4efb3d65-6178-48ba-9524-787bfb6c4bbf":"主键","QueryScheme/query-scheme-1/4efb3d65-6178-48ba-9524-787bfb6c4bbf/placeHolder":"","QueryScheme/query-scheme-1/9cf5ada2-18ef-495a-8de8-947ed6309ca9":"版本","QueryScheme/query-scheme-1/9cf5ada2-18ef-495a-8de8-947ed6309ca9/placeHolder":"","QueryScheme/query-scheme-1/1f2c4c93-bdbf-42e0-8e3d-51ce877bd346":"申请人","QueryScheme/query-scheme-1/1f2c4c93-bdbf-42e0-8e3d-51ce877bd346/placeHolder":"","QueryScheme/query-scheme-1/ad510733-a6af-4739-a7dd-05cc7adfc32e":"所属作业组","QueryScheme/query-scheme-1/ad510733-a6af-4739-a7dd-05cc7adfc32e/placeHolder":"","QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0":"单据状态","QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/placeHolder":"","QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/control/enumValues/0":"已完成","QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/control/enumValues/1":"待出库","QueryScheme/query-scheme-1/e509b989-46c4-4f73-a81f-f4f6e48af7f0/control/enumValues/2":"借出待还回","QueryScheme/query-scheme-1/4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62":"单据时间","QueryScheme/query-scheme-1/4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62/placeHolder":"","QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54":"单据类型","QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/placeHolder":"","QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/0":"入库","QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/1":"出库","QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/2":"借用申请","QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/3":"换新","QueryScheme/query-scheme-1/c223ff15-36ba-49a6-96b7-08e0d0a6fe54/control/enumValues/4":"申请出库","QueryScheme/query-scheme-1/da8f8545-e0ab-4fbd-bd27-34e858343d6d":"经手人","QueryScheme/query-scheme-1/da8f8545-e0ab-4fbd-bd27-34e858343d6d/placeHolder":"","QueryScheme/query-scheme-1/dbd33155-394d-4f58-b6ad-a306f0e5b429":"单据编号","QueryScheme/query-scheme-1/dbd33155-394d-4f58-b6ad-a306f0e5b429/placeHolder":"","QueryScheme/query-scheme-1/006344d5-461b-46f9-8edd-79153a2bb517":"工序名称","QueryScheme/query-scheme-1/006344d5-461b-46f9-8edd-79153a2bb517/placeHolder":"","QueryScheme/query-scheme-1/b5867b1a-caa3-43dd-8dba-0fd0170b1a14":"出入库仓库(仓库信息 的ID)","QueryScheme/query-scheme-1/b5867b1a-caa3-43dd-8dba-0fd0170b1a14/placeHolder":"","QueryScheme/query-scheme-1/54830d37-08d1-4ce8-9709-1f7fdc1a97e0":"数据所属车间","QueryScheme/query-scheme-1/54830d37-08d1-4ce8-9709-1f7fdc1a97e0/placeHolder":"","QueryScheme/query-scheme-1/f48c12fe-8baa-41b1-bf07-b0bb6d4a0942":"备注","QueryScheme/query-scheme-1/f48c12fe-8baa-41b1-bf07-b0bb6d4a0942/placeHolder":"","QueryScheme/query-scheme-1/cece8d38-70a7-4779-ac18-665a2b184ef7":"发放人","QueryScheme/query-scheme-1/cece8d38-70a7-4779-ac18-665a2b184ef7/placeHolder":"","QueryScheme/query-scheme-1/99af2225-9323-4e51-9dd3-c324686b1a66":"出入库仓库名称","QueryScheme/query-scheme-1/99af2225-9323-4e51-9dd3-c324686b1a66/placeHolder":"","QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5/placeHolder":"","QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5/control/enumValues/true":"true","QueryScheme/query-scheme-1/5c90a7cb-f304-4b31-80be-2752ab47ebc5/control/enumValues/false":"false","QueryScheme/query-scheme-1/69fbbf5f-4d93-45fc-aaa0-47d340669fd8":"审核人","QueryScheme/query-scheme-1/69fbbf5f-4d93-45fc-aaa0-47d340669fd8/placeHolder":"","QueryScheme/query-scheme-1/1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/1b1b6357-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/1b1b6357-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/1b1b6357-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/1b1b6357-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/1b1b6357-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/1b1b6357-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e":"类型（0：工具工装 1：劳保）","QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e/placeHolder":"","QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e/control/enumValues/0":"工具工装","QueryScheme/query-scheme-1/095d2771-f5ed-4e2d-ba78-97b508e0506e/control/enumValues/1":"劳保","QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/f519107a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/3ae1f902-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/3ae1f902-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工具工装出入库列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","button-approve":"提交审批","button-cancel-approve":"取消提交审批","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","id_4efb3d65_fipi":"主键","version_9cf5ada2_ulnu":"版本","momApplicant_1f2c4c93_h10y":"申请人","momAssignmentGroup_ad510733_00cc":"所属作业组","momDocumentStatus_e509b989_1s1d":"单据状态","GridField/momDocumentStatus_e509b989_1s1d/enumData/0":"已完成","GridField/momDocumentStatus_e509b989_1s1d/enumData/1":"待出库","GridField/momDocumentStatus_e509b989_1s1d/enumData/2":"借出待还回","momDocumentTime_4a0ea59b_2ot1":"单据时间","momDocumentType_c223ff15_arfd":"单据类型","GridField/momDocumentType_c223ff15_arfd/enumData/0":"入库","GridField/momDocumentType_c223ff15_arfd/enumData/1":"出库","GridField/momDocumentType_c223ff15_arfd/enumData/2":"借用申请","GridField/momDocumentType_c223ff15_arfd/enumData/3":"换新","GridField/momDocumentType_c223ff15_arfd/enumData/4":"申请出库","momHandledBy_da8f8545_0n29":"经手人","momNumber_dbd33155_ur1x":"单据编号","momProcessName_006344d5_ctgg":"工序名称","momWareHouseID_b5867b1a_isz8":"出入库仓库(仓库信息 的ID)","momWorkShopId_54830d37_g9vf":"数据所属车间","momNotes_f48c12fe_1co7":"备注","momIssuedBy_cece8d38_6aes":"发放人","momWareHouseName_99af2225_dfy2":"出入库仓库名称","momDataState_5c90a7cb_ro7n":"数据状态(0:有效，1:无效)","GridField/momDataState_5c90a7cb_ro7n/formatter/trueText":"是","GridField/momDataState_5c90a7cb_ro7n/formatter/falseText":"否","momReviewer_69fbbf5f_3ffs":"审核人","momCreateEdit_CreatedBy_1b1b6357_49kb":"创建人","momCreateEdit_CreatedOn_1b1b6357_qe2o":"创建时间","momCreateEdit_LastChangedBy_1b1b6357_nwpe":"最后修改人","momCreateEdit_LastChangedOn_1b1b6357_o0y1":"最后修改时间","momType_095d2771_qprh":"类型（0：工具工装 1：劳保）","GridField/momType_095d2771_qprh/enumData/0":"工具工装","GridField/momType_095d2771_qprh/enumData/1":"劳保","billStatus_BillState_f519107a_zwwu":"状态","GridField/billStatus_BillState_f519107a_zwwu/enumData/Billing":"制单","GridField/billStatus_BillState_f519107a_zwwu/enumData/SubmitApproval":"提交审批","GridField/billStatus_BillState_f519107a_zwwu/enumData/Approved":"审批通过","GridField/billStatus_BillState_f519107a_zwwu/enumData/ApprovalNotPassed":"审批不通过","processInstance_ProcessInstance_3ae1f902_75t3":"流程实例"}};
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
          const versionKey = "gjgzcrklist/" + langCode + ".json";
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
