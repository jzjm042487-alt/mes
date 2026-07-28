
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-gjgz-front/gjgzjyhhjllist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momProcessType_6212336e_zgb7/enumData/0":"报废","GridField/momProcessType_6212336e_zgb7/enumData/1":"维修","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/4a8ec305-1e5c-4ceb-9a46-0421cf820048":"主键","QueryScheme/query-scheme-1/4a8ec305-1e5c-4ceb-9a46-0421cf820048/placeHolder":"","QueryScheme/query-scheme-1/248b592e-ec6b-49d2-abd6-8cee3fb8cf80":"版本","QueryScheme/query-scheme-1/248b592e-ec6b-49d2-abd6-8cee3fb8cf80/placeHolder":"","QueryScheme/query-scheme-1/82c41195-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/82c41195-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/82c41195-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/82c41195-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/82c41195-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/82c41195-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/82c41195-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/82c41195-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85":"数据状态（0：有效 1：无效）","QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85/placeHolder":"","QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85/control/enumValues/true":"true","QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85/control/enumValues/false":"false","QueryScheme/query-scheme-1/0e92cf01-c1d2-4ae2-a663-9d4639c9024c":"出入库明细表ID","QueryScheme/query-scheme-1/0e92cf01-c1d2-4ae2-a663-9d4639c9024c/placeHolder":"","QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba":"更换还回状态","QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/placeHolder":"","QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/0":"更换","QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/1":"归还","QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/2":"报废","QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/3":"续借","QueryScheme/query-scheme-1/09f82e37-6f3f-464c-89b1-d2f211877d9c":"更换的库存ID","QueryScheme/query-scheme-1/09f82e37-6f3f-464c-89b1-d2f211877d9c/placeHolder":"","QueryScheme/query-scheme-1/59d50d7e-03f1-4b3c-b206-e3c3a54a8704":"更换的工具ID","QueryScheme/query-scheme-1/59d50d7e-03f1-4b3c-b206-e3c3a54a8704/placeHolder":"","QueryScheme/query-scheme-1/45c5bd46-76ba-4464-962b-8a1b0a1d3f9b":"主键","QueryScheme/query-scheme-1/45c5bd46-76ba-4464-962b-8a1b0a1d3f9b/placeHolder":"","QueryScheme/query-scheme-1/3093fbc2-22c9-41bf-8ad4-b446761a1146":"物料编码/图号","QueryScheme/query-scheme-1/3093fbc2-22c9-41bf-8ad4-b446761a1146/placeHolder":"","QueryScheme/query-scheme-1/b4d17582-d776-4cb3-8ca1-55e2efd1b98b":"物料名称","QueryScheme/query-scheme-1/b4d17582-d776-4cb3-8ca1-55e2efd1b98b/placeHolder":"","QueryScheme/query-scheme-1/7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f":"物料类型","QueryScheme/query-scheme-1/7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f/placeHolder":"","QueryScheme/query-scheme-1/71b9337a-a9ec-40c9-b384-b6f4f1ce2f44":"型号","QueryScheme/query-scheme-1/71b9337a-a9ec-40c9-b384-b6f4f1ce2f44/placeHolder":"","QueryScheme/query-scheme-1/52717d5b-462c-44a7-a8d5-c4a76965bb24":"规格","QueryScheme/query-scheme-1/52717d5b-462c-44a7-a8d5-c4a76965bb24/placeHolder":"","QueryScheme/query-scheme-1/eba8e0ef-bd7b-4cbb-8b9f-721a999cefba":"分类","QueryScheme/query-scheme-1/eba8e0ef-bd7b-4cbb-8b9f-721a999cefba/placeHolder":"","QueryScheme/query-scheme-1/b6987169-253d-441f-8021-787d249a2d5d":"单位","QueryScheme/query-scheme-1/b6987169-253d-441f-8021-787d249a2d5d/placeHolder":"","QueryScheme/query-scheme-1/48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9":"更换时间","QueryScheme/query-scheme-1/48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9/placeHolder":"","QueryScheme/query-scheme-1/d8d45e25-6115-42fd-afbb-8e4cda379729":"更换人（库管）","QueryScheme/query-scheme-1/d8d45e25-6115-42fd-afbb-8e4cda379729/placeHolder":"","QueryScheme/query-scheme-1/a90e9630-6444-4614-840b-9b64f11bdd1d":"更换原因","QueryScheme/query-scheme-1/a90e9630-6444-4614-840b-9b64f11bdd1d/placeHolder":"","QueryScheme/query-scheme-1/dae02197-8601-4fc9-af29-26438b683a0e":"预计还回时间","QueryScheme/query-scheme-1/dae02197-8601-4fc9-af29-26438b683a0e/placeHolder":"","QueryScheme/query-scheme-1/4130c9b2-08ad-4b91-ab69-9797a2e4aac6":"更换/还回数量","QueryScheme/query-scheme-1/4130c9b2-08ad-4b91-ab69-9797a2e4aac6/placeHolder":"","QueryScheme/query-scheme-1/c338f269-b643-4fa2-8df7-f286fa875e91":"实际还回时间","QueryScheme/query-scheme-1/c338f269-b643-4fa2-8df7-f286fa875e91/placeHolder":"","QueryScheme/query-scheme-1/5668c239-b38b-410f-9aea-618346cc234e":"库区ID","QueryScheme/query-scheme-1/5668c239-b38b-410f-9aea-618346cc234e/placeHolder":"","QueryScheme/query-scheme-1/091945c9-4198-48cc-91c4-441ebe102528":"主键","QueryScheme/query-scheme-1/091945c9-4198-48cc-91c4-441ebe102528/placeHolder":"","QueryScheme/query-scheme-1/e97eb2fd-3509-4cde-aa77-d15d31ac98be":"库区编码","QueryScheme/query-scheme-1/e97eb2fd-3509-4cde-aa77-d15d31ac98be/placeHolder":"","QueryScheme/query-scheme-1/a961503e-0cec-42e0-ab32-dacd605691a8":"库区名称","QueryScheme/query-scheme-1/a961503e-0cec-42e0-ab32-dacd605691a8/placeHolder":"","QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc":"库区类型","QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/placeHolder":"","QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/d0624424-ecac-4fa5-99fd-4bdd300d0a0d":"货位ID","QueryScheme/query-scheme-1/d0624424-ecac-4fa5-99fd-4bdd300d0a0d/placeHolder":"","QueryScheme/query-scheme-1/69be35cb-159e-471b-a4e4-d422086d9b3c":"主键","QueryScheme/query-scheme-1/69be35cb-159e-471b-a4e4-d422086d9b3c/placeHolder":"","QueryScheme/query-scheme-1/6c922d18-e744-4c9b-9dbb-2afaff55f76f":"货位","QueryScheme/query-scheme-1/6c922d18-e744-4c9b-9dbb-2afaff55f76f/placeHolder":"","QueryScheme/query-scheme-1/d8486be5-57fb-4c17-ab3a-759682f0cf1f":"仓库名称","QueryScheme/query-scheme-1/d8486be5-57fb-4c17-ab3a-759682f0cf1f/placeHolder":"","QueryScheme/query-scheme-1/0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2":"库区信息","QueryScheme/query-scheme-1/0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工具工装借用还回记录列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","toolBarItem-o32j":"提交审批","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momReplaceReturnState_3fd006b7_n9xw":"更换还回状态","GridField/momReplaceReturnState_3fd006b7_n9xw/enumData/0":"更换","GridField/momReplaceReturnState_3fd006b7_n9xw/enumData/1":"归还","GridField/momReplaceReturnState_3fd006b7_n9xw/enumData/2":"报废","GridField/momReplaceReturnState_3fd006b7_n9xw/enumData/3":"续借","momToolinaId_MomToolinaId_MomMaterialCode_3093fbc2_jc6w":"物料编码/图号","momToolinaId_MomToolinaId_MomMaterialName_b4d17582_kiw9":"物料名称","momToolinaId_MomToolinaId_MomMaterialType_7c9f0d78_f1gz":"物料类型","momToolinaId_MomToolinaId_MomModelNumber_71b9337a_5a6d":"型号","momToolinaId_MomToolinaId_MomSpecification_52717d5b_04ll":"规格","momToolinaId_MomToolinaId_MomType_eba8e0ef_0m8e":"分类","momToolinaId_MomToolinaId_MomUnit_b6987169_3b9t":"单位","momReplacementTime_48aa2594_08d5":"更换时间","momReplacement_d8d45e25_mvjr":"更换人（库管）","momReplaceReason_a90e9630_9axp":"更换原因","momReturnTime_dae02197_bqkx":"预计还回时间","momNumber_4130c9b2_q5ec":"更换/还回数量","momRealReturnTime_c338f269_8lb5":"实际还回时间","momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_a961503e_zci7":"库区名称","momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_6c922d18_gasb":"货位","momCreateEdit_LastChangedBy_82c41195_v7m4":"经手人","momPassOrNotPass_9adbeda7_z7m7":"是否通过","momWorkShopId_65f6c253_u422":"所属车间ID","momProcessType_6212336e_zgb7":"处理类型","momProcessState_a0429698_dg5v":"处理状态","GridField/momProcessState_a0429698_dg5v/enumData/0":"待处理","GridField/momProcessState_a0429698_dg5v/enumData/1":"已处理","billStatus_BillState_f0bf3b7b_zk7y":"状态","GridField/billStatus_BillState_f0bf3b7b_zk7y/enumData/Billing":"制单","GridField/billStatus_BillState_f0bf3b7b_zk7y/enumData/SubmitApproval":"提交审批","GridField/billStatus_BillState_f0bf3b7b_zk7y/enumData/Approved":"审批通过","GridField/billStatus_BillState_f0bf3b7b_zk7y/enumData/ApprovalNotPassed":"审批不通过","processInstance_ProcessInstance_9295df32_jqr9":"流程实例","beforeReplacementBS_083062d8_x0kt":"更换前唯一标识","afterReplacementBS_556b85c6_76j8":"更换后唯一标识"}};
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
          const versionKey = "gjgzjyhhjllist/" + langCode + ".json";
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
