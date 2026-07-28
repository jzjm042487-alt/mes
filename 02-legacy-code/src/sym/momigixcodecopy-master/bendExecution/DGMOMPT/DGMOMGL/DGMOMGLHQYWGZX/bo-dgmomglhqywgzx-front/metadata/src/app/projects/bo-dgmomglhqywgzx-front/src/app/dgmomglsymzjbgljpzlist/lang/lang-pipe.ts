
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/dgmomglsymzjbgljpzlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-container-r7kd":"","Section/query-scheme-container-r7kd/mainTitle":"","Section/query-scheme-container-r7kd/subTitle":"","query-scheme-r7kd":"默认筛选方案","QueryScheme/query-scheme-r7kd/filterText":"筛选","QueryScheme/query-scheme-r7kd/6cd3e2d3-6e18-41a2-99f7-35fd6e88d0ed":"质检表单名称","QueryScheme/query-scheme-r7kd/6cd3e2d3-6e18-41a2-99f7-35fd6e88d0ed/placeHolder":"","QueryScheme/query-scheme-r7kd/6f945c82-1c31-4833-8290-331c281e98ec":"质检表单ID","QueryScheme/query-scheme-r7kd/6f945c82-1c31-4833-8290-331c281e98ec/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"质检报告路径配置","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momQcFormId_6f945c82_4lx6":"质检表单ID","GridField/momQcFormId_6f945c82_4lx6/editor/momQcFormId_6f945c82_zqvp":"质检表单ID","GridField/momQcFormId_6f945c82_4lx6/editor/TextBox/momQcFormId_6f945c82_zqvp/placeHolder":"","momQcFormName_6cd3e2d3_qeix":"质检表单名称","GridField/momQcFormName_6cd3e2d3_qeix/editor/momQcFormName_6cd3e2d3_e06v":"质检表单名称","GridField/momQcFormName_6cd3e2d3_qeix/editor/TextBox/momQcFormName_6cd3e2d3_e06v/placeHolder":"","momVisitUrl_d432eb7f_tbho":"访问路径","GridField/momVisitUrl_d432eb7f_tbho/editor/momVisitUrl_d432eb7f_7rbe":"访问路径","GridField/momVisitUrl_d432eb7f_tbho/editor/TextBox/momVisitUrl_d432eb7f_7rbe/placeHolder":"","momCreateEdit_CreatedBy_e0830959_wppm":"创建人","GridField/momCreateEdit_CreatedBy_e0830959_wppm/editor/momCreateEdit_CreatedBy_e0830959_k109":"创建人","GridField/momCreateEdit_CreatedBy_e0830959_wppm/editor/TextBox/momCreateEdit_CreatedBy_e0830959_k109/placeHolder":"","momCreateEdit_CreatedOn_e0830959_22qv":"创建时间","GridField/momCreateEdit_CreatedOn_e0830959_22qv/editor/momCreateEdit_CreatedOn_e0830959_jngu":"创建时间","GridField/momCreateEdit_CreatedOn_e0830959_22qv/editor/DateBox/momCreateEdit_CreatedOn_e0830959_jngu/placeHolder":"","momCreateEdit_LastChangedBy_e0830959_q8ko":"最后修改人","GridField/momCreateEdit_LastChangedBy_e0830959_q8ko/editor/momCreateEdit_LastChangedBy_e0830959_hc4i":"最后修改人","GridField/momCreateEdit_LastChangedBy_e0830959_q8ko/editor/TextBox/momCreateEdit_LastChangedBy_e0830959_hc4i/placeHolder":"","momCreateEdit_LastChangedOn_e0830959_y9e3":"最后修改时间","GridField/momCreateEdit_LastChangedOn_e0830959_y9e3/editor/momCreateEdit_LastChangedOn_e0830959_uvn7":"最后修改时间","GridField/momCreateEdit_LastChangedOn_e0830959_y9e3/editor/DateBox/momCreateEdit_LastChangedOn_e0830959_uvn7/placeHolder":""}};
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
          const versionKey = "dgmomglsymzjbgljpzlist/" + langCode + ".json";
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
