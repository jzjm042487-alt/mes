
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/dgmomglhqywtqdfklist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/proposeWorkshop_f0a6b19c_f3lb/placeHolder":"","button-view":"查看","TextBox/momPartNumber_ca0d805d_qzsh/placeHolder":"","processingStatus_1a7ff187_ie3p":"处理状态","EnumField/processingStatus_1a7ff187_ie3p/placeHolder":"","EnumField/processingStatus_1a7ff187_ie3p/enumData/0":"未处理","EnumField/processingStatus_1a7ff187_ie3p/enumData/1":"处理未解决","EnumField/processingStatus_1a7ff187_ie3p/enumData/2":"处理已解决","synStatus_54a02a61_lkdp":"同步状态","EnumField/synStatus_54a02a61_lkdp/placeHolder":"","EnumField/synStatus_54a02a61_lkdp/enumData/0":"未同步","EnumField/synStatus_54a02a61_lkdp/enumData/1":"已同步","EnumField/synStatus_54a02a61_lkdp/enumData/2":"已撤回","EnumField/synStatus_54a02a61_lkdp/enumData/3":"同步失败","root-component":"","root-layout":"","query-scheme-container-giip":"","Section/query-scheme-container-giip/mainTitle":"","Section/query-scheme-container-giip/subTitle":"","query-scheme-giip":"默认筛选方案","QueryScheme/query-scheme-giip/filterText":"筛选","QueryScheme/query-scheme-giip/7a9969ff-0643-4c48-b547-123a3dbc18d8":"问题清单号","QueryScheme/query-scheme-giip/7a9969ff-0643-4c48-b547-123a3dbc18d8/placeHolder":"","QueryScheme/query-scheme-giip/ca0d805d-f65e-4964-88c4-c97c91083434":"部件图号","QueryScheme/query-scheme-giip/ca0d805d-f65e-4964-88c4-c97c91083434/placeHolder":"","QueryScheme/query-scheme-giip/f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c":"提出车间","QueryScheme/query-scheme-giip/f0a6b19c-f371-4ef7-ad5a-0faf7e3d847c/placeHolder":"","QueryScheme/query-scheme-giip/4558557d-2ae4-483f-a2ae-754ee4d6bf5c":"提出人","QueryScheme/query-scheme-giip/4558557d-2ae4-483f-a2ae-754ee4d6bf5c/placeHolder":"","QueryScheme/query-scheme-giip/5efa5cc6-484d-4c94-9786-281f27b20742":"提出时间","QueryScheme/query-scheme-giip/5efa5cc6-484d-4c94-9786-281f27b20742/placeHolder":"","QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258":"处理状态","QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/placeHolder":"","QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/0":"未处理","QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/1":"处理未解决","QueryScheme/query-scheme-giip/1a7ff187-75d7-4be7-9cb6-e007d609f258/control/enumValues/2":"处理已解决","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"问题清单反馈","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","toolBarItem-e337":"同步","toolBarItem-3o1y":"撤回","button-delete":"删除","page-main":"","data-grid-component-ref":"","detail-form-sidebar":"","button-sidebar-add":"新增","button-sidebar-edit":"编辑","detail-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momProblemNumber_7a9969ff_ah24":"问题清单号","momPartNumber_ca0d805d_ak6g":"部件图号","partName_f25e4959_ubdt":"部件名称","momQuestion_76eb9b6d_sfda":"问题","momDescription_b1ff3411_g5vy":"问题描述","suggestedHandMethod_130a651f_hu5f":"建议处理方式","proposeWorkshop_f0a6b19c_3m3t":"提出车间","proposer_4558557d_gfg6":"提出人","proposeTime_5efa5cc6_lf5t":"提出时间","processingStatus_1a7ff187_q2vv":"处理状态","GridField/processingStatus_1a7ff187_q2vv/enumData/0":"未处理","GridField/processingStatus_1a7ff187_q2vv/enumData/1":"处理未解决","GridField/processingStatus_1a7ff187_q2vv/enumData/2":"处理已解决","synStatus_54a02a61_hg9a":"同步状态","GridField/synStatus_54a02a61_hg9a/enumData/0":"未同步","GridField/synStatus_54a02a61_hg9a/enumData/1":"已同步","GridField/synStatus_54a02a61_hg9a/enumData/2":"已撤回","GridField/synStatus_54a02a61_hg9a/enumData/3":"同步失败","failureReason_be1dba6e_fnal":"同步失败原因","designers_5c3a7abb_jckm":"设计人员","designDate_da539a2d_fkje":"设计日期","processingTime_170fbc77_3tps":"处理时间","handlingSuggestions_d8ebc745_461b":"处理意见","GridField/handlingSuggestions_d8ebc745_461b/enumData/ 0":"处理未解决","GridField/handlingSuggestions_d8ebc745_461b/enumData/1":"处理已解决","GridField/handlingSuggestions_d8ebc745_461b/enumData/2":" ","handlingNotes_de7fa815_jl48":"处理备注","processingResults_a45e27f0_rtgm":"处理结果","changeOrderNumber_9ebfe09e_9kye":"更改单号","department_665c75cb_cmgw":"责任部门","personResponsible_4f9d00bd_u668":"责任人","detail-form-component":"","detail-form-layout":"","momProblemNumber_7a9969ff_6lio":"问题清单号","TextBox/momProblemNumber_7a9969ff_6lio/placeHolder":"","momPartNumber_ca0d805d_qzsh":"部件图号","LookupEdit/momPartNumber_ca0d805d_qzsh/placeHolder":"","LookupEdit/momPartNumber_ca0d805d_qzsh/dialogTitle":"","partName_f25e4959_zo5r":"部件名称","TextBox/partName_f25e4959_zo5r/placeHolder":"","momQuestion_76eb9b6d_zvoz":"问题","TextBox/momQuestion_76eb9b6d_zvoz/placeHolder":"","momDescription_b1ff3411_tnwf":"问题描述","TextBox/momDescription_b1ff3411_tnwf/placeHolder":"","suggestedHandMethod_130a651f_5dwj":"建议处理方式","TextBox/suggestedHandMethod_130a651f_5dwj/placeHolder":"","proposeWorkshop_f0a6b19c_f3lb":"提出车间","LookupEdit/proposeWorkshop_f0a6b19c_f3lb/placeHolder":"","LookupEdit/proposeWorkshop_f0a6b19c_f3lb/dialogTitle":"","proposer_4558557d_ia44":"提出人","TextBox/proposer_4558557d_ia44/placeHolder":"","proposeTime_5efa5cc6_v3zc":"提出时间","DateBox/proposeTime_5efa5cc6_v3zc/placeHolder":""}};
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
          const versionKey = "dgmomglhqywtqdfklist/" + langCode + ".json";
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
