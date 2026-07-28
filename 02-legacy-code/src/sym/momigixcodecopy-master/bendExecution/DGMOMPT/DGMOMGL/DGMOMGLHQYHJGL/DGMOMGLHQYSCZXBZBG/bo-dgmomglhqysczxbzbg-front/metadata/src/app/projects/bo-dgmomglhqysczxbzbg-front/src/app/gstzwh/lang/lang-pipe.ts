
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/gstzwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"query-scheme-container-ii9e":"","Section/query-scheme-container-ii9e/mainTitle":"","Section/query-scheme-container-ii9e/subTitle":"","query-scheme-ii9e":"默认筛选方案","QueryScheme/query-scheme-ii9e/875a0fda-074b-4ade-afcf-3882825a386f":"工号","QueryScheme/query-scheme-ii9e/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder":"","QueryScheme/query-scheme-ii9e/d8b46e3b-0f31-4e6e-8205-a84bf534fda1":"部件图号","QueryScheme/query-scheme-ii9e/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder":"","QueryScheme/query-scheme-ii9e/3b683989-3012-4b8f-bfd7-c2a58ebea042":"流程号","QueryScheme/query-scheme-ii9e/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder":"","QueryScheme/query-scheme-ii9e/0d619d23-fe77-4f55-bc80-2f7aa6f050af":"工序编码","QueryScheme/query-scheme-ii9e/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder":"","momActualHour_c88e7e27_4jbi":"调整工时","GridField/momActualHour_c88e7e27_4jbi/editor/momActualHour_c88e7e27_zqw7":"调整工时","GridField/momActualHour_c88e7e27_4jbi/editor/NumberSpinner/momActualHour_c88e7e27_zqw7/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-ykat":"","Section/query-scheme-container-ykat/mainTitle":"","Section/query-scheme-container-ykat/subTitle":"","query-scheme-ykat":"默认筛选方案","QueryScheme/query-scheme-ykat/filterText":"筛选","QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f":"工号","QueryScheme/query-scheme-ykat/875a0fda-074b-4ade-afcf-3882825a386f/placeHolder":"","QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1":"部件图号","QueryScheme/query-scheme-ykat/d8b46e3b-0f31-4e6e-8205-a84bf534fda1/placeHolder":"","QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af":"工序编码","QueryScheme/query-scheme-ykat/0d619d23-fe77-4f55-bc80-2f7aa6f050af/placeHolder":"","QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042":"流程号","QueryScheme/query-scheme-ykat/3b683989-3012-4b8f-bfd7-c2a58ebea042/placeHolder":"","QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63":"工序名称","QueryScheme/query-scheme-ykat/0c73fd36-f01a-428f-b9bf-147eb661bf63/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工时调整维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","jobNumber_875a0fda_q4lc":"工号","GridField/jobNumber_875a0fda_q4lc/editor/jobNumber_875a0fda_py5z":"工号","GridField/jobNumber_875a0fda_q4lc/editor/TextBox/jobNumber_875a0fda_py5z/placeHolder":"","partsDrawingNumber_d8b46e3b_qmeu":"部件图号","GridField/partsDrawingNumber_d8b46e3b_qmeu/editor/partsDrawingNumber_d8b46e3b_9nu9":"部件图号","GridField/partsDrawingNumber_d8b46e3b_qmeu/editor/TextBox/partsDrawingNumber_d8b46e3b_9nu9/placeHolder":"","componentDrawingNumber_df733ad2_tc2n":"零件图号","GridField/componentDrawingNumber_df733ad2_tc2n/editor/componentDrawingNumber_df733ad2_ebqt":"零件图号","GridField/componentDrawingNumber_df733ad2_tc2n/editor/TextBox/componentDrawingNumber_df733ad2_ebqt/placeHolder":"","momCodeNumber_3b683989_0gcd":"流程号","GridField/momCodeNumber_3b683989_0gcd/editor/momCodeNumber_3b683989_fl3k":"流程号","GridField/momCodeNumber_3b683989_0gcd/editor/TextBox/momCodeNumber_3b683989_fl3k/placeHolder":"","processNo_0d619d23_pcu7":"工序编码","GridField/processNo_0d619d23_pcu7/editor/processNo_0d619d23_itty":"工序编码","GridField/processNo_0d619d23_pcu7/editor/TextBox/processNo_0d619d23_itty/placeHolder":"","processName_0c73fd36_zzyw":"工序名称","GridField/processName_0c73fd36_zzyw/editor/processName_0c73fd36_ge90":"工序名称","GridField/processName_0c73fd36_zzyw/editor/TextBox/processName_0c73fd36_ge90/placeHolder":"","baseTotalManHour_7491b9bf_j26j":"原工时（min）","GridField/baseTotalManHour_7491b9bf_j26j/editor/baseTotalManHour_7491b9bf_benc":"原工时（min）","GridField/baseTotalManHour_7491b9bf_j26j/editor/NumberSpinner/baseTotalManHour_7491b9bf_benc/placeHolder":"","momActualHour_c88e7e27_g51i":"调整工时(min)","GridField/momActualHour_c88e7e27_g51i/editor/momActualHour_c88e7e27_rnxo":"调整工时(min)","GridField/momActualHour_c88e7e27_g51i/editor/NumberSpinner/momActualHour_c88e7e27_rnxo/placeHolder":""}};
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
          const versionKey = "gstzwh/" + langCode + ".json";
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
