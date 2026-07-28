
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/bgsplist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-add":"新增","button-edit":"编辑","button-view":"查看","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/5e1642a5-9799-4308-b095-74630bfb50f5":"主键","QueryScheme/query-scheme-1/5e1642a5-9799-4308-b095-74630bfb50f5/placeHolder":"","QueryScheme/query-scheme-1/802efc9f-a284-454a-b65d-23e02a19111c":"版本","QueryScheme/query-scheme-1/802efc9f-a284-454a-b65d-23e02a19111c/placeHolder":"","QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0":"审批状态","QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/493ecd1a-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/54d636ba-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/54d636ba-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/401b1adb-4fd6-49ff-a18a-f466a068f905":"附件Id","QueryScheme/query-scheme-1/401b1adb-4fd6-49ff-a18a-f466a068f905/placeHolder":"","QueryScheme/query-scheme-1/401b1adb-1497-4526-86f9-290aab400e0b":"附件名称","QueryScheme/query-scheme-1/401b1adb-1497-4526-86f9-290aab400e0b/placeHolder":"","QueryScheme/query-scheme-1/401b1adb-dd56-4cab-a54b-577a65f9eb6e":"附件大小","QueryScheme/query-scheme-1/401b1adb-dd56-4cab-a54b-577a65f9eb6e/placeHolder":"","QueryScheme/query-scheme-1/401b1adb-a1f5-4f6c-9c82-ddb10864c652":"附件上传时间","QueryScheme/query-scheme-1/401b1adb-a1f5-4f6c-9c82-ddb10864c652/placeHolder":"","QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194/placeHolder":"","QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194/control/enumValues/true":"true","QueryScheme/query-scheme-1/192e06b0-da7f-43e9-b21a-e619a652c194/control/enumValues/false":"false","QueryScheme/query-scheme-1/ae54ca2e-6b53-4829-9471-2fbd72b6f5f0":"工号","QueryScheme/query-scheme-1/ae54ca2e-6b53-4829-9471-2fbd72b6f5f0/placeHolder":"","QueryScheme/query-scheme-1/bd818e52-6a32-41fa-b795-512efc8a61f0":"部件号","QueryScheme/query-scheme-1/bd818e52-6a32-41fa-b795-512efc8a61f0/placeHolder":"","QueryScheme/query-scheme-1/284f8835-4e0b-4d69-8a4e-3a252cff15a4":"零件图号","QueryScheme/query-scheme-1/284f8835-4e0b-4d69-8a4e-3a252cff15a4/placeHolder":"","QueryScheme/query-scheme-1/35deaaef-05a5-4d65-9797-b63e6209ecd3":"工序序号","QueryScheme/query-scheme-1/35deaaef-05a5-4d65-9797-b63e6209ecd3/placeHolder":"","QueryScheme/query-scheme-1/95d2af71-4242-4ee7-9192-224d060b1c3f":"检查人员","QueryScheme/query-scheme-1/95d2af71-4242-4ee7-9192-224d060b1c3f/placeHolder":"","QueryScheme/query-scheme-1/a76bf455-31ee-4a05-ab4b-aea255b2dcd2":"检查时间","QueryScheme/query-scheme-1/a76bf455-31ee-4a05-ab4b-aea255b2dcd2/placeHolder":"","QueryScheme/query-scheme-1/43437af2-c81d-43a6-85af-cb3835a949cc":"表单名称","QueryScheme/query-scheme-1/43437af2-c81d-43a6-85af-cb3835a949cc/placeHolder":"","QueryScheme/query-scheme-1/4cf88a00-d00a-445d-89b0-5ce0ff83dab3":"确认人","QueryScheme/query-scheme-1/4cf88a00-d00a-445d-89b0-5ce0ff83dab3/placeHolder":"","QueryScheme/query-scheme-1/6df6a297-1d29-41c1-8fe6-e63e6077ddad":"确认时间","QueryScheme/query-scheme-1/6df6a297-1d29-41c1-8fe6-e63e6077ddad/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"104报告审批","page-header-toolbar":"","button-delete":"删除","button-approve":"提交审批","button-cancel-approve":"取消提交审批","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momJobNumber_ae54ca2e_jctl":"工号","momPartNumber_bd818e52_q3xu":"部件号","momComponentNum_284f8835_vsdy":"零件图号","momProcessNumber_35deaaef_gbvu":"工序序号","momChecker_95d2af71_y01r":"检查人员","momCheckTime_a76bf455_9uyi":"检查时间","momFormName_43437af2_35bi":"表单名称","billStatus_BillState_493ecd1a_ogyl":"审批状态","GridField/billStatus_BillState_493ecd1a_ogyl/enumData/Billing":"制单","GridField/billStatus_BillState_493ecd1a_ogyl/enumData/SubmitApproval":"提交审批","GridField/billStatus_BillState_493ecd1a_ogyl/enumData/Approved":"审批通过","GridField/billStatus_BillState_493ecd1a_ogyl/enumData/ApprovalNotPassed":"审批不通过","momConfirmBy_4cf88a00_6s62":"确认人","momConfirmTime_6df6a297_pdqf":"确认时间"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "bgsplist/" + langCode + ".json";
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
